package L4;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: L4.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0208q extends AbstractC0200i {
    static final AbstractC0200i g = new C0208q(null, new Object[0], 0);
    private final transient Object d;
    final transient Object[] e;
    private final transient int f;

    private C0208q(Object obj, Object[] objArr, int i) {
        this.d = obj;
        this.e = objArr;
        this.f = i;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ee  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object[]] */
    static C0208q g(int i, Object[] objArr, C0199h c0199h) {
        int iHighestOneBit;
        boolean z;
        int i2;
        char c;
        ?? r3;
        char c2;
        short[] sArr;
        boolean z2;
        int i3;
        ?? r16;
        boolean z3;
        ?? r4;
        Object[] objArr2;
        C0198g c0198g;
        boolean z8;
        int i4 = i;
        Object[] objArrCopyOf = objArr;
        if (i4 == 0) {
            return (C0208q) g;
        }
        C0198g c0198g2 = null;
        ?? r9 = 0;
        C0198g c0198g3 = null;
        C0198g c0198g4 = null;
        boolean z9 = false;
        int i9 = 1;
        if (i4 == 1) {
            Object obj = objArrCopyOf[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArrCopyOf[1];
            Objects.requireNonNull(obj2);
            b0.a(obj, obj2);
            return new C0208q(null, objArrCopyOf, 1);
        }
        Y.b(i4, objArrCopyOf.length >> 1, "index");
        char c3 = 2;
        int iMax = Math.max(i4, 2);
        if (iMax < 751619276) {
            iHighestOneBit = Integer.highestOneBit(iMax - 1);
            do {
                iHighestOneBit += iHighestOneBit;
            } while (((double) iHighestOneBit) * 0.7d < iMax);
        } else {
            iHighestOneBit = 1073741824;
            if (iMax >= 1073741824) {
                throw new IllegalArgumentException("collection too large");
            }
        }
        if (i4 != 1) {
            int i10 = iHighestOneBit - 1;
            if (iHighestOneBit <= 128) {
                byte[] bArr = new byte[iHighestOneBit];
                Arrays.fill(bArr, (byte) -1);
                int i11 = 0;
                int i12 = 0;
                while (i11 < i4) {
                    int i13 = i12 + i12;
                    int i14 = i11 + i11;
                    Object obj3 = objArrCopyOf[i14];
                    Objects.requireNonNull(obj3);
                    Object obj4 = objArrCopyOf[i14 ^ i9];
                    Objects.requireNonNull(obj4);
                    b0.a(obj3, obj4);
                    int iA = d0.a(obj3.hashCode());
                    while (true) {
                        int i15 = iA & i10;
                        z2 = z9;
                        i3 = i9;
                        int i16 = bArr[i15] & 255;
                        if (i16 == 255) {
                            bArr[i15] = (byte) i13;
                            if (i12 < i11) {
                                objArrCopyOf[i13] = obj3;
                                objArrCopyOf[i13 ^ 1] = obj4;
                            }
                            i12++;
                            break;
                        }
                        if (obj3.equals(objArrCopyOf[i16 == true ? 1 : 0])) {
                            int i17 = ~i16;
                            Object obj5 = objArrCopyOf[i17 == true ? 1 : 0];
                            Objects.requireNonNull(obj5);
                            C0198g c0198g5 = new C0198g(obj3, obj4, obj5);
                            objArrCopyOf[i17 == true ? 1 : 0] = obj4;
                            c0198g3 = c0198g5;
                            break;
                        }
                        iA = i15 + 1;
                        z9 = z2;
                        i9 = i3;
                    }
                    i11++;
                    z9 = z2;
                    i9 = i3;
                }
                z = z9;
                i2 = i9;
                if (i12 == i4) {
                    c = 2;
                    r3 = bArr;
                    r16 = z;
                } else {
                    sArr = new Object[3];
                    sArr[z ? 1 : 0] = bArr;
                    sArr[i2] = Integer.valueOf(i12);
                    sArr[2] = c0198g3;
                    r9 = sArr;
                    z8 = z;
                }
            } else {
                z = false;
                i2 = 1;
                if (iHighestOneBit <= 32768) {
                    sArr = new short[iHighestOneBit];
                    Arrays.fill(sArr, (short) -1);
                    int i18 = 0;
                    for (int i19 = 0; i19 < i4; i19++) {
                        int i20 = i18 + i18;
                        int i21 = i19 + i19;
                        Object obj6 = objArrCopyOf[i21];
                        Objects.requireNonNull(obj6);
                        Object obj7 = objArrCopyOf[i21 ^ 1];
                        Objects.requireNonNull(obj7);
                        b0.a(obj6, obj7);
                        int iA2 = d0.a(obj6.hashCode());
                        while (true) {
                            int i22 = iA2 & i10;
                            char c4 = (char) sArr[i22];
                            if (c4 == 65535) {
                                sArr[i22] = (short) i20;
                                if (i18 < i19) {
                                    objArrCopyOf[i20] = obj6;
                                    objArrCopyOf[i20 ^ 1] = obj7;
                                }
                                i18++;
                                break;
                            }
                            if (obj6.equals(objArrCopyOf[c4])) {
                                int i23 = c4 ^ 1;
                                Object obj8 = objArrCopyOf[i23 == true ? 1 : 0];
                                Objects.requireNonNull(obj8);
                                C0198g c0198g6 = new C0198g(obj6, obj7, obj8);
                                objArrCopyOf[i23 == true ? 1 : 0] = obj7;
                                c0198g4 = c0198g6;
                                break;
                            }
                            iA2 = i22 + 1;
                        }
                    }
                    if (i18 == i4) {
                        r9 = sArr;
                        z8 = z;
                    } else {
                        r9 = new Object[]{sArr, Integer.valueOf(i18), c0198g4};
                        z8 = z;
                    }
                } else {
                    int[] iArr = new int[iHighestOneBit];
                    Arrays.fill(iArr, -1);
                    int i24 = 0;
                    int i25 = 0;
                    while (i24 < i4) {
                        int i26 = i25 + i25;
                        int i27 = i24 + i24;
                        Object obj9 = objArrCopyOf[i27];
                        Objects.requireNonNull(obj9);
                        Object obj10 = objArrCopyOf[i27 ^ 1];
                        Objects.requireNonNull(obj10);
                        b0.a(obj9, obj10);
                        int iA3 = d0.a(obj9.hashCode());
                        while (true) {
                            int i28 = iA3 & i10;
                            int i29 = iArr[i28];
                            if (i29 == -1) {
                                iArr[i28] = i26;
                                if (i25 < i24) {
                                    objArrCopyOf[i26] = obj9;
                                    objArrCopyOf[i26 ^ 1] = obj10;
                                }
                                i25++;
                                c2 = c3;
                                break;
                            }
                            c2 = c3;
                            if (obj9.equals(objArrCopyOf[i29])) {
                                int i30 = i29 ^ 1;
                                Object obj11 = objArrCopyOf[i30];
                                Objects.requireNonNull(obj11);
                                C0198g c0198g7 = new C0198g(obj9, obj10, obj11);
                                objArrCopyOf[i30] = obj10;
                                c0198g2 = c0198g7;
                                break;
                            }
                            iA3 = i28 + 1;
                            c3 = c2;
                        }
                        i24++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i25 == i4) {
                        r3 = iArr;
                        r16 = z;
                    } else {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = iArr;
                        objArr3[1] = Integer.valueOf(i25);
                        objArr3[c] = c0198g2;
                        r3 = objArr3;
                        r16 = z;
                    }
                }
            }
            z3 = r3 instanceof Object[];
            r4 = r3;
            if (z3) {
                objArr2 = (Object[]) r3;
                c0198g = (C0198g) objArr2[c];
                if (c0199h != null) {
                    throw c0198g.a();
                }
                c0199h.c = c0198g;
                Object obj12 = objArr2[r16];
                int iIntValue = ((Integer) objArr2[i2]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
                r4 = obj12;
                i4 = iIntValue;
            }
            return new C0208q(r4, objArrCopyOf, i4);
        }
        Object obj13 = objArrCopyOf[0];
        Objects.requireNonNull(obj13);
        Object obj14 = objArrCopyOf[1];
        Objects.requireNonNull(obj14);
        b0.a(obj13, obj14);
        z8 = false;
        i4 = 1;
        i2 = 1;
        c = 2;
        r3 = r9;
        r16 = z8;
        z3 = r3 instanceof Object[];
        r4 = r3;
        if (z3) {
            objArr2 = (Object[]) r3;
            c0198g = (C0198g) objArr2[c];
            if (c0199h != null) {
                throw c0198g.a();
            }
            c0199h.c = c0198g;
            Object obj15 = objArr2[r16];
            int iIntValue2 = ((Integer) objArr2[i2]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 + iIntValue2);
            r4 = obj15;
            i4 = iIntValue2;
        }
        return new C0208q(r4, objArrCopyOf, i4);
    }

    @Override // L4.AbstractC0200i
    final AbstractC0194c a() {
        return new C0207p(this.e, 1, this.f);
    }

    @Override // L4.AbstractC0200i
    final AbstractC0201j d() {
        return new C0205n(this, this.e, 0, this.f);
    }

    @Override // L4.AbstractC0200i
    final AbstractC0201j e() {
        return new C0206o(this, new C0207p(this.e, 0, this.f));
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // L4.AbstractC0200i, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            int i = this.f;
            Object[] objArr = this.e;
            if (i == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.d;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iA = d0.a(obj.hashCode());
                    while (true) {
                        int i2 = iA & length;
                        int i3 = bArr[i2] & 255;
                        if (i3 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i3])) {
                            obj2 = objArr[i3 ^ 1];
                        } else {
                            iA = i2 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iA2 = d0.a(obj.hashCode());
                    while (true) {
                        int i4 = iA2 & length2;
                        char c = (char) sArr[i4];
                        if (c == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[c])) {
                            obj2 = objArr[c ^ 1];
                        } else {
                            iA2 = i4 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iA3 = d0.a(obj.hashCode());
                    while (true) {
                        int i9 = iA3 & length3;
                        int i10 = iArr[i9];
                        if (i10 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i10])) {
                            obj2 = objArr[i10 ^ 1];
                        } else {
                            iA3 = i9 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f;
    }
}
