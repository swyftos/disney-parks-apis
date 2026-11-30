package c6;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class s extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f10965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10966c;

    public s(k kVar, int i6, int i7) {
        super(a(i6, i7));
        this.f10965b = kVar;
        this.f10966c = i7;
    }

    private static int a(int i6, int i7) {
        if (i6 == 2000 && i7 == 1) {
            return 2001;
        }
        return i6;
    }

    public static s b(IOException iOException, k kVar, int i6) {
        int i7;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i7 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i7 = 1004;
        } else {
            i7 = (message == null || !com.google.common.base.c.f(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i7 == 2007 ? new r(iOException, kVar) : new s(iOException, kVar, i7, i6);
    }

    public s(String str, k kVar, int i6, int i7) {
        super(str, a(i6, i7));
        this.f10965b = kVar;
        this.f10966c = i7;
    }

    public s(IOException iOException, k kVar, int i6, int i7) {
        super(iOException, a(i6, i7));
        this.f10965b = kVar;
        this.f10966c = i7;
    }

    public s(String str, IOException iOException, k kVar, int i6, int i7) {
        super(str, iOException, a(i6, i7));
        this.f10965b = kVar;
        this.f10966c = i7;
    }
}
