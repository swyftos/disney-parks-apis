package oo0;

import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class k implements URLStreamHandlerFactory {
    private final org.chromium.net.i a;

    public k(org.chromium.net.i iVar) {
        Objects.requireNonNull(iVar, "CronetEngine is null.");
        this.a = iVar;
    }

    @Override // java.net.URLStreamHandlerFactory
    public URLStreamHandler createURLStreamHandler(String str) {
        if ("http".equals(str) || "https".equals(str)) {
            return new h(this.a);
        }
        return null;
    }
}
