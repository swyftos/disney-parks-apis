package com.couchbase.lite;

import com.braze.Constants;
import com.couchbase.lite.internal.utils.Preconditions;
import java.net.URI;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class URLEndpoint implements Endpoint {
    static final String SCHEME_STD = "ws";
    static final String SCHEME_TLS = "wss";
    private final URI url;

    public URLEndpoint(URI uri) {
        Preconditions.assertNotNull(uri, Constants.BRAZE_WEBVIEW_URL_EXTRA);
        String scheme = uri.getScheme();
        if (!"ws".equals(scheme) && !"wss".equals(scheme)) {
            throw new IllegalArgumentException(com.couchbase.lite.internal.logging.Log.formatStandardMessage("InvalidSchemeURLEndpoint", uri.toString()));
        }
        if (uri.getUserInfo() != null) {
            throw new IllegalArgumentException(com.couchbase.lite.internal.logging.Log.lookupStandardMessage("InvalidEmbeddedCredentialsInURL"));
        }
        this.url = uri;
    }

    public String toString() {
        return "URLEndpoint{url=" + this.url + '}';
    }

    public URI getURL() {
        return this.url;
    }
}
