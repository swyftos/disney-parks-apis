package M0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: M0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CopyOnWriteMultiset.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C1473h<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7425a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<E, Integer> f7426b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<E> f7427c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<E> f7428d = Collections.EMPTY_LIST;

    public Set<E> E() {
        Set<E> set;
        synchronized (this.f7425a) {
            set = this.f7427c;
        }
        return set;
    }

    public void a(E e10) {
        synchronized (this.f7425a) {
            try {
                ArrayList arrayList = new ArrayList(this.f7428d);
                arrayList.add(e10);
                this.f7428d = Collections.unmodifiableList(arrayList);
                Integer num = this.f7426b.get(e10);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f7427c);
                    hashSet.add(e10);
                    this.f7427c = Collections.unmodifiableSet(hashSet);
                }
                this.f7426b.put(e10, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int d(E e10) {
        int iIntValue;
        synchronized (this.f7425a) {
            try {
                iIntValue = this.f7426b.containsKey(e10) ? this.f7426b.get(e10).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public void g(E e10) {
        synchronized (this.f7425a) {
            try {
                Integer num = this.f7426b.get(e10);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f7428d);
                arrayList.remove(e10);
                this.f7428d = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f7426b.remove(e10);
                    HashSet hashSet = new HashSet(this.f7427c);
                    hashSet.remove(e10);
                    this.f7427c = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f7426b.put(e10, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f7425a) {
            it = this.f7428d.iterator();
        }
        return it;
    }
}
