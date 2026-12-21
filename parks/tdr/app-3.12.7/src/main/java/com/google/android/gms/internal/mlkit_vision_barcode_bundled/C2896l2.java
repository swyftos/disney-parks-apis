package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
class C2896l2 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f28621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f28622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map f28623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f28624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile C2886j2 f28625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f28626f;

    private C2896l2() {
        Map map = Collections.EMPTY_MAP;
        this.f28623c = map;
        this.f28626f = map;
    }

    private final int l(Comparable comparable) {
        int i10 = this.f28622b;
        int i11 = i10 - 1;
        int i12 = 0;
        if (i11 >= 0) {
            int iCompareTo = comparable.compareTo(((C2866f2) this.f28621a[i11]).a());
            if (iCompareTo > 0) {
                return -(i10 + 1);
            }
            if (iCompareTo == 0) {
                return i11;
            }
        }
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            int iCompareTo2 = comparable.compareTo(((C2866f2) this.f28621a[i13]).a());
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
        Object value = ((C2866f2) this.f28621a[i10]).getValue();
        Object[] objArr = this.f28621a;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f28622b - i10) - 1);
        this.f28622b--;
        if (!this.f28623c.isEmpty()) {
            Iterator it = o().entrySet().iterator();
            Object[] objArr2 = this.f28621a;
            int i11 = this.f28622b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i11] = new C2866f2(this, (Comparable) entry.getKey(), entry.getValue());
            this.f28622b++;
            it.remove();
        }
        return value;
    }

    private final SortedMap o() {
        p();
        if (this.f28623c.isEmpty() && !(this.f28623c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f28623c = treeMap;
            this.f28626f = treeMap.descendingMap();
        }
        return (SortedMap) this.f28623c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p() {
        if (this.f28624d) {
            throw new UnsupportedOperationException();
        }
    }

    public void a() {
        if (this.f28624d) {
            return;
        }
        this.f28623c = this.f28623c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f28623c);
        this.f28626f = this.f28626f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f28626f);
        this.f28624d = true;
    }

    public final int c() {
        return this.f28622b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        p();
        if (this.f28622b != 0) {
            this.f28621a = null;
            this.f28622b = 0;
        }
        if (this.f28623c.isEmpty()) {
            return;
        }
        this.f28623c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return l(comparable) >= 0 || this.f28623c.containsKey(comparable);
    }

    public final Iterable d() {
        return this.f28623c.isEmpty() ? Collections.EMPTY_SET : this.f28623c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f28625e == null) {
            this.f28625e = new C2886j2(this, null);
        }
        return this.f28625e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2896l2)) {
            return super.equals(obj);
        }
        C2896l2 c2896l2 = (C2896l2) obj;
        int size = size();
        if (size != c2896l2.size()) {
            return false;
        }
        int i10 = this.f28622b;
        if (i10 != c2896l2.f28622b) {
            return entrySet().equals(c2896l2.entrySet());
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!g(i11).equals(c2896l2.g(i11))) {
                return false;
            }
        }
        if (i10 != size) {
            return this.f28623c.equals(c2896l2.f28623c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        p();
        int iL = l(comparable);
        if (iL >= 0) {
            return ((C2866f2) this.f28621a[iL]).setValue(obj);
        }
        p();
        if (this.f28621a == null) {
            this.f28621a = new Object[16];
        }
        int i10 = -(iL + 1);
        if (i10 >= 16) {
            return o().put(comparable, obj);
        }
        if (this.f28622b == 16) {
            C2866f2 c2866f2 = (C2866f2) this.f28621a[15];
            this.f28622b = 15;
            o().put(c2866f2.a(), c2866f2.getValue());
        }
        Object[] objArr = this.f28621a;
        int length = objArr.length;
        System.arraycopy(objArr, i10, objArr, i10 + 1, 15 - i10);
        this.f28621a[i10] = new C2866f2(this, comparable, obj);
        this.f28622b++;
        return null;
    }

    public final Map.Entry g(int i10) {
        if (i10 < this.f28622b) {
            return (C2866f2) this.f28621a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iL = l(comparable);
        return iL >= 0 ? ((C2866f2) this.f28621a[iL]).getValue() : this.f28623c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f28622b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f28621a[i11].hashCode();
        }
        return this.f28623c.size() > 0 ? iHashCode + this.f28623c.hashCode() : iHashCode;
    }

    public final boolean j() {
        return this.f28624d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        p();
        Comparable comparable = (Comparable) obj;
        int iL = l(comparable);
        if (iL >= 0) {
            return m(iL);
        }
        if (this.f28623c.isEmpty()) {
            return null;
        }
        return this.f28623c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f28622b + this.f28623c.size();
    }

    /* synthetic */ C2896l2(C2891k2 c2891k2) {
        Map map = Collections.EMPTY_MAP;
        this.f28623c = map;
        this.f28626f = map;
    }
}
