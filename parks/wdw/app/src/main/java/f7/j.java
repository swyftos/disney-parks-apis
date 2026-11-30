package f7;

import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import e6.w;
import j6.s;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public class j implements k {
    private final int a;

    public j() {
        this(-1);
    }

    private boolean c(Throwable th2) {
        while (th2 != null) {
            if (e(th2)) {
                return true;
            }
            th2 = th2.getCause();
        }
        return false;
    }

    private boolean e(Throwable th2) {
        if ((th2 instanceof w) || (th2 instanceof FileNotFoundException) || (th2 instanceof j6.p) || (th2 instanceof m.h)) {
            return true;
        }
        return (th2 instanceof j6.g) && ((j6.g) th2).a == 2008;
    }

    @Override // f7.k
    public k.b a(k.a aVar, k.c cVar) {
        if (!d(cVar.c)) {
            return null;
        }
        if (aVar.a(1)) {
            return new k.b(1, 300000L);
        }
        if (aVar.a(2)) {
            return new k.b(2, 60000L);
        }
        return null;
    }

    @Override // f7.k
    public long b(k.c cVar) {
        if (c(cVar.c)) {
            return -9223372036854775807L;
        }
        return Math.min((cVar.d - 1) * ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT, ReaderConnectionParams.DEFAULT_CONNECTION_TIMEOUT);
    }

    protected boolean d(IOException iOException) {
        if (!(iOException instanceof s)) {
            return false;
        }
        int i = ((s) iOException).d;
        return i == 403 || i == 404 || i == 410 || i == 416 || i == 500 || i == 503;
    }

    @Override // f7.k
    public int getMinimumLoadableRetryCount(int i) {
        int i2 = this.a;
        if (i2 == -1) {
            return i == 7 ? 6 : 3;
        }
        return i2;
    }

    public j(int i) {
        this.a = i;
    }
}
