package l90;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class k {

    public static abstract class a {
        public abstract k a();

        public abstract a b(l90.a aVar);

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

    public abstract l90.a b();

    public abstract b c();
}
