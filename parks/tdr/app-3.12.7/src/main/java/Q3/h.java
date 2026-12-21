package Q3;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: LruCache.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<T, a<Y>> f10092a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f10093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f10095d;

    /* JADX INFO: compiled from: LruCache.java */
    static final class a<Y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Y f10096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f10097b;

        a(Y y10, int i10) {
            this.f10096a = y10;
            this.f10097b = i10;
        }
    }

    public h(long j10) {
        this.f10093b = j10;
        this.f10094c = j10;
    }

    private void f() {
        m(this.f10094c);
    }

    public void b() {
        m(0L);
    }

    public synchronized Y g(T t10) {
        a<Y> aVar;
        aVar = this.f10092a.get(t10);
        return aVar != null ? aVar.f10096a : null;
    }

    public synchronized long h() {
        return this.f10094c;
    }

    protected int i(Y y10) {
        return 1;
    }

    public synchronized Y k(T t10, Y y10) {
        int i10 = i(y10);
        long j10 = i10;
        if (j10 >= this.f10094c) {
            j(t10, y10);
            return null;
        }
        if (y10 != null) {
            this.f10095d += j10;
        }
        a<Y> aVarPut = this.f10092a.put(t10, y10 == null ? null : new a<>(y10, i10));
        if (aVarPut != null) {
            this.f10095d -= (long) aVarPut.f10097b;
            if (!aVarPut.f10096a.equals(y10)) {
                j(t10, aVarPut.f10096a);
            }
        }
        f();
        return aVarPut != null ? aVarPut.f10096a : null;
    }

    public synchronized Y l(T t10) {
        a<Y> aVarRemove = this.f10092a.remove(t10);
        if (aVarRemove == null) {
            return null;
        }
        this.f10095d -= (long) aVarRemove.f10097b;
        return aVarRemove.f10096a;
    }

    protected synchronized void m(long j10) {
        while (this.f10095d > j10) {
            Iterator<Map.Entry<T, a<Y>>> it = this.f10092a.entrySet().iterator();
            Map.Entry<T, a<Y>> next = it.next();
            a<Y> value = next.getValue();
            this.f10095d -= (long) value.f10097b;
            T key = next.getKey();
            it.remove();
            j(key, value.f10096a);
        }
    }

    protected void j(T t10, Y y10) {
    }
}
