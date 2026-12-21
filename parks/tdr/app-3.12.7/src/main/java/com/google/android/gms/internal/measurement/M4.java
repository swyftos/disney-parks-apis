package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class M4 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f27158b = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f27159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f27160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile K4 f27161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f27162f;

    /* synthetic */ M4(int i10, L4 l10) {
        this.f27157a = i10;
        Map map = Collections.EMPTY_MAP;
        this.f27159c = map;
        this.f27162f = map;
    }

    private final int k(Comparable comparable) {
        int size = this.f27158b.size();
        int i10 = size - 1;
        int i11 = 0;
        if (i10 >= 0) {
            int iCompareTo = comparable.compareTo(((G4) this.f27158b.get(i10)).a());
            if (iCompareTo > 0) {
                return -(size + 1);
            }
            if (iCompareTo == 0) {
                return i10;
            }
        }
        while (i11 <= i10) {
            int i12 = (i11 + i10) / 2;
            int iCompareTo2 = comparable.compareTo(((G4) this.f27158b.get(i12)).a());
            if (iCompareTo2 < 0) {
                i10 = i12 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i12;
                }
                i11 = i12 + 1;
            }
        }
        return -(i11 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object l(int i10) {
        o();
        Object value = ((G4) this.f27158b.remove(i10)).getValue();
        if (!this.f27159c.isEmpty()) {
            Iterator it = m().entrySet().iterator();
            List list = this.f27158b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new G4(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return value;
    }

    private final SortedMap m() {
        o();
        if (this.f27159c.isEmpty() && !(this.f27159c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f27159c = treeMap;
            this.f27162f = treeMap.descendingMap();
        }
        return (SortedMap) this.f27159c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        if (this.f27160d) {
            throw new UnsupportedOperationException();
        }
    }

    public void a() {
        if (this.f27160d) {
            return;
        }
        this.f27159c = this.f27159c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f27159c);
        this.f27162f = this.f27162f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f27162f);
        this.f27160d = true;
    }

    public final int b() {
        return this.f27158b.size();
    }

    public final Iterable c() {
        return this.f27159c.isEmpty() ? F4.a() : this.f27159c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        o();
        if (!this.f27158b.isEmpty()) {
            this.f27158b.clear();
        }
        if (this.f27159c.isEmpty()) {
            return;
        }
        this.f27159c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return k(comparable) >= 0 || this.f27159c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        o();
        int iK = k(comparable);
        if (iK >= 0) {
            return ((G4) this.f27158b.get(iK)).setValue(obj);
        }
        o();
        if (this.f27158b.isEmpty() && !(this.f27158b instanceof ArrayList)) {
            this.f27158b = new ArrayList(this.f27157a);
        }
        int i10 = -(iK + 1);
        if (i10 >= this.f27157a) {
            return m().put(comparable, obj);
        }
        int size = this.f27158b.size();
        int i11 = this.f27157a;
        if (size == i11) {
            G4 g10 = (G4) this.f27158b.remove(i11 - 1);
            m().put(g10.a(), g10.getValue());
        }
        this.f27158b.add(i10, new G4(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f27161e == null) {
            this.f27161e = new K4(this, null);
        }
        return this.f27161e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof M4)) {
            return super.equals(obj);
        }
        M4 m10 = (M4) obj;
        int size = size();
        if (size != m10.size()) {
            return false;
        }
        int iB = b();
        if (iB != m10.b()) {
            return entrySet().equals(m10.entrySet());
        }
        for (int i10 = 0; i10 < iB; i10++) {
            if (!g(i10).equals(m10.g(i10))) {
                return false;
            }
        }
        if (iB != size) {
            return this.f27159c.equals(m10.f27159c);
        }
        return true;
    }

    public final Map.Entry g(int i10) {
        return (Map.Entry) this.f27158b.get(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iK = k(comparable);
        return iK >= 0 ? ((G4) this.f27158b.get(iK)).getValue() : this.f27159c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iB = b();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iB; i10++) {
            iHashCode += ((G4) this.f27158b.get(i10)).hashCode();
        }
        return this.f27159c.size() > 0 ? iHashCode + this.f27159c.hashCode() : iHashCode;
    }

    public final boolean j() {
        return this.f27160d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        o();
        Comparable comparable = (Comparable) obj;
        int iK = k(comparable);
        if (iK >= 0) {
            return l(iK);
        }
        if (this.f27159c.isEmpty()) {
            return null;
        }
        return this.f27159c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f27158b.size() + this.f27159c.size();
    }
}
