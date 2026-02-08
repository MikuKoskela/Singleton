public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getInstance();
        logger.write("Writing to first file");
        logger.setFileName("new_file.txt"); // Change file name
        logger.write("Writing to a new file");
        logger.write("Closing program");
        logger.close(); // Remember to close the logger
    }
}