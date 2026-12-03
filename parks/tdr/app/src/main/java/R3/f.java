package R3;

/* JADX INFO: compiled from: GlideSuppliers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: GlideSuppliers.java */
    class a<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile T f3876a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f3877b;

        a(b bVar) {
            this.f3877b = bVar;
        }

        @Override // R3.f.b
        public T get() {
            if (this.f3876a == null) {
                synchronized (this) {
                    try {
                        if (this.f3876a == null) {
                            this.f3876a = (T) k.d(this.f3877b.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f3876a;
        }
    }

    /* JADX INFO: compiled from: GlideSuppliers.java */
    public interface b<T> {
        T get();
    }

    public static <T> b<T> a(b<T> bVar) {
        return new a(bVar);
    }
}
