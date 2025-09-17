package org.example.common;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LoggerUtil {
    private static final String LOG_FILE="server_logs.txt";

    public static void log(String clientInfo,String message){
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String logEntry=String.format("[%s] %s | Size: %d bytes | Msg: %s",
                timestamp,
                clientInfo,
                message.getBytes().length,
                message
        );
        System.out.println(logEntry);

        try(FileWriter fw = new FileWriter(LOG_FILE,true);
             BufferedWriter bw = new BufferedWriter(fw)){
            bw.write(logEntry);
            bw.newLine();
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
