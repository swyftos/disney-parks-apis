package com.snap.camerakit.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class xz3 extends lq1 implements Set {
    public static final /* synthetic */ int c = 0;
    public transient u43 b;

    public static xz3 f(Collection collection) {
        if ((collection instanceof xz3) && !(collection instanceof SortedSet)) {
            xz3 xz3Var = (xz3) collection;
            if (!xz3Var.e()) {
                return xz3Var;
            }
        }
        Object[] array = collection.toArray();
        return g(array.length, array);
    }

    public static xz3 g(int i, Object... objArr) {
        if (i == 0) {
            return lq.i;
        }
        if (i == 1) {
            return new if2(objArr[0]);
        }
        int iH = h(i);
        Object[] objArr2 = new Object[iH];
        int i2 = iH - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj = objArr[i5];
            if (obj == null) {
                throw new NullPointerException(ue5.a(i5, "at index "));
            }
            int iHashCode = obj.hashCode();
            int iA = yx3.a(iHashCode);
            while (true) {
                int i6 = iA & i2;
                Object obj2 = objArr2[i6];
                if (obj2 == null) {
                    objArr[i4] = obj;
                    objArr2[i6] = obj;
                    i3 += iHashCode;
                    i4++;
                    break;
                }
                if (obj2.equals(obj)) {
                    break;
                }
                iA++;
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            return new if2(i3, objArr[0]);
        }
        if (h(i4) < iH / 2) {
            return g(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new lq(objArr, i3, objArr2, i2, i4);
    }

    public static int h(int i) {
        int iMax = Math.max(i, 2);
        if (iMax >= 751619276) {
            if (iMax < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int iHighestOneBit = Integer.highestOneBit(iMax - 1) << 1;
        while (((double) iHighestOneBit) * 0.7d < iMax) {
            iHighestOneBit <<= 1;
        }
        return iHighestOneBit;
    }

    @Override // com.snap.camerakit.internal.lq1
    public u43 d() {
        u43 u43Var = this.b;
        if (u43Var != null) {
            return u43Var;
        }
        u43 u43VarI = i();
        this.b = u43VarI;
        return u43VarI;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof xz3) && j() && ((xz3) obj).j() && hashCode() != obj.hashCode()) {
            return false;
        }
        return ek5.c(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return ek5.a(this);
    }

    public u43 i() {
        Object[] array = toArray();
        return u43.i(array.length, array);
    }

    public boolean j() {
        return this instanceof lq;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public abstract ee3 iterator();
}
