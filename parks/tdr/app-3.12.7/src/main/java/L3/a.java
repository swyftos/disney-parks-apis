package L3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EncoderRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C0075a<?>> f5340a = new ArrayList();

    /* JADX INFO: renamed from: L3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EncoderRegistry.java */
    private static final class C0075a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f5341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p291w3.d<T> f5342b;

        C0075a(Class<T> cls, p291w3.d<T> dVar) {
            this.f5341a = cls;
            this.f5342b = dVar;
        }

        boolean a(Class<?> cls) {
            return this.f5341a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(Class<T> cls, p291w3.d<T> dVar) {
        this.f5340a.add(new C0075a<>(cls, dVar));
    }

    public synchronized <T> p291w3.d<T> b(Class<T> cls) {
        for (C0075a<?> c0075a : this.f5340a) {
            if (c0075a.a(cls)) {
                return (p291w3.d<T>) c0075a.f5342b;
            }
        }
        return null;
    }
}
