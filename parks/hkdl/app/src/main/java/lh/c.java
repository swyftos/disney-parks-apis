package lh;

import ih.g;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import ph.j;
import wg.i;
import wg.t;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class c {
    private static final t<?, ?, ?> c = new t<>(Object.class, Object.class, Object.class, Collections.singletonList(new i(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new g(), null)), null);
    private final androidx.collection.a<j, t<?, ?, ?>> a = new androidx.collection.a<>();
    private final AtomicReference<j> b = new AtomicReference<>();

    private j b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        j andSet = this.b.getAndSet(null);
        if (andSet == null) {
            andSet = new j();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    public <Data, TResource, Transcode> t<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        t<Data, TResource, Transcode> tVar;
        j jVarB = b(cls, cls2, cls3);
        synchronized (this.a) {
            tVar = (t) this.a.get(jVarB);
        }
        this.b.set(jVarB);
        return tVar;
    }

    public boolean c(t<?, ?, ?> tVar) {
        return c.equals(tVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, t<?, ?, ?> tVar) {
        synchronized (this.a) {
            androidx.collection.a<j, t<?, ?, ?>> aVar = this.a;
            j jVar = new j(cls, cls2, cls3);
            if (tVar == null) {
                tVar = c;
            }
            aVar.put(jVar, tVar);
        }
    }
}
