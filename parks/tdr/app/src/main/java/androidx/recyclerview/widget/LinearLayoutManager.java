package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class LinearLayoutManager extends RecyclerView.p implements l.h, RecyclerView.A.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f11963A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    int f11964B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f11965C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    d f11966D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final a f11967E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final b f11968F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f11969G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int[] f11970H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f11971s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f11972t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    t f11973u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f11974v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f11975w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f11976x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f11977y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f11978z;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        t f11979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f11980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f11981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11982d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f11983e;

        a() {
            e();
        }

        void a() {
            this.f11981c = this.f11982d ? this.f11979a.i() : this.f11979a.m();
        }

        public void b(View view, int i5) {
            if (this.f11982d) {
                this.f11981c = this.f11979a.d(view) + this.f11979a.o();
            } else {
                this.f11981c = this.f11979a.g(view);
            }
            this.f11980b = i5;
        }

        public void c(View view, int i5) {
            int iO = this.f11979a.o();
            if (iO >= 0) {
                b(view, i5);
                return;
            }
            this.f11980b = i5;
            if (this.f11982d) {
                int i6 = (this.f11979a.i() - iO) - this.f11979a.d(view);
                this.f11981c = this.f11979a.i() - i6;
                if (i6 > 0) {
                    int iE = this.f11981c - this.f11979a.e(view);
                    int iM = this.f11979a.m();
                    int iMin = iE - (iM + Math.min(this.f11979a.g(view) - iM, 0));
                    if (iMin < 0) {
                        this.f11981c += Math.min(i6, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG = this.f11979a.g(view);
            int iM2 = iG - this.f11979a.m();
            this.f11981c = iG;
            if (iM2 > 0) {
                int i7 = (this.f11979a.i() - Math.min(0, (this.f11979a.i() - iO) - this.f11979a.d(view))) - (iG + this.f11979a.e(view));
                if (i7 < 0) {
                    this.f11981c -= Math.min(iM2, -i7);
                }
            }
        }

        boolean d(View view, RecyclerView.B b5) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return !qVar.c() && qVar.a() >= 0 && qVar.a() < b5.b();
        }

        void e() {
            this.f11980b = -1;
            this.f11981c = Integer.MIN_VALUE;
            this.f11982d = false;
            this.f11983e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f11980b + ", mCoordinate=" + this.f11981c + ", mLayoutFromEnd=" + this.f11982d + ", mValid=" + this.f11983e + '}';
        }
    }

    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f11985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f11986c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f11987d;

        protected b() {
        }

        void a() {
            this.f11984a = 0;
            this.f11985b = false;
            this.f11986c = false;
            this.f11987d = false;
        }
    }

    static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f11989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f11990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f11991d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f11992e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f11993f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f11994g;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f11998k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f12000m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f11988a = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f11995h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f11996i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f11997j = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List<RecyclerView.F> f11999l = null;

        c() {
        }

        private View e() {
            int size = this.f11999l.size();
            for (int i5 = 0; i5 < size; i5++) {
                View view = this.f11999l.get(i5).itemView;
                RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
                if (!qVar.c() && this.f11991d == qVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View viewF = f(view);
            if (viewF == null) {
                this.f11991d = -1;
            } else {
                this.f11991d = ((RecyclerView.q) viewF.getLayoutParams()).a();
            }
        }

        boolean c(RecyclerView.B b5) {
            int i5 = this.f11991d;
            return i5 >= 0 && i5 < b5.b();
        }

        View d(RecyclerView.w wVar) {
            if (this.f11999l != null) {
                return e();
            }
            View viewO = wVar.o(this.f11991d);
            this.f11991d += this.f11992e;
            return viewO;
        }

        public View f(View view) {
            int iA;
            int size = this.f11999l.size();
            View view2 = null;
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < size; i6++) {
                View view3 = this.f11999l.get(i6).itemView;
                RecyclerView.q qVar = (RecyclerView.q) view3.getLayoutParams();
                if (view3 != view && !qVar.c() && (iA = (qVar.a() - this.f11991d) * this.f11992e) >= 0 && iA < i5) {
                    if (iA == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i5 = iA;
                }
            }
            return view2;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f12003c;

        class a implements Parcelable.Creator<d> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i5) {
                return new d[i5];
            }
        }

        public d() {
        }

        boolean a() {
            return this.f12001a >= 0;
        }

        void b() {
            this.f12001a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeInt(this.f12001a);
            parcel.writeInt(this.f12002b);
            parcel.writeInt(this.f12003c ? 1 : 0);
        }

        d(Parcel parcel) {
            this.f12001a = parcel.readInt();
            this.f12002b = parcel.readInt();
            this.f12003c = parcel.readInt() == 1;
        }

        @SuppressLint({"UnknownNullness"})
        public d(d dVar) {
            this.f12001a = dVar.f12001a;
            this.f12002b = dVar.f12002b;
            this.f12003c = dVar.f12003c;
        }
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context) {
        this(context, 1, false);
    }

    private void A2(RecyclerView.w wVar, RecyclerView.B b5, int i5, int i6) {
        if (!b5.g() || U() == 0 || b5.e() || !U1()) {
            return;
        }
        List<RecyclerView.F> listK = wVar.k();
        int size = listK.size();
        int iO0 = o0(T(0));
        int iE = 0;
        int iE2 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView.F f5 = listK.get(i7);
            if (!f5.isRemoved()) {
                if ((f5.getLayoutPosition() < iO0) != this.f11976x) {
                    iE += this.f11973u.e(f5.itemView);
                } else {
                    iE2 += this.f11973u.e(f5.itemView);
                }
            }
        }
        this.f11972t.f11999l = listK;
        if (iE > 0) {
            T2(o0(u2()), i5);
            c cVar = this.f11972t;
            cVar.f11995h = iE;
            cVar.f11990c = 0;
            cVar.a();
            d2(wVar, this.f11972t, b5, false);
        }
        if (iE2 > 0) {
            R2(o0(t2()), i6);
            c cVar2 = this.f11972t;
            cVar2.f11995h = iE2;
            cVar2.f11990c = 0;
            cVar2.a();
            d2(wVar, this.f11972t, b5, false);
        }
        this.f11972t.f11999l = null;
    }

    private void C2(RecyclerView.w wVar, c cVar) {
        if (!cVar.f11988a || cVar.f12000m) {
            return;
        }
        int i5 = cVar.f11994g;
        int i6 = cVar.f11996i;
        if (cVar.f11993f == -1) {
            E2(wVar, i5, i6);
        } else {
            F2(wVar, i5, i6);
        }
    }

    private void D2(RecyclerView.w wVar, int i5, int i6) {
        if (i5 == i6) {
            return;
        }
        if (i6 <= i5) {
            while (i5 > i6) {
                w1(i5, wVar);
                i5--;
            }
        } else {
            for (int i7 = i6 - 1; i7 >= i5; i7--) {
                w1(i7, wVar);
            }
        }
    }

    private void E2(RecyclerView.w wVar, int i5, int i6) {
        int iU = U();
        if (i5 < 0) {
            return;
        }
        int iH = (this.f11973u.h() - i5) + i6;
        if (this.f11976x) {
            for (int i7 = 0; i7 < iU; i7++) {
                View viewT = T(i7);
                if (this.f11973u.g(viewT) < iH || this.f11973u.q(viewT) < iH) {
                    D2(wVar, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = iU - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View viewT2 = T(i9);
            if (this.f11973u.g(viewT2) < iH || this.f11973u.q(viewT2) < iH) {
                D2(wVar, i8, i9);
                return;
            }
        }
    }

    private void F2(RecyclerView.w wVar, int i5, int i6) {
        if (i5 < 0) {
            return;
        }
        int i7 = i5 - i6;
        int iU = U();
        if (!this.f11976x) {
            for (int i8 = 0; i8 < iU; i8++) {
                View viewT = T(i8);
                if (this.f11973u.d(viewT) > i7 || this.f11973u.p(viewT) > i7) {
                    D2(wVar, 0, i8);
                    return;
                }
            }
            return;
        }
        int i9 = iU - 1;
        for (int i10 = i9; i10 >= 0; i10--) {
            View viewT2 = T(i10);
            if (this.f11973u.d(viewT2) > i7 || this.f11973u.p(viewT2) > i7) {
                D2(wVar, i9, i10);
                return;
            }
        }
    }

    private void H2() {
        if (this.f11971s == 1 || !x2()) {
            this.f11976x = this.f11975w;
        } else {
            this.f11976x = !this.f11975w;
        }
    }

    private boolean N2(RecyclerView.w wVar, RecyclerView.B b5, a aVar) {
        View viewQ2;
        boolean z4 = false;
        if (U() == 0) {
            return false;
        }
        View viewG0 = g0();
        if (viewG0 != null && aVar.d(viewG0, b5)) {
            aVar.c(viewG0, o0(viewG0));
            return true;
        }
        boolean z5 = this.f11974v;
        boolean z6 = this.f11977y;
        if (z5 != z6 || (viewQ2 = q2(wVar, b5, aVar.f11982d, z6)) == null) {
            return false;
        }
        aVar.b(viewQ2, o0(viewQ2));
        if (!b5.e() && U1()) {
            int iG = this.f11973u.g(viewQ2);
            int iD = this.f11973u.d(viewQ2);
            int iM = this.f11973u.m();
            int i5 = this.f11973u.i();
            boolean z7 = iD <= iM && iG < iM;
            if (iG >= i5 && iD > i5) {
                z4 = true;
            }
            if (z7 || z4) {
                if (aVar.f11982d) {
                    iM = i5;
                }
                aVar.f11981c = iM;
            }
        }
        return true;
    }

    private boolean O2(RecyclerView.B b5, a aVar) {
        int i5;
        if (!b5.e() && (i5 = this.f11963A) != -1) {
            if (i5 >= 0 && i5 < b5.b()) {
                aVar.f11980b = this.f11963A;
                d dVar = this.f11966D;
                if (dVar != null && dVar.a()) {
                    boolean z4 = this.f11966D.f12003c;
                    aVar.f11982d = z4;
                    if (z4) {
                        aVar.f11981c = this.f11973u.i() - this.f11966D.f12002b;
                    } else {
                        aVar.f11981c = this.f11973u.m() + this.f11966D.f12002b;
                    }
                    return true;
                }
                if (this.f11964B != Integer.MIN_VALUE) {
                    boolean z5 = this.f11976x;
                    aVar.f11982d = z5;
                    if (z5) {
                        aVar.f11981c = this.f11973u.i() - this.f11964B;
                    } else {
                        aVar.f11981c = this.f11973u.m() + this.f11964B;
                    }
                    return true;
                }
                View viewN = N(this.f11963A);
                if (viewN == null) {
                    if (U() > 0) {
                        aVar.f11982d = (this.f11963A < o0(T(0))) == this.f11976x;
                    }
                    aVar.a();
                } else {
                    if (this.f11973u.e(viewN) > this.f11973u.n()) {
                        aVar.a();
                        return true;
                    }
                    if (this.f11973u.g(viewN) - this.f11973u.m() < 0) {
                        aVar.f11981c = this.f11973u.m();
                        aVar.f11982d = false;
                        return true;
                    }
                    if (this.f11973u.i() - this.f11973u.d(viewN) < 0) {
                        aVar.f11981c = this.f11973u.i();
                        aVar.f11982d = true;
                        return true;
                    }
                    aVar.f11981c = aVar.f11982d ? this.f11973u.d(viewN) + this.f11973u.o() : this.f11973u.g(viewN);
                }
                return true;
            }
            this.f11963A = -1;
            this.f11964B = Integer.MIN_VALUE;
        }
        return false;
    }

    private void P2(RecyclerView.w wVar, RecyclerView.B b5, a aVar) {
        if (O2(b5, aVar) || N2(wVar, b5, aVar)) {
            return;
        }
        aVar.a();
        aVar.f11980b = this.f11977y ? b5.b() - 1 : 0;
    }

    private void Q2(int i5, int i6, boolean z4, RecyclerView.B b5) {
        int iM;
        this.f11972t.f12000m = G2();
        this.f11972t.f11993f = i5;
        int[] iArr = this.f11970H;
        iArr[0] = 0;
        iArr[1] = 0;
        V1(b5, iArr);
        int iMax = Math.max(0, this.f11970H[0]);
        int iMax2 = Math.max(0, this.f11970H[1]);
        boolean z5 = i5 == 1;
        c cVar = this.f11972t;
        int i7 = z5 ? iMax2 : iMax;
        cVar.f11995h = i7;
        if (!z5) {
            iMax = iMax2;
        }
        cVar.f11996i = iMax;
        if (z5) {
            cVar.f11995h = i7 + this.f11973u.j();
            View viewT2 = t2();
            c cVar2 = this.f11972t;
            cVar2.f11992e = this.f11976x ? -1 : 1;
            int iO0 = o0(viewT2);
            c cVar3 = this.f11972t;
            cVar2.f11991d = iO0 + cVar3.f11992e;
            cVar3.f11989b = this.f11973u.d(viewT2);
            iM = this.f11973u.d(viewT2) - this.f11973u.i();
        } else {
            View viewU2 = u2();
            this.f11972t.f11995h += this.f11973u.m();
            c cVar4 = this.f11972t;
            cVar4.f11992e = this.f11976x ? 1 : -1;
            int iO1 = o0(viewU2);
            c cVar5 = this.f11972t;
            cVar4.f11991d = iO1 + cVar5.f11992e;
            cVar5.f11989b = this.f11973u.g(viewU2);
            iM = (-this.f11973u.g(viewU2)) + this.f11973u.m();
        }
        c cVar6 = this.f11972t;
        cVar6.f11990c = i6;
        if (z4) {
            cVar6.f11990c = i6 - iM;
        }
        cVar6.f11994g = iM;
    }

    private void R2(int i5, int i6) {
        this.f11972t.f11990c = this.f11973u.i() - i6;
        c cVar = this.f11972t;
        cVar.f11992e = this.f11976x ? -1 : 1;
        cVar.f11991d = i5;
        cVar.f11993f = 1;
        cVar.f11989b = i6;
        cVar.f11994g = Integer.MIN_VALUE;
    }

    private void S2(a aVar) {
        R2(aVar.f11980b, aVar.f11981c);
    }

    private void T2(int i5, int i6) {
        this.f11972t.f11990c = i6 - this.f11973u.m();
        c cVar = this.f11972t;
        cVar.f11991d = i5;
        cVar.f11992e = this.f11976x ? 1 : -1;
        cVar.f11993f = -1;
        cVar.f11989b = i6;
        cVar.f11994g = Integer.MIN_VALUE;
    }

    private void U2(a aVar) {
        T2(aVar.f11980b, aVar.f11981c);
    }

    private int X1(RecyclerView.B b5) {
        if (U() == 0) {
            return 0;
        }
        c2();
        return w.a(b5, this.f11973u, h2(!this.f11978z, true), g2(!this.f11978z, true), this, this.f11978z);
    }

    private int Y1(RecyclerView.B b5) {
        if (U() == 0) {
            return 0;
        }
        c2();
        return w.b(b5, this.f11973u, h2(!this.f11978z, true), g2(!this.f11978z, true), this, this.f11978z, this.f11976x);
    }

    private int Z1(RecyclerView.B b5) {
        if (U() == 0) {
            return 0;
        }
        c2();
        return w.c(b5, this.f11973u, h2(!this.f11978z, true), g2(!this.f11978z, true), this, this.f11978z);
    }

    private View f2() {
        return m2(0, U());
    }

    private View k2() {
        return m2(U() - 1, -1);
    }

    private View o2() {
        return this.f11976x ? f2() : k2();
    }

    private View p2() {
        return this.f11976x ? k2() : f2();
    }

    private int r2(int i5, RecyclerView.w wVar, RecyclerView.B b5, boolean z4) {
        int i6;
        int i7 = this.f11973u.i() - i5;
        if (i7 <= 0) {
            return 0;
        }
        int i8 = -I2(-i7, wVar, b5);
        int i9 = i5 + i8;
        if (!z4 || (i6 = this.f11973u.i() - i9) <= 0) {
            return i8;
        }
        this.f11973u.r(i6);
        return i6 + i8;
    }

    private int s2(int i5, RecyclerView.w wVar, RecyclerView.B b5, boolean z4) {
        int iM;
        int iM2 = i5 - this.f11973u.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i6 = -I2(iM2, wVar, b5);
        int i7 = i5 + i6;
        if (!z4 || (iM = i7 - this.f11973u.m()) <= 0) {
            return i6;
        }
        this.f11973u.r(-iM);
        return i6 - iM;
    }

    private View t2() {
        return T(this.f11976x ? 0 : U() - 1);
    }

    private View u2() {
        return T(this.f11976x ? U() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void A(int i5, RecyclerView.p.c cVar) {
        boolean z4;
        int i6;
        d dVar = this.f11966D;
        if (dVar == null || !dVar.a()) {
            H2();
            z4 = this.f11976x;
            i6 = this.f11963A;
            if (i6 == -1) {
                i6 = z4 ? i5 - 1 : 0;
            }
        } else {
            d dVar2 = this.f11966D;
            z4 = dVar2.f12003c;
            i6 = dVar2.f12001a;
        }
        int i7 = z4 ? -1 : 1;
        for (int i8 = 0; i8 < this.f11969G && i6 >= 0 && i6 < i5; i8++) {
            cVar.a(i6, 0);
            i6 += i7;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int B(RecyclerView.B b5) {
        return X1(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int C(RecyclerView.B b5) {
        return Y1(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int D(RecyclerView.B b5) {
        return Z1(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int E(RecyclerView.B b5) {
        return X1(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int F(RecyclerView.B b5) {
        return Y1(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int F1(int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        if (this.f11971s == 1) {
            return 0;
        }
        return I2(i5, wVar, b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int G(RecyclerView.B b5) {
        return Z1(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G1(int i5) {
        this.f11963A = i5;
        this.f11964B = Integer.MIN_VALUE;
        d dVar = this.f11966D;
        if (dVar != null) {
            dVar.b();
        }
        C1();
    }

    boolean G2() {
        return this.f11973u.k() == 0 && this.f11973u.h() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int H1(int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        if (this.f11971s == 0) {
            return 0;
        }
        return I2(i5, wVar, b5);
    }

    int I2(int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        if (U() == 0 || i5 == 0) {
            return 0;
        }
        c2();
        this.f11972t.f11988a = true;
        int i6 = i5 > 0 ? 1 : -1;
        int iAbs = Math.abs(i5);
        Q2(i6, iAbs, true, b5);
        c cVar = this.f11972t;
        int iD2 = cVar.f11994g + d2(wVar, cVar, b5, false);
        if (iD2 < 0) {
            return 0;
        }
        if (iAbs > iD2) {
            i5 = i6 * iD2;
        }
        this.f11973u.r(-i5);
        this.f11972t.f11998k = i5;
        return i5;
    }

    public void J2(int i5, int i6) {
        this.f11963A = i5;
        this.f11964B = i6;
        d dVar = this.f11966D;
        if (dVar != null) {
            dVar.b();
        }
        C1();
    }

    public void K2(int i5) {
        if (i5 != 0 && i5 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i5);
        }
        r(null);
        if (i5 != this.f11971s || this.f11973u == null) {
            t tVarB = t.b(this, i5);
            this.f11973u = tVarB;
            this.f11967E.f11979a = tVarB;
            this.f11971s = i5;
            C1();
        }
    }

    public void L2(boolean z4) {
        r(null);
        if (z4 == this.f11975w) {
            return;
        }
        this.f11975w = z4;
        C1();
    }

    public void M2(boolean z4) {
        r(null);
        if (this.f11977y == z4) {
            return;
        }
        this.f11977y = z4;
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public View N(int i5) {
        int iU = U();
        if (iU == 0) {
            return null;
        }
        int iO0 = i5 - o0(T(0));
        if (iO0 >= 0 && iO0 < iU) {
            View viewT = T(iO0);
            if (o0(viewT) == i5) {
                return viewT;
            }
        }
        return super.N(i5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public RecyclerView.q O() {
        return new RecyclerView.q(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    boolean P1() {
        return (i0() == 1073741824 || w0() == 1073741824 || !x0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void Q0(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.Q0(recyclerView, wVar);
        if (this.f11965C) {
            t1(wVar);
            wVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public View R0(View view, int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        int iA2;
        H2();
        if (U() == 0 || (iA2 = a2(i5)) == Integer.MIN_VALUE) {
            return null;
        }
        c2();
        Q2(iA2, (int) (this.f11973u.n() * 0.33333334f), false, b5);
        c cVar = this.f11972t;
        cVar.f11994g = Integer.MIN_VALUE;
        cVar.f11988a = false;
        d2(wVar, cVar, b5, true);
        View viewP2 = iA2 == -1 ? p2() : o2();
        View viewU2 = iA2 == -1 ? u2() : t2();
        if (!viewU2.hasFocusable()) {
            return viewP2;
        }
        if (viewP2 == null) {
            return null;
        }
        return viewU2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void R1(RecyclerView recyclerView, RecyclerView.B b5, int i5) {
        p pVar = new p(recyclerView.getContext());
        pVar.p(i5);
        S1(pVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void S0(AccessibilityEvent accessibilityEvent) {
        super.S0(accessibilityEvent);
        if (U() > 0) {
            accessibilityEvent.setFromIndex(i2());
            accessibilityEvent.setToIndex(l2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean U1() {
        return this.f11966D == null && this.f11974v == this.f11977y;
    }

    protected void V1(RecyclerView.B b5, int[] iArr) {
        int i5;
        int iV2 = v2(b5);
        if (this.f11972t.f11993f == -1) {
            i5 = 0;
        } else {
            i5 = iV2;
            iV2 = 0;
        }
        iArr[0] = iV2;
        iArr[1] = i5;
    }

    void W1(RecyclerView.B b5, c cVar, RecyclerView.p.c cVar2) {
        int i5 = cVar.f11991d;
        if (i5 < 0 || i5 >= b5.b()) {
            return;
        }
        cVar2.a(i5, Math.max(0, cVar.f11994g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A.b
    @SuppressLint({"UnknownNullness"})
    public PointF a(int i5) {
        if (U() == 0) {
            return null;
        }
        int i6 = (i5 < o0(T(0))) != this.f11976x ? -1 : 1;
        return this.f11971s == 0 ? new PointF(i6, 0.0f) : new PointF(0.0f, i6);
    }

    int a2(int i5) {
        if (i5 == 1) {
            return (this.f11971s != 1 && x2()) ? 1 : -1;
        }
        if (i5 == 2) {
            return (this.f11971s != 1 && x2()) ? -1 : 1;
        }
        if (i5 == 17) {
            return this.f11971s == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i5 == 33) {
            return this.f11971s == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i5 != 66) {
            return (i5 == 130 && this.f11971s == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f11971s == 0 ? 1 : Integer.MIN_VALUE;
    }

    c b2() {
        return new c();
    }

    void c2() {
        if (this.f11972t == null) {
            this.f11972t = b2();
        }
    }

    @Override // androidx.recyclerview.widget.l.h
    public void d(View view, View view2, int i5, int i6) {
        r("Cannot drop a view during a scroll or layout calculation");
        c2();
        H2();
        int iO0 = o0(view);
        int iO1 = o0(view2);
        byte b5 = iO0 < iO1 ? (byte) 1 : (byte) -1;
        if (this.f11976x) {
            if (b5 == 1) {
                J2(iO1, this.f11973u.i() - (this.f11973u.g(view2) + this.f11973u.e(view)));
                return;
            } else {
                J2(iO1, this.f11973u.i() - this.f11973u.d(view2));
                return;
            }
        }
        if (b5 == -1) {
            J2(iO1, this.f11973u.g(view2));
        } else {
            J2(iO1, this.f11973u.d(view2) - this.f11973u.e(view));
        }
    }

    int d2(RecyclerView.w wVar, c cVar, RecyclerView.B b5, boolean z4) {
        int i5 = cVar.f11990c;
        int i6 = cVar.f11994g;
        if (i6 != Integer.MIN_VALUE) {
            if (i5 < 0) {
                cVar.f11994g = i6 + i5;
            }
            C2(wVar, cVar);
        }
        int i7 = cVar.f11990c + cVar.f11995h;
        b bVar = this.f11968F;
        while (true) {
            if ((!cVar.f12000m && i7 <= 0) || !cVar.c(b5)) {
                break;
            }
            bVar.a();
            z2(wVar, b5, cVar, bVar);
            if (!bVar.f11985b) {
                cVar.f11989b += bVar.f11984a * cVar.f11993f;
                if (!bVar.f11986c || cVar.f11999l != null || !b5.e()) {
                    int i8 = cVar.f11990c;
                    int i9 = bVar.f11984a;
                    cVar.f11990c = i8 - i9;
                    i7 -= i9;
                }
                int i10 = cVar.f11994g;
                if (i10 != Integer.MIN_VALUE) {
                    int i11 = i10 + bVar.f11984a;
                    cVar.f11994g = i11;
                    int i12 = cVar.f11990c;
                    if (i12 < 0) {
                        cVar.f11994g = i11 + i12;
                    }
                    C2(wVar, cVar);
                }
                if (z4 && bVar.f11987d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i5 - cVar.f11990c;
    }

    public int e2() {
        View viewN2 = n2(0, U(), true, false);
        if (viewN2 == null) {
            return -1;
        }
        return o0(viewN2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void f1(RecyclerView.w wVar, RecyclerView.B b5) {
        int i5;
        int i6;
        int i7;
        int i8;
        int iR2;
        int i9;
        View viewN;
        int iG;
        int i10;
        int i11 = -1;
        if (!(this.f11966D == null && this.f11963A == -1) && b5.b() == 0) {
            t1(wVar);
            return;
        }
        d dVar = this.f11966D;
        if (dVar != null && dVar.a()) {
            this.f11963A = this.f11966D.f12001a;
        }
        c2();
        this.f11972t.f11988a = false;
        H2();
        View viewG0 = g0();
        a aVar = this.f11967E;
        if (!aVar.f11983e || this.f11963A != -1 || this.f11966D != null) {
            aVar.e();
            a aVar2 = this.f11967E;
            aVar2.f11982d = this.f11976x ^ this.f11977y;
            P2(wVar, b5, aVar2);
            this.f11967E.f11983e = true;
        } else if (viewG0 != null && (this.f11973u.g(viewG0) >= this.f11973u.i() || this.f11973u.d(viewG0) <= this.f11973u.m())) {
            this.f11967E.c(viewG0, o0(viewG0));
        }
        c cVar = this.f11972t;
        cVar.f11993f = cVar.f11998k >= 0 ? 1 : -1;
        int[] iArr = this.f11970H;
        iArr[0] = 0;
        iArr[1] = 0;
        V1(b5, iArr);
        int iMax = Math.max(0, this.f11970H[0]) + this.f11973u.m();
        int iMax2 = Math.max(0, this.f11970H[1]) + this.f11973u.j();
        if (b5.e() && (i9 = this.f11963A) != -1 && this.f11964B != Integer.MIN_VALUE && (viewN = N(i9)) != null) {
            if (this.f11976x) {
                i10 = this.f11973u.i() - this.f11973u.d(viewN);
                iG = this.f11964B;
            } else {
                iG = this.f11973u.g(viewN) - this.f11973u.m();
                i10 = this.f11964B;
            }
            int i12 = i10 - iG;
            if (i12 > 0) {
                iMax += i12;
            } else {
                iMax2 -= i12;
            }
        }
        a aVar3 = this.f11967E;
        if (!aVar3.f11982d ? !this.f11976x : this.f11976x) {
            i11 = 1;
        }
        B2(wVar, b5, aVar3, i11);
        H(wVar);
        this.f11972t.f12000m = G2();
        this.f11972t.f11997j = b5.e();
        this.f11972t.f11996i = 0;
        a aVar4 = this.f11967E;
        if (aVar4.f11982d) {
            U2(aVar4);
            c cVar2 = this.f11972t;
            cVar2.f11995h = iMax;
            d2(wVar, cVar2, b5, false);
            c cVar3 = this.f11972t;
            i6 = cVar3.f11989b;
            int i13 = cVar3.f11991d;
            int i14 = cVar3.f11990c;
            if (i14 > 0) {
                iMax2 += i14;
            }
            S2(this.f11967E);
            c cVar4 = this.f11972t;
            cVar4.f11995h = iMax2;
            cVar4.f11991d += cVar4.f11992e;
            d2(wVar, cVar4, b5, false);
            c cVar5 = this.f11972t;
            i5 = cVar5.f11989b;
            int i15 = cVar5.f11990c;
            if (i15 > 0) {
                T2(i13, i6);
                c cVar6 = this.f11972t;
                cVar6.f11995h = i15;
                d2(wVar, cVar6, b5, false);
                i6 = this.f11972t.f11989b;
            }
        } else {
            S2(aVar4);
            c cVar7 = this.f11972t;
            cVar7.f11995h = iMax2;
            d2(wVar, cVar7, b5, false);
            c cVar8 = this.f11972t;
            i5 = cVar8.f11989b;
            int i16 = cVar8.f11991d;
            int i17 = cVar8.f11990c;
            if (i17 > 0) {
                iMax += i17;
            }
            U2(this.f11967E);
            c cVar9 = this.f11972t;
            cVar9.f11995h = iMax;
            cVar9.f11991d += cVar9.f11992e;
            d2(wVar, cVar9, b5, false);
            c cVar10 = this.f11972t;
            i6 = cVar10.f11989b;
            int i18 = cVar10.f11990c;
            if (i18 > 0) {
                R2(i16, i5);
                c cVar11 = this.f11972t;
                cVar11.f11995h = i18;
                d2(wVar, cVar11, b5, false);
                i5 = this.f11972t.f11989b;
            }
        }
        if (U() > 0) {
            if (this.f11976x ^ this.f11977y) {
                int iR3 = r2(i5, wVar, b5, true);
                i7 = i6 + iR3;
                i8 = i5 + iR3;
                iR2 = s2(i7, wVar, b5, false);
            } else {
                int iS2 = s2(i6, wVar, b5, true);
                i7 = i6 + iS2;
                i8 = i5 + iS2;
                iR2 = r2(i8, wVar, b5, false);
            }
            i6 = i7 + iR2;
            i5 = i8 + iR2;
        }
        A2(wVar, b5, i6, i5);
        if (b5.e()) {
            this.f11967E.e();
        } else {
            this.f11973u.s();
        }
        this.f11974v = this.f11977y;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void g1(RecyclerView.B b5) {
        super.g1(b5);
        this.f11966D = null;
        this.f11963A = -1;
        this.f11964B = Integer.MIN_VALUE;
        this.f11967E.e();
    }

    View g2(boolean z4, boolean z5) {
        return this.f11976x ? n2(0, U(), z4, z5) : n2(U() - 1, -1, z4, z5);
    }

    View h2(boolean z4, boolean z5) {
        return this.f11976x ? n2(U() - 1, -1, z4, z5) : n2(0, U(), z4, z5);
    }

    public int i2() {
        View viewN2 = n2(0, U(), false, true);
        if (viewN2 == null) {
            return -1;
        }
        return o0(viewN2);
    }

    public int j2() {
        View viewN2 = n2(U() - 1, -1, true, false);
        if (viewN2 == null) {
            return -1;
        }
        return o0(viewN2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void k1(Parcelable parcelable) {
        if (parcelable instanceof d) {
            d dVar = (d) parcelable;
            this.f11966D = dVar;
            if (this.f11963A != -1) {
                dVar.b();
            }
            C1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public Parcelable l1() {
        if (this.f11966D != null) {
            return new d(this.f11966D);
        }
        d dVar = new d();
        if (U() <= 0) {
            dVar.b();
            return dVar;
        }
        c2();
        boolean z4 = this.f11974v ^ this.f11976x;
        dVar.f12003c = z4;
        if (z4) {
            View viewT2 = t2();
            dVar.f12002b = this.f11973u.i() - this.f11973u.d(viewT2);
            dVar.f12001a = o0(viewT2);
            return dVar;
        }
        View viewU2 = u2();
        dVar.f12001a = o0(viewU2);
        dVar.f12002b = this.f11973u.g(viewU2) - this.f11973u.m();
        return dVar;
    }

    public int l2() {
        View viewN2 = n2(U() - 1, -1, false, true);
        if (viewN2 == null) {
            return -1;
        }
        return o0(viewN2);
    }

    View m2(int i5, int i6) {
        int i7;
        int i8;
        c2();
        if (i6 <= i5 && i6 >= i5) {
            return T(i5);
        }
        if (this.f11973u.g(T(i5)) < this.f11973u.m()) {
            i7 = 16644;
            i8 = 16388;
        } else {
            i7 = 4161;
            i8 = 4097;
        }
        return this.f11971s == 0 ? this.f12157e.a(i5, i6, i7, i8) : this.f12158f.a(i5, i6, i7, i8);
    }

    View n2(int i5, int i6, boolean z4, boolean z5) {
        c2();
        int i7 = z4 ? 24579 : 320;
        int i8 = z5 ? 320 : 0;
        return this.f11971s == 0 ? this.f12157e.a(i5, i6, i7, i8) : this.f12158f.a(i5, i6, i7, i8);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    View q2(RecyclerView.w wVar, RecyclerView.B b5, boolean z4, boolean z5) {
        int i5;
        int iU;
        int i6;
        c2();
        int iU2 = U();
        if (z5) {
            iU = U() - 1;
            i5 = -1;
            i6 = -1;
        } else {
            i5 = iU2;
            iU = 0;
            i6 = 1;
        }
        int iB = b5.b();
        int iM = this.f11973u.m();
        int i7 = this.f11973u.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iU != i5) {
            View viewT = T(iU);
            int iO0 = o0(viewT);
            int iG = this.f11973u.g(viewT);
            int iD = this.f11973u.d(viewT);
            if (iO0 >= 0 && iO0 < iB) {
                if (!((RecyclerView.q) viewT.getLayoutParams()).c()) {
                    boolean z6 = iD <= iM && iG < iM;
                    boolean z7 = iG >= i7 && iD > i7;
                    if (!z6 && !z7) {
                        return viewT;
                    }
                    if (z4) {
                        if (z7) {
                            view2 = viewT;
                        } else if (view == null) {
                            view = viewT;
                        }
                    } else if (z6) {
                        view2 = viewT;
                    } else if (view == null) {
                        view = viewT;
                    }
                } else if (view3 == null) {
                    view3 = viewT;
                }
            }
            iU += i6;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void r(String str) {
        if (this.f11966D == null) {
            super.r(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean v() {
        return this.f11971s == 0;
    }

    @Deprecated
    protected int v2(RecyclerView.B b5) {
        if (b5.d()) {
            return this.f11973u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w() {
        return this.f11971s == 1;
    }

    public int w2() {
        return this.f11971s;
    }

    protected boolean x2() {
        return k0() == 1;
    }

    public boolean y2() {
        return this.f11978z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void z(int i5, int i6, RecyclerView.B b5, RecyclerView.p.c cVar) {
        if (this.f11971s != 0) {
            i5 = i6;
        }
        if (U() == 0 || i5 == 0) {
            return;
        }
        c2();
        Q2(i5 > 0 ? 1 : -1, Math.abs(i5), true, b5);
        W1(b5, this.f11972t, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean z0() {
        return true;
    }

    void z2(RecyclerView.w wVar, RecyclerView.B b5, c cVar, b bVar) {
        int iF;
        int i5;
        int i6;
        int i7;
        int paddingLeft;
        int iF2;
        int i8;
        int i9;
        View viewD = cVar.d(wVar);
        if (viewD == null) {
            bVar.f11985b = true;
            return;
        }
        RecyclerView.q qVar = (RecyclerView.q) viewD.getLayoutParams();
        if (cVar.f11999l == null) {
            if (this.f11976x == (cVar.f11993f == -1)) {
                o(viewD);
            } else {
                p(viewD, 0);
            }
        } else {
            if (this.f11976x == (cVar.f11993f == -1)) {
                m(viewD);
            } else {
                n(viewD, 0);
            }
        }
        I0(viewD, 0, 0);
        bVar.f11984a = this.f11973u.e(viewD);
        if (this.f11971s == 1) {
            if (x2()) {
                iF2 = v0() - getPaddingRight();
                paddingLeft = iF2 - this.f11973u.f(viewD);
            } else {
                paddingLeft = getPaddingLeft();
                iF2 = this.f11973u.f(viewD) + paddingLeft;
            }
            if (cVar.f11993f == -1) {
                i9 = cVar.f11989b;
                i8 = i9 - bVar.f11984a;
            } else {
                i8 = cVar.f11989b;
                i9 = bVar.f11984a + i8;
            }
            int i10 = paddingLeft;
            i7 = i8;
            i6 = i10;
            iF = i9;
            i5 = iF2;
        } else {
            int paddingTop = getPaddingTop();
            iF = this.f11973u.f(viewD) + paddingTop;
            if (cVar.f11993f == -1) {
                int i11 = cVar.f11989b;
                i6 = i11 - bVar.f11984a;
                i5 = i11;
            } else {
                int i12 = cVar.f11989b;
                i5 = bVar.f11984a + i12;
                i6 = i12;
            }
            i7 = paddingTop;
        }
        H0(viewD, i6, i7, i5, iF);
        if (qVar.c() || qVar.b()) {
            bVar.f11986c = true;
        }
        bVar.f11987d = viewD.hasFocusable();
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context, int i5, boolean z4) {
        this.f11971s = 1;
        this.f11975w = false;
        this.f11976x = false;
        this.f11977y = false;
        this.f11978z = true;
        this.f11963A = -1;
        this.f11964B = Integer.MIN_VALUE;
        this.f11966D = null;
        this.f11967E = new a();
        this.f11968F = new b();
        this.f11969G = 2;
        this.f11970H = new int[2];
        K2(i5);
        L2(z4);
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        this.f11971s = 1;
        this.f11975w = false;
        this.f11976x = false;
        this.f11977y = false;
        this.f11978z = true;
        this.f11963A = -1;
        this.f11964B = Integer.MIN_VALUE;
        this.f11966D = null;
        this.f11967E = new a();
        this.f11968F = new b();
        this.f11969G = 2;
        this.f11970H = new int[2];
        RecyclerView.p.d dVarP0 = RecyclerView.p.p0(context, attributeSet, i5, i6);
        K2(dVarP0.f12173a);
        L2(dVarP0.f12175c);
        M2(dVarP0.f12176d);
    }

    void B2(RecyclerView.w wVar, RecyclerView.B b5, a aVar, int i5) {
    }
}
