package M3;

import K3.g;
import R3.j;
import com.bumptech.glide.load.engine.i;
import com.bumptech.glide.load.engine.q;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: LoadPathCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final q<?, ?, ?> f3021c = new q<>(Object.class, Object.class, Object.class, Collections.singletonList(new i(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new g(), null)), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S.a<j, q<?, ?, ?>> f3022a = new S.a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<j> f3023b = new AtomicReference<>();

    private j b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        j andSet = this.f3023b.getAndSet(null);
        if (andSet == null) {
            andSet = new j();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    public <Data, TResource, Transcode> q<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        q<Data, TResource, Transcode> qVar;
        j jVarB = b(cls, cls2, cls3);
        synchronized (this.f3022a) {
            qVar = (q) this.f3022a.get(jVarB);
        }
        this.f3023b.set(jVarB);
        return qVar;
    }

    public boolean c(q<?, ?, ?> qVar) {
        return f3021c.equals(qVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, q<?, ?, ?> qVar) {
        synchronized (this.f3022a) {
            S.a<j, q<?, ?, ?>> aVar = this.f3022a;
            j jVar = new j(cls, cls2, cls3);
            if (qVar == null) {
                qVar = f3021c;
            }
            aVar.put(jVar, qVar);
        }
    }
}
