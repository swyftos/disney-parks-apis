package M3;

import java.util.ArrayList;
import java.util.List;
import p116x3.k;

/* JADX INFO: compiled from: ResourceEncoderRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?>> f3031a = new ArrayList();

    /* JADX INFO: compiled from: ResourceEncoderRegistry.java */
    private static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f3032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final k<T> f3033b;

        a(Class<T> cls, k<T> kVar) {
            this.f3032a = cls;
            this.f3033b = kVar;
        }

        boolean a(Class<?> cls) {
            return this.f3032a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(Class<Z> cls, k<Z> kVar) {
        this.f3031a.add(new a<>(cls, kVar));
    }

    public synchronized <Z> k<Z> b(Class<Z> cls) {
        int size = this.f3031a.size();
        for (int i5 = 0; i5 < size; i5++) {
            a<?> aVar = this.f3031a.get(i5);
            if (aVar.a(cls)) {
                return (k<Z>) aVar.f3033b;
            }
        }
        return null;
    }
}
