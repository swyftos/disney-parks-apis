package z5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class n<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f24847a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<E, Integer> f24848b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<E> f24849c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<E> f24850d = Collections.EMPTY_LIST;

    public Set<E> C1() {
        Set<E> set;
        synchronized (this.f24847a) {
            set = this.f24849c;
        }
        return set;
    }

    public int U1(E e7) {
        int iIntValue;
        synchronized (this.f24847a) {
            try {
                iIntValue = this.f24848b.containsKey(e7) ? this.f24848b.get(e7).intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iIntValue;
    }

    public void a(E e7) {
        synchronized (this.f24847a) {
            try {
                ArrayList arrayList = new ArrayList(this.f24850d);
                arrayList.add(e7);
                this.f24850d = Collections.unmodifiableList(arrayList);
                Integer num = this.f24848b.get(e7);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f24849c);
                    hashSet.add(e7);
                    this.f24849c = Collections.unmodifiableSet(hashSet);
                }
                this.f24848b.put(e7, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(E e7) {
        synchronized (this.f24847a) {
            try {
                Integer num = this.f24848b.get(e7);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f24850d);
                arrayList.remove(e7);
                this.f24850d = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f24848b.remove(e7);
                    HashSet hashSet = new HashSet(this.f24849c);
                    hashSet.remove(e7);
                    this.f24849c = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f24848b.put(e7, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f24847a) {
            it = this.f24850d.iterator();
        }
        return it;
    }
}
