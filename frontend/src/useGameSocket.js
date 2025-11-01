import { useEffect, useRef, useState } from 'react';
import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

export function useGameSocket(roomId) {
  const clientRef = useRef(null);
  const [state, setState] = useState(null);

  useEffect(() => {
    const client = new Client({
      reconnectDelay: 2000,
      webSocketFactory: () => new SockJS('/ws'),
      onConnect: () => {
        client.subscribe(`/topic/room/${roomId}`, (msg) => {
          setState(JSON.parse(msg.body));
        });
        client.publish({ destination: `/app/room/${roomId}/join`, body: '{}' });
      },
    });
    client.activate();
    clientRef.current = client;
    return () => client.deactivate();
  }, [roomId]);

  const move = (player, index) => {
    clientRef.current?.publish({
      destination: `/app/room/${roomId}/move`,
      body: JSON.stringify({ player, index }),
    });
  };

  const reset = () => {
    clientRef.current?.publish({ destination: `/app/room/${roomId}/reset`, body: '{}' });
  };

  return { state, move, reset };
}
