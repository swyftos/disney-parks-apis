package p084g4;

/* JADX INFO: compiled from: ClientInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class k {

    /* JADX INFO: compiled from: ClientInfo.java */
    public static abstract class a {
        public abstract k a();

        public abstract a b(p084g4.a aVar);

        public abstract a c(b bVar);
    }

    /* JADX INFO: compiled from: ClientInfo.java */
    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f33565a;

        b(int i10) {
            this.f33565a = i10;
        }
    }

    public static a a() {
        return new e.b();
    }

    public abstract p084g4.a b();

    public abstract b c();
}
