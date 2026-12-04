package M4;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class T extends AbstractMap implements Serializable {
    private static final Object j = new Object();
    private transient Object a;
    transient int[] b;
    transient Object[] c;
    transient Object[] d;
    private transient int e;
    private transient int f;
    private transient Set g;
    private transient Set h;
    private transient Collection i;

    T(int i) {
        t(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int A(Object obj) {
        if (v()) {
            return -1;
        }
        int iA = V.a(obj);
        int iZ = z();
        Object obj2 = this.a;
        Objects.requireNonNull(obj2);
        int iC = U.c(obj2, iA & iZ);
        if (iC != 0) {
            int i = ~iZ;
            int i2 = iA & i;
            do {
                int i3 = iC - 1;
                int i4 = a()[i3];
                if ((i4 & i) == i2 && C0362m.a(obj, b()[i3])) {
                    return i3;
                }
                iC = i4 & iZ;
            } while (iC != 0);
        }
        return -1;
    }

    private final int B(int i, int i2, int i3, int i4) {
        int i9 = i2 - 1;
        Object objD = U.d(i2);
        if (i4 != 0) {
            U.e(objD, i3 & i9, i4 + 1);
        }
        Object obj = this.a;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        for (int i10 = 0; i10 <= i; i10++) {
            int iC = U.c(obj, i10);
            while (iC != 0) {
                int i11 = iC - 1;
                int i12 = iArrA[i11];
                int i13 = ((~i) & i12) | i10;
                int i14 = i13 & i9;
                int iC2 = U.c(objD, i14);
                U.e(objD, i14, iC);
                iArrA[i11] = ((~i9) & i13) | (iC2 & i9);
                iC = i12 & i;
            }
        }
        this.a = objD;
        D(i9);
        return i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object C(Object obj) {
        if (!v()) {
            int iZ = z();
            Object obj2 = this.a;
            Objects.requireNonNull(obj2);
            int iB = U.b(obj, null, iZ, obj2, a(), b(), null);
            if (iB != -1) {
                Object obj3 = c()[iB];
                u(iB, iZ);
                this.f--;
                s();
                return obj3;
            }
        }
        return j;
    }

    private final void D(int i) {
        this.e = ((32 - Integer.numberOfLeadingZeros(i)) & 31) | (this.e & (-32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] a() {
        int[] iArr = this.b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] b() {
        Object[] objArr = this.c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] c() {
        Object[] objArr = this.d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    static /* synthetic */ Object k(T t, int i) {
        return t.b()[i];
    }

    static /* synthetic */ Object m(T t) {
        Object obj = t.a;
        Objects.requireNonNull(obj);
        return obj;
    }

    static /* synthetic */ Object n(T t, int i) {
        return t.c()[i];
    }

    static /* synthetic */ void r(T t, int i, Object obj) {
        t.c()[i] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int z() {
        return (1 << (this.e & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (v()) {
            return;
        }
        s();
        Map mapP = p();
        if (mapP != null) {
            this.e = D0.a(size(), 3, 1073741823);
            mapP.clear();
            this.a = null;
            this.f = 0;
            return;
        }
        Arrays.fill(b(), 0, this.f, (Object) null);
        Arrays.fill(c(), 0, this.f, (Object) null);
        Object obj = this.a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(a(), 0, this.f, 0);
        this.f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapP = p();
        if (mapP != null) {
            return mapP.containsKey(obj);
        }
        return A(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapP = p();
        if (mapP != null) {
            return mapP.containsValue(obj);
        }
        for (int i = 0; i < this.f; i++) {
            if (C0362m.a(obj, c()[i])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.h;
        if (set != null) {
            return set;
        }
        M m = new M(this);
        this.h = m;
        return m;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapP = p();
        if (mapP != null) {
            return mapP.get(obj);
        }
        int iA = A(obj);
        if (iA == -1) {
            return null;
        }
        return c()[iA];
    }

    final int h() {
        return isEmpty() ? -1 : 0;
    }

    final int i(int i) {
        int i2 = i + 1;
        if (i2 < this.f) {
            return i2;
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.g;
        if (set != null) {
            return set;
        }
        P p = new P(this);
        this.g = p;
        return p;
    }

    final Map p() {
        Object obj = this.a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i;
        if (v()) {
            C0384o.e(v(), "Arrays already allocated");
            int i2 = this.e;
            int iMax = Math.max(i2 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.a = U.d(iMax2);
            D(iMax2 - 1);
            this.b = new int[i2];
            this.c = new Object[i2];
            this.d = new Object[i2];
        }
        Map mapP = p();
        if (mapP != null) {
            return mapP.put(obj, obj2);
        }
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int i3 = this.f;
        int i4 = i3 + 1;
        int iA = V.a(obj);
        int iZ = z();
        int i9 = iA & iZ;
        Object obj3 = this.a;
        Objects.requireNonNull(obj3);
        int iC = U.c(obj3, i9);
        if (iC == 0) {
            if (i4 > iZ) {
                iZ = B(iZ, U.a(iZ), iA, i3);
            } else {
                Object obj4 = this.a;
                Objects.requireNonNull(obj4);
                U.e(obj4, i9, i4);
            }
            i = 1;
        } else {
            int i10 = ~iZ;
            int i11 = iA & i10;
            int i12 = 0;
            while (true) {
                int i13 = iC - 1;
                int i14 = iArrA[i13];
                i = 1;
                int i15 = i14 & i10;
                if (i15 == i11 && C0362m.a(obj, objArrB[i13])) {
                    Object obj5 = objArrC[i13];
                    objArrC[i13] = obj2;
                    return obj5;
                }
                int i16 = i14 & iZ;
                i12++;
                if (i16 == 0) {
                    if (i12 < 9) {
                        if (i4 <= iZ) {
                            iArrA[i13] = (i4 & iZ) | i15;
                            break;
                        }
                        iZ = B(iZ, U.a(iZ), iA, i3);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(z() + 1, 1.0f);
                    int iH = h();
                    while (iH >= 0) {
                        linkedHashMap.put(b()[iH], c()[iH]);
                        iH = i(iH);
                    }
                    this.a = linkedHashMap;
                    this.b = null;
                    this.c = null;
                    this.d = null;
                    s();
                    return linkedHashMap.put(obj, obj2);
                }
                iC = i16;
            }
        }
        int length = a().length;
        if (i4 > length) {
            int i17 = i;
            int iMin = Math.min(1073741823, (Math.max(i17, length >>> 1) + length) | i17);
            if (iMin != length) {
                this.b = Arrays.copyOf(a(), iMin);
                this.c = Arrays.copyOf(b(), iMin);
                this.d = Arrays.copyOf(c(), iMin);
            }
        }
        a()[i3] = (~iZ) & iA;
        b()[i3] = obj;
        c()[i3] = obj2;
        this.f = i4;
        s();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapP = p();
        if (mapP != null) {
            return mapP.remove(obj);
        }
        Object objC = C(obj);
        if (objC == j) {
            return null;
        }
        return objC;
    }

    final void s() {
        this.e += 32;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapP = p();
        return mapP != null ? mapP.size() : this.f;
    }

    final void t(int i) {
        this.e = D0.a(i, 1, 1073741823);
    }

    final void u(int i, int i2) {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrB[i] = null;
            objArrC[i] = null;
            iArrA[i] = 0;
            return;
        }
        int i4 = i + 1;
        Object obj2 = objArrB[i3];
        objArrB[i] = obj2;
        objArrC[i] = objArrC[i3];
        objArrB[i3] = null;
        objArrC[i3] = null;
        iArrA[i] = iArrA[i3];
        iArrA[i3] = 0;
        int iA = V.a(obj2) & i2;
        int iC = U.c(obj, iA);
        if (iC == size) {
            U.e(obj, iA, i4);
            return;
        }
        while (true) {
            int i9 = iC - 1;
            int i10 = iArrA[i9];
            int i11 = i10 & i2;
            if (i11 == size) {
                iArrA[i9] = ((~i2) & i10) | (i4 & i2);
                return;
            }
            iC = i11;
        }
    }

    final boolean v() {
        return this.a == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.i;
        if (collection != null) {
            return collection;
        }
        S s = new S(this);
        this.i = s;
        return s;
    }
}
