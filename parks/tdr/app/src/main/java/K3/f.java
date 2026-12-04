package K3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TranscoderRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?, ?>> f2664a = new ArrayList();

    /* JADX INFO: compiled from: TranscoderRegistry.java */
    private static final class a<Z, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<Z> f2665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<R> f2666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final e<Z, R> f2667c;

        a(Class<Z> cls, Class<R> cls2, e<Z, R> eVar) {
            this.f2665a = cls;
            this.f2666b = cls2;
            this.f2667c = eVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f2665a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f2666b);
        }
    }

    public synchronized <Z, R> e<Z, R> a(Class<Z> cls, Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return g.b();
        }
        for (a<?, ?> aVar : this.f2664a) {
            if (aVar.a(cls, cls2)) {
                return (e<Z, R>) aVar.f2667c;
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
        for (a<?, ?> aVar : this.f2664a) {
            if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f2666b)) {
                arrayList.add(aVar.f2666b);
            }
        }
        return arrayList;
    }

    public synchronized <Z, R> void c(Class<Z> cls, Class<R> cls2, e<Z, R> eVar) {
        this.f2664a.add(new a<>(cls, cls2, eVar));
    }
}
