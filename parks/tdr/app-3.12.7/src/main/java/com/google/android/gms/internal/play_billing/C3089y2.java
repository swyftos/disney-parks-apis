package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C3089y2 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f29281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f29282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f29283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f29284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile C3079w2 f29285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f29286f;

    private C3089y2() {
        Map map = Collections.EMPTY_MAP;
        this.f29283c = map;
        this.f29286f = map;
    }

    private final int l(Comparable comparable) {
        int i10 = this.f29282b;
        int i11 = i10 - 1;
        int i12 = 0;
        if (i11 >= 0) {
            int iCompareTo = comparable.compareTo(((C3064t2) this.f29281a[i11]).a());
            if (iCompareTo > 0) {
                return -(i10 + 1);
            }
            if (iCompareTo == 0) {
                return i11;
            }
        }
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            int iCompareTo2 = comparable.compareTo(((C3064t2) this.f29281a[i13]).a());
            if (iCompareTo2 < 0) {
                i11 = i13 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i13;
                }
                i12 = i13 + 1;
            }
        }
        return -(i12 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object m(int i10) {
        p();
        Object value = ((C3064t2) this.f29281a[i10]).getValue();
        Object[] objArr = this.f29281a;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f29282b - i10) - 1);
        this.f29282b--;
        if (!this.f29283c.isEmpty()) {
            Iterator it = o().entrySet().iterator();
            Object[] objArr2 = this.f29281a;
            int i11 = this.f29282b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i11] = new C3064t2(this, (Comparable) entry.getKey(), entry.getValue());
            this.f29282b++;
            it.remove();
        }
        return value;
    }

    private final SortedMap o() {
        p();
        if (this.f29283c.isEmpty() && !(this.f29283c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f29283c = treeMap;
            this.f29286f = treeMap.descendingMap();
        }
        return (SortedMap) this.f29283c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        if (this.f29284d) {
            throw new UnsupportedOperationException();
        }
    }

    public void a() {
        if (this.f29284d) {
            return;
        }
        this.f29283c = this.f29283c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f29283c);
        this.f29286f = this.f29286f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f29286f);
        this.f29284d = true;
    }

    public final int c() {
        return this.f29282b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        p();
        if (this.f29282b != 0) {
            this.f29281a = null;
            this.f29282b = 0;
        }
        if (this.f29283c.isEmpty()) {
            return;
        }
        this.f29283c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return l(comparable) >= 0 || this.f29283c.containsKey(comparable);
    }

    public final Iterable d() {
        return this.f29283c.isEmpty() ? Collections.EMPTY_SET : this.f29283c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f29285e == null) {
            this.f29285e = new C3079w2(this, null);
        }
        return this.f29285e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3089y2)) {
            return super.equals(obj);
        }
        C3089y2 c3089y2 = (C3089y2) obj;
        int size = size();
        if (size != c3089y2.size()) {
            return false;
        }
        int i10 = this.f29282b;
        if (i10 != c3089y2.f29282b) {
            return entrySet().equals(c3089y2.entrySet());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!g(i11).equals(c3089y2.g(i11))) {
                return false;
            }
        }
        if (i10 != size) {
            return this.f29283c.equals(c3089y2.f29283c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        p();
        int iL = l(comparable);
        if (iL >= 0) {
            return ((C3064t2) this.f29281a[iL]).setValue(obj);
        }
        p();
        if (this.f29281a == null) {
            this.f29281a = new Object[16];
        }
        int i10 = -(iL + 1);
        if (i10 >= 16) {
            return o().put(comparable, obj);
        }
        if (this.f29282b == 16) {
            C3064t2 c3064t2 = (C3064t2) this.f29281a[15];
            this.f29282b = 15;
            o().put(c3064t2.a(), c3064t2.getValue());
        }
        Object[] objArr = this.f29281a;
        int length = objArr.length;
        System.arraycopy(objArr, i10, objArr, i10 + 1, 15 - i10);
        this.f29281a[i10] = new C3064t2(this, comparable, obj);
        this.f29282b++;
        return null;
    }

    public final Map.Entry g(int i10) {
        if (i10 < this.f29282b) {
            return (C3064t2) this.f29281a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iL = l(comparable);
        return iL >= 0 ? ((C3064t2) this.f29281a[iL]).getValue() : this.f29283c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f29282b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f29281a[i11].hashCode();
        }
        return this.f29283c.size() > 0 ? iHashCode + this.f29283c.hashCode() : iHashCode;
    }

    public final boolean j() {
        return this.f29284d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        p();
        Comparable comparable = (Comparable) obj;
        int iL = l(comparable);
        if (iL >= 0) {
            return m(iL);
        }
        if (this.f29283c.isEmpty()) {
            return null;
        }
        return this.f29283c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f29282b + this.f29283c.size();
    }

    /* synthetic */ C3089y2(C3084x2 c3084x2) {
        Map map = Collections.EMPTY_MAP;
        this.f29283c = map;
        this.f29286f = map;
    }
}
