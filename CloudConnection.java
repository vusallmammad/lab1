
public final class CloudConnection {

    private String apiKey;
    private String serverUrl;
    private volatile boolean connected;

    private CloudConnection() {
    }

    private static class Holder {

        private static final CloudConnection INSTANCE = new CloudConnection();
    }

    public static CloudConnection getInstance() {
        return Holder.INSTANCE;
    }

    public synchronized boolean connect(String url, String key) {
        if (!connected) {
            this.serverUrl = url;
            this.apiKey = key;
            this.connected = true;
        }
        return connected;
    }

    public synchronized void disconnect() {
        this.connected = false;
    }

    public boolean isConnected() {
        return connected;
    }

    public String getApiKey() {
        return apiKey;
    }

    public String getServerUrl() {
        return serverUrl;
    }
}
