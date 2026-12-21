package Q3;

/* JADX INFO: compiled from: GlideSuppliers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: GlideSuppliers.java */
    class a<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile T f10089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f10090b;

        a(b bVar) {
            this.f10090b = bVar;
        }

        @Override // Q3.f.b
        public T get() {
            if (this.f10089a == null) {
                synchronized (this) {
                    try {
                        if (this.f10089a == null) {
                            this.f10089a = (T) k.d(this.f10090b.get());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.f10089a;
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
