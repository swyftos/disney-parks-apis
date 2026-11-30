package com.couchbase.lite;

import com.couchbase.lite.internal.utils.Preconditions;
import java.net.URI;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class URLEndpoint implements Endpoint {
    static final String SCHEME_STD = "ws";
    static final String SCHEME_TLS = "wss";
    private final URI url;

    public URLEndpoint(URI uri) {
        Preconditions.assertNotNull(uri, "url");
        String scheme = uri.getScheme();
        if (!"ws".equals(scheme) && !"wss".equals(scheme)) {
            throw new IllegalArgumentException(com.couchbase.lite.internal.logging.Log.formatStandardMessage("InvalidSchemeURLEndpoint", uri.toString()));
        }
        if (uri.getUserInfo() != null) {
            throw new IllegalArgumentException(com.couchbase.lite.internal.logging.Log.lookupStandardMessage("InvalidEmbeddedCredentialsInURL"));
        }
        this.url = uri;
    }

    public URI getURL() {
        return this.url;
    }

    public String toString() {
        return "URLEndpoint{url=" + this.url + '}';
    }
}
