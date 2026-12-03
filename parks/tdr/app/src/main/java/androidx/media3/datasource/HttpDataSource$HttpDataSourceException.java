package androidx.media3.datasource;

import P0.g;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import u5.b;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class HttpDataSource$HttpDataSourceException extends DataSourceException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f9942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9943c;

    public HttpDataSource$HttpDataSourceException(g gVar, int i5, int i6) {
        super(b(i5, i6));
        this.f9942b = gVar;
        this.f9943c = i6;
    }

    private static int b(int i5, int i6) {
        if (i5 == 2000 && i6 == 1) {
            return 2001;
        }
        return i5;
    }

    public static HttpDataSource$HttpDataSourceException c(final IOException iOException, final g gVar, int i5) {
        int i6;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i6 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i6 = 1004;
        } else {
            i6 = (message == null || !b.e(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i6 == 2007 ? new HttpDataSource$HttpDataSourceException(iOException, gVar) { // from class: androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException
        } : new HttpDataSource$HttpDataSourceException(iOException, gVar, i6, i5);
    }

    public HttpDataSource$HttpDataSourceException(String str, g gVar, int i5, int i6) {
        super(str, b(i5, i6));
        this.f9942b = gVar;
        this.f9943c = i6;
    }

    public HttpDataSource$HttpDataSourceException(IOException iOException, g gVar, int i5, int i6) {
        super(iOException, b(i5, i6));
        this.f9942b = gVar;
        this.f9943c = i6;
    }

    public HttpDataSource$HttpDataSourceException(String str, IOException iOException, g gVar, int i5, int i6) {
        super(str, iOException, b(i5, i6));
        this.f9942b = gVar;
        this.f9943c = i6;
    }
}
