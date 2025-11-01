package com.example.tictactoe;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
@Controller
public class GameController {
  private final GameService service; private final SimpMessagingTemplate broker;
  public GameController(GameService s, SimpMessagingTemplate b){ this.service=s; this.broker=b; }
  @MessageMapping("/room/{roomId}/join") public void join(@DestinationVariable String roomId, JoinMessage msg){
    var state = service.getOrCreate(roomId); broker.convertAndSend("/topic/room/"+roomId, state);
  }
  @MessageMapping("/room/{roomId}/move") public void move(@DestinationVariable String roomId, MoveMessage msg){
    var state = service.applyMove(roomId, msg); broker.convertAndSend("/topic/room/"+roomId, state);
  }
  @MessageMapping("/room/{roomId}/reset") public void reset(@DestinationVariable String roomId){
    var state = service.reset(roomId); broker.convertAndSend("/topic/room/"+roomId, state);
  }
}
