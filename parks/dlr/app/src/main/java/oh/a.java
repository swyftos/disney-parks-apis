package oh;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class a {
    private final List<C0278a<?>> a = new ArrayList();

    /* JADX INFO: renamed from: oh.a$a, reason: collision with other inner class name */
    private static final class C0278a<T> {
        private final Class<T> a;
        final xg.d<T> b;

        C0278a(Class<T> cls, xg.d<T> dVar) {
            this.a = cls;
            this.b = dVar;
        }

        boolean a(Class<?> cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(Class<T> cls, xg.d<T> dVar) {
        this.a.add(new C0278a<>(cls, dVar));
    }

    public synchronized <T> xg.d<T> b(Class<T> cls) {
        for (C0278a<?> c0278a : this.a) {
            if (c0278a.a(cls)) {
                return (xg.d<T>) c0278a.b;
            }
        }
        return null;
    }
}
