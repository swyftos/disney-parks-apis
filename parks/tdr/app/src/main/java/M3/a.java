package M3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EncoderRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C0031a<?>> f3017a = new ArrayList();

    /* JADX INFO: renamed from: M3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EncoderRegistry.java */
    private static final class C0031a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f3018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final p116x3.d<T> f3019b;

        C0031a(Class<T> cls, p116x3.d<T> dVar) {
            this.f3018a = cls;
            this.f3019b = dVar;
        }

        boolean a(Class<?> cls) {
            return this.f3018a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(Class<T> cls, p116x3.d<T> dVar) {
        this.f3017a.add(new C0031a<>(cls, dVar));
    }

    public synchronized <T> p116x3.d<T> b(Class<T> cls) {
        for (C0031a<?> c0031a : this.f3017a) {
            if (c0031a.a(cls)) {
                return (p116x3.d<T>) c0031a.f3019b;
            }
        }
        return null;
    }
}
