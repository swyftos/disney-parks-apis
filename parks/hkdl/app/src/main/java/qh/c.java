package qh;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class c {

    private static class b extends c {
        private volatile boolean a;

        b() {
            super();
        }

        @Override // qh.c
        public void b(boolean z) {
            this.a = z;
        }

        @Override // qh.c
        public void c() {
            if (this.a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    public static c a() {
        return new b();
    }

    abstract void b(boolean z);

    public abstract void c();

    private c() {
    }
}
