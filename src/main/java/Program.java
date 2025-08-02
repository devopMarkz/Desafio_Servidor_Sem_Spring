import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpServer;

import model.Endereco;
import model.EnderecoDao;

import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.*;
import java.net.InetSocketAddress;
import java.sql.SQLException;

public class Program {
	
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/endereco", new EnderecoHandler());

        server.setExecutor(null);
        server.start();
        System.out.println("Servidor rodando em http://localhost:8080");
    }

    static class EnderecoHandler implements HttpHandler {

        private final ObjectMapper mapper = new ObjectMapper();
        private final EnderecoDao enderecoDao = new EnderecoDao();


        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!exchange.getRequestMethod().equalsIgnoreCase("POST")) {
                String msg = "Método não permitido";
                exchange.sendResponseHeaders(405, msg.length());
                exchange.getResponseBody().write(msg.getBytes());
                exchange.close();
                return;
            }

            InputStream bodyStream = exchange.getRequestBody();
            Endereco dto = mapper.readValue(bodyStream, Endereco.class);
            try {
				enderecoDao.save(dto);
			} catch (SQLException e) {
				e.printStackTrace();
			}
            
            String respostaJson = mapper.writeValueAsString(dto);

            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, respostaJson.getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(respostaJson.getBytes());
            os.close();
        }
    }
}
