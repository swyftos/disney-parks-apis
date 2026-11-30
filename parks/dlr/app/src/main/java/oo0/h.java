package oo0;

import java.io.IOException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
class h extends URLStreamHandler {
    private final org.chromium.net.i a;

    public h(org.chromium.net.i iVar) {
        this.a = iVar;
    }

    @Override // java.net.URLStreamHandler
    public URLConnection openConnection(URL url) throws IOException {
        return this.a.c(url);
    }

    @Override // java.net.URLStreamHandler
    public URLConnection openConnection(URL url, Proxy proxy) throws IOException {
        return this.a.e(url, proxy);
    }
}
