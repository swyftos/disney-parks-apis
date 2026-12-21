package p261u;

/* JADX INFO: renamed from: u.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC5145q {

    /* JADX INFO: renamed from: u.q$a */
    /* JADX INFO: compiled from: CameraState.java */
    public static abstract class a {
        public static a a(int i10) {
            return b(i10, null);
        }

        public static a b(int i10, Throwable th) {
            return new C5131c(i10, th);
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

    public static AbstractC5145q a(b bVar) {
        return b(bVar, null);
    }

    public static AbstractC5145q b(b bVar, a aVar) {
        return new C5130b(bVar, aVar);
    }

    public abstract a c();

    public abstract b d();
}
