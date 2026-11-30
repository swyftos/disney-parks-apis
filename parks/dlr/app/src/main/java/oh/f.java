package oh;

import java.util.ArrayList;
import java.util.List;
import xg.k;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class f {
    private final List<a<?>> a = new ArrayList();

    private static final class a<T> {
        private final Class<T> a;
        final k<T> b;

        a(Class<T> cls, k<T> kVar) {
            this.a = cls;
            this.b = kVar;
        }

        boolean a(Class<?> cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(Class<Z> cls, k<Z> kVar) {
        this.a.add(new a<>(cls, kVar));
    }

    public synchronized <Z> k<Z> b(Class<Z> cls) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            a<?> aVar = this.a.get(i);
            if (aVar.a(cls)) {
                return (k<Z>) aVar.b;
            }
        }
        return null;
    }
}
