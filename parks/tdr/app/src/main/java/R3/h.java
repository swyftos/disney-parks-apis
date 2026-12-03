package R3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: LruCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<T, a<Y>> f3879a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f3881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3882d;

    /* JADX INFO: compiled from: LruCache.java */
    static final class a<Y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Y f3883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f3884b;

        a(Y y4, int i5) {
            this.f3883a = y4;
            this.f3884b = i5;
        }
    }

    public h(long j5) {
        this.f3880b = j5;
        this.f3881c = j5;
    }

    private void f() {
        m(this.f3881c);
    }

    public void b() {
        m(0L);
    }

    public synchronized Y g(T t5) {
        a<Y> aVar;
        aVar = this.f3879a.get(t5);
        return aVar != null ? aVar.f3883a : null;
    }

    public synchronized long h() {
        return this.f3881c;
    }

    protected int i(Y y4) {
        return 1;
    }

    public synchronized Y k(T t5, Y y4) {
        int i5 = i(y4);
        long j5 = i5;
        if (j5 >= this.f3881c) {
            j(t5, y4);
            return null;
        }
        if (y4 != null) {
            this.f3882d += j5;
        }
        a<Y> aVarPut = this.f3879a.put(t5, y4 == null ? null : new a<>(y4, i5));
        if (aVarPut != null) {
            this.f3882d -= (long) aVarPut.f3884b;
            if (!aVarPut.f3883a.equals(y4)) {
                j(t5, aVarPut.f3883a);
            }
        }
        f();
        return aVarPut != null ? aVarPut.f3883a : null;
    }

    public synchronized Y l(T t5) {
        a<Y> aVarRemove = this.f3879a.remove(t5);
        if (aVarRemove == null) {
            return null;
        }
        this.f3882d -= (long) aVarRemove.f3884b;
        return aVarRemove.f3883a;
    }

    protected synchronized void m(long j5) {
        while (this.f3882d > j5) {
            Iterator<Map.Entry<T, a<Y>>> it = this.f3879a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.f3882d -= (long) value.f3884b;
            T key = next.getKey();
            it.remove();
            j(key, value.f3883a);
        }
    }

    protected void j(T t5, Y y4) {
    }
}
