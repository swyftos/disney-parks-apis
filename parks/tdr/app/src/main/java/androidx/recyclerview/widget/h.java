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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Comparator<d> f12353a = new a();

    /* JADX INFO: compiled from: DiffUtil.java */
    class a implements Comparator<d> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return dVar.f12356a - dVar2.f12356a;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static abstract class b {
        public abstract boolean areContentsTheSame(int i5, int i6);

        public abstract boolean areItemsTheSame(int i5, int i6);

        public Object getChangePayload(int i5, int i6) {
            return null;
        }

        public abstract int getNewListSize();

        public abstract int getOldListSize();
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f12354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12355b;

        c(int i5) {
            int[] iArr = new int[i5];
            this.f12354a = iArr;
            this.f12355b = iArr.length / 2;
        }

        int[] a() {
            return this.f12354a;
        }

        int b(int i5) {
            return this.f12354a[i5 + this.f12355b];
        }

        void c(int i5, int i6) {
            this.f12354a[i5 + this.f12355b] = i6;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12357b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f12358c;

        d(int i5, int i6, int i7) {
            this.f12356a = i5;
            this.f12357b = i6;
            this.f12358c = i7;
        }

        int a() {
            return this.f12356a + this.f12358c;
        }

        int b() {
            return this.f12357b + this.f12358c;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f12359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f12360b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f12361c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final b f12362d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f12363e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f12364f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f12365g;

        e(b bVar, List<d> list, int[] iArr, int[] iArr2, boolean z4) {
            this.f12359a = list;
            this.f12360b = iArr;
            this.f12361c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f12362d = bVar;
            this.f12363e = bVar.getOldListSize();
            this.f12364f = bVar.getNewListSize();
            this.f12365g = z4;
            a();
            e();
        }

        private void a() {
            d dVar = this.f12359a.isEmpty() ? null : this.f12359a.get(0);
            if (dVar == null || dVar.f12356a != 0 || dVar.f12357b != 0) {
                this.f12359a.add(0, new d(0, 0, 0));
            }
            this.f12359a.add(new d(this.f12363e, this.f12364f, 0));
        }

        private void d(int i5) {
            int size = this.f12359a.size();
            int iB = 0;
            for (int i6 = 0; i6 < size; i6++) {
                d dVar = this.f12359a.get(i6);
                while (iB < dVar.f12357b) {
                    if (this.f12361c[iB] == 0 && this.f12362d.areItemsTheSame(i5, iB)) {
                        int i7 = this.f12362d.areContentsTheSame(i5, iB) ? 8 : 4;
                        this.f12360b[i5] = (iB << 4) | i7;
                        this.f12361c[iB] = (i5 << 4) | i7;
                        return;
                    }
                    iB++;
                }
                iB = dVar.b();
            }
        }

        private void e() {
            for (d dVar : this.f12359a) {
                for (int i5 = 0; i5 < dVar.f12358c; i5++) {
                    int i6 = dVar.f12356a + i5;
                    int i7 = dVar.f12357b + i5;
                    int i8 = this.f12362d.areContentsTheSame(i6, i7) ? 1 : 2;
                    this.f12360b[i6] = (i7 << 4) | i8;
                    this.f12361c[i7] = (i6 << 4) | i8;
                }
            }
            if (this.f12365g) {
                f();
            }
        }

        private void f() {
            int iA = 0;
            for (d dVar : this.f12359a) {
                while (iA < dVar.f12356a) {
                    if (this.f12360b[iA] == 0) {
                        d(iA);
                    }
                    iA++;
                }
                iA = dVar.a();
            }
        }

        private static g g(Collection<g> collection, int i5, boolean z4) {
            g next;
            Iterator<g> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.f12366a == i5 && next.f12368c == z4) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g next2 = it.next();
                if (z4) {
                    next2.f12367b--;
                } else {
                    next2.f12367b++;
                }
            }
            return next;
        }

        public void b(r rVar) {
            int i5;
            androidx.recyclerview.widget.e eVar = rVar instanceof androidx.recyclerview.widget.e ? (androidx.recyclerview.widget.e) rVar : new androidx.recyclerview.widget.e(rVar);
            int i6 = this.f12363e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i7 = this.f12363e;
            int i8 = this.f12364f;
            for (int size = this.f12359a.size() - 1; size >= 0; size--) {
                d dVar = this.f12359a.get(size);
                int iA = dVar.a();
                int iB = dVar.b();
                while (true) {
                    if (i7 <= iA) {
                        break;
                    }
                    i7--;
                    int i9 = this.f12360b[i7];
                    if ((i9 & 12) != 0) {
                        int i10 = i9 >> 4;
                        g gVarG = g(arrayDeque, i10, false);
                        if (gVarG != null) {
                            int i11 = (i6 - gVarG.f12367b) - 1;
                            eVar.d(i7, i11);
                            if ((i9 & 4) != 0) {
                                eVar.c(i11, 1, this.f12362d.getChangePayload(i7, i10));
                            }
                        } else {
                            arrayDeque.add(new g(i7, (i6 - i7) - 1, true));
                        }
                    } else {
                        eVar.b(i7, 1);
                        i6--;
                    }
                }
                while (i8 > iB) {
                    i8--;
                    int i12 = this.f12361c[i8];
                    if ((i12 & 12) != 0) {
                        int i13 = i12 >> 4;
                        g gVarG2 = g(arrayDeque, i13, true);
                        if (gVarG2 == null) {
                            arrayDeque.add(new g(i8, i6 - i7, false));
                        } else {
                            eVar.d((i6 - gVarG2.f12367b) - 1, i7);
                            if ((i12 & 4) != 0) {
                                eVar.c(i7, 1, this.f12362d.getChangePayload(i13, i8));
                            }
                        }
                    } else {
                        eVar.a(i7, 1);
                        i6++;
                    }
                }
                int i14 = dVar.f12356a;
                int i15 = dVar.f12357b;
                for (i5 = 0; i5 < dVar.f12358c; i5++) {
                    if ((this.f12360b[i14] & 15) == 2) {
                        eVar.c(i14, 1, this.f12362d.getChangePayload(i14, i15));
                    }
                    i14++;
                    i15++;
                }
                i7 = dVar.f12356a;
                i8 = dVar.f12357b;
            }
            eVar.e();
        }

        public void c(RecyclerView.h hVar) {
            b(new androidx.recyclerview.widget.b(hVar));
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    public static abstract class f<T> {
        public abstract boolean a(T t5, T t6);

        public abstract boolean b(T t5, T t6);

        public Object c(T t5, T t6) {
            return null;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f12368c;

        g(int i5, int i6, boolean z4) {
            this.f12366a = i5;
            this.f12367b = i6;
            this.f12368c = z4;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$h, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiffUtil.java */
    static class C0128h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12370b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12371c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12372d;

        public C0128h() {
        }

        int a() {
            return this.f12372d - this.f12371c;
        }

        int b() {
            return this.f12370b - this.f12369a;
        }

        public C0128h(int i5, int i6, int i7, int i8) {
            this.f12369a = i5;
            this.f12370b = i6;
            this.f12371c = i7;
            this.f12372d = i8;
        }
    }

    /* JADX INFO: compiled from: DiffUtil.java */
    static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12375c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12376d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f12377e;

        i() {
        }

        int a() {
            return Math.min(this.f12375c - this.f12373a, this.f12376d - this.f12374b);
        }

        boolean b() {
            return this.f12376d - this.f12374b != this.f12375c - this.f12373a;
        }

        boolean c() {
            return this.f12376d - this.f12374b > this.f12375c - this.f12373a;
        }

        d d() {
            if (!b()) {
                int i5 = this.f12373a;
                return new d(i5, this.f12374b, this.f12375c - i5);
            }
            if (this.f12377e) {
                return new d(this.f12373a, this.f12374b, a());
            }
            return c() ? new d(this.f12373a, this.f12374b + 1, a()) : new d(this.f12373a + 1, this.f12374b, a());
        }
    }

    private static i a(C0128h c0128h, b bVar, c cVar, c cVar2, int i5) {
        int iB;
        int i6;
        int i7;
        boolean z4 = (c0128h.b() - c0128h.a()) % 2 == 0;
        int iB2 = c0128h.b() - c0128h.a();
        int i8 = -i5;
        for (int i9 = i8; i9 <= i5; i9 += 2) {
            if (i9 == i8 || (i9 != i5 && cVar2.b(i9 + 1) < cVar2.b(i9 - 1))) {
                iB = cVar2.b(i9 + 1);
                i6 = iB;
            } else {
                iB = cVar2.b(i9 - 1);
                i6 = iB - 1;
            }
            int i10 = c0128h.f12372d - ((c0128h.f12370b - i6) - i9);
            int i11 = (i5 == 0 || i6 != iB) ? i10 : i10 + 1;
            while (i6 > c0128h.f12369a && i10 > c0128h.f12371c && bVar.areItemsTheSame(i6 - 1, i10 - 1)) {
                i6--;
                i10--;
            }
            cVar2.c(i9, i6);
            if (z4 && (i7 = iB2 - i9) >= i8 && i7 <= i5 && cVar.b(i7) >= i6) {
                i iVar = new i();
                iVar.f12373a = i6;
                iVar.f12374b = i10;
                iVar.f12375c = iB;
                iVar.f12376d = i11;
                iVar.f12377e = true;
                return iVar;
            }
        }
        return null;
    }

    public static e b(b bVar) {
        return c(bVar, true);
    }

    public static e c(b bVar, boolean z4) {
        int oldListSize = bVar.getOldListSize();
        int newListSize = bVar.getNewListSize();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C0128h(0, oldListSize, 0, newListSize));
        int i5 = ((((oldListSize + newListSize) + 1) / 2) * 2) + 1;
        c cVar = new c(i5);
        c cVar2 = new c(i5);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            C0128h c0128h = (C0128h) arrayList2.remove(arrayList2.size() - 1);
            i iVarE = e(c0128h, bVar, cVar, cVar2);
            if (iVarE != null) {
                if (iVarE.a() > 0) {
                    arrayList.add(iVarE.d());
                }
                C0128h c0128h2 = arrayList3.isEmpty() ? new C0128h() : (C0128h) arrayList3.remove(arrayList3.size() - 1);
                c0128h2.f12369a = c0128h.f12369a;
                c0128h2.f12371c = c0128h.f12371c;
                c0128h2.f12370b = iVarE.f12373a;
                c0128h2.f12372d = iVarE.f12374b;
                arrayList2.add(c0128h2);
                c0128h.f12370b = c0128h.f12370b;
                c0128h.f12372d = c0128h.f12372d;
                c0128h.f12369a = iVarE.f12375c;
                c0128h.f12371c = iVarE.f12376d;
                arrayList2.add(c0128h);
            } else {
                arrayList3.add(c0128h);
            }
        }
        Collections.sort(arrayList, f12353a);
        return new e(bVar, arrayList, cVar.a(), cVar2.a(), z4);
    }

    private static i d(C0128h c0128h, b bVar, c cVar, c cVar2, int i5) {
        int iB;
        int i6;
        int i7;
        boolean z4 = Math.abs(c0128h.b() - c0128h.a()) % 2 == 1;
        int iB2 = c0128h.b() - c0128h.a();
        int i8 = -i5;
        for (int i9 = i8; i9 <= i5; i9 += 2) {
            if (i9 == i8 || (i9 != i5 && cVar.b(i9 + 1) > cVar.b(i9 - 1))) {
                iB = cVar.b(i9 + 1);
                i6 = iB;
            } else {
                iB = cVar.b(i9 - 1);
                i6 = iB + 1;
            }
            int i10 = (c0128h.f12371c + (i6 - c0128h.f12369a)) - i9;
            int i11 = (i5 == 0 || i6 != iB) ? i10 : i10 - 1;
            while (i6 < c0128h.f12370b && i10 < c0128h.f12372d && bVar.areItemsTheSame(i6, i10)) {
                i6++;
                i10++;
            }
            cVar.c(i9, i6);
            if (z4 && (i7 = iB2 - i9) >= i8 + 1 && i7 <= i5 - 1 && cVar2.b(i7) <= i6) {
                i iVar = new i();
                iVar.f12373a = iB;
                iVar.f12374b = i11;
                iVar.f12375c = i6;
                iVar.f12376d = i10;
                iVar.f12377e = false;
                return iVar;
            }
        }
        return null;
    }

    private static i e(C0128h c0128h, b bVar, c cVar, c cVar2) {
        if (c0128h.b() >= 1 && c0128h.a() >= 1) {
            int iB = ((c0128h.b() + c0128h.a()) + 1) / 2;
            cVar.c(1, c0128h.f12369a);
            cVar2.c(1, c0128h.f12370b);
            for (int i5 = 0; i5 < iB; i5++) {
                i iVarD = d(c0128h, bVar, cVar, cVar2, i5);
                if (iVarD != null) {
                    return iVarD;
                }
                i iVarA = a(c0128h, bVar, cVar, cVar2, i5);
                if (iVarA != null) {
                    return iVarA;
                }
            }
        }
        return null;
    }
}
