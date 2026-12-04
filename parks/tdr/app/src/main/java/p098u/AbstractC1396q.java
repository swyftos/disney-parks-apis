package p098u;

/* JADX INFO: renamed from: u.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC1396q {

    /* JADX INFO: renamed from: u.q$a */
    /* JADX INFO: compiled from: CameraState.java */
    public static abstract class a {
        public static a a(int i5) {
            return b(i5, null);
        }

        public static a b(int i5, Throwable th) {
            return new C1382c(i5, th);
        }

        public abstract Throwable c();

        public abstract int d();
    }

    /* JADX INFO: renamed from: u.q$b */
    /* JADX INFO: compiled from: CameraState.java */
    public enum b {
        PENDING_OPEN,
        OPENING,
        OPEN,
        CLOSING,
        CLOSED
    }

    public static AbstractC1396q a(b bVar) {
        return b(bVar, null);
    }

    public static AbstractC1396q b(b bVar, a aVar) {
        return new C1381b(bVar, aVar);
    }

    public abstract a c();

    public abstract b d();
}
