package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdapterHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0920a implements s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p062m0.e<b> f12254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<b> f12255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<b> f12256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final InterfaceC0125a f12257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Runnable f12258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f12259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final s f12260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f12261h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdapterHelper.java */
    interface InterfaceC0125a {
        void a(int i5, int i6);

        void b(b bVar);

        void c(b bVar);

        void d(int i5, int i6);

        void e(int i5, int i6, Object obj);

        RecyclerView.F f(int i5);

        void g(int i5, int i6);

        void h(int i5, int i6);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$b */
    /* JADX INFO: compiled from: AdapterHelper.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12262a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12263b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f12264c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12265d;

        b(int i5, int i6, int i7, Object obj) {
            this.f12262a = i5;
            this.f12263b = i6;
            this.f12265d = i7;
            this.f12264c = obj;
        }

        String a() {
            int i5 = this.f12262a;
            if (i5 == 1) {
                return "add";
            }
            if (i5 == 2) {
                return "rm";
            }
            if (i5 != 4) {
                return i5 != 8 ? "??" : "mv";
            }
            return "up";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i5 = this.f12262a;
            if (i5 != bVar.f12262a) {
                return false;
            }
            if (i5 == 8 && Math.abs(this.f12265d - this.f12263b) == 1 && this.f12265d == bVar.f12263b && this.f12263b == bVar.f12265d) {
                return true;
            }
            if (this.f12265d != bVar.f12265d || this.f12263b != bVar.f12263b) {
                return false;
            }
            Object obj2 = this.f12264c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f12264c)) {
                    return false;
                }
            } else if (bVar.f12264c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f12262a * 31) + this.f12263b) * 31) + this.f12265d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f12263b + "c:" + this.f12265d + ",p:" + this.f12264c + "]";
        }
    }

    C0920a(InterfaceC0125a interfaceC0125a) {
        this(interfaceC0125a, false);
    }

    private void c(b bVar) {
        v(bVar);
    }

    private void d(b bVar) {
        v(bVar);
    }

    private void f(b bVar) {
        boolean z4;
        byte b5;
        int i5 = bVar.f12263b;
        int i6 = bVar.f12265d + i5;
        byte b6 = -1;
        int i7 = i5;
        int i8 = 0;
        while (i7 < i6) {
            if (this.f12257d.f(i7) != null || h(i7)) {
                if (b6 == 0) {
                    k(a(2, i5, i8, null));
                    z4 = true;
                } else {
                    z4 = false;
                }
                b5 = 1;
            } else {
                if (b6 == 1) {
                    v(a(2, i5, i8, null));
                    z4 = true;
                } else {
                    z4 = false;
                }
                b5 = 0;
            }
            if (z4) {
                i7 -= i8;
                i6 -= i8;
                i8 = 1;
            } else {
                i8++;
            }
            i7++;
            b6 = b5;
        }
        if (i8 != bVar.f12265d) {
            b(bVar);
            bVar = a(2, i5, i8, null);
        }
        if (b6 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private void g(b bVar) {
        int i5 = bVar.f12263b;
        int i6 = bVar.f12265d + i5;
        int i7 = 0;
        byte b5 = -1;
        int i8 = i5;
        while (i5 < i6) {
            if (this.f12257d.f(i5) != null || h(i5)) {
                if (b5 == 0) {
                    k(a(4, i8, i7, bVar.f12264c));
                    i8 = i5;
                    i7 = 0;
                }
                b5 = 1;
            } else {
                if (b5 == 1) {
                    v(a(4, i8, i7, bVar.f12264c));
                    i8 = i5;
                    i7 = 0;
                }
                b5 = 0;
            }
            i7++;
            i5++;
        }
        if (i7 != bVar.f12265d) {
            Object obj = bVar.f12264c;
            b(bVar);
            bVar = a(4, i8, i7, obj);
        }
        if (b5 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private boolean h(int i5) {
        int size = this.f12256c.size();
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = this.f12256c.get(i6);
            int i7 = bVar.f12262a;
            if (i7 == 8) {
                if (n(bVar.f12265d, i6 + 1) == i5) {
                    return true;
                }
            } else if (i7 == 1) {
                int i8 = bVar.f12263b;
                int i9 = bVar.f12265d + i8;
                while (i8 < i9) {
                    if (n(i8, i6 + 1) == i5) {
                        return true;
                    }
                    i8++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i5;
        int i6 = bVar.f12262a;
        if (i6 == 1 || i6 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iZ = z(bVar.f12263b, i6);
        int i7 = bVar.f12263b;
        int i8 = bVar.f12262a;
        if (i8 == 2) {
            i5 = 0;
        } else {
            if (i8 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i5 = 1;
        }
        int i9 = 1;
        for (int i10 = 1; i10 < bVar.f12265d; i10++) {
            int iZ2 = z(bVar.f12263b + (i5 * i10), bVar.f12262a);
            int i11 = bVar.f12262a;
            if (i11 == 2 ? iZ2 != iZ : !(i11 == 4 && iZ2 == iZ + 1)) {
                b bVarA = a(i11, iZ, i9, bVar.f12264c);
                l(bVarA, i7);
                b(bVarA);
                if (bVar.f12262a == 4) {
                    i7 += i9;
                }
                i9 = 1;
                iZ = iZ2;
            } else {
                i9++;
            }
        }
        Object obj = bVar.f12264c;
        b(bVar);
        if (i9 > 0) {
            b bVarA2 = a(bVar.f12262a, iZ, i9, obj);
            l(bVarA2, i7);
            b(bVarA2);
        }
    }

    private void v(b bVar) {
        this.f12256c.add(bVar);
        int i5 = bVar.f12262a;
        if (i5 == 1) {
            this.f12257d.g(bVar.f12263b, bVar.f12265d);
            return;
        }
        if (i5 == 2) {
            this.f12257d.d(bVar.f12263b, bVar.f12265d);
            return;
        }
        if (i5 == 4) {
            this.f12257d.e(bVar.f12263b, bVar.f12265d, bVar.f12264c);
        } else {
            if (i5 == 8) {
                this.f12257d.a(bVar.f12263b, bVar.f12265d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int z(int i5, int i6) {
        int i7;
        int i8;
        for (int size = this.f12256c.size() - 1; size >= 0; size--) {
            b bVar = this.f12256c.get(size);
            int i9 = bVar.f12262a;
            if (i9 == 8) {
                int i10 = bVar.f12263b;
                int i11 = bVar.f12265d;
                if (i10 < i11) {
                    i8 = i10;
                    i7 = i11;
                } else {
                    i7 = i10;
                    i8 = i11;
                }
                if (i5 < i8 || i5 > i7) {
                    if (i5 < i10) {
                        if (i6 == 1) {
                            bVar.f12263b = i10 + 1;
                            bVar.f12265d = i11 + 1;
                        } else if (i6 == 2) {
                            bVar.f12263b = i10 - 1;
                            bVar.f12265d = i11 - 1;
                        }
                    }
                } else if (i8 == i10) {
                    if (i6 == 1) {
                        bVar.f12265d = i11 + 1;
                    } else if (i6 == 2) {
                        bVar.f12265d = i11 - 1;
                    }
                    i5++;
                } else {
                    if (i6 == 1) {
                        bVar.f12263b = i10 + 1;
                    } else if (i6 == 2) {
                        bVar.f12263b = i10 - 1;
                    }
                    i5--;
                }
            } else {
                int i12 = bVar.f12263b;
                if (i12 <= i5) {
                    if (i9 == 1) {
                        i5 -= bVar.f12265d;
                    } else if (i9 == 2) {
                        i5 += bVar.f12265d;
                    }
                } else if (i6 == 1) {
                    bVar.f12263b = i12 + 1;
                } else if (i6 == 2) {
                    bVar.f12263b = i12 - 1;
                }
            }
        }
        for (int size2 = this.f12256c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f12256c.get(size2);
            if (bVar2.f12262a == 8) {
                int i13 = bVar2.f12265d;
                if (i13 == bVar2.f12263b || i13 < 0) {
                    this.f12256c.remove(size2);
                    b(bVar2);
                }
            } else if (bVar2.f12265d <= 0) {
                this.f12256c.remove(size2);
                b(bVar2);
            }
        }
        return i5;
    }

    @Override // androidx.recyclerview.widget.s.a
    public b a(int i5, int i6, int i7, Object obj) {
        b bVarB = this.f12254a.b();
        if (bVarB == null) {
            return new b(i5, i6, i7, obj);
        }
        bVarB.f12262a = i5;
        bVarB.f12263b = i6;
        bVarB.f12265d = i7;
        bVarB.f12264c = obj;
        return bVarB;
    }

    @Override // androidx.recyclerview.widget.s.a
    public void b(b bVar) {
        if (this.f12259f) {
            return;
        }
        bVar.f12264c = null;
        this.f12254a.a(bVar);
    }

    public int e(int i5) {
        int size = this.f12255b.size();
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = this.f12255b.get(i6);
            int i7 = bVar.f12262a;
            if (i7 != 1) {
                if (i7 == 2) {
                    int i8 = bVar.f12263b;
                    if (i8 <= i5) {
                        int i9 = bVar.f12265d;
                        if (i8 + i9 > i5) {
                            return -1;
                        }
                        i5 -= i9;
                    } else {
                        continue;
                    }
                } else if (i7 == 8) {
                    int i10 = bVar.f12263b;
                    if (i10 == i5) {
                        i5 = bVar.f12265d;
                    } else {
                        if (i10 < i5) {
                            i5--;
                        }
                        if (bVar.f12265d <= i5) {
                            i5++;
                        }
                    }
                }
            } else if (bVar.f12263b <= i5) {
                i5 += bVar.f12265d;
            }
        }
        return i5;
    }

    void i() {
        int size = this.f12256c.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f12257d.c(this.f12256c.get(i5));
        }
        x(this.f12256c);
        this.f12261h = 0;
    }

    void j() {
        i();
        int size = this.f12255b.size();
        for (int i5 = 0; i5 < size; i5++) {
            b bVar = this.f12255b.get(i5);
            int i6 = bVar.f12262a;
            if (i6 == 1) {
                this.f12257d.c(bVar);
                this.f12257d.g(bVar.f12263b, bVar.f12265d);
            } else if (i6 == 2) {
                this.f12257d.c(bVar);
                this.f12257d.h(bVar.f12263b, bVar.f12265d);
            } else if (i6 == 4) {
                this.f12257d.c(bVar);
                this.f12257d.e(bVar.f12263b, bVar.f12265d, bVar.f12264c);
            } else if (i6 == 8) {
                this.f12257d.c(bVar);
                this.f12257d.a(bVar.f12263b, bVar.f12265d);
            }
            Runnable runnable = this.f12258e;
            if (runnable != null) {
                runnable.run();
            }
        }
        x(this.f12255b);
        this.f12261h = 0;
    }

    void l(b bVar, int i5) {
        this.f12257d.b(bVar);
        int i6 = bVar.f12262a;
        if (i6 == 2) {
            this.f12257d.h(i5, bVar.f12265d);
        } else {
            if (i6 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f12257d.e(i5, bVar.f12265d, bVar.f12264c);
        }
    }

    int m(int i5) {
        return n(i5, 0);
    }

    int n(int i5, int i6) {
        int size = this.f12256c.size();
        while (i6 < size) {
            b bVar = this.f12256c.get(i6);
            int i7 = bVar.f12262a;
            if (i7 == 8) {
                int i8 = bVar.f12263b;
                if (i8 == i5) {
                    i5 = bVar.f12265d;
                } else {
                    if (i8 < i5) {
                        i5--;
                    }
                    if (bVar.f12265d <= i5) {
                        i5++;
                    }
                }
            } else {
                int i9 = bVar.f12263b;
                if (i9 > i5) {
                    continue;
                } else if (i7 == 2) {
                    int i10 = bVar.f12265d;
                    if (i5 < i9 + i10) {
                        return -1;
                    }
                    i5 -= i10;
                } else if (i7 == 1) {
                    i5 += bVar.f12265d;
                }
            }
            i6++;
        }
        return i5;
    }

    boolean o(int i5) {
        return (this.f12261h & i5) != 0;
    }

    boolean p() {
        return this.f12255b.size() > 0;
    }

    boolean q() {
        return (this.f12256c.isEmpty() || this.f12255b.isEmpty()) ? false : true;
    }

    boolean r(int i5, int i6, Object obj) {
        if (i6 < 1) {
            return false;
        }
        this.f12255b.add(a(4, i5, i6, obj));
        this.f12261h |= 4;
        return this.f12255b.size() == 1;
    }

    boolean s(int i5, int i6) {
        if (i6 < 1) {
            return false;
        }
        this.f12255b.add(a(1, i5, i6, null));
        this.f12261h |= 1;
        return this.f12255b.size() == 1;
    }

    boolean t(int i5, int i6, int i7) {
        if (i5 == i6) {
            return false;
        }
        if (i7 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f12255b.add(a(8, i5, i6, null));
        this.f12261h |= 8;
        return this.f12255b.size() == 1;
    }

    boolean u(int i5, int i6) {
        if (i6 < 1) {
            return false;
        }
        this.f12255b.add(a(2, i5, i6, null));
        this.f12261h |= 2;
        return this.f12255b.size() == 1;
    }

    void w() {
        this.f12260g.b(this.f12255b);
        int size = this.f12255b.size();
        for (int i5 = 0; i5 < size; i5++) {
            b bVar = this.f12255b.get(i5);
            int i6 = bVar.f12262a;
            if (i6 == 1) {
                c(bVar);
            } else if (i6 == 2) {
                f(bVar);
            } else if (i6 == 4) {
                g(bVar);
            } else if (i6 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f12258e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f12255b.clear();
    }

    void x(List<b> list) {
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            b(list.get(i5));
        }
        list.clear();
    }

    void y() {
        x(this.f12255b);
        x(this.f12256c);
        this.f12261h = 0;
    }

    C0920a(InterfaceC0125a interfaceC0125a, boolean z4) {
        this.f12254a = new p062m0.f(30);
        this.f12255b = new ArrayList<>();
        this.f12256c = new ArrayList<>();
        this.f12261h = 0;
        this.f12257d = interfaceC0125a;
        this.f12259f = z4;
        this.f12260g = new s(this);
    }
}
