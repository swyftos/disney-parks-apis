package N0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: N0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CopyOnWriteMultiset.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C0581h<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3078a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<E, Integer> f3079b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<E> f3080c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<E> f3081d = Collections.EMPTY_LIST;

    public Set<E> F() {
        Set<E> set;
        synchronized (this.f3078a) {
            set = this.f3080c;
        }
        return set;
    }

    public void a(E e5) {
        synchronized (this.f3078a) {
            try {
                ArrayList arrayList = new ArrayList(this.f3081d);
                arrayList.add(e5);
                this.f3081d = Collections.unmodifiableList(arrayList);
                Integer num = this.f3079b.get(e5);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f3080c);
                    hashSet.add(e5);
                    this.f3080c = Collections.unmodifiableSet(hashSet);
                }
                this.f3079b.put(e5, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int d(E e5) {
        int iIntValue;
        synchronized (this.f3078a) {
            try {
                iIntValue = this.f3079b.containsKey(e5) ? this.f3079b.get(e5).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public void g(E e5) {
        synchronized (this.f3078a) {
            try {
                Integer num = this.f3079b.get(e5);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f3081d);
                arrayList.remove(e5);
                this.f3081d = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f3079b.remove(e5);
                    HashSet hashSet = new HashSet(this.f3080c);
                    hashSet.remove(e5);
                    this.f3080c = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f3079b.put(e5, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f3078a) {
            it = this.f3081d.iterator();
        }
        return it;
    }
}
