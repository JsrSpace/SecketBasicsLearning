package com.jsr.socket;

import java.io.*;
import java.net.ServerSocket;
import java.util.Scanner;

public class SocketServer {
    public static void main(String[] args) throws IOException {
        try (var serverSocket = new ServerSocket(8081);
             var socket = serverSocket.accept();
             var inputStream = new DataInputStream(socket.getInputStream());
             var outputSteam = new DataOutputStream(socket.getOutputStream());
             var scanner = new Scanner(System.in)) {

            var request = inputStream.readUTF();

            while (!request.equals("Exit")) {
                System.out.println("Client " + request);
                outputSteam.writeUTF(scanner.nextLine());
                request = inputStream.readUTF();
            }
        }
    }
}
