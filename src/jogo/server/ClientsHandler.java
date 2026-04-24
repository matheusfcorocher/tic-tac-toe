package jogo.server;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ClientsHandler {

    private static final int MAX_PLAYERS = 2;
    protected final ServerConnection[] slots;

    public ClientsHandler() {
        this.slots = new ServerConnection[MAX_PLAYERS];
    }

    public List<ServerConnection> getClients() {
        List<ServerConnection> connected = new ArrayList<>();
        for (ServerConnection slot : slots) {
            if (slot != null) connected.add(slot);
        }
        return connected;
    }

    public boolean isClientsNotFull() {
        for (ServerConnection slot : slots) {
            if (slot == null) return true;
        }
        return false;
    }

    public synchronized void add(ServerConnection client) {
        for (int i = 0; i < slots.length; i++) {
            if (slots[i] == null) {
                slots[i] = client;
                return;
            }
        }
    }

    public synchronized void remove(ServerConnection client) throws IOException {
        for (int i = 0; i < slots.length; i++) {
            if (slots[i] == client) {
                slots[i] = null;
                break;
            }
        }
        client.closeConnection();
    }

    public synchronized void removeAllClients() throws IOException {
        for (int i = 0; i < slots.length; i++) {
            ServerConnection cli = slots[i];
            if (cli != null && cli.getSocket() != null && cli.getSocket().isConnected() && cli.getOutput() != null) {
                slots[i] = null;
                cli.closeConnection();
            }
        }
    }

    public int getClientPosition(ServerConnection client) {
        for (int i = 0; i < slots.length; i++) {
            if (slots[i] == client) return i + 1;
        }
        return -1;
    }

    public boolean isEmpty() {
        for (ServerConnection slot : slots) {
            if (slot != null) return false;
        }
        return true;
    }
}
