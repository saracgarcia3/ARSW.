# Tic-Tac-Toe · WebSockets · Spring Boot + React

Mantiene las mismas clases de estilo del tutorial (`square`, `board-row`, `status`, `game`, `game-board`, `game-info`) y sincroniza tablero vía STOMP/WebSocket.

## Cómo correr
### Backend
```bash
cd backend
mvn spring-boot:run
```
STOMP endpoint: `http://localhost:8080/ws`

### Frontend
```bash
cd frontend
npm install
npm start
```
Abre `http://localhost:3000` (usa proxy a `8080`).

Abre **dos navegadores** para ver el tiempo real en la sala `demo`.
