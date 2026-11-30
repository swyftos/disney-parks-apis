package j6;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class q extends g {
    public final j b;
    public final int c;

    public q(j jVar, int i, int i2) {
        super(a(i, i2));
        this.b = jVar;
        this.c = i2;
    }

    private static int a(int i, int i2) {
        if (i == 2000 && i2 == 1) {
            return 2001;
        }
        return i;
    }

    public static q b(IOException iOException, j jVar, int i) {
        int i2;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i2 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i2 = 1004;
        } else {
            i2 = (message == null || !com.google.common.base.c.f(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i2 == 2007 ? new p(iOException, jVar) : new q(iOException, jVar, i2, i);
    }

    public q(String str, j jVar, int i, int i2) {
        super(str, a(i, i2));
        this.b = jVar;
        this.c = i2;
    }

    public q(IOException iOException, j jVar, int i, int i2) {
        super(iOException, a(i, i2));
        this.b = jVar;
        this.c = i2;
    }

    public q(String str, IOException iOException, j jVar, int i, int i2) {
        super(str, iOException, a(i, i2));
        this.b = jVar;
        this.c = i2;
    }
}
