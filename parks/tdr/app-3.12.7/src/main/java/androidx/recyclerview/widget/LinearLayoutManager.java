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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class LinearLayoutManager extends RecyclerView.p implements l.h, RecyclerView.A.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f21315A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    int f21316B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f21317C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    d f21318D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final a f21319E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final b f21320F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f21321G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int[] f21322H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f21323s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f21324t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    t f21325u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f21326v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f21327w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f21328x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f21329y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f21330z;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        t f21331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21332b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21333c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f21334d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f21335e;

        a() {
            e();
        }

        void a() {
            this.f21333c = this.f21334d ? this.f21331a.i() : this.f21331a.m();
        }

        public void b(View view, int i10) {
            if (this.f21334d) {
                this.f21333c = this.f21331a.d(view) + this.f21331a.o();
            } else {
                this.f21333c = this.f21331a.g(view);
            }
            this.f21332b = i10;
        }

        public void c(View view, int i10) {
            int iO = this.f21331a.o();
            if (iO >= 0) {
                b(view, i10);
                return;
            }
            this.f21332b = i10;
            if (this.f21334d) {
                int i11 = (this.f21331a.i() - iO) - this.f21331a.d(view);
                this.f21333c = this.f21331a.i() - i11;
                if (i11 > 0) {
                    int iE = this.f21333c - this.f21331a.e(view);
                    int iM = this.f21331a.m();
                    int iMin = iE - (iM + Math.min(this.f21331a.g(view) - iM, 0));
                    if (iMin < 0) {
                        this.f21333c += Math.min(i11, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG = this.f21331a.g(view);
            int iM2 = iG - this.f21331a.m();
            this.f21333c = iG;
            if (iM2 > 0) {
                int i12 = (this.f21331a.i() - Math.min(0, (this.f21331a.i() - iO) - this.f21331a.d(view))) - (iG + this.f21331a.e(view));
                if (i12 < 0) {
                    this.f21333c -= Math.min(iM2, -i12);
                }
            }
        }

        boolean d(View view, RecyclerView.B b10) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return !qVar.c() && qVar.a() >= 0 && qVar.a() < b10.b();
        }

        void e() {
            this.f21332b = -1;
            this.f21333c = Integer.MIN_VALUE;
            this.f21334d = false;
            this.f21335e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f21332b + ", mCoordinate=" + this.f21333c + ", mLayoutFromEnd=" + this.f21334d + ", mValid=" + this.f21335e + '}';
        }
    }

    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f21337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f21338c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f21339d;

        protected b() {
        }

        void a() {
            this.f21336a = 0;
            this.f21337b = false;
            this.f21338c = false;
            this.f21339d = false;
        }
    }

    static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21341b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21342c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f21343d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f21344e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f21345f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f21346g;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f21350k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f21352m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f21340a = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f21347h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f21348i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f21349j = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List<RecyclerView.F> f21351l = null;

        c() {
        }

        private View e() {
            int size = this.f21351l.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = this.f21351l.get(i10).itemView;
                RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
                if (!qVar.c() && this.f21343d == qVar.a()) {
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
                this.f21343d = -1;
            } else {
                this.f21343d = ((RecyclerView.q) viewF.getLayoutParams()).a();
            }
        }

        boolean c(RecyclerView.B b10) {
            int i10 = this.f21343d;
            return i10 >= 0 && i10 < b10.b();
        }

        View d(RecyclerView.w wVar) {
            if (this.f21351l != null) {
                return e();
            }
            View viewO = wVar.o(this.f21343d);
            this.f21343d += this.f21344e;
            return viewO;
        }

        public View f(View view) {
            int iA;
            int size = this.f21351l.size();
            View view2 = null;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = this.f21351l.get(i11).itemView;
                RecyclerView.q qVar = (RecyclerView.q) view3.getLayoutParams();
                if (view3 != view && !qVar.c() && (iA = (qVar.a() - this.f21343d) * this.f21344e) >= 0 && iA < i10) {
                    if (iA == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i10 = iA;
                }
            }
            return view2;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21354b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f21355c;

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
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d() {
        }

        boolean a() {
            return this.f21353a >= 0;
        }

        void b() {
            this.f21353a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f21353a);
            parcel.writeInt(this.f21354b);
            parcel.writeInt(this.f21355c ? 1 : 0);
        }

        d(Parcel parcel) {
            this.f21353a = parcel.readInt();
            this.f21354b = parcel.readInt();
            this.f21355c = parcel.readInt() == 1;
        }

        @SuppressLint({"UnknownNullness"})
        public d(d dVar) {
            this.f21353a = dVar.f21353a;
            this.f21354b = dVar.f21354b;
            this.f21355c = dVar.f21355c;
        }
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context) {
        this(context, 1, false);
    }

    private void A2(RecyclerView.w wVar, RecyclerView.B b10, int i10, int i11) {
        if (!b10.g() || U() == 0 || b10.e() || !U1()) {
            return;
        }
        List<RecyclerView.F> listK = wVar.k();
        int size = listK.size();
        int iO0 = o0(T(0));
        int iE = 0;
        int iE2 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.F f10 = listK.get(i12);
            if (!f10.isRemoved()) {
                if ((f10.getLayoutPosition() < iO0) != this.f21328x) {
                    iE += this.f21325u.e(f10.itemView);
                } else {
                    iE2 += this.f21325u.e(f10.itemView);
                }
            }
        }
        this.f21324t.f21351l = listK;
        if (iE > 0) {
            T2(o0(u2()), i10);
            c cVar = this.f21324t;
            cVar.f21347h = iE;
            cVar.f21342c = 0;
            cVar.a();
            d2(wVar, this.f21324t, b10, false);
        }
        if (iE2 > 0) {
            R2(o0(t2()), i11);
            c cVar2 = this.f21324t;
            cVar2.f21347h = iE2;
            cVar2.f21342c = 0;
            cVar2.a();
            d2(wVar, this.f21324t, b10, false);
        }
        this.f21324t.f21351l = null;
    }

    private void C2(RecyclerView.w wVar, c cVar) {
        if (!cVar.f21340a || cVar.f21352m) {
            return;
        }
        int i10 = cVar.f21346g;
        int i11 = cVar.f21348i;
        if (cVar.f21345f == -1) {
            E2(wVar, i10, i11);
        } else {
            F2(wVar, i10, i11);
        }
    }

    private void D2(RecyclerView.w wVar, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                w1(i10, wVar);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                w1(i12, wVar);
            }
        }
    }

    private void E2(RecyclerView.w wVar, int i10, int i11) {
        int iU = U();
        if (i10 < 0) {
            return;
        }
        int iH = (this.f21325u.h() - i10) + i11;
        if (this.f21328x) {
            for (int i12 = 0; i12 < iU; i12++) {
                View viewT = T(i12);
                if (this.f21325u.g(viewT) < iH || this.f21325u.q(viewT) < iH) {
                    D2(wVar, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = iU - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            View viewT2 = T(i14);
            if (this.f21325u.g(viewT2) < iH || this.f21325u.q(viewT2) < iH) {
                D2(wVar, i13, i14);
                return;
            }
        }
    }

    private void F2(RecyclerView.w wVar, int i10, int i11) {
        if (i10 < 0) {
            return;
        }
        int i12 = i10 - i11;
        int iU = U();
        if (!this.f21328x) {
            for (int i13 = 0; i13 < iU; i13++) {
                View viewT = T(i13);
                if (this.f21325u.d(viewT) > i12 || this.f21325u.p(viewT) > i12) {
                    D2(wVar, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = iU - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View viewT2 = T(i15);
            if (this.f21325u.d(viewT2) > i12 || this.f21325u.p(viewT2) > i12) {
                D2(wVar, i14, i15);
                return;
            }
        }
    }

    private void H2() {
        if (this.f21323s == 1 || !x2()) {
            this.f21328x = this.f21327w;
        } else {
            this.f21328x = !this.f21327w;
        }
    }

    private boolean N2(RecyclerView.w wVar, RecyclerView.B b10, a aVar) {
        View viewQ2;
        boolean z10 = false;
        if (U() == 0) {
            return false;
        }
        View viewG0 = g0();
        if (viewG0 != null && aVar.d(viewG0, b10)) {
            aVar.c(viewG0, o0(viewG0));
            return true;
        }
        boolean z11 = this.f21326v;
        boolean z12 = this.f21329y;
        if (z11 != z12 || (viewQ2 = q2(wVar, b10, aVar.f21334d, z12)) == null) {
            return false;
        }
        aVar.b(viewQ2, o0(viewQ2));
        if (!b10.e() && U1()) {
            int iG = this.f21325u.g(viewQ2);
            int iD = this.f21325u.d(viewQ2);
            int iM = this.f21325u.m();
            int i10 = this.f21325u.i();
            boolean z13 = iD <= iM && iG < iM;
            if (iG >= i10 && iD > i10) {
                z10 = true;
            }
            if (z13 || z10) {
                if (aVar.f21334d) {
                    iM = i10;
                }
                aVar.f21333c = iM;
            }
        }
        return true;
    }

    private boolean O2(RecyclerView.B b10, a aVar) {
        int i10;
        if (!b10.e() && (i10 = this.f21315A) != -1) {
            if (i10 >= 0 && i10 < b10.b()) {
                aVar.f21332b = this.f21315A;
                d dVar = this.f21318D;
                if (dVar != null && dVar.a()) {
                    boolean z10 = this.f21318D.f21355c;
                    aVar.f21334d = z10;
                    if (z10) {
                        aVar.f21333c = this.f21325u.i() - this.f21318D.f21354b;
                    } else {
                        aVar.f21333c = this.f21325u.m() + this.f21318D.f21354b;
                    }
                    return true;
                }
                if (this.f21316B != Integer.MIN_VALUE) {
                    boolean z11 = this.f21328x;
                    aVar.f21334d = z11;
                    if (z11) {
                        aVar.f21333c = this.f21325u.i() - this.f21316B;
                    } else {
                        aVar.f21333c = this.f21325u.m() + this.f21316B;
                    }
                    return true;
                }
                View viewN = N(this.f21315A);
                if (viewN == null) {
                    if (U() > 0) {
                        aVar.f21334d = (this.f21315A < o0(T(0))) == this.f21328x;
                    }
                    aVar.a();
                } else {
                    if (this.f21325u.e(viewN) > this.f21325u.n()) {
                        aVar.a();
                        return true;
                    }
                    if (this.f21325u.g(viewN) - this.f21325u.m() < 0) {
                        aVar.f21333c = this.f21325u.m();
                        aVar.f21334d = false;
                        return true;
                    }
                    if (this.f21325u.i() - this.f21325u.d(viewN) < 0) {
                        aVar.f21333c = this.f21325u.i();
                        aVar.f21334d = true;
                        return true;
                    }
                    aVar.f21333c = aVar.f21334d ? this.f21325u.d(viewN) + this.f21325u.o() : this.f21325u.g(viewN);
                }
                return true;
            }
            this.f21315A = -1;
            this.f21316B = Integer.MIN_VALUE;
        }
        return false;
    }

    private void P2(RecyclerView.w wVar, RecyclerView.B b10, a aVar) {
        if (O2(b10, aVar) || N2(wVar, b10, aVar)) {
            return;
        }
        aVar.a();
        aVar.f21332b = this.f21329y ? b10.b() - 1 : 0;
    }

    private void Q2(int i10, int i11, boolean z10, RecyclerView.B b10) {
        int iM;
        this.f21324t.f21352m = G2();
        this.f21324t.f21345f = i10;
        int[] iArr = this.f21322H;
        iArr[0] = 0;
        iArr[1] = 0;
        V1(b10, iArr);
        int iMax = Math.max(0, this.f21322H[0]);
        int iMax2 = Math.max(0, this.f21322H[1]);
        boolean z11 = i10 == 1;
        c cVar = this.f21324t;
        int i12 = z11 ? iMax2 : iMax;
        cVar.f21347h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        cVar.f21348i = iMax;
        if (z11) {
            cVar.f21347h = i12 + this.f21325u.j();
            View viewT2 = t2();
            c cVar2 = this.f21324t;
            cVar2.f21344e = this.f21328x ? -1 : 1;
            int iO0 = o0(viewT2);
            c cVar3 = this.f21324t;
            cVar2.f21343d = iO0 + cVar3.f21344e;
            cVar3.f21341b = this.f21325u.d(viewT2);
            iM = this.f21325u.d(viewT2) - this.f21325u.i();
        } else {
            View viewU2 = u2();
            this.f21324t.f21347h += this.f21325u.m();
            c cVar4 = this.f21324t;
            cVar4.f21344e = this.f21328x ? 1 : -1;
            int iO1 = o0(viewU2);
            c cVar5 = this.f21324t;
            cVar4.f21343d = iO1 + cVar5.f21344e;
            cVar5.f21341b = this.f21325u.g(viewU2);
            iM = (-this.f21325u.g(viewU2)) + this.f21325u.m();
        }
        c cVar6 = this.f21324t;
        cVar6.f21342c = i11;
        if (z10) {
            cVar6.f21342c = i11 - iM;
        }
        cVar6.f21346g = iM;
    }

    private void R2(int i10, int i11) {
        this.f21324t.f21342c = this.f21325u.i() - i11;
        c cVar = this.f21324t;
        cVar.f21344e = this.f21328x ? -1 : 1;
        cVar.f21343d = i10;
        cVar.f21345f = 1;
        cVar.f21341b = i11;
        cVar.f21346g = Integer.MIN_VALUE;
    }

    private void S2(a aVar) {
        R2(aVar.f21332b, aVar.f21333c);
    }

    private void T2(int i10, int i11) {
        this.f21324t.f21342c = i11 - this.f21325u.m();
        c cVar = this.f21324t;
        cVar.f21343d = i10;
        cVar.f21344e = this.f21328x ? 1 : -1;
        cVar.f21345f = -1;
        cVar.f21341b = i11;
        cVar.f21346g = Integer.MIN_VALUE;
    }

    private void U2(a aVar) {
        T2(aVar.f21332b, aVar.f21333c);
    }

    private int X1(RecyclerView.B b10) {
        if (U() == 0) {
            return 0;
        }
        c2();
        return w.a(b10, this.f21325u, h2(!this.f21330z, true), g2(!this.f21330z, true), this, this.f21330z);
    }

    private int Y1(RecyclerView.B b10) {
        if (U() == 0) {
            return 0;
        }
        c2();
        return w.b(b10, this.f21325u, h2(!this.f21330z, true), g2(!this.f21330z, true), this, this.f21330z, this.f21328x);
    }

    private int Z1(RecyclerView.B b10) {
        if (U() == 0) {
            return 0;
        }
        c2();
        return w.c(b10, this.f21325u, h2(!this.f21330z, true), g2(!this.f21330z, true), this, this.f21330z);
    }

    private View f2() {
        return m2(0, U());
    }

    private View k2() {
        return m2(U() - 1, -1);
    }

    private View o2() {
        return this.f21328x ? f2() : k2();
    }

    private View p2() {
        return this.f21328x ? k2() : f2();
    }

    private int r2(int i10, RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int i11;
        int i12 = this.f21325u.i() - i10;
        if (i12 <= 0) {
            return 0;
        }
        int i13 = -I2(-i12, wVar, b10);
        int i14 = i10 + i13;
        if (!z10 || (i11 = this.f21325u.i() - i14) <= 0) {
            return i13;
        }
        this.f21325u.r(i11);
        return i11 + i13;
    }

    private int s2(int i10, RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int iM;
        int iM2 = i10 - this.f21325u.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i11 = -I2(iM2, wVar, b10);
        int i12 = i10 + i11;
        if (!z10 || (iM = i12 - this.f21325u.m()) <= 0) {
            return i11;
        }
        this.f21325u.r(-iM);
        return i11 - iM;
    }

    private View t2() {
        return T(this.f21328x ? 0 : U() - 1);
    }

    private View u2() {
        return T(this.f21328x ? U() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void A(int i10, RecyclerView.p.c cVar) {
        boolean z10;
        int i11;
        d dVar = this.f21318D;
        if (dVar == null || !dVar.a()) {
            H2();
            z10 = this.f21328x;
            i11 = this.f21315A;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            d dVar2 = this.f21318D;
            z10 = dVar2.f21355c;
            i11 = dVar2.f21353a;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.f21321G && i11 >= 0 && i11 < i10; i13++) {
            cVar.a(i11, 0);
            i11 += i12;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int B(RecyclerView.B b10) {
        return X1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int C(RecyclerView.B b10) {
        return Y1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int D(RecyclerView.B b10) {
        return Z1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int E(RecyclerView.B b10) {
        return X1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int F(RecyclerView.B b10) {
        return Y1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int F1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (this.f21323s == 1) {
            return 0;
        }
        return I2(i10, wVar, b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int G(RecyclerView.B b10) {
        return Z1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G1(int i10) {
        this.f21315A = i10;
        this.f21316B = Integer.MIN_VALUE;
        d dVar = this.f21318D;
        if (dVar != null) {
            dVar.b();
        }
        C1();
    }

    boolean G2() {
        return this.f21325u.k() == 0 && this.f21325u.h() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public int H1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (this.f21323s == 0) {
            return 0;
        }
        return I2(i10, wVar, b10);
    }

    int I2(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (U() == 0 || i10 == 0) {
            return 0;
        }
        c2();
        this.f21324t.f21340a = true;
        int i11 = i10 > 0 ? 1 : -1;
        int iAbs = Math.abs(i10);
        Q2(i11, iAbs, true, b10);
        c cVar = this.f21324t;
        int iD2 = cVar.f21346g + d2(wVar, cVar, b10, false);
        if (iD2 < 0) {
            return 0;
        }
        if (iAbs > iD2) {
            i10 = i11 * iD2;
        }
        this.f21325u.r(-i10);
        this.f21324t.f21350k = i10;
        return i10;
    }

    public void J2(int i10, int i11) {
        this.f21315A = i10;
        this.f21316B = i11;
        d dVar = this.f21318D;
        if (dVar != null) {
            dVar.b();
        }
        C1();
    }

    public void K2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        r(null);
        if (i10 != this.f21323s || this.f21325u == null) {
            t tVarB = t.b(this, i10);
            this.f21325u = tVarB;
            this.f21319E.f21331a = tVarB;
            this.f21323s = i10;
            C1();
        }
    }

    public void L2(boolean z10) {
        r(null);
        if (z10 == this.f21327w) {
            return;
        }
        this.f21327w = z10;
        C1();
    }

    public void M2(boolean z10) {
        r(null);
        if (this.f21329y == z10) {
            return;
        }
        this.f21329y = z10;
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public View N(int i10) {
        int iU = U();
        if (iU == 0) {
            return null;
        }
        int iO0 = i10 - o0(T(0));
        if (iO0 >= 0 && iO0 < iU) {
            View viewT = T(iO0);
            if (o0(viewT) == i10) {
                return viewT;
            }
        }
        return super.N(i10);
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
        if (this.f21317C) {
            t1(wVar);
            wVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public View R0(View view, int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        int iA2;
        H2();
        if (U() == 0 || (iA2 = a2(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        c2();
        Q2(iA2, (int) (this.f21325u.n() * 0.33333334f), false, b10);
        c cVar = this.f21324t;
        cVar.f21346g = Integer.MIN_VALUE;
        cVar.f21340a = false;
        d2(wVar, cVar, b10, true);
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
    public void R1(RecyclerView recyclerView, RecyclerView.B b10, int i10) {
        p pVar = new p(recyclerView.getContext());
        pVar.p(i10);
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
        return this.f21318D == null && this.f21326v == this.f21329y;
    }

    protected void V1(RecyclerView.B b10, int[] iArr) {
        int i10;
        int iV2 = v2(b10);
        if (this.f21324t.f21345f == -1) {
            i10 = 0;
        } else {
            i10 = iV2;
            iV2 = 0;
        }
        iArr[0] = iV2;
        iArr[1] = i10;
    }

    void W1(RecyclerView.B b10, c cVar, RecyclerView.p.c cVar2) {
        int i10 = cVar.f21343d;
        if (i10 < 0 || i10 >= b10.b()) {
            return;
        }
        cVar2.a(i10, Math.max(0, cVar.f21346g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A.b
    @SuppressLint({"UnknownNullness"})
    public PointF a(int i10) {
        if (U() == 0) {
            return null;
        }
        int i11 = (i10 < o0(T(0))) != this.f21328x ? -1 : 1;
        return this.f21323s == 0 ? new PointF(i11, 0.0f) : new PointF(0.0f, i11);
    }

    int a2(int i10) {
        if (i10 == 1) {
            return (this.f21323s != 1 && x2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f21323s != 1 && x2()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f21323s == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f21323s == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f21323s == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f21323s == 0 ? 1 : Integer.MIN_VALUE;
    }

    c b2() {
        return new c();
    }

    void c2() {
        if (this.f21324t == null) {
            this.f21324t = b2();
        }
    }

    @Override // androidx.recyclerview.widget.l.h
    public void d(View view, View view2, int i10, int i11) {
        r("Cannot drop a view during a scroll or layout calculation");
        c2();
        H2();
        int iO0 = o0(view);
        int iO1 = o0(view2);
        byte b10 = iO0 < iO1 ? (byte) 1 : (byte) -1;
        if (this.f21328x) {
            if (b10 == 1) {
                J2(iO1, this.f21325u.i() - (this.f21325u.g(view2) + this.f21325u.e(view)));
                return;
            } else {
                J2(iO1, this.f21325u.i() - this.f21325u.d(view2));
                return;
            }
        }
        if (b10 == -1) {
            J2(iO1, this.f21325u.g(view2));
        } else {
            J2(iO1, this.f21325u.d(view2) - this.f21325u.e(view));
        }
    }

    int d2(RecyclerView.w wVar, c cVar, RecyclerView.B b10, boolean z10) {
        int i10 = cVar.f21342c;
        int i11 = cVar.f21346g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                cVar.f21346g = i11 + i10;
            }
            C2(wVar, cVar);
        }
        int i12 = cVar.f21342c + cVar.f21347h;
        b bVar = this.f21320F;
        while (true) {
            if ((!cVar.f21352m && i12 <= 0) || !cVar.c(b10)) {
                break;
            }
            bVar.a();
            z2(wVar, b10, cVar, bVar);
            if (!bVar.f21337b) {
                cVar.f21341b += bVar.f21336a * cVar.f21345f;
                if (!bVar.f21338c || cVar.f21351l != null || !b10.e()) {
                    int i13 = cVar.f21342c;
                    int i14 = bVar.f21336a;
                    cVar.f21342c = i13 - i14;
                    i12 -= i14;
                }
                int i15 = cVar.f21346g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + bVar.f21336a;
                    cVar.f21346g = i16;
                    int i17 = cVar.f21342c;
                    if (i17 < 0) {
                        cVar.f21346g = i16 + i17;
                    }
                    C2(wVar, cVar);
                }
                if (z10 && bVar.f21339d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - cVar.f21342c;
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
    public void f1(RecyclerView.w wVar, RecyclerView.B b10) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iR2;
        int i14;
        View viewN;
        int iG;
        int i15;
        int i16 = -1;
        if (!(this.f21318D == null && this.f21315A == -1) && b10.b() == 0) {
            t1(wVar);
            return;
        }
        d dVar = this.f21318D;
        if (dVar != null && dVar.a()) {
            this.f21315A = this.f21318D.f21353a;
        }
        c2();
        this.f21324t.f21340a = false;
        H2();
        View viewG0 = g0();
        a aVar = this.f21319E;
        if (!aVar.f21335e || this.f21315A != -1 || this.f21318D != null) {
            aVar.e();
            a aVar2 = this.f21319E;
            aVar2.f21334d = this.f21328x ^ this.f21329y;
            P2(wVar, b10, aVar2);
            this.f21319E.f21335e = true;
        } else if (viewG0 != null && (this.f21325u.g(viewG0) >= this.f21325u.i() || this.f21325u.d(viewG0) <= this.f21325u.m())) {
            this.f21319E.c(viewG0, o0(viewG0));
        }
        c cVar = this.f21324t;
        cVar.f21345f = cVar.f21350k >= 0 ? 1 : -1;
        int[] iArr = this.f21322H;
        iArr[0] = 0;
        iArr[1] = 0;
        V1(b10, iArr);
        int iMax = Math.max(0, this.f21322H[0]) + this.f21325u.m();
        int iMax2 = Math.max(0, this.f21322H[1]) + this.f21325u.j();
        if (b10.e() && (i14 = this.f21315A) != -1 && this.f21316B != Integer.MIN_VALUE && (viewN = N(i14)) != null) {
            if (this.f21328x) {
                i15 = this.f21325u.i() - this.f21325u.d(viewN);
                iG = this.f21316B;
            } else {
                iG = this.f21325u.g(viewN) - this.f21325u.m();
                i15 = this.f21316B;
            }
            int i17 = i15 - iG;
            if (i17 > 0) {
                iMax += i17;
            } else {
                iMax2 -= i17;
            }
        }
        a aVar3 = this.f21319E;
        if (!aVar3.f21334d ? !this.f21328x : this.f21328x) {
            i16 = 1;
        }
        B2(wVar, b10, aVar3, i16);
        H(wVar);
        this.f21324t.f21352m = G2();
        this.f21324t.f21349j = b10.e();
        this.f21324t.f21348i = 0;
        a aVar4 = this.f21319E;
        if (aVar4.f21334d) {
            U2(aVar4);
            c cVar2 = this.f21324t;
            cVar2.f21347h = iMax;
            d2(wVar, cVar2, b10, false);
            c cVar3 = this.f21324t;
            i11 = cVar3.f21341b;
            int i18 = cVar3.f21343d;
            int i19 = cVar3.f21342c;
            if (i19 > 0) {
                iMax2 += i19;
            }
            S2(this.f21319E);
            c cVar4 = this.f21324t;
            cVar4.f21347h = iMax2;
            cVar4.f21343d += cVar4.f21344e;
            d2(wVar, cVar4, b10, false);
            c cVar5 = this.f21324t;
            i10 = cVar5.f21341b;
            int i20 = cVar5.f21342c;
            if (i20 > 0) {
                T2(i18, i11);
                c cVar6 = this.f21324t;
                cVar6.f21347h = i20;
                d2(wVar, cVar6, b10, false);
                i11 = this.f21324t.f21341b;
            }
        } else {
            S2(aVar4);
            c cVar7 = this.f21324t;
            cVar7.f21347h = iMax2;
            d2(wVar, cVar7, b10, false);
            c cVar8 = this.f21324t;
            i10 = cVar8.f21341b;
            int i21 = cVar8.f21343d;
            int i22 = cVar8.f21342c;
            if (i22 > 0) {
                iMax += i22;
            }
            U2(this.f21319E);
            c cVar9 = this.f21324t;
            cVar9.f21347h = iMax;
            cVar9.f21343d += cVar9.f21344e;
            d2(wVar, cVar9, b10, false);
            c cVar10 = this.f21324t;
            i11 = cVar10.f21341b;
            int i23 = cVar10.f21342c;
            if (i23 > 0) {
                R2(i21, i10);
                c cVar11 = this.f21324t;
                cVar11.f21347h = i23;
                d2(wVar, cVar11, b10, false);
                i10 = this.f21324t.f21341b;
            }
        }
        if (U() > 0) {
            if (this.f21328x ^ this.f21329y) {
                int iR3 = r2(i10, wVar, b10, true);
                i12 = i11 + iR3;
                i13 = i10 + iR3;
                iR2 = s2(i12, wVar, b10, false);
            } else {
                int iS2 = s2(i11, wVar, b10, true);
                i12 = i11 + iS2;
                i13 = i10 + iS2;
                iR2 = r2(i13, wVar, b10, false);
            }
            i11 = i12 + iR2;
            i10 = i13 + iR2;
        }
        A2(wVar, b10, i11, i10);
        if (b10.e()) {
            this.f21319E.e();
        } else {
            this.f21325u.s();
        }
        this.f21326v = this.f21329y;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void g1(RecyclerView.B b10) {
        super.g1(b10);
        this.f21318D = null;
        this.f21315A = -1;
        this.f21316B = Integer.MIN_VALUE;
        this.f21319E.e();
    }

    View g2(boolean z10, boolean z11) {
        return this.f21328x ? n2(0, U(), z10, z11) : n2(U() - 1, -1, z10, z11);
    }

    View h2(boolean z10, boolean z11) {
        return this.f21328x ? n2(U() - 1, -1, z10, z11) : n2(0, U(), z10, z11);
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
            this.f21318D = dVar;
            if (this.f21315A != -1) {
                dVar.b();
            }
            C1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public Parcelable l1() {
        if (this.f21318D != null) {
            return new d(this.f21318D);
        }
        d dVar = new d();
        if (U() <= 0) {
            dVar.b();
            return dVar;
        }
        c2();
        boolean z10 = this.f21326v ^ this.f21328x;
        dVar.f21355c = z10;
        if (z10) {
            View viewT2 = t2();
            dVar.f21354b = this.f21325u.i() - this.f21325u.d(viewT2);
            dVar.f21353a = o0(viewT2);
            return dVar;
        }
        View viewU2 = u2();
        dVar.f21353a = o0(viewU2);
        dVar.f21354b = this.f21325u.g(viewU2) - this.f21325u.m();
        return dVar;
    }

    public int l2() {
        View viewN2 = n2(U() - 1, -1, false, true);
        if (viewN2 == null) {
            return -1;
        }
        return o0(viewN2);
    }

    View m2(int i10, int i11) {
        int i12;
        int i13;
        c2();
        if (i11 <= i10 && i11 >= i10) {
            return T(i10);
        }
        if (this.f21325u.g(T(i10)) < this.f21325u.m()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.f21323s == 0 ? this.f21509e.a(i10, i11, i12, i13) : this.f21510f.a(i10, i11, i12, i13);
    }

    View n2(int i10, int i11, boolean z10, boolean z11) {
        c2();
        int i12 = z10 ? 24579 : 320;
        int i13 = z11 ? 320 : 0;
        return this.f21323s == 0 ? this.f21509e.a(i10, i11, i12, i13) : this.f21510f.a(i10, i11, i12, i13);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    View q2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10, boolean z11) {
        int i10;
        int iU;
        int i11;
        c2();
        int iU2 = U();
        if (z11) {
            iU = U() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iU2;
            iU = 0;
            i11 = 1;
        }
        int iB = b10.b();
        int iM = this.f21325u.m();
        int i12 = this.f21325u.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iU != i10) {
            View viewT = T(iU);
            int iO0 = o0(viewT);
            int iG = this.f21325u.g(viewT);
            int iD = this.f21325u.d(viewT);
            if (iO0 >= 0 && iO0 < iB) {
                if (!((RecyclerView.q) viewT.getLayoutParams()).c()) {
                    boolean z12 = iD <= iM && iG < iM;
                    boolean z13 = iG >= i12 && iD > i12;
                    if (!z12 && !z13) {
                        return viewT;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = viewT;
                        } else if (view == null) {
                            view = viewT;
                        }
                    } else if (z12) {
                        view2 = viewT;
                    } else if (view == null) {
                        view = viewT;
                    }
                } else if (view3 == null) {
                    view3 = viewT;
                }
            }
            iU += i11;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void r(String str) {
        if (this.f21318D == null) {
            super.r(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean v() {
        return this.f21323s == 0;
    }

    @Deprecated
    protected int v2(RecyclerView.B b10) {
        if (b10.d()) {
            return this.f21325u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w() {
        return this.f21323s == 1;
    }

    public int w2() {
        return this.f21323s;
    }

    protected boolean x2() {
        return k0() == 1;
    }

    public boolean y2() {
        return this.f21330z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    @SuppressLint({"UnknownNullness"})
    public void z(int i10, int i11, RecyclerView.B b10, RecyclerView.p.c cVar) {
        if (this.f21323s != 0) {
            i10 = i11;
        }
        if (U() == 0 || i10 == 0) {
            return;
        }
        c2();
        Q2(i10 > 0 ? 1 : -1, Math.abs(i10), true, b10);
        W1(b10, this.f21324t, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean z0() {
        return true;
    }

    void z2(RecyclerView.w wVar, RecyclerView.B b10, c cVar, b bVar) {
        int iF;
        int i10;
        int i11;
        int i12;
        int paddingLeft;
        int iF2;
        int i13;
        int i14;
        View viewD = cVar.d(wVar);
        if (viewD == null) {
            bVar.f21337b = true;
            return;
        }
        RecyclerView.q qVar = (RecyclerView.q) viewD.getLayoutParams();
        if (cVar.f21351l == null) {
            if (this.f21328x == (cVar.f21345f == -1)) {
                o(viewD);
            } else {
                p(viewD, 0);
            }
        } else {
            if (this.f21328x == (cVar.f21345f == -1)) {
                m(viewD);
            } else {
                n(viewD, 0);
            }
        }
        I0(viewD, 0, 0);
        bVar.f21336a = this.f21325u.e(viewD);
        if (this.f21323s == 1) {
            if (x2()) {
                iF2 = v0() - getPaddingRight();
                paddingLeft = iF2 - this.f21325u.f(viewD);
            } else {
                paddingLeft = getPaddingLeft();
                iF2 = this.f21325u.f(viewD) + paddingLeft;
            }
            if (cVar.f21345f == -1) {
                i14 = cVar.f21341b;
                i13 = i14 - bVar.f21336a;
            } else {
                i13 = cVar.f21341b;
                i14 = bVar.f21336a + i13;
            }
            int i15 = paddingLeft;
            i12 = i13;
            i11 = i15;
            iF = i14;
            i10 = iF2;
        } else {
            int paddingTop = getPaddingTop();
            iF = this.f21325u.f(viewD) + paddingTop;
            if (cVar.f21345f == -1) {
                int i16 = cVar.f21341b;
                i11 = i16 - bVar.f21336a;
                i10 = i16;
            } else {
                int i17 = cVar.f21341b;
                i10 = bVar.f21336a + i17;
                i11 = i17;
            }
            i12 = paddingTop;
        }
        H0(viewD, i11, i12, i10, iF);
        if (qVar.c() || qVar.b()) {
            bVar.f21338c = true;
        }
        bVar.f21339d = viewD.hasFocusable();
    }

    public LinearLayoutManager(@SuppressLint({"UnknownNullness"}) Context context, int i10, boolean z10) {
        this.f21323s = 1;
        this.f21327w = false;
        this.f21328x = false;
        this.f21329y = false;
        this.f21330z = true;
        this.f21315A = -1;
        this.f21316B = Integer.MIN_VALUE;
        this.f21318D = null;
        this.f21319E = new a();
        this.f21320F = new b();
        this.f21321G = 2;
        this.f21322H = new int[2];
        K2(i10);
        L2(z10);
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f21323s = 1;
        this.f21327w = false;
        this.f21328x = false;
        this.f21329y = false;
        this.f21330z = true;
        this.f21315A = -1;
        this.f21316B = Integer.MIN_VALUE;
        this.f21318D = null;
        this.f21319E = new a();
        this.f21320F = new b();
        this.f21321G = 2;
        this.f21322H = new int[2];
        RecyclerView.p.d dVarP0 = RecyclerView.p.p0(context, attributeSet, i10, i11);
        K2(dVarP0.f21525a);
        L2(dVarP0.f21527c);
        M2(dVarP0.f21528d);
    }

    void B2(RecyclerView.w wVar, RecyclerView.B b10, a aVar, int i10) {
    }
}
