package org.example;

import java.awt.image.BufferedImage;
import java.io.*;
import java.net.Socket;

public class ClientHadler implements Runnable {
    private Socket socket;
    private Server server;
    private PrintWriter writer;
    private BufferedReader reader;
    private String login;
    public ClientHadler(Socket socket, Server server) throws IOException {
    this.socket = socket;
    this.server = server;
    this.reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    this.writer = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()));
    }

    private void parseMessage(String message)
    {
        if (message.equals("/online"))
        {
            send(server.printUsers());
        }
        else {
            server.broadcast(String.format("[%s] %s",login,message));
        }
    }

    @Override
    public void run()
    {
        String message;
        while (true)
        {
            try {
                if (!((message = reader.readLine()) != null)) {
                    parseMessage(message);
                }
            } catch (IOException e) {
                System.out.println("Wystapil problem w komunikacji z serwerem");
            }

        }
    }

    public void send(String message)
    {
        writer.println(message);
    }

    public void leave() throws IOException {
        socket.close();
        server.clientleft(this);

    }

    public String getLogin() {
        return login;
    }
}
