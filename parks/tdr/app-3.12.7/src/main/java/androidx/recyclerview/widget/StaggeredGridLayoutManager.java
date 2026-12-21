package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.p implements RecyclerView.A.b {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private BitSet f21551B;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f21556G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f21557H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private e f21558I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f21559J;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private int[] f21564Z;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    f[] f21567t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    t f21568u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    t f21569v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f21570w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f21571x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final o f21572y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f21566s = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f21573z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f21550A = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    int f21552C = -1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f21553D = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    d f21554E = new d();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f21555F = 2;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final Rect f21560V = new Rect();

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final b f21561W = new b();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f21562X = false;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f21563Y = true;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Runnable f21565i0 = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.b2();
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f21577c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f21578d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f21579e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f21580f;

        b() {
            c();
        }

        void a() {
            this.f21576b = this.f21577c ? StaggeredGridLayoutManager.this.f21568u.i() : StaggeredGridLayoutManager.this.f21568u.m();
        }

        void b(int i10) {
            if (this.f21577c) {
                this.f21576b = StaggeredGridLayoutManager.this.f21568u.i() - i10;
            } else {
                this.f21576b = StaggeredGridLayoutManager.this.f21568u.m() + i10;
            }
        }

        void c() {
            this.f21575a = -1;
            this.f21576b = Integer.MIN_VALUE;
            this.f21577c = false;
            this.f21578d = false;
            this.f21579e = false;
            int[] iArr = this.f21580f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f21580f;
            if (iArr == null || iArr.length < length) {
                this.f21580f = new int[StaggeredGridLayoutManager.this.f21567t.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f21580f[i10] = fVarArr[i10].p(Integer.MIN_VALUE);
            }
        }
    }

    public static class c extends RecyclerView.q {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        f f21582e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f21583f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public boolean e() {
            return this.f21583f;
        }

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21591b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21592c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int[] f21593d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f21594e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f21595f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List<d.a> f21596g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f21597h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f21598i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f21599j;

        class a implements Parcelable.Creator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e() {
        }

        void a() {
            this.f21593d = null;
            this.f21592c = 0;
            this.f21590a = -1;
            this.f21591b = -1;
        }

        void b() {
            this.f21593d = null;
            this.f21592c = 0;
            this.f21594e = 0;
            this.f21595f = null;
            this.f21596g = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f21590a);
            parcel.writeInt(this.f21591b);
            parcel.writeInt(this.f21592c);
            if (this.f21592c > 0) {
                parcel.writeIntArray(this.f21593d);
            }
            parcel.writeInt(this.f21594e);
            if (this.f21594e > 0) {
                parcel.writeIntArray(this.f21595f);
            }
            parcel.writeInt(this.f21597h ? 1 : 0);
            parcel.writeInt(this.f21598i ? 1 : 0);
            parcel.writeInt(this.f21599j ? 1 : 0);
            parcel.writeList(this.f21596g);
        }

        e(Parcel parcel) {
            this.f21590a = parcel.readInt();
            this.f21591b = parcel.readInt();
            int i10 = parcel.readInt();
            this.f21592c = i10;
            if (i10 > 0) {
                int[] iArr = new int[i10];
                this.f21593d = iArr;
                parcel.readIntArray(iArr);
            }
            int i11 = parcel.readInt();
            this.f21594e = i11;
            if (i11 > 0) {
                int[] iArr2 = new int[i11];
                this.f21595f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f21597h = parcel.readInt() == 1;
            this.f21598i = parcel.readInt() == 1;
            this.f21599j = parcel.readInt() == 1;
            this.f21596g = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f21592c = eVar.f21592c;
            this.f21590a = eVar.f21590a;
            this.f21591b = eVar.f21591b;
            this.f21593d = eVar.f21593d;
            this.f21594e = eVar.f21594e;
            this.f21595f = eVar.f21595f;
            this.f21597h = eVar.f21597h;
            this.f21598i = eVar.f21598i;
            this.f21599j = eVar.f21599j;
            this.f21596g = eVar.f21596g;
        }
    }

    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList<View> f21600a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f21601b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f21602c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f21603d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f21604e;

        f(int i10) {
            this.f21604e = i10;
        }

        void a(View view) {
            c cVarN = n(view);
            cVarN.f21582e = this;
            this.f21600a.add(view);
            this.f21602c = Integer.MIN_VALUE;
            if (this.f21600a.size() == 1) {
                this.f21601b = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f21603d += StaggeredGridLayoutManager.this.f21568u.e(view);
            }
        }

        void b(boolean z10, int i10) {
            int iL = z10 ? l(Integer.MIN_VALUE) : p(Integer.MIN_VALUE);
            e();
            if (iL == Integer.MIN_VALUE) {
                return;
            }
            if (!z10 || iL >= StaggeredGridLayoutManager.this.f21568u.i()) {
                if (z10 || iL <= StaggeredGridLayoutManager.this.f21568u.m()) {
                    if (i10 != Integer.MIN_VALUE) {
                        iL += i10;
                    }
                    this.f21602c = iL;
                    this.f21601b = iL;
                }
            }
        }

        void c() {
            d.a aVarF;
            ArrayList<View> arrayList = this.f21600a;
            View view = arrayList.get(arrayList.size() - 1);
            c cVarN = n(view);
            this.f21602c = StaggeredGridLayoutManager.this.f21568u.d(view);
            if (cVarN.f21583f && (aVarF = StaggeredGridLayoutManager.this.f21554E.f(cVarN.a())) != null && aVarF.f21587b == 1) {
                this.f21602c += aVarF.a(this.f21604e);
            }
        }

        void d() {
            d.a aVarF;
            View view = this.f21600a.get(0);
            c cVarN = n(view);
            this.f21601b = StaggeredGridLayoutManager.this.f21568u.g(view);
            if (cVarN.f21583f && (aVarF = StaggeredGridLayoutManager.this.f21554E.f(cVarN.a())) != null && aVarF.f21587b == -1) {
                this.f21601b -= aVarF.a(this.f21604e);
            }
        }

        void e() {
            this.f21600a.clear();
            q();
            this.f21603d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.f21573z ? i(this.f21600a.size() - 1, -1, true) : i(0, this.f21600a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.f21573z ? i(0, this.f21600a.size(), true) : i(this.f21600a.size() - 1, -1, true);
        }

        int h(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int iM = StaggeredGridLayoutManager.this.f21568u.m();
            int i12 = StaggeredGridLayoutManager.this.f21568u.i();
            int i13 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = this.f21600a.get(i10);
                int iG = StaggeredGridLayoutManager.this.f21568u.g(view);
                int iD = StaggeredGridLayoutManager.this.f21568u.d(view);
                boolean z13 = false;
                boolean z14 = !z12 ? iG >= i12 : iG > i12;
                if (!z12 ? iD > iM : iD >= iM) {
                    z13 = true;
                }
                if (z14 && z13) {
                    if (z10 && z11) {
                        if (iG >= iM && iD <= i12) {
                            return StaggeredGridLayoutManager.this.o0(view);
                        }
                    } else {
                        if (z11) {
                            return StaggeredGridLayoutManager.this.o0(view);
                        }
                        if (iG < iM || iD > i12) {
                            return StaggeredGridLayoutManager.this.o0(view);
                        }
                    }
                }
                i10 += i13;
            }
            return -1;
        }

        int i(int i10, int i11, boolean z10) {
            return h(i10, i11, false, false, z10);
        }

        public int j() {
            return this.f21603d;
        }

        int k() {
            int i10 = this.f21602c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            c();
            return this.f21602c;
        }

        int l(int i10) {
            int i11 = this.f21602c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f21600a.size() == 0) {
                return i10;
            }
            c();
            return this.f21602c;
        }

        public View m(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.f21600a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f21600a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f21573z && staggeredGridLayoutManager.o0(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f21573z && staggeredGridLayoutManager2.o0(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f21600a.size();
            int i12 = 0;
            while (i12 < size2) {
                View view3 = this.f21600a.get(i12);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f21573z && staggeredGridLayoutManager3.o0(view3) <= i10) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f21573z && staggeredGridLayoutManager4.o0(view3) >= i10) || !view3.hasFocusable()) {
                    break;
                }
                i12++;
                view = view3;
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i10 = this.f21601b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            d();
            return this.f21601b;
        }

        int p(int i10) {
            int i11 = this.f21601b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f21600a.size() == 0) {
                return i10;
            }
            d();
            return this.f21601b;
        }

        void q() {
            this.f21601b = Integer.MIN_VALUE;
            this.f21602c = Integer.MIN_VALUE;
        }

        void r(int i10) {
            int i11 = this.f21601b;
            if (i11 != Integer.MIN_VALUE) {
                this.f21601b = i11 + i10;
            }
            int i12 = this.f21602c;
            if (i12 != Integer.MIN_VALUE) {
                this.f21602c = i12 + i10;
            }
        }

        void s() {
            int size = this.f21600a.size();
            View viewRemove = this.f21600a.remove(size - 1);
            c cVarN = n(viewRemove);
            cVarN.f21582e = null;
            if (cVarN.c() || cVarN.b()) {
                this.f21603d -= StaggeredGridLayoutManager.this.f21568u.e(viewRemove);
            }
            if (size == 1) {
                this.f21601b = Integer.MIN_VALUE;
            }
            this.f21602c = Integer.MIN_VALUE;
        }

        void t() {
            View viewRemove = this.f21600a.remove(0);
            c cVarN = n(viewRemove);
            cVarN.f21582e = null;
            if (this.f21600a.size() == 0) {
                this.f21602c = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f21603d -= StaggeredGridLayoutManager.this.f21568u.e(viewRemove);
            }
            this.f21601b = Integer.MIN_VALUE;
        }

        void u(View view) {
            c cVarN = n(view);
            cVarN.f21582e = this;
            this.f21600a.add(0, view);
            this.f21601b = Integer.MIN_VALUE;
            if (this.f21600a.size() == 1) {
                this.f21602c = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f21603d += StaggeredGridLayoutManager.this.f21568u.e(view);
            }
        }

        void v(int i10) {
            this.f21601b = i10;
            this.f21602c = i10;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.p.d dVarP0 = RecyclerView.p.p0(context, attributeSet, i10, i11);
        Q2(dVarP0.f21525a);
        S2(dVarP0.f21526b);
        R2(dVarP0.f21527c);
        this.f21572y = new o();
        j2();
    }

    private void D2(View view, int i10, int i11, boolean z10) {
        u(view, this.f21560V);
        c cVar = (c) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.f21560V;
        int iA3 = a3(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.f21560V;
        int iA4 = a3(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z10 ? Q1(view, iA3, iA4, cVar) : O1(view, iA3, iA4, cVar)) {
            view.measure(iA3, iA4);
        }
    }

    private void E2(View view, c cVar, boolean z10) {
        if (cVar.f21583f) {
            if (this.f21570w == 1) {
                D2(view, this.f21559J, RecyclerView.p.V(h0(), i0(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
                return;
            } else {
                D2(view, RecyclerView.p.V(v0(), w0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.f21559J, z10);
                return;
            }
        }
        if (this.f21570w == 1) {
            D2(view, RecyclerView.p.V(this.f21571x, w0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.p.V(h0(), i0(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
        } else {
            D2(view, RecyclerView.p.V(v0(), w0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.p.V(this.f21571x, i0(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    private void F2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        boolean z11;
        e eVar;
        b bVar = this.f21561W;
        if (!(this.f21558I == null && this.f21552C == -1) && b10.b() == 0) {
            t1(wVar);
            bVar.c();
            return;
        }
        boolean z12 = (bVar.f21579e && this.f21552C == -1 && this.f21558I == null) ? false : true;
        if (z12) {
            bVar.c();
            if (this.f21558I != null) {
                W1(bVar);
            } else {
                N2();
                bVar.f21577c = this.f21550A;
            }
            W2(b10, bVar);
            bVar.f21579e = true;
        }
        if (this.f21558I == null && this.f21552C == -1 && (bVar.f21577c != this.f21556G || C2() != this.f21557H)) {
            this.f21554E.b();
            bVar.f21578d = true;
        }
        if (U() > 0 && ((eVar = this.f21558I) == null || eVar.f21592c < 1)) {
            if (bVar.f21578d) {
                for (int i10 = 0; i10 < this.f21566s; i10++) {
                    this.f21567t[i10].e();
                    int i11 = bVar.f21576b;
                    if (i11 != Integer.MIN_VALUE) {
                        this.f21567t[i10].v(i11);
                    }
                }
            } else if (z12 || this.f21561W.f21580f == null) {
                for (int i12 = 0; i12 < this.f21566s; i12++) {
                    this.f21567t[i12].b(this.f21550A, bVar.f21576b);
                }
                this.f21561W.d(this.f21567t);
            } else {
                for (int i13 = 0; i13 < this.f21566s; i13++) {
                    f fVar = this.f21567t[i13];
                    fVar.e();
                    fVar.v(this.f21561W.f21580f[i13]);
                }
            }
        }
        H(wVar);
        this.f21572y.f21841a = false;
        this.f21562X = false;
        Y2(this.f21569v.n());
        X2(bVar.f21575a, b10);
        if (bVar.f21577c) {
            P2(-1);
            k2(wVar, this.f21572y, b10);
            P2(1);
            o oVar = this.f21572y;
            oVar.f21843c = bVar.f21575a + oVar.f21844d;
            k2(wVar, oVar, b10);
        } else {
            P2(1);
            k2(wVar, this.f21572y, b10);
            P2(-1);
            o oVar2 = this.f21572y;
            oVar2.f21843c = bVar.f21575a + oVar2.f21844d;
            k2(wVar, oVar2, b10);
        }
        M2();
        if (U() > 0) {
            if (this.f21550A) {
                q2(wVar, b10, true);
                r2(wVar, b10, false);
            } else {
                r2(wVar, b10, true);
                q2(wVar, b10, false);
            }
        }
        if (z10 && !b10.e() && this.f21555F != 0 && U() > 0 && (this.f21562X || A2() != null)) {
            x1(this.f21565i0);
            z11 = b2();
        }
        if (b10.e()) {
            this.f21561W.c();
        }
        this.f21556G = bVar.f21577c;
        this.f21557H = C2();
        if (z11) {
            this.f21561W.c();
            F2(wVar, b10, false);
        }
    }

    private boolean G2(int i10) {
        if (this.f21570w == 0) {
            return (i10 == -1) != this.f21550A;
        }
        return ((i10 == -1) == this.f21550A) == C2();
    }

    private void I2(View view) {
        for (int i10 = this.f21566s - 1; i10 >= 0; i10--) {
            this.f21567t[i10].u(view);
        }
    }

    private void J2(RecyclerView.w wVar, o oVar) {
        int iMin;
        if (!oVar.f21841a || oVar.f21849i) {
            return;
        }
        if (oVar.f21842b == 0) {
            if (oVar.f21845e == -1) {
                K2(wVar, oVar.f21847g);
                return;
            } else {
                L2(wVar, oVar.f21846f);
                return;
            }
        }
        if (oVar.f21845e == -1) {
            int i10 = oVar.f21846f;
            int iV2 = i10 - v2(i10);
            K2(wVar, iV2 < 0 ? oVar.f21847g : oVar.f21847g - Math.min(iV2, oVar.f21842b));
        } else {
            int iW2 = w2(oVar.f21847g) - oVar.f21847g;
            if (iW2 < 0) {
                iMin = oVar.f21846f;
            } else {
                iMin = Math.min(iW2, oVar.f21842b) + oVar.f21846f;
            }
            L2(wVar, iMin);
        }
    }

    private void K2(RecyclerView.w wVar, int i10) {
        for (int iU = U() - 1; iU >= 0; iU--) {
            View viewT = T(iU);
            if (this.f21568u.g(viewT) < i10 || this.f21568u.q(viewT) < i10) {
                return;
            }
            c cVar = (c) viewT.getLayoutParams();
            if (cVar.f21583f) {
                for (int i11 = 0; i11 < this.f21566s; i11++) {
                    if (this.f21567t[i11].f21600a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f21566s; i12++) {
                    this.f21567t[i12].s();
                }
            } else if (cVar.f21582e.f21600a.size() == 1) {
                return;
            } else {
                cVar.f21582e.s();
            }
            v1(viewT, wVar);
        }
    }

    private void L2(RecyclerView.w wVar, int i10) {
        while (U() > 0) {
            View viewT = T(0);
            if (this.f21568u.d(viewT) > i10 || this.f21568u.p(viewT) > i10) {
                return;
            }
            c cVar = (c) viewT.getLayoutParams();
            if (cVar.f21583f) {
                for (int i11 = 0; i11 < this.f21566s; i11++) {
                    if (this.f21567t[i11].f21600a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f21566s; i12++) {
                    this.f21567t[i12].t();
                }
            } else if (cVar.f21582e.f21600a.size() == 1) {
                return;
            } else {
                cVar.f21582e.t();
            }
            v1(viewT, wVar);
        }
    }

    private void M2() {
        if (this.f21569v.k() == 1073741824) {
            return;
        }
        int iU = U();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < iU; i10++) {
            View viewT = T(i10);
            float fE = this.f21569v.e(viewT);
            if (fE >= fMax) {
                if (((c) viewT.getLayoutParams()).e()) {
                    fE = (fE * 1.0f) / this.f21566s;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i11 = this.f21571x;
        int iRound = Math.round(fMax * this.f21566s);
        if (this.f21569v.k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f21569v.n());
        }
        Y2(iRound);
        if (this.f21571x == i11) {
            return;
        }
        for (int i12 = 0; i12 < iU; i12++) {
            View viewT2 = T(i12);
            c cVar = (c) viewT2.getLayoutParams();
            if (!cVar.f21583f) {
                if (C2() && this.f21570w == 1) {
                    int i13 = this.f21566s;
                    int i14 = cVar.f21582e.f21604e;
                    viewT2.offsetLeftAndRight(((-((i13 - 1) - i14)) * this.f21571x) - ((-((i13 - 1) - i14)) * i11));
                } else {
                    int i15 = cVar.f21582e.f21604e;
                    int i16 = this.f21571x * i15;
                    int i17 = i15 * i11;
                    if (this.f21570w == 1) {
                        viewT2.offsetLeftAndRight(i16 - i17);
                    } else {
                        viewT2.offsetTopAndBottom(i16 - i17);
                    }
                }
            }
        }
    }

    private void N2() {
        if (this.f21570w == 1 || !C2()) {
            this.f21550A = this.f21573z;
        } else {
            this.f21550A = !this.f21573z;
        }
    }

    private void P2(int i10) {
        o oVar = this.f21572y;
        oVar.f21845e = i10;
        oVar.f21844d = this.f21550A != (i10 == -1) ? -1 : 1;
    }

    private void T2(int i10, int i11) {
        for (int i12 = 0; i12 < this.f21566s; i12++) {
            if (!this.f21567t[i12].f21600a.isEmpty()) {
                Z2(this.f21567t[i12], i10, i11);
            }
        }
    }

    private boolean U2(RecyclerView.B b10, b bVar) {
        bVar.f21575a = this.f21556G ? p2(b10.b()) : l2(b10.b());
        bVar.f21576b = Integer.MIN_VALUE;
        return true;
    }

    private void V1(View view) {
        for (int i10 = this.f21566s - 1; i10 >= 0; i10--) {
            this.f21567t[i10].a(view);
        }
    }

    private void W1(b bVar) {
        e eVar = this.f21558I;
        int i10 = eVar.f21592c;
        if (i10 > 0) {
            if (i10 == this.f21566s) {
                for (int i11 = 0; i11 < this.f21566s; i11++) {
                    this.f21567t[i11].e();
                    e eVar2 = this.f21558I;
                    int i12 = eVar2.f21593d[i11];
                    if (i12 != Integer.MIN_VALUE) {
                        i12 += eVar2.f21598i ? this.f21568u.i() : this.f21568u.m();
                    }
                    this.f21567t[i11].v(i12);
                }
            } else {
                eVar.b();
                e eVar3 = this.f21558I;
                eVar3.f21590a = eVar3.f21591b;
            }
        }
        e eVar4 = this.f21558I;
        this.f21557H = eVar4.f21599j;
        R2(eVar4.f21597h);
        N2();
        e eVar5 = this.f21558I;
        int i13 = eVar5.f21590a;
        if (i13 != -1) {
            this.f21552C = i13;
            bVar.f21577c = eVar5.f21598i;
        } else {
            bVar.f21577c = this.f21550A;
        }
        if (eVar5.f21594e > 1) {
            d dVar = this.f21554E;
            dVar.f21584a = eVar5.f21595f;
            dVar.f21585b = eVar5.f21596g;
        }
    }

    private void X2(int i10, RecyclerView.B b10) {
        int iN;
        int iN2;
        int iC;
        o oVar = this.f21572y;
        boolean z10 = false;
        oVar.f21842b = 0;
        oVar.f21843c = i10;
        if (!F0() || (iC = b10.c()) == -1) {
            iN = 0;
            iN2 = 0;
        } else {
            if (this.f21550A == (iC < i10)) {
                iN = this.f21568u.n();
                iN2 = 0;
            } else {
                iN2 = this.f21568u.n();
                iN = 0;
            }
        }
        if (X()) {
            this.f21572y.f21846f = this.f21568u.m() - iN2;
            this.f21572y.f21847g = this.f21568u.i() + iN;
        } else {
            this.f21572y.f21847g = this.f21568u.h() + iN;
            this.f21572y.f21846f = -iN2;
        }
        o oVar2 = this.f21572y;
        oVar2.f21848h = false;
        oVar2.f21841a = true;
        if (this.f21568u.k() == 0 && this.f21568u.h() == 0) {
            z10 = true;
        }
        oVar2.f21849i = z10;
    }

    private void Z1(View view, c cVar, o oVar) {
        if (oVar.f21845e == 1) {
            if (cVar.f21583f) {
                V1(view);
                return;
            } else {
                cVar.f21582e.a(view);
                return;
            }
        }
        if (cVar.f21583f) {
            I2(view);
        } else {
            cVar.f21582e.u(view);
        }
    }

    private void Z2(f fVar, int i10, int i11) {
        int iJ = fVar.j();
        if (i10 == -1) {
            if (fVar.o() + iJ <= i11) {
                this.f21551B.set(fVar.f21604e, false);
            }
        } else if (fVar.k() - iJ >= i11) {
            this.f21551B.set(fVar.f21604e, false);
        }
    }

    private int a2(int i10) {
        if (U() == 0) {
            return this.f21550A ? 1 : -1;
        }
        return (i10 < s2()) != this.f21550A ? -1 : 1;
    }

    private int a3(int i10, int i11, int i12) {
        int mode;
        return (!(i11 == 0 && i12 == 0) && ((mode = View.MeasureSpec.getMode(i10)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    private boolean c2(f fVar) {
        if (this.f21550A) {
            if (fVar.k() < this.f21568u.i()) {
                ArrayList<View> arrayList = fVar.f21600a;
                return !fVar.n(arrayList.get(arrayList.size() - 1)).f21583f;
            }
        } else if (fVar.o() > this.f21568u.m()) {
            return !fVar.n(fVar.f21600a.get(0)).f21583f;
        }
        return false;
    }

    private int d2(RecyclerView.B b10) {
        if (U() == 0) {
            return 0;
        }
        return w.a(b10, this.f21568u, n2(!this.f21563Y), m2(!this.f21563Y), this, this.f21563Y);
    }

    private int e2(RecyclerView.B b10) {
        if (U() == 0) {
            return 0;
        }
        return w.b(b10, this.f21568u, n2(!this.f21563Y), m2(!this.f21563Y), this, this.f21563Y, this.f21550A);
    }

    private int f2(RecyclerView.B b10) {
        if (U() == 0) {
            return 0;
        }
        return w.c(b10, this.f21568u, n2(!this.f21563Y), m2(!this.f21563Y), this, this.f21563Y);
    }

    private int g2(int i10) {
        if (i10 == 1) {
            return (this.f21570w != 1 && C2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f21570w != 1 && C2()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f21570w == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f21570w == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f21570w == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f21570w == 0 ? 1 : Integer.MIN_VALUE;
    }

    private d.a h2(int i10) {
        d.a aVar = new d.a();
        aVar.f21588c = new int[this.f21566s];
        for (int i11 = 0; i11 < this.f21566s; i11++) {
            aVar.f21588c[i11] = i10 - this.f21567t[i11].l(i10);
        }
        return aVar;
    }

    private d.a i2(int i10) {
        d.a aVar = new d.a();
        aVar.f21588c = new int[this.f21566s];
        for (int i11 = 0; i11 < this.f21566s; i11++) {
            aVar.f21588c[i11] = this.f21567t[i11].p(i10) - i10;
        }
        return aVar;
    }

    private void j2() {
        this.f21568u = t.b(this, this.f21570w);
        this.f21569v = t.b(this, 1 - this.f21570w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$p, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    private int k2(RecyclerView.w wVar, o oVar, RecyclerView.B b10) {
        int i10;
        int iU2;
        f fVarY2;
        int iX2;
        int iE;
        int iM;
        int iE2;
        ?? r10;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r11 = 0;
        staggeredGridLayoutManager.f21551B.set(0, staggeredGridLayoutManager.f21566s, true);
        if (staggeredGridLayoutManager.f21572y.f21849i) {
            i10 = oVar.f21845e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i10 = oVar.f21845e == 1 ? oVar.f21847g + oVar.f21842b : oVar.f21846f - oVar.f21842b;
        }
        int i11 = i10;
        staggeredGridLayoutManager.T2(oVar.f21845e, i11);
        int i12 = staggeredGridLayoutManager.f21550A ? staggeredGridLayoutManager.f21568u.i() : staggeredGridLayoutManager.f21568u.m();
        boolean z10 = false;
        ?? r12 = staggeredGridLayoutManager;
        while (oVar.a(b10) && (r12.f21572y.f21849i || !r12.f21551B.isEmpty())) {
            View viewB = oVar.b(wVar);
            c cVar = (c) viewB.getLayoutParams();
            int iA = cVar.a();
            int iG = r12.f21554E.g(iA);
            ?? r13 = iG == -1 ? 1 : r11;
            if (r13 != 0) {
                fVarY2 = cVar.f21583f ? r12.f21567t[r11] : r12.y2(oVar);
                r12.f21554E.n(iA, fVarY2);
            } else {
                fVarY2 = r12.f21567t[iG];
            }
            f fVar = fVarY2;
            cVar.f21582e = fVar;
            if (oVar.f21845e == 1) {
                r12.o(viewB);
            } else {
                r12.p(viewB, r11);
            }
            r12.E2(viewB, cVar, r11);
            if (oVar.f21845e == 1) {
                iE = cVar.f21583f ? r12.u2(i12) : fVar.l(i12);
                iX2 = r12.f21568u.e(viewB) + iE;
                if (r13 != 0 && cVar.f21583f) {
                    d.a aVarH2 = r12.h2(iE);
                    aVarH2.f21587b = -1;
                    aVarH2.f21586a = iA;
                    r12.f21554E.a(aVarH2);
                }
            } else {
                iX2 = cVar.f21583f ? r12.x2(i12) : fVar.p(i12);
                iE = iX2 - r12.f21568u.e(viewB);
                if (r13 != 0 && cVar.f21583f) {
                    d.a aVarI2 = r12.i2(iX2);
                    aVarI2.f21587b = 1;
                    aVarI2.f21586a = iA;
                    r12.f21554E.a(aVarI2);
                }
            }
            if (cVar.f21583f && oVar.f21844d == -1) {
                if (r13 != 0) {
                    r12.f21562X = true;
                } else {
                    if (!(oVar.f21845e == 1 ? r12.X1() : r12.Y1())) {
                        d.a aVarF = r12.f21554E.f(iA);
                        if (aVarF != null) {
                            aVarF.f21589d = true;
                        }
                        r12.f21562X = true;
                    }
                }
            }
            r12.Z1(viewB, cVar, oVar);
            if (r12.C2() && r12.f21570w == 1) {
                iE2 = cVar.f21583f ? r12.f21569v.i() : r12.f21569v.i() - (((r12.f21566s - 1) - fVar.f21604e) * r12.f21571x);
                iM = iE2 - r12.f21569v.e(viewB);
            } else {
                iM = cVar.f21583f ? r12.f21569v.m() : (fVar.f21604e * r12.f21571x) + r12.f21569v.m();
                iE2 = r12.f21569v.e(viewB) + iM;
            }
            int i13 = iE2;
            int i14 = iM;
            if (r12.f21570w == 1) {
                r12.H0(viewB, i14, iE, i13, iX2);
                r10 = this;
            } else {
                r12.H0(viewB, iE, i14, iX2, i13);
                r10 = r12;
            }
            if (cVar.f21583f) {
                r10.T2(r10.f21572y.f21845e, i11);
            } else {
                r10.Z2(fVar, r10.f21572y.f21845e, i11);
            }
            r10.J2(wVar, r10.f21572y);
            if (r10.f21572y.f21848h && viewB.hasFocusable()) {
                if (cVar.f21583f) {
                    r10.f21551B.clear();
                } else {
                    r10.f21551B.set(fVar.f21604e, false);
                }
            }
            z10 = true;
            r11 = 0;
            r12 = r10;
        }
        if (!z10) {
            r12.J2(wVar, r12.f21572y);
        }
        if (r12.f21572y.f21845e == -1) {
            iU2 = r12.f21568u.m() - r12.x2(r12.f21568u.m());
        } else {
            iU2 = r12.u2(r12.f21568u.i()) - r12.f21568u.i();
        }
        if (iU2 > 0) {
            return Math.min(oVar.f21842b, iU2);
        }
        return 0;
    }

    private int l2(int i10) {
        int iU = U();
        for (int i11 = 0; i11 < iU; i11++) {
            int iO0 = o0(T(i11));
            if (iO0 >= 0 && iO0 < i10) {
                return iO0;
            }
        }
        return 0;
    }

    private int p2(int i10) {
        for (int iU = U() - 1; iU >= 0; iU--) {
            int iO0 = o0(T(iU));
            if (iO0 >= 0 && iO0 < i10) {
                return iO0;
            }
        }
        return 0;
    }

    private void q2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int i10;
        int iU2 = u2(Integer.MIN_VALUE);
        if (iU2 != Integer.MIN_VALUE && (i10 = this.f21568u.i() - iU2) > 0) {
            int i11 = i10 - (-O2(-i10, wVar, b10));
            if (!z10 || i11 <= 0) {
                return;
            }
            this.f21568u.r(i11);
        }
    }

    private void r2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int iM;
        int iX2 = x2(Integer.MAX_VALUE);
        if (iX2 != Integer.MAX_VALUE && (iM = iX2 - this.f21568u.m()) > 0) {
            int iO2 = iM - O2(iM, wVar, b10);
            if (!z10 || iO2 <= 0) {
                return;
            }
            this.f21568u.r(-iO2);
        }
    }

    private int u2(int i10) {
        int iL = this.f21567t[0].l(i10);
        for (int i11 = 1; i11 < this.f21566s; i11++) {
            int iL2 = this.f21567t[i11].l(i10);
            if (iL2 > iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int v2(int i10) {
        int iP = this.f21567t[0].p(i10);
        for (int i11 = 1; i11 < this.f21566s; i11++) {
            int iP2 = this.f21567t[i11].p(i10);
            if (iP2 > iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private int w2(int i10) {
        int iL = this.f21567t[0].l(i10);
        for (int i11 = 1; i11 < this.f21566s; i11++) {
            int iL2 = this.f21567t[i11].l(i10);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int x2(int i10) {
        int iP = this.f21567t[0].p(i10);
        for (int i11 = 1; i11 < this.f21566s; i11++) {
            int iP2 = this.f21567t[i11].p(i10);
            if (iP2 < iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private f y2(o oVar) {
        int i10;
        int i11;
        int i12;
        if (G2(oVar.f21845e)) {
            i11 = this.f21566s - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = this.f21566s;
            i11 = 0;
            i12 = 1;
        }
        f fVar = null;
        if (oVar.f21845e == 1) {
            int iM = this.f21568u.m();
            int i13 = Integer.MAX_VALUE;
            while (i11 != i10) {
                f fVar2 = this.f21567t[i11];
                int iL = fVar2.l(iM);
                if (iL < i13) {
                    fVar = fVar2;
                    i13 = iL;
                }
                i11 += i12;
            }
            return fVar;
        }
        int i14 = this.f21568u.i();
        int i15 = Integer.MIN_VALUE;
        while (i11 != i10) {
            f fVar3 = this.f21567t[i11];
            int iP = fVar3.p(i14);
            if (iP > i15) {
                fVar = fVar3;
                i15 = iP;
            }
            i11 += i12;
        }
        return fVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private void z2(int i10, int i11, int i12) {
        int i13;
        int i14;
        int iT2;
        int iT3 = this.f21550A ? t2() : s2();
        if (i12 == 8) {
            if (i10 < i11) {
                i13 = i11 + 1;
            } else {
                i13 = i10 + 1;
                i14 = i11;
            }
            this.f21554E.h(i14);
            if (i12 != 1) {
                this.f21554E.j(i10, i11);
            } else if (i12 != 2) {
                this.f21554E.k(i10, i11);
            } else if (i12 == 8) {
                this.f21554E.k(i10, 1);
                this.f21554E.j(i11, 1);
            }
            if (i13 <= iT3) {
                return;
            }
            if (this.f21550A) {
                iT2 = s2();
            } else {
                iT2 = t2();
            }
            if (i14 <= iT2) {
                C1();
            }
        }
        i13 = i10 + i11;
        i14 = i10;
        this.f21554E.h(i14);
        if (i12 != 1) {
            this.f21554E.j(i10, i11);
        } else if (i12 != 2) {
            this.f21554E.k(i10, i11);
        } else if (i12 == 8) {
            this.f21554E.k(i10, 1);
            this.f21554E.j(i11, 1);
        }
        if (i13 <= iT3) {
            return;
        }
        if (this.f21550A) {
            iT2 = s2();
        } else {
            iT2 = t2();
        }
        if (i14 <= iT2) {
            C1();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    View A2() {
        int i10;
        View viewT;
        int iG;
        int iG2;
        boolean z10;
        boolean z11;
        int iD;
        int iD2;
        int iU = U();
        int i11 = iU - 1;
        BitSet bitSet = new BitSet(this.f21566s);
        bitSet.set(0, this.f21566s, true);
        byte b10 = (this.f21570w == 1 && C2()) ? (byte) 1 : (byte) -1;
        if (this.f21550A) {
            iU = -1;
        } else {
            i11 = 0;
        }
        int i12 = i11 < iU ? 1 : -1;
        while (i11 != iU) {
            View viewT2 = T(i11);
            c cVar = (c) viewT2.getLayoutParams();
            if (!bitSet.get(cVar.f21582e.f21604e)) {
                if (!cVar.f21583f && (i10 = i11 + i12) != iU) {
                    viewT = T(i10);
                    if (this.f21550A) {
                        iD = this.f21568u.d(viewT2);
                        iD2 = this.f21568u.d(viewT);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (cVar.f21582e.f21604e - ((c) viewT.getLayoutParams()).f21582e.f21604e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = this.f21568u.g(viewT2);
                        iG2 = this.f21568u.g(viewT);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (cVar.f21582e.f21604e - ((c) viewT.getLayoutParams()).f21582e.f21604e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            } else if (!c2(cVar.f21582e)) {
                bitSet.clear(cVar.f21582e.f21604e);
                if (!cVar.f21583f) {
                    viewT = T(i10);
                    if (this.f21550A) {
                        iD = this.f21568u.d(viewT2);
                        iD2 = this.f21568u.d(viewT);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (cVar.f21582e.f21604e - ((c) viewT.getLayoutParams()).f21582e.f21604e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = this.f21568u.g(viewT2);
                        iG2 = this.f21568u.g(viewT);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (cVar.f21582e.f21604e - ((c) viewT.getLayoutParams()).f21582e.f21604e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            }
            return viewT2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int B(RecyclerView.B b10) {
        return d2(b10);
    }

    public void B2() {
        this.f21554E.b();
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int C(RecyclerView.B b10) {
        return e2(b10);
    }

    boolean C2() {
        return k0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int D(RecyclerView.B b10) {
        return f2(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int E(RecyclerView.B b10) {
        return d2(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int F(RecyclerView.B b10) {
        return e2(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int F1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        return O2(i10, wVar, b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int G(RecyclerView.B b10) {
        return f2(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G1(int i10) {
        e eVar = this.f21558I;
        if (eVar != null && eVar.f21590a != i10) {
            eVar.a();
        }
        this.f21552C = i10;
        this.f21553D = Integer.MIN_VALUE;
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int H1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        return O2(i10, wVar, b10);
    }

    void H2(int i10, RecyclerView.B b10) {
        int iS2;
        int i11;
        if (i10 > 0) {
            iS2 = t2();
            i11 = 1;
        } else {
            iS2 = s2();
            i11 = -1;
        }
        this.f21572y.f21841a = true;
        X2(iS2, b10);
        P2(i11);
        o oVar = this.f21572y;
        oVar.f21843c = iS2 + oVar.f21844d;
        oVar.f21842b = Math.abs(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void K0(int i10) {
        super.K0(i10);
        for (int i11 = 0; i11 < this.f21566s; i11++) {
            this.f21567t[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void L0(int i10) {
        super.L0(i10);
        for (int i11 = 0; i11 < this.f21566s; i11++) {
            this.f21567t[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void L1(Rect rect, int i10, int i11) {
        int iY;
        int iY2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f21570w == 1) {
            iY2 = RecyclerView.p.y(i11, rect.height() + paddingTop, m0());
            iY = RecyclerView.p.y(i10, (this.f21571x * this.f21566s) + paddingLeft, n0());
        } else {
            iY = RecyclerView.p.y(i10, rect.width() + paddingLeft, n0());
            iY2 = RecyclerView.p.y(i11, (this.f21571x * this.f21566s) + paddingTop, m0());
        }
        K1(iY, iY2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M0(RecyclerView.h hVar, RecyclerView.h hVar2) {
        this.f21554E.b();
        for (int i10 = 0; i10 < this.f21566s; i10++) {
            this.f21567t[i10].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q O() {
        return this.f21570w == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    int O2(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (U() == 0 || i10 == 0) {
            return 0;
        }
        H2(i10, b10);
        int iK2 = k2(wVar, this.f21572y, b10);
        if (this.f21572y.f21842b >= iK2) {
            i10 = i10 < 0 ? -iK2 : iK2;
        }
        this.f21568u.r(-i10);
        this.f21556G = this.f21550A;
        o oVar = this.f21572y;
        oVar.f21842b = 0;
        J2(wVar, oVar);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q P(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q Q(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Q0(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.Q0(recyclerView, wVar);
        x1(this.f21565i0);
        for (int i10 = 0; i10 < this.f21566s; i10++) {
            this.f21567t[i10].e();
        }
        recyclerView.requestLayout();
    }

    public void Q2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        r(null);
        if (i10 == this.f21570w) {
            return;
        }
        this.f21570w = i10;
        t tVar = this.f21568u;
        this.f21568u = this.f21569v;
        this.f21569v = tVar;
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View R0(View view, int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        View viewM;
        View viewM2;
        if (U() == 0 || (viewM = M(view)) == null) {
            return null;
        }
        N2();
        int iG2 = g2(i10);
        if (iG2 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewM.getLayoutParams();
        boolean z10 = cVar.f21583f;
        f fVar = cVar.f21582e;
        int iT2 = iG2 == 1 ? t2() : s2();
        X2(iT2, b10);
        P2(iG2);
        o oVar = this.f21572y;
        oVar.f21843c = oVar.f21844d + iT2;
        oVar.f21842b = (int) (this.f21568u.n() * 0.33333334f);
        o oVar2 = this.f21572y;
        oVar2.f21848h = true;
        oVar2.f21841a = false;
        k2(wVar, oVar2, b10);
        this.f21556G = this.f21550A;
        if (!z10 && (viewM2 = fVar.m(iT2, iG2)) != null && viewM2 != viewM) {
            return viewM2;
        }
        if (G2(iG2)) {
            for (int i11 = this.f21566s - 1; i11 >= 0; i11--) {
                View viewM3 = this.f21567t[i11].m(iT2, iG2);
                if (viewM3 != null && viewM3 != viewM) {
                    return viewM3;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f21566s; i12++) {
                View viewM4 = this.f21567t[i12].m(iT2, iG2);
                if (viewM4 != null && viewM4 != viewM) {
                    return viewM4;
                }
            }
        }
        boolean z11 = (this.f21573z ^ true) == (iG2 == -1);
        if (!z10) {
            View viewN = N(z11 ? fVar.f() : fVar.g());
            if (viewN != null && viewN != viewM) {
                return viewN;
            }
        }
        if (G2(iG2)) {
            for (int i13 = this.f21566s - 1; i13 >= 0; i13--) {
                if (i13 != fVar.f21604e) {
                    View viewN2 = N(z11 ? this.f21567t[i13].f() : this.f21567t[i13].g());
                    if (viewN2 != null && viewN2 != viewM) {
                        return viewN2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f21566s; i14++) {
                View viewN3 = N(z11 ? this.f21567t[i14].f() : this.f21567t[i14].g());
                if (viewN3 != null && viewN3 != viewM) {
                    return viewN3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void R1(RecyclerView recyclerView, RecyclerView.B b10, int i10) {
        p pVar = new p(recyclerView.getContext());
        pVar.p(i10);
        S1(pVar);
    }

    public void R2(boolean z10) {
        r(null);
        e eVar = this.f21558I;
        if (eVar != null && eVar.f21597h != z10) {
            eVar.f21597h = z10;
        }
        this.f21573z = z10;
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void S0(AccessibilityEvent accessibilityEvent) {
        super.S0(accessibilityEvent);
        if (U() > 0) {
            View viewN2 = n2(false);
            View viewM2 = m2(false);
            if (viewN2 == null || viewM2 == null) {
                return;
            }
            int iO0 = o0(viewN2);
            int iO1 = o0(viewM2);
            if (iO0 < iO1) {
                accessibilityEvent.setFromIndex(iO0);
                accessibilityEvent.setToIndex(iO1);
            } else {
                accessibilityEvent.setFromIndex(iO1);
                accessibilityEvent.setToIndex(iO0);
            }
        }
    }

    public void S2(int i10) {
        r(null);
        if (i10 != this.f21566s) {
            B2();
            this.f21566s = i10;
            this.f21551B = new BitSet(this.f21566s);
            this.f21567t = new f[this.f21566s];
            for (int i11 = 0; i11 < this.f21566s; i11++) {
                this.f21567t[i11] = new f(i11);
            }
            C1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean U1() {
        return this.f21558I == null;
    }

    boolean V2(RecyclerView.B b10, b bVar) {
        int i10;
        if (!b10.e() && (i10 = this.f21552C) != -1) {
            if (i10 >= 0 && i10 < b10.b()) {
                e eVar = this.f21558I;
                if (eVar == null || eVar.f21590a == -1 || eVar.f21592c < 1) {
                    View viewN = N(this.f21552C);
                    if (viewN != null) {
                        bVar.f21575a = this.f21550A ? t2() : s2();
                        if (this.f21553D != Integer.MIN_VALUE) {
                            if (bVar.f21577c) {
                                bVar.f21576b = (this.f21568u.i() - this.f21553D) - this.f21568u.d(viewN);
                            } else {
                                bVar.f21576b = (this.f21568u.m() + this.f21553D) - this.f21568u.g(viewN);
                            }
                            return true;
                        }
                        if (this.f21568u.e(viewN) > this.f21568u.n()) {
                            bVar.f21576b = bVar.f21577c ? this.f21568u.i() : this.f21568u.m();
                            return true;
                        }
                        int iG = this.f21568u.g(viewN) - this.f21568u.m();
                        if (iG < 0) {
                            bVar.f21576b = -iG;
                            return true;
                        }
                        int i11 = this.f21568u.i() - this.f21568u.d(viewN);
                        if (i11 < 0) {
                            bVar.f21576b = i11;
                            return true;
                        }
                        bVar.f21576b = Integer.MIN_VALUE;
                    } else {
                        int i12 = this.f21552C;
                        bVar.f21575a = i12;
                        int i13 = this.f21553D;
                        if (i13 == Integer.MIN_VALUE) {
                            bVar.f21577c = a2(i12) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i13);
                        }
                        bVar.f21578d = true;
                    }
                } else {
                    bVar.f21576b = Integer.MIN_VALUE;
                    bVar.f21575a = this.f21552C;
                }
                return true;
            }
            this.f21552C = -1;
            this.f21553D = Integer.MIN_VALUE;
        }
        return false;
    }

    void W2(RecyclerView.B b10, b bVar) {
        if (V2(b10, bVar) || U2(b10, bVar)) {
            return;
        }
        bVar.a();
        bVar.f21575a = 0;
    }

    boolean X1() {
        int iL = this.f21567t[0].l(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f21566s; i10++) {
            if (this.f21567t[i10].l(Integer.MIN_VALUE) != iL) {
                return false;
            }
        }
        return true;
    }

    boolean Y1() {
        int iP = this.f21567t[0].p(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f21566s; i10++) {
            if (this.f21567t[i10].p(Integer.MIN_VALUE) != iP) {
                return false;
            }
        }
        return true;
    }

    void Y2(int i10) {
        this.f21571x = i10 / this.f21566s;
        this.f21559J = View.MeasureSpec.makeMeasureSpec(i10, this.f21569v.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Z0(RecyclerView recyclerView, int i10, int i11) {
        z2(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A.b
    public PointF a(int i10) {
        int iA2 = a2(i10);
        PointF pointF = new PointF();
        if (iA2 == 0) {
            return null;
        }
        if (this.f21570w == 0) {
            pointF.x = iA2;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iA2;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a1(RecyclerView recyclerView) {
        this.f21554E.b();
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView recyclerView, int i10, int i11, int i12) {
        z2(i10, i11, 8);
    }

    boolean b2() {
        int iS2;
        int iT2;
        if (U() == 0 || this.f21555F == 0 || !y0()) {
            return false;
        }
        if (this.f21550A) {
            iS2 = t2();
            iT2 = s2();
        } else {
            iS2 = s2();
            iT2 = t2();
        }
        if (iS2 == 0 && A2() != null) {
            this.f21554E.b();
            D1();
            C1();
            return true;
        }
        if (!this.f21562X) {
            return false;
        }
        int i10 = this.f21550A ? -1 : 1;
        int i11 = iT2 + 1;
        d.a aVarE = this.f21554E.e(iS2, i11, i10, true);
        if (aVarE == null) {
            this.f21562X = false;
            this.f21554E.d(i11);
            return false;
        }
        d.a aVarE2 = this.f21554E.e(iS2, aVarE.f21586a, i10 * (-1), true);
        if (aVarE2 == null) {
            this.f21554E.d(aVarE.f21586a);
        } else {
            this.f21554E.d(aVarE2.f21586a + 1);
        }
        D1();
        C1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView recyclerView, int i10, int i11) {
        z2(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void e1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        z2(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void f1(RecyclerView.w wVar, RecyclerView.B b10) {
        F2(wVar, b10, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void g1(RecyclerView.B b10) {
        super.g1(b10);
        this.f21552C = -1;
        this.f21553D = Integer.MIN_VALUE;
        this.f21558I = null;
        this.f21561W.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void k1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            e eVar = (e) parcelable;
            this.f21558I = eVar;
            if (this.f21552C != -1) {
                eVar.a();
                this.f21558I.b();
            }
            C1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public Parcelable l1() {
        int iP;
        int iM;
        int[] iArr;
        if (this.f21558I != null) {
            return new e(this.f21558I);
        }
        e eVar = new e();
        eVar.f21597h = this.f21573z;
        eVar.f21598i = this.f21556G;
        eVar.f21599j = this.f21557H;
        d dVar = this.f21554E;
        if (dVar == null || (iArr = dVar.f21584a) == null) {
            eVar.f21594e = 0;
        } else {
            eVar.f21595f = iArr;
            eVar.f21594e = iArr.length;
            eVar.f21596g = dVar.f21585b;
        }
        if (U() <= 0) {
            eVar.f21590a = -1;
            eVar.f21591b = -1;
            eVar.f21592c = 0;
            return eVar;
        }
        eVar.f21590a = this.f21556G ? t2() : s2();
        eVar.f21591b = o2();
        int i10 = this.f21566s;
        eVar.f21592c = i10;
        eVar.f21593d = new int[i10];
        for (int i11 = 0; i11 < this.f21566s; i11++) {
            if (this.f21556G) {
                iP = this.f21567t[i11].l(Integer.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.f21568u.i();
                    iP -= iM;
                }
            } else {
                iP = this.f21567t[i11].p(Integer.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.f21568u.m();
                    iP -= iM;
                }
            }
            eVar.f21593d[i11] = iP;
        }
        return eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void m1(int i10) {
        if (i10 == 0) {
            b2();
        }
    }

    View m2(boolean z10) {
        int iM = this.f21568u.m();
        int i10 = this.f21568u.i();
        View view = null;
        for (int iU = U() - 1; iU >= 0; iU--) {
            View viewT = T(iU);
            int iG = this.f21568u.g(viewT);
            int iD = this.f21568u.d(viewT);
            if (iD > iM && iG < i10) {
                if (iD <= i10 || !z10) {
                    return viewT;
                }
                if (view == null) {
                    view = viewT;
                }
            }
        }
        return view;
    }

    View n2(boolean z10) {
        int iM = this.f21568u.m();
        int i10 = this.f21568u.i();
        int iU = U();
        View view = null;
        for (int i11 = 0; i11 < iU; i11++) {
            View viewT = T(i11);
            int iG = this.f21568u.g(viewT);
            if (this.f21568u.d(viewT) > iM && iG < i10) {
                if (iG >= iM || !z10) {
                    return viewT;
                }
                if (view == null) {
                    view = viewT;
                }
            }
        }
        return view;
    }

    int o2() {
        View viewM2 = this.f21550A ? m2(true) : n2(true);
        if (viewM2 == null) {
            return -1;
        }
        return o0(viewM2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void r(String str) {
        if (this.f21558I == null) {
            super.r(str);
        }
    }

    int s2() {
        if (U() == 0) {
            return 0;
        }
        return o0(T(0));
    }

    int t2() {
        int iU = U();
        if (iU == 0) {
            return 0;
        }
        return o0(T(iU - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean v() {
        return this.f21570w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w() {
        return this.f21570w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean x(RecyclerView.q qVar) {
        return qVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void z(int i10, int i11, RecyclerView.B b10, RecyclerView.p.c cVar) {
        int iL;
        int iP;
        if (this.f21570w != 0) {
            i10 = i11;
        }
        if (U() == 0 || i10 == 0) {
            return;
        }
        H2(i10, b10);
        int[] iArr = this.f21564Z;
        if (iArr == null || iArr.length < this.f21566s) {
            this.f21564Z = new int[this.f21566s];
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f21566s; i13++) {
            o oVar = this.f21572y;
            if (oVar.f21844d == -1) {
                iL = oVar.f21846f;
                iP = this.f21567t[i13].p(iL);
            } else {
                iL = this.f21567t[i13].l(oVar.f21847g);
                iP = this.f21572y.f21847g;
            }
            int i14 = iL - iP;
            if (i14 >= 0) {
                this.f21564Z[i12] = i14;
                i12++;
            }
        }
        Arrays.sort(this.f21564Z, 0, i12);
        for (int i15 = 0; i15 < i12 && this.f21572y.a(b10); i15++) {
            cVar.a(this.f21572y.f21843c, this.f21564Z[i15]);
            o oVar2 = this.f21572y;
            oVar2.f21843c += oVar2.f21844d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean z0() {
        return this.f21555F != 0;
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f21584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<a> f21585b;

        d() {
        }

        private int i(int i10) {
            if (this.f21585b == null) {
                return -1;
            }
            a aVarF = f(i10);
            if (aVarF != null) {
                this.f21585b.remove(aVarF);
            }
            int size = this.f21585b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                if (this.f21585b.get(i11).f21586a >= i10) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return -1;
            }
            a aVar = this.f21585b.get(i11);
            this.f21585b.remove(i11);
            return aVar.f21586a;
        }

        private void l(int i10, int i11) {
            List<a> list = this.f21585b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f21585b.get(size);
                int i12 = aVar.f21586a;
                if (i12 >= i10) {
                    aVar.f21586a = i12 + i11;
                }
            }
        }

        private void m(int i10, int i11) {
            List<a> list = this.f21585b;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f21585b.get(size);
                int i13 = aVar.f21586a;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f21585b.remove(size);
                    } else {
                        aVar.f21586a = i13 - i11;
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f21585b == null) {
                this.f21585b = new ArrayList();
            }
            int size = this.f21585b.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = this.f21585b.get(i10);
                if (aVar2.f21586a == aVar.f21586a) {
                    this.f21585b.remove(i10);
                }
                if (aVar2.f21586a >= aVar.f21586a) {
                    this.f21585b.add(i10, aVar);
                    return;
                }
            }
            this.f21585b.add(aVar);
        }

        void b() {
            int[] iArr = this.f21584a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f21585b = null;
        }

        void c(int i10) {
            int[] iArr = this.f21584a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f21584a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[o(i10)];
                this.f21584a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f21584a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i10) {
            List<a> list = this.f21585b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f21585b.get(size).f21586a >= i10) {
                        this.f21585b.remove(size);
                    }
                }
            }
            return h(i10);
        }

        public a e(int i10, int i11, int i12, boolean z10) {
            List<a> list = this.f21585b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = this.f21585b.get(i13);
                int i14 = aVar.f21586a;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || aVar.f21587b == i12 || (z10 && aVar.f21589d))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i10) {
            List<a> list = this.f21585b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f21585b.get(size);
                if (aVar.f21586a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i10) {
            int[] iArr = this.f21584a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        int h(int i10) {
            int[] iArr = this.f21584a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int i11 = i(i10);
            if (i11 == -1) {
                int[] iArr2 = this.f21584a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f21584a.length;
            }
            int iMin = Math.min(i11 + 1, this.f21584a.length);
            Arrays.fill(this.f21584a, i10, iMin, -1);
            return iMin;
        }

        void j(int i10, int i11) {
            int[] iArr = this.f21584a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f21584a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f21584a, i10, i12, -1);
            l(i10, i11);
        }

        void k(int i10, int i11) {
            int[] iArr = this.f21584a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f21584a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f21584a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            m(i10, i11);
        }

        void n(int i10, f fVar) {
            c(i10);
            this.f21584a[i10] = fVar.f21604e;
        }

        int o(int i10) {
            int length = this.f21584a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }

        @SuppressLint({"BanParcelableUsage"})
        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0240a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f21586a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f21587b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int[] f21588c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f21589d;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            class C0240a implements Parcelable.Creator<a> {
                C0240a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            a(Parcel parcel) {
                this.f21586a = parcel.readInt();
                this.f21587b = parcel.readInt();
                this.f21589d = parcel.readInt() == 1;
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    this.f21588c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int a(int i10) {
                int[] iArr = this.f21588c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f21586a + ", mGapDir=" + this.f21587b + ", mHasUnwantedGapAfter=" + this.f21589d + ", mGapPerSpan=" + Arrays.toString(this.f21588c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f21586a);
                parcel.writeInt(this.f21587b);
                parcel.writeInt(this.f21589d ? 1 : 0);
                int[] iArr = this.f21588c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f21588c);
                }
            }

            a() {
            }
        }
    }
}
