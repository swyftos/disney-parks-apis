package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AdapterHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2393a implements s.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p146l0.e<b> f21606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<b> f21607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<b> f21608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final InterfaceC0241a f21609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Runnable f21610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f21611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final s f21612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f21613h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdapterHelper.java */
    interface InterfaceC0241a {
        void a(int i10, int i11);

        void b(b bVar);

        void c(b bVar);

        void d(int i10, int i11);

        void e(int i10, int i11, Object obj);

        RecyclerView.F f(int i10);

        void g(int i10, int i11);

        void h(int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$b */
    /* JADX INFO: compiled from: AdapterHelper.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f21616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f21617d;

        b(int i10, int i11, int i12, Object obj) {
            this.f21614a = i10;
            this.f21615b = i11;
            this.f21617d = i12;
            this.f21616c = obj;
        }

        String a() {
            int i10 = this.f21614a;
            if (i10 == 1) {
                return "add";
            }
            if (i10 == 2) {
                return "rm";
            }
            if (i10 != 4) {
                return i10 != 8 ? "??" : "mv";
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
            int i10 = this.f21614a;
            if (i10 != bVar.f21614a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f21617d - this.f21615b) == 1 && this.f21617d == bVar.f21615b && this.f21615b == bVar.f21617d) {
                return true;
            }
            if (this.f21617d != bVar.f21617d || this.f21615b != bVar.f21615b) {
                return false;
            }
            Object obj2 = this.f21616c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f21616c)) {
                    return false;
                }
            } else if (bVar.f21616c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f21614a * 31) + this.f21615b) * 31) + this.f21617d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f21615b + "c:" + this.f21617d + ",p:" + this.f21616c + "]";
        }
    }

    C2393a(InterfaceC0241a interfaceC0241a) {
        this(interfaceC0241a, false);
    }

    private void c(b bVar) {
        v(bVar);
    }

    private void d(b bVar) {
        v(bVar);
    }

    private void f(b bVar) {
        boolean z10;
        byte b10;
        int i10 = bVar.f21615b;
        int i11 = bVar.f21617d + i10;
        byte b11 = -1;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f21609d.f(i12) != null || h(i12)) {
                if (b11 == 0) {
                    k(a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 1;
            } else {
                if (b11 == 1) {
                    v(a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            b11 = b10;
        }
        if (i13 != bVar.f21617d) {
            b(bVar);
            bVar = a(2, i10, i13, null);
        }
        if (b11 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private void g(b bVar) {
        int i10 = bVar.f21615b;
        int i11 = bVar.f21617d + i10;
        int i12 = 0;
        byte b10 = -1;
        int i13 = i10;
        while (i10 < i11) {
            if (this.f21609d.f(i10) != null || h(i10)) {
                if (b10 == 0) {
                    k(a(4, i13, i12, bVar.f21616c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 1;
            } else {
                if (b10 == 1) {
                    v(a(4, i13, i12, bVar.f21616c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 0;
            }
            i12++;
            i10++;
        }
        if (i12 != bVar.f21617d) {
            Object obj = bVar.f21616c;
            b(bVar);
            bVar = a(4, i13, i12, obj);
        }
        if (b10 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private boolean h(int i10) {
        int size = this.f21608c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f21608c.get(i11);
            int i12 = bVar.f21614a;
            if (i12 == 8) {
                if (n(bVar.f21617d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f21615b;
                int i14 = bVar.f21617d + i13;
                while (i13 < i14) {
                    if (n(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i10;
        int i11 = bVar.f21614a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iZ = z(bVar.f21615b, i11);
        int i12 = bVar.f21615b;
        int i13 = bVar.f21614a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f21617d; i15++) {
            int iZ2 = z(bVar.f21615b + (i10 * i15), bVar.f21614a);
            int i16 = bVar.f21614a;
            if (i16 == 2 ? iZ2 != iZ : !(i16 == 4 && iZ2 == iZ + 1)) {
                b bVarA = a(i16, iZ, i14, bVar.f21616c);
                l(bVarA, i12);
                b(bVarA);
                if (bVar.f21614a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                iZ = iZ2;
            } else {
                i14++;
            }
        }
        Object obj = bVar.f21616c;
        b(bVar);
        if (i14 > 0) {
            b bVarA2 = a(bVar.f21614a, iZ, i14, obj);
            l(bVarA2, i12);
            b(bVarA2);
        }
    }

    private void v(b bVar) {
        this.f21608c.add(bVar);
        int i10 = bVar.f21614a;
        if (i10 == 1) {
            this.f21609d.g(bVar.f21615b, bVar.f21617d);
            return;
        }
        if (i10 == 2) {
            this.f21609d.d(bVar.f21615b, bVar.f21617d);
            return;
        }
        if (i10 == 4) {
            this.f21609d.e(bVar.f21615b, bVar.f21617d, bVar.f21616c);
        } else {
            if (i10 == 8) {
                this.f21609d.a(bVar.f21615b, bVar.f21617d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int z(int i10, int i11) {
        int i12;
        int i13;
        for (int size = this.f21608c.size() - 1; size >= 0; size--) {
            b bVar = this.f21608c.get(size);
            int i14 = bVar.f21614a;
            if (i14 == 8) {
                int i15 = bVar.f21615b;
                int i16 = bVar.f21617d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            bVar.f21615b = i15 + 1;
                            bVar.f21617d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f21615b = i15 - 1;
                            bVar.f21617d = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        bVar.f21617d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f21617d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        bVar.f21615b = i15 + 1;
                    } else if (i11 == 2) {
                        bVar.f21615b = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = bVar.f21615b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= bVar.f21617d;
                    } else if (i14 == 2) {
                        i10 += bVar.f21617d;
                    }
                } else if (i11 == 1) {
                    bVar.f21615b = i17 + 1;
                } else if (i11 == 2) {
                    bVar.f21615b = i17 - 1;
                }
            }
        }
        for (int size2 = this.f21608c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f21608c.get(size2);
            if (bVar2.f21614a == 8) {
                int i18 = bVar2.f21617d;
                if (i18 == bVar2.f21615b || i18 < 0) {
                    this.f21608c.remove(size2);
                    b(bVar2);
                }
            } else if (bVar2.f21617d <= 0) {
                this.f21608c.remove(size2);
                b(bVar2);
            }
        }
        return i10;
    }

    @Override // androidx.recyclerview.widget.s.a
    public b a(int i10, int i11, int i12, Object obj) {
        b bVarB = this.f21606a.b();
        if (bVarB == null) {
            return new b(i10, i11, i12, obj);
        }
        bVarB.f21614a = i10;
        bVarB.f21615b = i11;
        bVarB.f21617d = i12;
        bVarB.f21616c = obj;
        return bVarB;
    }

    @Override // androidx.recyclerview.widget.s.a
    public void b(b bVar) {
        if (this.f21611f) {
            return;
        }
        bVar.f21616c = null;
        this.f21606a.a(bVar);
    }

    public int e(int i10) {
        int size = this.f21607b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f21607b.get(i11);
            int i12 = bVar.f21614a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f21615b;
                    if (i13 <= i10) {
                        int i14 = bVar.f21617d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f21615b;
                    if (i15 == i10) {
                        i10 = bVar.f21617d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f21617d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f21615b <= i10) {
                i10 += bVar.f21617d;
            }
        }
        return i10;
    }

    void i() {
        int size = this.f21608c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f21609d.c(this.f21608c.get(i10));
        }
        x(this.f21608c);
        this.f21613h = 0;
    }

    void j() {
        i();
        int size = this.f21607b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f21607b.get(i10);
            int i11 = bVar.f21614a;
            if (i11 == 1) {
                this.f21609d.c(bVar);
                this.f21609d.g(bVar.f21615b, bVar.f21617d);
            } else if (i11 == 2) {
                this.f21609d.c(bVar);
                this.f21609d.h(bVar.f21615b, bVar.f21617d);
            } else if (i11 == 4) {
                this.f21609d.c(bVar);
                this.f21609d.e(bVar.f21615b, bVar.f21617d, bVar.f21616c);
            } else if (i11 == 8) {
                this.f21609d.c(bVar);
                this.f21609d.a(bVar.f21615b, bVar.f21617d);
            }
            Runnable runnable = this.f21610e;
            if (runnable != null) {
                runnable.run();
            }
        }
        x(this.f21607b);
        this.f21613h = 0;
    }

    void l(b bVar, int i10) {
        this.f21609d.b(bVar);
        int i11 = bVar.f21614a;
        if (i11 == 2) {
            this.f21609d.h(i10, bVar.f21617d);
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f21609d.e(i10, bVar.f21617d, bVar.f21616c);
        }
    }

    int m(int i10) {
        return n(i10, 0);
    }

    int n(int i10, int i11) {
        int size = this.f21608c.size();
        while (i11 < size) {
            b bVar = this.f21608c.get(i11);
            int i12 = bVar.f21614a;
            if (i12 == 8) {
                int i13 = bVar.f21615b;
                if (i13 == i10) {
                    i10 = bVar.f21617d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f21617d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f21615b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f21617d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f21617d;
                }
            }
            i11++;
        }
        return i10;
    }

    boolean o(int i10) {
        return (this.f21613h & i10) != 0;
    }

    boolean p() {
        return this.f21607b.size() > 0;
    }

    boolean q() {
        return (this.f21608c.isEmpty() || this.f21607b.isEmpty()) ? false : true;
    }

    boolean r(int i10, int i11, Object obj) {
        if (i11 < 1) {
            return false;
        }
        this.f21607b.add(a(4, i10, i11, obj));
        this.f21613h |= 4;
        return this.f21607b.size() == 1;
    }

    boolean s(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f21607b.add(a(1, i10, i11, null));
        this.f21613h |= 1;
        return this.f21607b.size() == 1;
    }

    boolean t(int i10, int i11, int i12) {
        if (i10 == i11) {
            return false;
        }
        if (i12 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f21607b.add(a(8, i10, i11, null));
        this.f21613h |= 8;
        return this.f21607b.size() == 1;
    }

    boolean u(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f21607b.add(a(2, i10, i11, null));
        this.f21613h |= 2;
        return this.f21607b.size() == 1;
    }

    void w() {
        this.f21612g.b(this.f21607b);
        int size = this.f21607b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = this.f21607b.get(i10);
            int i11 = bVar.f21614a;
            if (i11 == 1) {
                c(bVar);
            } else if (i11 == 2) {
                f(bVar);
            } else if (i11 == 4) {
                g(bVar);
            } else if (i11 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f21610e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f21607b.clear();
    }

    void x(List<b> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            b(list.get(i10));
        }
        list.clear();
    }

    void y() {
        x(this.f21607b);
        x(this.f21608c);
        this.f21613h = 0;
    }

    C2393a(InterfaceC0241a interfaceC0241a, boolean z10) {
        this.f21606a = new p146l0.f(30);
        this.f21607b = new ArrayList<>();
        this.f21608c = new ArrayList<>();
        this.f21613h = 0;
        this.f21609d = interfaceC0241a;
        this.f21611f = z10;
        this.f21612g = new s(this);
    }
}
