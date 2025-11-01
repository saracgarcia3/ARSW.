package com.example.tictactoe;
import java.util.Map; import java.util.Objects; import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;
@Service
public class GameService {
  private final Map<String, GameState> rooms = new ConcurrentHashMap<>();
  public GameState getOrCreate(String roomId) { return rooms.computeIfAbsent(roomId, GameState::new); }
  public GameState reset(String roomId) { rooms.put(roomId, new GameState(roomId)); return rooms.get(roomId); }
  public GameState applyMove(String roomId, MoveMessage move) {
    GameState gs = getOrCreate(roomId);
    if (gs.winner != null || gs.draw) return gs;
    if (!Objects.equals(move.player, gs.nextPlayer)) return gs;
    if (move.index < 0 || move.index > 8) return gs;
    if (gs.board[move.index] != null) return gs;
    gs.board[move.index] = move.player;
    int[][] lines = {{0,1,2},{3,4,5},{6,7,8},{0,3,6},{1,4,7},{2,5,8},{0,4,8},{2,4,6}};
    for (int[] L: lines) {
      String a = gs.board[L[0]], b = gs.board[L[1]], c = gs.board[L[2]];
      if (a != null && a.equals(b) && a.equals(c)) { gs.winner = a; gs.winningLine = L; return gs; }
    }
    boolean filled = true; for (String cell: gs.board) if (cell == null) { filled = false; break; }
    if (filled) { gs.draw = true; return gs; }
    gs.nextPlayer = move.player.equals("X") ? "O" : "X"; return gs;
  }
}
