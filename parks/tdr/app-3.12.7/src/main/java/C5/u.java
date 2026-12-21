package C5;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: LazySet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class u<T> implements p007a6.b<Set<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set<T> f1071b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Set<p007a6.b<T>> f1070a = Collections.newSetFromMap(new ConcurrentHashMap());

    u(Collection<p007a6.b<T>> collection) {
        this.f1070a.addAll(collection);
    }

    static u<?> b(Collection<p007a6.b<?>> collection) {
        return new u<>((Set) collection);
    }

    private synchronized void d() {
        try {
            Iterator<p007a6.b<T>> it = this.f1070a.iterator();
            while (it.hasNext()) {
                this.f1071b.add(it.next().get());
            }
            this.f1070a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void a(p007a6.b<T> bVar) {
        try {
            if (this.f1071b == null) {
                this.f1070a.add(bVar);
            } else {
                this.f1071b.add(bVar.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p007a6.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set<T> get() {
        if (this.f1071b == null) {
            synchronized (this) {
                try {
                    if (this.f1071b == null) {
                        this.f1071b = Collections.newSetFromMap(new ConcurrentHashMap());
                        d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableSet(this.f1071b);
    }
}
