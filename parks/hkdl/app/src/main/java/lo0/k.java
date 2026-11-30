package lo0;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class k implements URLStreamHandlerFactory {
    private final org.chromium.net.i a;

    public k(org.chromium.net.i iVar) {
        Objects.requireNonNull(iVar, "CronetEngine is null.");
        this.a = iVar;
    }

    @Override // java.net.URLStreamHandlerFactory
    public URLStreamHandler createURLStreamHandler(String str) {
        if (Constants.HTTP_SCHEME.equals(str) || Constants.HTTPS_SCHEME.equals(str)) {
            return new h(this.a);
        }
        return null;
    }
}
