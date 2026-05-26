package mvc;

public interface Observer {
    /**
     * This method is called when information about an Event
     * which was previously requested using an observable interface
     * becomes available.
     * 
     * @param message A message describing the change
     */
    void update(String message);
}
