package th;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class c {

    private static class b extends c {
        private volatile boolean a;

        b() {
            super();
        }

        @Override // th.c
        public void b(boolean z) {
            this.a = z;
        }

        @Override // th.c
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
