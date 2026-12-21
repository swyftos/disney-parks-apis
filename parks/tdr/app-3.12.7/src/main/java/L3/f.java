package L3;

import java.util.ArrayList;
import java.util.List;
import p291w3.k;

/* JADX INFO: compiled from: ResourceEncoderRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?>> f5354a = new ArrayList();

    /* JADX INFO: compiled from: ResourceEncoderRegistry.java */
    private static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f5355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final k<T> f5356b;

        a(Class<T> cls, k<T> kVar) {
            this.f5355a = cls;
            this.f5356b = kVar;
        }

        boolean a(Class<?> cls) {
            return this.f5355a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(Class<Z> cls, k<Z> kVar) {
        this.f5354a.add(new a<>(cls, kVar));
    }

    public synchronized <Z> k<Z> b(Class<Z> cls) {
        int size = this.f5354a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a<?> aVar = this.f5354a.get(i10);
            if (aVar.a(cls)) {
                return (k<Z>) aVar.f5356b;
            }
        }
        return null;
    }
}
