package com.h6ah4i.android.widget.advrecyclerview.expandable;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class b {
    private long[] a;
    private int[] b;
    private int c;
    private int d;
    private int e;
    private int f = -1;
    private he0.a g;

    private static int a(long[] jArr, int i, int i2) {
        int i3 = 0;
        if (i <= 0) {
            return 0;
        }
        int i4 = (int) (jArr[0] >>> 32);
        int i5 = (int) (jArr[i] >>> 32);
        if (i2 <= i4) {
            return 0;
        }
        if (i2 >= i5) {
            return i;
        }
        int i6 = 0;
        while (i3 < i) {
            int i7 = (i3 + i) >>> 1;
            if (((int) (jArr[i7] >>> 32)) < i2) {
                i6 = i3;
                i3 = i7 + 1;
            } else {
                i = i7;
            }
        }
        return i6;
    }

    private void d(int i, boolean z) {
        int i2 = (i + 511) & (-256);
        long[] jArr = this.a;
        int[] iArr = this.b;
        long[] jArr2 = (jArr == null || jArr.length < i) ? new long[i2] : jArr;
        int[] iArr2 = (iArr == null || iArr.length < i) ? new int[i2] : iArr;
        if (z) {
            if (jArr != null && jArr != jArr2) {
                System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
            }
            if (iArr != null && iArr != iArr2) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            }
        }
        this.a = jArr2;
        this.b = iArr2;
    }

    public void b(he0.a aVar, int i, boolean z) {
        int groupCount = aVar.getGroupCount();
        boolean z2 = false;
        d(groupCount, false);
        long[] jArr = this.a;
        int[] iArr = this.b;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            boolean z3 = true;
            if (i2 >= groupCount) {
                this.g = aVar;
                this.c = groupCount;
                this.d = i3;
                this.e = i4;
                this.f = Math.max(0, groupCount - 1);
                return;
            }
            long groupId = aVar.getGroupId(i2);
            int iB = aVar.b(i2);
            if (i != 1 && (i == 2 || (!z && !aVar.o(i2)))) {
                z3 = z2;
            }
            long[] jArr2 = jArr;
            jArr2[i2] = ((long) iB) | (((long) (i2 + i4)) << 32) | (z3 ? 2147483648L : 0L);
            iArr[i2] = (int) (4294967295L & groupId);
            if (z3) {
                i3++;
                i4 += iB;
            }
            i2++;
            jArr = jArr2;
            z2 = false;
        }
    }

    public boolean c(int i) {
        long[] jArr = this.a;
        long j = jArr[i];
        if ((2147483648L & j) == 0) {
            return false;
        }
        jArr[i] = j & (-2147483649L);
        this.d--;
        this.e -= (int) (2147483647L & j);
        this.f = Math.min(this.f, i);
        return true;
    }

    public boolean e(int i) {
        long[] jArr = this.a;
        long j = jArr[i];
        if ((j & 2147483648L) != 0) {
            return false;
        }
        jArr[i] = j | 2147483648L;
        this.d++;
        this.e += (int) (2147483647L & j);
        this.f = Math.min(this.f, i);
        return true;
    }

    public int f(int i) {
        return (int) (this.a[i] & 2147483647L);
    }

    public long g(int i) {
        long jC = -1;
        if (i == -1) {
            return -1L;
        }
        int i2 = this.c;
        int iA = a(this.a, this.f, i);
        int i3 = this.f;
        int i4 = iA == 0 ? 0 : (int) (this.a[iA] >>> 32);
        while (iA < i2) {
            long[] jArr = this.a;
            long j = jArr[iA];
            jArr[iA] = (((long) i4) << 32) | (4294967295L & j);
            if (i4 >= i) {
                jC = a.c(iA);
            } else {
                i4++;
                if ((2147483648L & j) != 0) {
                    int i5 = (int) (j & 2147483647L);
                    if (i5 <= 0 || (i4 + i5) - 1 < i) {
                        i4 += i5;
                    } else {
                        jC = a.b(iA, i - i4);
                    }
                }
                i3 = iA;
                iA++;
            }
            this.f = Math.max(this.f, iA);
            return jC;
        }
        iA = i3;
        this.f = Math.max(this.f, iA);
        return jC;
    }

    public int h(long j) {
        int i = -1;
        if (j == -1) {
            return -1;
        }
        int iD = a.d(j);
        int iA = a.a(j);
        int i2 = this.c;
        if (iD >= 0 && iD < i2) {
            if (iA != -1 && !n(iD)) {
                return -1;
            }
            int iMax = Math.max(0, Math.min(iD, this.f));
            int i3 = this.f;
            int i4 = (int) (this.a[iMax] >>> 32);
            while (iMax < i2) {
                long[] jArr = this.a;
                long j2 = jArr[iMax];
                jArr[iMax] = (((long) i4) << 32) | (4294967295L & j2);
                int i5 = (int) (2147483647L & j2);
                if (iMax == iD) {
                    if (iA == -1) {
                        i = i4;
                    } else if (iA < i5) {
                        i = i4 + 1 + iA;
                    }
                    this.f = Math.max(this.f, iMax);
                } else {
                    i4++;
                    if ((j2 & 2147483648L) != 0) {
                        i4 += i5;
                    }
                    i3 = iMax;
                    iMax++;
                }
            }
            iMax = i3;
            this.f = Math.max(this.f, iMax);
        }
        return i;
    }

    public int i() {
        return this.c + this.e;
    }

    public long[] j() {
        long[] jArr = new long[this.c];
        for (int i = 0; i < this.c; i++) {
            jArr[i] = (this.a[i] & 2147483648L) | (((long) this.b[i]) << 32);
        }
        Arrays.sort(jArr);
        return jArr;
    }

    public boolean k() {
        return m() || this.d == 0;
    }

    public boolean l() {
        return !m() && this.d == this.c;
    }

    public boolean m() {
        return this.c == 0;
    }

    public boolean n(int i) {
        return (this.a[i] & 2147483648L) != 0;
    }

    public void o(int i, int i2) {
        p(i, i2, 1);
    }

    public void p(int i, int i2, int i3) {
        long[] jArr = this.a;
        long j = jArr[i];
        int i4 = (int) (2147483647L & j);
        if (i2 >= 0 && i2 + i3 <= i4) {
            if ((2147483648L & j) != 0) {
                this.e -= i3;
            }
            jArr[i] = ((long) (i4 - i3)) | (j & (-2147483648L));
            this.f = Math.min(this.f, i - 1);
            return;
        }
        throw new IllegalStateException("Invalid child position removeChildItems(groupPosition = " + i + ", childPosition = " + i2 + ", count = " + i3 + ")");
    }

    public int q(int i) {
        return r(i, 1);
    }

    public int r(int i, int i2) {
        int i3;
        if (i2 <= 0) {
            return 0;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            long j = this.a[i + i5];
            if ((2147483648L & j) != 0) {
                int i6 = (int) (j & 2147483647L);
                i4 += i6;
                this.e -= i6;
                this.d--;
            }
        }
        int i7 = i4 + i2;
        this.c -= i2;
        int i8 = i;
        while (true) {
            i3 = this.c;
            if (i8 >= i3) {
                break;
            }
            long[] jArr = this.a;
            int i9 = i8 + i2;
            jArr[i8] = jArr[i9];
            int[] iArr = this.b;
            iArr[i8] = iArr[i9];
            i8++;
        }
        this.f = Math.min(this.f, i3 == 0 ? -1 : i - 1);
        return i7;
    }

    public void s(long[] jArr, he0.a aVar, RecyclerViewExpandableItemManager.c cVar, RecyclerViewExpandableItemManager.b bVar) {
        char c;
        char c2;
        if (jArr == null || jArr.length == 0 || this.a == null) {
            return;
        }
        int i = this.c;
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            int i3 = this.c;
            c = SafeJsonPrimitive.NULL_CHAR;
            if (i2 >= i3) {
                break;
            }
            jArr2[i2] = (((long) this.b[i2]) << 32) | ((long) i2);
            i2++;
        }
        Arrays.sort(jArr2);
        int i4 = 0;
        int i5 = 0;
        while (i4 < jArr.length) {
            long j = jArr[i4];
            int i6 = (int) (j >>> c);
            boolean z = (j & 2147483648L) != 0;
            int i7 = i5;
            while (true) {
                if (i5 >= i) {
                    c2 = c;
                    break;
                }
                long j2 = jArr2[i5];
                c2 = c;
                boolean z2 = z;
                int i8 = (int) (j2 >>> c2);
                int i9 = (int) (j2 & 2147483647L);
                if (i8 >= i6) {
                    if (i8 != i6) {
                        break;
                    }
                    int i10 = i5 + 1;
                    if (z2) {
                        if ((aVar == null || aVar.C(i9, false, null)) && e(i9) && cVar != null) {
                            cVar.a(i9, false, null);
                        }
                    } else if ((aVar == null || aVar.A(i9, false, null)) && c(i9) && bVar != null) {
                        bVar.a(i9, false, null);
                    }
                    i7 = i10;
                } else {
                    i7 = i5;
                }
                i5++;
                c = c2;
                z = z2;
            }
            i4++;
            i5 = i7;
            c = c2;
        }
    }
}
