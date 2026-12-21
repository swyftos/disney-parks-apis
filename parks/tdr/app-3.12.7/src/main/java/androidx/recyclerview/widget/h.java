package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DiffUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<d> f21705a = new a();

    /* JADX INFO: compiled from: DiffUtil.java */
    class a implements Comparator<d> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return dVar.f21708a - dVar2.f21708a;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static abstract class b {
        public abstract boolean areContentsTheSame(int i10, int i11);

        public abstract boolean areItemsTheSame(int i10, int i11);

        public Object getChangePayload(int i10, int i11) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f21706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f21707b;

        c(int i10) {
            int[] iArr = new int[i10];
            this.f21706a = iArr;
            this.f21707b = iArr.length / 2;
        }

        int[] a() {
            return this.f21706a;
        }

        int b(int i10) {
            return this.f21706a[i10 + this.f21707b];
        }

        void c(int i10, int i11) {
            this.f21706a[i10 + this.f21707b] = i11;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f21708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f21710c;

        d(int i10, int i11, int i12) {
            this.f21708a = i10;
            this.f21709b = i11;
            this.f21710c = i12;
        }

        int a() {
            return this.f21708a + this.f21710c;
        }

        int b() {
            return this.f21709b + this.f21710c;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f21711a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f21712b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f21713c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b f21714d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f21715e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f21716f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f21717g;

        e(b bVar, List<d> list, int[] iArr, int[] iArr2, boolean z10) {
            this.f21711a = list;
            this.f21712b = iArr;
            this.f21713c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f21714d = bVar;
            this.f21715e = bVar.getOldListSize();
            this.f21716f = bVar.getNewListSize();
            this.f21717g = z10;
            a();
            e();
        }

        private void a() {
            d dVar = this.f21711a.isEmpty() ? null : this.f21711a.get(0);
            if (dVar == null || dVar.f21708a != 0 || dVar.f21709b != 0) {
                this.f21711a.add(0, new d(0, 0, 0));
            }
            this.f21711a.add(new d(this.f21715e, this.f21716f, 0));
        }

        private void d(int i10) {
            int size = this.f21711a.size();
            int iB = 0;
            for (int i11 = 0; i11 < size; i11++) {
                d dVar = this.f21711a.get(i11);
                while (iB < dVar.f21709b) {
                    if (this.f21713c[iB] == 0 && this.f21714d.areItemsTheSame(i10, iB)) {
                        int i12 = this.f21714d.areContentsTheSame(i10, iB) ? 8 : 4;
                        this.f21712b[i10] = (iB << 4) | i12;
                        this.f21713c[iB] = (i10 << 4) | i12;
                        return;
                    }
                    iB++;
                }
                iB = dVar.b();
            }
        }

        private void e() {
            for (d dVar : this.f21711a) {
                for (int i10 = 0; i10 < dVar.f21710c; i10++) {
                    int i11 = dVar.f21708a + i10;
                    int i12 = dVar.f21709b + i10;
                    int i13 = this.f21714d.areContentsTheSame(i11, i12) ? 1 : 2;
                    this.f21712b[i11] = (i12 << 4) | i13;
                    this.f21713c[i12] = (i11 << 4) | i13;
                }
            }
            if (this.f21717g) {
                f();
            }
        }

        private void f() {
            int iA = 0;
            for (d dVar : this.f21711a) {
                while (iA < dVar.f21708a) {
                    if (this.f21712b[iA] == 0) {
                        d(iA);
                    }
                    iA++;
                }
                iA = dVar.a();
            }
        }

        private static g g(Collection<g> collection, int i10, boolean z10) {
            g next;
            Iterator<g> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.f21718a == i10 && next.f21720c == z10) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g next2 = it.next();
                if (z10) {
                    next2.f21719b--;
                } else {
                    next2.f21719b++;
                }
            }
            return next;
        }

        public void b(r rVar) {
            int i10;
            androidx.recyclerview.widget.e eVar = rVar instanceof androidx.recyclerview.widget.e ? (androidx.recyclerview.widget.e) rVar : new androidx.recyclerview.widget.e(rVar);
            int i11 = this.f21715e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i12 = this.f21715e;
            int i13 = this.f21716f;
            for (int size = this.f21711a.size() - 1; size >= 0; size--) {
                d dVar = this.f21711a.get(size);
                int iA = dVar.a();
                int iB = dVar.b();
                while (true) {
                    if (i12 <= iA) {
                        break;
                    }
                    i12--;
                    int i14 = this.f21712b[i12];
                    if ((i14 & 12) != 0) {
                        int i15 = i14 >> 4;
                        g gVarG = g(arrayDeque, i15, false);
                        if (gVarG != null) {
                            int i16 = (i11 - gVarG.f21719b) - 1;
                            eVar.d(i12, i16);
                            if ((i14 & 4) != 0) {
                                eVar.c(i16, 1, this.f21714d.getChangePayload(i12, i15));
                            }
                        } else {
                            arrayDeque.add(new g(i12, (i11 - i12) - 1, true));
                        }
                    } else {
                        eVar.b(i12, 1);
                        i11--;
                    }
                }
                while (i13 > iB) {
                    i13--;
                    int i17 = this.f21713c[i13];
                    if ((i17 & 12) != 0) {
                        int i18 = i17 >> 4;
                        g gVarG2 = g(arrayDeque, i18, true);
                        if (gVarG2 == null) {
                            arrayDeque.add(new g(i13, i11 - i12, false));
                        } else {
                            eVar.d((i11 - gVarG2.f21719b) - 1, i12);
                            if ((i17 & 4) != 0) {
                                eVar.c(i12, 1, this.f21714d.getChangePayload(i18, i13));
                            }
                        }
                    } else {
                        eVar.a(i12, 1);
                        i11++;
                    }
                }
                int i19 = dVar.f21708a;
                int i20 = dVar.f21709b;
                for (i10 = 0; i10 < dVar.f21710c; i10++) {
                    if ((this.f21712b[i19] & 15) == 2) {
                        eVar.c(i19, 1, this.f21714d.getChangePayload(i19, i20));
                    }
                    i19++;
                    i20++;
                }
                i12 = dVar.f21708a;
                i13 = dVar.f21709b;
            }
            eVar.e();
        }

        public void c(RecyclerView.h hVar) {
            b(new androidx.recyclerview.widget.b(hVar));
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static abstract class f<T> {
        public abstract boolean a(T t10, T t11);

        public abstract boolean b(T t10, T t11);

        public Object c(T t10, T t11) {
            return null;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f21720c;

        g(int i10, int i11, boolean z10) {
            this.f21718a = i10;
            this.f21719b = i11;
            this.f21720c = z10;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiffUtil.java */
    static class C0244h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f21724d;

        public C0244h() {
        }

        int a() {
            return this.f21724d - this.f21723c;
        }

        int b() {
            return this.f21722b - this.f21721a;
        }

        public C0244h(int i10, int i11, int i12, int i13) {
            this.f21721a = i10;
            this.f21722b = i11;
            this.f21723c = i12;
            this.f21724d = i13;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21725a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f21726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21727c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f21728d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f21729e;

        i() {
        }

        int a() {
            return Math.min(this.f21727c - this.f21725a, this.f21728d - this.f21726b);
        }

        boolean b() {
            return this.f21728d - this.f21726b != this.f21727c - this.f21725a;
        }

        boolean c() {
            return this.f21728d - this.f21726b > this.f21727c - this.f21725a;
        }

        d d() {
            if (!b()) {
                int i10 = this.f21725a;
                return new d(i10, this.f21726b, this.f21727c - i10);
            }
            if (this.f21729e) {
                return new d(this.f21725a, this.f21726b, a());
            }
            return c() ? new d(this.f21725a, this.f21726b + 1, a()) : new d(this.f21725a + 1, this.f21726b, a());
        }
    }

    private static i a(C0244h c0244h, b bVar, c cVar, c cVar2, int i10) {
        int iB;
        int i11;
        int i12;
        boolean z10 = (c0244h.b() - c0244h.a()) % 2 == 0;
        int iB2 = c0244h.b() - c0244h.a();
        int i13 = -i10;
        for (int i14 = i13; i14 <= i10; i14 += 2) {
            if (i14 == i13 || (i14 != i10 && cVar2.b(i14 + 1) < cVar2.b(i14 - 1))) {
                iB = cVar2.b(i14 + 1);
                i11 = iB;
            } else {
                iB = cVar2.b(i14 - 1);
                i11 = iB - 1;
            }
            int i15 = c0244h.f21724d - ((c0244h.f21722b - i11) - i14);
            int i16 = (i10 == 0 || i11 != iB) ? i15 : i15 + 1;
            while (i11 > c0244h.f21721a && i15 > c0244h.f21723c && bVar.areItemsTheSame(i11 - 1, i15 - 1)) {
                i11--;
                i15--;
            }
            cVar2.c(i14, i11);
            if (z10 && (i12 = iB2 - i14) >= i13 && i12 <= i10 && cVar.b(i12) >= i11) {
                i iVar = new i();
                iVar.f21725a = i11;
                iVar.f21726b = i15;
                iVar.f21727c = iB;
                iVar.f21728d = i16;
                iVar.f21729e = true;
                return iVar;
            }
        }
        return null;
    }

    public static e b(b bVar) {
        return c(bVar, true);
    }

    public static e c(b bVar, boolean z10) {
        int oldListSize = bVar.getOldListSize();
        int newListSize = bVar.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C0244h(0, oldListSize, 0, newListSize));
        int i10 = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        c cVar = new c(i10);
        c cVar2 = new c(i10);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C0244h c0244h = (C0244h) arrayList2.remove(arrayList2.size() - 1);
            i iVarE = e(c0244h, bVar, cVar, cVar2);
            if (iVarE != null) {
                if (iVarE.a() > 0) {
                    arrayList.add(iVarE.d());
                }
                C0244h c0244h2 = arrayList3.isEmpty() ? new C0244h() : (C0244h) arrayList3.remove(arrayList3.size() - 1);
                c0244h2.f21721a = c0244h.f21721a;
                c0244h2.f21723c = c0244h.f21723c;
                c0244h2.f21722b = iVarE.f21725a;
                c0244h2.f21724d = iVarE.f21726b;
                arrayList2.add(c0244h2);
                c0244h.f21722b = c0244h.f21722b;
                c0244h.f21724d = c0244h.f21724d;
                c0244h.f21721a = iVarE.f21727c;
                c0244h.f21723c = iVarE.f21728d;
                arrayList2.add(c0244h);
            } else {
                arrayList3.add(c0244h);
            }
        }
        Collections.sort(arrayList, f21705a);
        return new e(bVar, arrayList, cVar.a(), cVar2.a(), z10);
    }

    private static i d(C0244h c0244h, b bVar, c cVar, c cVar2, int i10) {
        int iB;
        int i11;
        int i12;
        boolean z10 = Math.abs(c0244h.b() - c0244h.a()) % 2 == 1;
        int iB2 = c0244h.b() - c0244h.a();
        int i13 = -i10;
        for (int i14 = i13; i14 <= i10; i14 += 2) {
            if (i14 == i13 || (i14 != i10 && cVar.b(i14 + 1) > cVar.b(i14 - 1))) {
                iB = cVar.b(i14 + 1);
                i11 = iB;
            } else {
                iB = cVar.b(i14 - 1);
                i11 = iB + 1;
            }
            int i15 = (c0244h.f21723c + (i11 - c0244h.f21721a)) - i14;
            int i16 = (i10 == 0 || i11 != iB) ? i15 : i15 - 1;
            while (i11 < c0244h.f21722b && i15 < c0244h.f21724d && bVar.areItemsTheSame(i11, i15)) {
                i11++;
                i15++;
            }
            cVar.c(i14, i11);
            if (z10 && (i12 = iB2 - i14) >= i13 + 1 && i12 <= i10 - 1 && cVar2.b(i12) <= i11) {
                i iVar = new i();
                iVar.f21725a = iB;
                iVar.f21726b = i16;
                iVar.f21727c = i11;
                iVar.f21728d = i15;
                iVar.f21729e = false;
                return iVar;
            }
        }
        return null;
    }

    private static i e(C0244h c0244h, b bVar, c cVar, c cVar2) {
        if (c0244h.b() >= 1 && c0244h.a() >= 1) {
            int iB = ((c0244h.b() + c0244h.a()) + 1) / 2;
            cVar.c(1, c0244h.f21721a);
            cVar2.c(1, c0244h.f21722b);
            for (int i10 = 0; i10 < iB; i10++) {
                i iVarD = d(c0244h, bVar, cVar, cVar2, i10);
                if (iVarD != null) {
                    return iVarD;
                }
                i iVarA = a(c0244h, bVar, cVar, cVar2, i10);
                if (iVarA != null) {
                    return iVarA;
                }
            }
        }
        return null;
    }
}
