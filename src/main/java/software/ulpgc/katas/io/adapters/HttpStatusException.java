package software.ulpgc.katas.io.adapters;

import java.net.URI;

public class HttpStatusException extends RuntimeException {
    public HttpStatusException(int i, URI uri) {
        super("HTTP " + i + " from " + uri);
    }
}
