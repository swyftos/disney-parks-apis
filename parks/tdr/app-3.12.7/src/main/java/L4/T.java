package L4;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class T extends AbstractMap implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Object f5812j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Object f5813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    transient int[] f5814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Object[] f5815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient Object[] f5816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private transient int f5817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private transient int f5818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private transient Set f5819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private transient Set f5820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private transient Collection f5821i;

    T(int i10) {
        t(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int A(Object obj) {
        if (v()) {
            return -1;
        }
        int iA = V.a(obj);
        int iZ = z();
        Object obj2 = this.f5813a;
        Objects.requireNonNull(obj2);
        int iC = U.c(obj2, iA & iZ);
        if (iC != 0) {
            int i10 = ~iZ;
            int i11 = iA & i10;
            do {
                int i12 = iC - 1;
                int i13 = a()[i12];
                if ((i13 & i10) == i11 && C1260m.a(obj, b()[i12])) {
                    return i12;
                }
                iC = i13 & iZ;
            } while (iC != 0);
        }
        return -1;
    }

    private final int B(int i10, int i11, int i12, int i13) {
        int i14 = i11 - 1;
        Object objD = U.d(i11);
        if (i13 != 0) {
            U.e(objD, i12 & i14, i13 + 1);
        }
        Object obj = this.f5813a;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iC = U.c(obj, i15);
            while (iC != 0) {
                int i16 = iC - 1;
                int i17 = iArrA[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int iC2 = U.c(objD, i19);
                U.e(objD, i19, iC);
                iArrA[i16] = ((~i14) & i18) | (iC2 & i14);
                iC = i17 & i10;
            }
        }
        this.f5813a = objD;
        D(i14);
        return i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object C(Object obj) {
        if (!v()) {
            int iZ = z();
            Object obj2 = this.f5813a;
            Objects.requireNonNull(obj2);
            int iB = U.b(obj, null, iZ, obj2, a(), b(), null);
            if (iB != -1) {
                Object obj3 = c()[iB];
                u(iB, iZ);
                this.f5818f--;
                s();
                return obj3;
            }
        }
        return f5812j;
    }

    private final void D(int i10) {
        this.f5817e = ((32 - Integer.numberOfLeadingZeros(i10)) & 31) | (this.f5817e & (-32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] a() {
        int[] iArr = this.f5814b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] b() {
        Object[] objArr = this.f5815c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] c() {
        Object[] objArr = this.f5816d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    static /* synthetic */ Object j(T t10, int i10) {
        return t10.b()[i10];
    }

    static /* synthetic */ Object l(T t10) {
        Object obj = t10.f5813a;
        Objects.requireNonNull(obj);
        return obj;
    }

    static /* synthetic */ Object m(T t10, int i10) {
        return t10.c()[i10];
    }

    static /* synthetic */ void r(T t10, int i10, Object obj) {
        t10.c()[i10] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int z() {
        return (1 << (this.f5817e & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (v()) {
            return;
        }
        s();
        Map mapP = p();
        if (mapP != null) {
            this.f5817e = D0.a(size(), 3, 1073741823);
            mapP.clear();
            this.f5813a = null;
            this.f5818f = 0;
            return;
        }
        Arrays.fill(b(), 0, this.f5818f, (Object) null);
        Arrays.fill(c(), 0, this.f5818f, (Object) null);
        Object obj = this.f5813a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(a(), 0, this.f5818f, 0);
        this.f5818f = 0;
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
        for (int i10 = 0; i10 < this.f5818f; i10++) {
            if (C1260m.a(obj, c()[i10])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.f5820h;
        if (set != null) {
            return set;
        }
        M m10 = new M(this);
        this.f5820h = m10;
        return m10;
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

    final int i(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.f5818f) {
            return i11;
        }
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.f5819g;
        if (set != null) {
            return set;
        }
        P p10 = new P(this);
        this.f5819g = p10;
        return p10;
    }

    final Map p() {
        Object obj = this.f5813a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i10;
        if (v()) {
            C1282o.e(v(), "Arrays already allocated");
            int i11 = this.f5817e;
            int iMax = Math.max(i11 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.f5813a = U.d(iMax2);
            D(iMax2 - 1);
            this.f5814b = new int[i11];
            this.f5815c = new Object[i11];
            this.f5816d = new Object[i11];
        }
        Map mapP = p();
        if (mapP != null) {
            return mapP.put(obj, obj2);
        }
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int i12 = this.f5818f;
        int i13 = i12 + 1;
        int iA = V.a(obj);
        int iZ = z();
        int i14 = iA & iZ;
        Object obj3 = this.f5813a;
        Objects.requireNonNull(obj3);
        int iC = U.c(obj3, i14);
        if (iC == 0) {
            if (i13 > iZ) {
                iZ = B(iZ, U.a(iZ), iA, i12);
            } else {
                Object obj4 = this.f5813a;
                Objects.requireNonNull(obj4);
                U.e(obj4, i14, i13);
            }
            i10 = 1;
        } else {
            int i15 = ~iZ;
            int i16 = iA & i15;
            int i17 = 0;
            while (true) {
                int i18 = iC - 1;
                int i19 = iArrA[i18];
                i10 = 1;
                int i20 = i19 & i15;
                if (i20 == i16 && C1260m.a(obj, objArrB[i18])) {
                    Object obj5 = objArrC[i18];
                    objArrC[i18] = obj2;
                    return obj5;
                }
                int i21 = i19 & iZ;
                i17++;
                if (i21 == 0) {
                    if (i17 < 9) {
                        if (i13 <= iZ) {
                            iArrA[i18] = (i13 & iZ) | i20;
                            break;
                        }
                        iZ = B(iZ, U.a(iZ), iA, i12);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(z() + 1, 1.0f);
                    int iH = h();
                    while (iH >= 0) {
                        linkedHashMap.put(b()[iH], c()[iH]);
                        iH = i(iH);
                    }
                    this.f5813a = linkedHashMap;
                    this.f5814b = null;
                    this.f5815c = null;
                    this.f5816d = null;
                    s();
                    return linkedHashMap.put(obj, obj2);
                }
                iC = i21;
            }
        }
        int length = a().length;
        if (i13 > length) {
            int i22 = i10;
            int iMin = Math.min(1073741823, (Math.max(i22, length >>> 1) + length) | i22);
            if (iMin != length) {
                this.f5814b = Arrays.copyOf(a(), iMin);
                this.f5815c = Arrays.copyOf(b(), iMin);
                this.f5816d = Arrays.copyOf(c(), iMin);
            }
        }
        a()[i12] = (~iZ) & iA;
        b()[i12] = obj;
        c()[i12] = obj2;
        this.f5818f = i13;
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
        if (objC == f5812j) {
            return null;
        }
        return objC;
    }

    final void s() {
        this.f5817e += 32;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapP = p();
        return mapP != null ? mapP.size() : this.f5818f;
    }

    final void t(int i10) {
        this.f5817e = D0.a(i10, 1, 1073741823);
    }

    final void u(int i10, int i11) {
        Object obj = this.f5813a;
        Objects.requireNonNull(obj);
        int[] iArrA = a();
        Object[] objArrB = b();
        Object[] objArrC = c();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrB[i10] = null;
            objArrC[i10] = null;
            iArrA[i10] = 0;
            return;
        }
        int i13 = i10 + 1;
        Object obj2 = objArrB[i12];
        objArrB[i10] = obj2;
        objArrC[i10] = objArrC[i12];
        objArrB[i12] = null;
        objArrC[i12] = null;
        iArrA[i10] = iArrA[i12];
        iArrA[i12] = 0;
        int iA = V.a(obj2) & i11;
        int iC = U.c(obj, iA);
        if (iC == size) {
            U.e(obj, iA, i13);
            return;
        }
        while (true) {
            int i14 = iC - 1;
            int i15 = iArrA[i14];
            int i16 = i15 & i11;
            if (i16 == size) {
                iArrA[i14] = ((~i11) & i15) | (i13 & i11);
                return;
            }
            iC = i16;
        }
    }

    final boolean v() {
        return this.f5813a == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.f5821i;
        if (collection != null) {
            return collection;
        }
        S s10 = new S(this);
        this.f5821i = s10;
        return s10;
    }
}
