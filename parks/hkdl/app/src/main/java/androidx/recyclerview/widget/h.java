package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class h {
    private static final Comparator<d> a = new a();

    class a implements Comparator<d> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return dVar.a - dVar2.a;
        }
    }

    public static abstract class b {
        public abstract boolean areContentsTheSame(int i, int i2);

        public abstract boolean areItemsTheSame(int i, int i2);

        public Object getChangePayload(int i, int i2) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    static class c {
        private final int[] a;
        private final int b;

        c(int i) {
            int[] iArr = new int[i];
            this.a = iArr;
            this.b = iArr.length / 2;
        }

        int[] a() {
            return this.a;
        }

        int b(int i) {
            return this.a[i + this.b];
        }

        void c(int i, int i2) {
            this.a[i + this.b] = i2;
        }
    }

    static class d {
        public final int a;
        public final int b;
        public final int c;

        d(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        int a() {
            return this.a + this.c;
        }

        int b() {
            return this.b + this.c;
        }
    }

    public static class e {
        private final List<d> a;
        private final int[] b;
        private final int[] c;
        private final b d;
        private final int e;
        private final int f;
        private final boolean g;

        e(b bVar, List<d> list, int[] iArr, int[] iArr2, boolean z) {
            this.a = list;
            this.b = iArr;
            this.c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.d = bVar;
            this.e = bVar.getOldListSize();
            this.f = bVar.getNewListSize();
            this.g = z;
            a();
            e();
        }

        private void a() {
            d dVar = this.a.isEmpty() ? null : this.a.get(0);
            if (dVar == null || dVar.a != 0 || dVar.b != 0) {
                this.a.add(0, new d(0, 0, 0));
            }
            this.a.add(new d(this.e, this.f, 0));
        }

        private void d(int i) {
            int size = this.a.size();
            int iB = 0;
            for (int i2 = 0; i2 < size; i2++) {
                d dVar = this.a.get(i2);
                while (iB < dVar.b) {
                    if (this.c[iB] == 0 && this.d.areItemsTheSame(i, iB)) {
                        int i3 = this.d.areContentsTheSame(i, iB) ? 8 : 4;
                        this.b[i] = (iB << 4) | i3;
                        this.c[iB] = (i << 4) | i3;
                        return;
                    }
                    iB++;
                }
                iB = dVar.b();
            }
        }

        private void e() {
            for (d dVar : this.a) {
                for (int i = 0; i < dVar.c; i++) {
                    int i2 = dVar.a + i;
                    int i3 = dVar.b + i;
                    int i4 = this.d.areContentsTheSame(i2, i3) ? 1 : 2;
                    this.b[i2] = (i3 << 4) | i4;
                    this.c[i3] = (i2 << 4) | i4;
                }
            }
            if (this.g) {
                f();
            }
        }

        private void f() {
            int iA = 0;
            for (d dVar : this.a) {
                while (iA < dVar.a) {
                    if (this.b[iA] == 0) {
                        d(iA);
                    }
                    iA++;
                }
                iA = dVar.a();
            }
        }

        private static g g(Collection<g> collection, int i, boolean z) {
            g next;
            Iterator<g> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.a == i && next.c == z) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g next2 = it.next();
                if (z) {
                    next2.b--;
                } else {
                    next2.b++;
                }
            }
            return next;
        }

        public void b(s sVar) {
            int i;
            androidx.recyclerview.widget.e eVar = sVar instanceof androidx.recyclerview.widget.e ? (androidx.recyclerview.widget.e) sVar : new androidx.recyclerview.widget.e(sVar);
            int i2 = this.e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i3 = this.e;
            int i4 = this.f;
            for (int size = this.a.size() - 1; size >= 0; size--) {
                d dVar = this.a.get(size);
                int iA = dVar.a();
                int iB = dVar.b();
                while (true) {
                    if (i3 <= iA) {
                        break;
                    }
                    i3--;
                    int i5 = this.b[i3];
                    if ((i5 & 12) != 0) {
                        int i10 = i5 >> 4;
                        g gVarG = g(arrayDeque, i10, false);
                        if (gVarG != null) {
                            int i11 = (i2 - gVarG.b) - 1;
                            eVar.d(i3, i11);
                            if ((i5 & 4) != 0) {
                                eVar.a(i11, 1, this.d.getChangePayload(i3, i10));
                            }
                        } else {
                            arrayDeque.add(new g(i3, (i2 - i3) - 1, true));
                        }
                    } else {
                        eVar.c(i3, 1);
                        i2--;
                    }
                }
                while (i4 > iB) {
                    i4--;
                    int i12 = this.c[i4];
                    if ((i12 & 12) != 0) {
                        int i13 = i12 >> 4;
                        g gVarG2 = g(arrayDeque, i13, true);
                        if (gVarG2 == null) {
                            arrayDeque.add(new g(i4, i2 - i3, false));
                        } else {
                            eVar.d((i2 - gVarG2.b) - 1, i3);
                            if ((i12 & 4) != 0) {
                                eVar.a(i3, 1, this.d.getChangePayload(i13, i4));
                            }
                        }
                    } else {
                        eVar.b(i3, 1);
                        i2++;
                    }
                }
                int i14 = dVar.a;
                int i15 = dVar.b;
                for (i = 0; i < dVar.c; i++) {
                    if ((this.b[i14] & 15) == 2) {
                        eVar.a(i14, 1, this.d.getChangePayload(i14, i15));
                    }
                    i14++;
                    i15++;
                }
                i3 = dVar.a;
                i4 = dVar.b;
            }
            eVar.e();
        }

        public void c(RecyclerView.h hVar) {
            b(new androidx.recyclerview.widget.b(hVar));
        }
    }

    public static abstract class f<T> {
        public abstract boolean areContentsTheSame(T t, T t2);

        public abstract boolean areItemsTheSame(T t, T t2);

        public Object getChangePayload(T t, T t2) {
            return null;
        }
    }

    private static class g {
        int a;
        int b;
        boolean c;

        g(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$h, reason: collision with other inner class name */
    static class C0034h {
        int a;
        int b;
        int c;
        int d;

        public C0034h() {
        }

        int a() {
            return this.d - this.c;
        }

        int b() {
            return this.b - this.a;
        }

        public C0034h(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }
    }

    static class i {
        public int a;
        public int b;
        public int c;
        public int d;
        public boolean e;

        i() {
        }

        int a() {
            return Math.min(this.c - this.a, this.d - this.b);
        }

        boolean b() {
            return this.d - this.b != this.c - this.a;
        }

        boolean c() {
            return this.d - this.b > this.c - this.a;
        }

        d d() {
            if (!b()) {
                int i = this.a;
                return new d(i, this.b, this.c - i);
            }
            if (this.e) {
                return new d(this.a, this.b, a());
            }
            return c() ? new d(this.a, this.b + 1, a()) : new d(this.a + 1, this.b, a());
        }
    }

    private static i a(C0034h c0034h, b bVar, c cVar, c cVar2, int i2) {
        int iB;
        int i3;
        int i4;
        boolean z = (c0034h.b() - c0034h.a()) % 2 == 0;
        int iB2 = c0034h.b() - c0034h.a();
        int i5 = -i2;
        for (int i10 = i5; i10 <= i2; i10 += 2) {
            if (i10 == i5 || (i10 != i2 && cVar2.b(i10 + 1) < cVar2.b(i10 - 1))) {
                iB = cVar2.b(i10 + 1);
                i3 = iB;
            } else {
                iB = cVar2.b(i10 - 1);
                i3 = iB - 1;
            }
            int i11 = c0034h.d - ((c0034h.b - i3) - i10);
            int i12 = (i2 == 0 || i3 != iB) ? i11 : i11 + 1;
            while (i3 > c0034h.a && i11 > c0034h.c && bVar.areItemsTheSame(i3 - 1, i11 - 1)) {
                i3--;
                i11--;
            }
            cVar2.c(i10, i3);
            if (z && (i4 = iB2 - i10) >= i5 && i4 <= i2 && cVar.b(i4) >= i3) {
                i iVar = new i();
                iVar.a = i3;
                iVar.b = i11;
                iVar.c = iB;
                iVar.d = i12;
                iVar.e = true;
                return iVar;
            }
        }
        return null;
    }

    public static e b(b bVar) {
        return c(bVar, true);
    }

    public static e c(b bVar, boolean z) {
        int oldListSize = bVar.getOldListSize();
        int newListSize = bVar.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C0034h(0, oldListSize, 0, newListSize));
        int i2 = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        c cVar = new c(i2);
        c cVar2 = new c(i2);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C0034h c0034h = (C0034h) arrayList2.remove(arrayList2.size() - 1);
            i iVarE = e(c0034h, bVar, cVar, cVar2);
            if (iVarE != null) {
                if (iVarE.a() > 0) {
                    arrayList.add(iVarE.d());
                }
                C0034h c0034h2 = arrayList3.isEmpty() ? new C0034h() : (C0034h) arrayList3.remove(arrayList3.size() - 1);
                c0034h2.a = c0034h.a;
                c0034h2.c = c0034h.c;
                c0034h2.b = iVarE.a;
                c0034h2.d = iVarE.b;
                arrayList2.add(c0034h2);
                c0034h.b = c0034h.b;
                c0034h.d = c0034h.d;
                c0034h.a = iVarE.c;
                c0034h.c = iVarE.d;
                arrayList2.add(c0034h);
            } else {
                arrayList3.add(c0034h);
            }
        }
        Collections.sort(arrayList, a);
        return new e(bVar, arrayList, cVar.a(), cVar2.a(), z);
    }

    private static i d(C0034h c0034h, b bVar, c cVar, c cVar2, int i2) {
        int iB;
        int i3;
        int i4;
        boolean z = Math.abs(c0034h.b() - c0034h.a()) % 2 == 1;
        int iB2 = c0034h.b() - c0034h.a();
        int i5 = -i2;
        for (int i10 = i5; i10 <= i2; i10 += 2) {
            if (i10 == i5 || (i10 != i2 && cVar.b(i10 + 1) > cVar.b(i10 - 1))) {
                iB = cVar.b(i10 + 1);
                i3 = iB;
            } else {
                iB = cVar.b(i10 - 1);
                i3 = iB + 1;
            }
            int i11 = (c0034h.c + (i3 - c0034h.a)) - i10;
            int i12 = (i2 == 0 || i3 != iB) ? i11 : i11 - 1;
            while (i3 < c0034h.b && i11 < c0034h.d && bVar.areItemsTheSame(i3, i11)) {
                i3++;
                i11++;
            }
            cVar.c(i10, i3);
            if (z && (i4 = iB2 - i10) >= i5 + 1 && i4 <= i2 - 1 && cVar2.b(i4) <= i3) {
                i iVar = new i();
                iVar.a = iB;
                iVar.b = i12;
                iVar.c = i3;
                iVar.d = i11;
                iVar.e = false;
                return iVar;
            }
        }
        return null;
    }

    private static i e(C0034h c0034h, b bVar, c cVar, c cVar2) {
        if (c0034h.b() >= 1 && c0034h.a() >= 1) {
            int iB = ((c0034h.b() + c0034h.a()) + 1) / 2;
            cVar.c(1, c0034h.a);
            cVar2.c(1, c0034h.b);
            for (int i2 = 0; i2 < iB; i2++) {
                i iVarD = d(c0034h, bVar, cVar, cVar2, i2);
                if (iVarD != null) {
                    return iVarD;
                }
                i iVarA = a(c0034h, bVar, cVar, cVar2, i2);
                if (iVarA != null) {
                    return iVarA;
                }
            }
        }
        return null;
    }
}
