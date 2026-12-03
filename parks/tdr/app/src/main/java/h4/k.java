package h4;

/* JADX INFO: compiled from: ClientInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class k {

    /* JADX INFO: compiled from: ClientInfo.java */
    public static abstract class a {
        public abstract k a();

        public abstract a b(h4.a aVar);

        public abstract a c(b bVar);
    }

    /* JADX INFO: compiled from: ClientInfo.java */
    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f17603a;

        b(int i5) {
            this.f17603a = i5;
        }
    }

    public static a a() {
        return new e.b();
    }

    public abstract h4.a b();

    public abstract b c();
}
