import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Main {
    public synchronized static void main(String[] args)  throws IOException{

        ArrayList<String> grid = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            grid.add("0");
        }

        try(ServerSocket ss = new ServerSocket(3000)){
            Socket g1 = ss.accept();
            BufferedReader in = new BufferedReader(new InputStreamReader(g1.getInputStream()));
            PrintWriter out = new PrintWriter(g1.getOutputStream(), true);
            out.println("wait g2...");
    
            Socket g2 = ss.accept();
            BufferedReader in2 = new BufferedReader(new InputStreamReader(g2.getInputStream()));
            PrintWriter out2 = new PrintWriter(g2.getOutputStream(), true);
            out2.println("ready");
            out.println("ready");
            
            String risposta = in.readLine();

        }



    }


    public String controlli(ArrayList<String> ar, String s){
        if(ar.get(Integer.parseInt(s)-1).equals("0")) 
            return "ok";
        if(ar.get(Integer.parseInt(s)-1).equals("1")
            || ar.get(Integer.parseInt(s)-1).equals("2")
        )
        return "ko";
        return "noo";
    }
}


