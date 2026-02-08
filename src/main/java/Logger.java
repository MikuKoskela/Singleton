import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Logger {
    private String fileName = "output.txt";
    private BufferedWriter bw;
    private boolean closed = false;

    private static volatile Logger instance;

    private Logger() { }

    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    private void ensureOpen() throws IOException {
        if (bw == null) {
            bw = new BufferedWriter(new FileWriter(this.fileName, true));
        }
    }


    public synchronized void setFileName(String newFileName) {
        if (closed) throw new IllegalStateException("Logger is closed");
        if (bw != null) {
            try {
                bw.flush();
                bw.close();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                bw = null;
            }
        }
        this.fileName = newFileName;
    }


    public synchronized void write(String msg) {
        if (closed) {
            throw new IllegalStateException("Logger is closed");
        }
        try {
            ensureOpen();
            bw.write(msg);
            bw.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public synchronized void close() {
        if (closed) return;
        try {
            if (bw != null) {
                bw.flush();
                bw.close();
                bw = null;
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            closed = true;
        }
    }

}