package lh;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    private final List<C0212a<?>> a = new ArrayList();

    /* JADX INFO: renamed from: lh.a$a, reason: collision with other inner class name */
    private static final class C0212a<T> {
        private final Class<T> a;
        final ug.d<T> b;

        C0212a(Class<T> cls, ug.d<T> dVar) {
            this.a = cls;
            this.b = dVar;
        }

        boolean a(Class<?> cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(Class<T> cls, ug.d<T> dVar) {
        this.a.add(new C0212a<>(cls, dVar));
    }

    public synchronized <T> ug.d<T> b(Class<T> cls) {
        for (C0212a<?> c0212a : this.a) {
            if (c0212a.a(cls)) {
                return (ug.d<T>) c0212a.b;
            }
        }
        return null;
    }
}
