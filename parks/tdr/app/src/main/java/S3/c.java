package S3;

/* JADX INFO: compiled from: StateVerifier.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class c {

    /* JADX INFO: compiled from: StateVerifier.java */
    private static class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f4223a;

        b() {
            super();
        }

        @Override // S3.c
        public void b(boolean z4) {
            this.f4223a = z4;
        }

        @Override // S3.c
        public void c() {
            if (this.f4223a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    public static c a() {
        return new b();
    }

    abstract void b(boolean z4);

    public abstract void c();

    private c() {
    }
}
