package J3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TranscoderRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?, ?>> f4219a = new ArrayList();

    /* JADX INFO: compiled from: TranscoderRegistry.java */
    private static final class a<Z, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<Z> f4220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<R> f4221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e<Z, R> f4222c;

        a(Class<Z> cls, Class<R> cls2, e<Z, R> eVar) {
            this.f4220a = cls;
            this.f4221b = cls2;
            this.f4222c = eVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f4220a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f4221b);
        }
    }

    public synchronized <Z, R> e<Z, R> a(Class<Z> cls, Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return g.b();
        }
        for (a<?, ?> aVar : this.f4219a) {
            if (aVar.a(cls, cls2)) {
                return (e<Z, R>) aVar.f4222c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized <Z, R> List<Class<R>> b(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a<?, ?> aVar : this.f4219a) {
            if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f4221b)) {
                arrayList.add(aVar.f4221b);
            }
        }
        return arrayList;
    }

    public synchronized <Z, R> void c(Class<Z> cls, Class<R> cls2, e<Z, R> eVar) {
        this.f4219a.add(new a<>(cls, cls2, eVar));
    }
}
