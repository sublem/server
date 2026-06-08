package org.example;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Server {
    private ServerSocket ss;
    private List<ClientHadler> clients = new ArrayList<>();
    private Map<String,ClientHadler> clientMap = new HashMap<>();
    public void Server() throws IOException {
        ss = new ServerSocket(3000);

    }

    public void listen() throws IOException {
        while(true)
        {
            Socket socket = ss.accept();
            ClientHadler client = new ClientHadler(socket, this);
            clients.add(client);
            new Thread(client).start();
        }
    }

    public void broadcast(String message)
    {
        for (ClientHadler ch: clients)
        {
            ch.send(message);
        }
    }

    public String printUsers()
    {
        String result = "";
        int counter = 0;
        for (String client : clientMap.keySet())
        {
            result += client;
            if (clients.size() -1 == counter)
                continue;
            else {
                result +=", ";
                counter++;
            }
        }
        return result;
    }

    public void clientLogged(ClientHadler loggedClient)
    {
        broadcast(String.format("[%s] zalogowal "));
        clientMap.put(loggedClient.getLogin(), loggedClient);
        clients.add(loggedClient);
    }

    public void clientleft(ClientHadler leavingClient)
    {
        String login = leavingClient.getLogin();
        clients.remove(leavingClient);
        clientMap.remove(leavingClient);
        broadcast(String.format("[%s] opuscil czat!!!"));

    }
}
