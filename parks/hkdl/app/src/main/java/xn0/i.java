package xn0;

import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class i extends b {
    private static final long serialVersionUID = -6994123481142850163L;
    private final Serializable a;

    public i(IOException iOException, Serializable serializable) {
        super(iOException.getMessage(), iOException);
        this.a = serializable;
    }

    public static boolean b(Throwable th, Object obj) {
        return obj != null && (th instanceof i) && obj.equals(((i) th).a);
    }

    public static void c(Throwable th, Object obj) throws IOException {
        if (b(th, obj)) {
            throw ((i) th).getCause();
        }
    }

    @Override // java.lang.Throwable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized IOException getCause() {
        return (IOException) super.getCause();
    }
}
