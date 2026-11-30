package u80;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public abstract class k {

    public static abstract class a {
        public abstract k a();

        public abstract a b(u80.a aVar);

        public abstract a c(b bVar);
    }

    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);

        private final int value;

        b(int i) {
            this.value = i;
        }
    }

    public static a a() {
        return new e.b();
    }

    public abstract u80.a b();

    public abstract b c();
}
