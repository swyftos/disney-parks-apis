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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.p implements RecyclerView.A.b {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private BitSet f12199B;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f12204G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f12205H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private e f12206I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f12207J;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private int[] f12212Z;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    f[] f12215t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    t f12216u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    t f12217v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f12218w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f12219x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final o f12220y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f12214s = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f12221z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f12198A = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    int f12200C = -1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f12201D = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    d f12202E = new d();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f12203F = 2;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private final Rect f12208V = new Rect();

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final b f12209W = new b();

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f12210X = false;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f12211Y = true;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Runnable f12213i0 = new a();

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
        int f12223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f12225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f12226d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f12227e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f12228f;

        b() {
            c();
        }

        void a() {
            this.f12224b = this.f12225c ? StaggeredGridLayoutManager.this.f12216u.i() : StaggeredGridLayoutManager.this.f12216u.m();
        }

        void b(int i5) {
            if (this.f12225c) {
                this.f12224b = StaggeredGridLayoutManager.this.f12216u.i() - i5;
            } else {
                this.f12224b = StaggeredGridLayoutManager.this.f12216u.m() + i5;
            }
        }

        void c() {
            this.f12223a = -1;
            this.f12224b = Integer.MIN_VALUE;
            this.f12225c = false;
            this.f12226d = false;
            this.f12227e = false;
            int[] iArr = this.f12228f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f12228f;
            if (iArr == null || iArr.length < length) {
                this.f12228f = new int[StaggeredGridLayoutManager.this.f12215t.length];
            }
            for (int i5 = 0; i5 < length; i5++) {
                this.f12228f[i5] = fVarArr[i5].p(Integer.MIN_VALUE);
            }
        }
    }

    public static class c extends RecyclerView.q {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        f f12230e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f12231f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public boolean e() {
            return this.f12231f;
        }

        public c(int i5, int i6) {
            super(i5, i6);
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
        int f12238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12240c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int[] f12241d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12242e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f12243f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List<d.a> f12244g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f12245h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f12246i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f12247j;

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
            public e[] newArray(int i5) {
                return new e[i5];
            }
        }

        public e() {
        }

        void a() {
            this.f12241d = null;
            this.f12240c = 0;
            this.f12238a = -1;
            this.f12239b = -1;
        }

        void b() {
            this.f12241d = null;
            this.f12240c = 0;
            this.f12242e = 0;
            this.f12243f = null;
            this.f12244g = null;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeInt(this.f12238a);
            parcel.writeInt(this.f12239b);
            parcel.writeInt(this.f12240c);
            if (this.f12240c > 0) {
                parcel.writeIntArray(this.f12241d);
            }
            parcel.writeInt(this.f12242e);
            if (this.f12242e > 0) {
                parcel.writeIntArray(this.f12243f);
            }
            parcel.writeInt(this.f12245h ? 1 : 0);
            parcel.writeInt(this.f12246i ? 1 : 0);
            parcel.writeInt(this.f12247j ? 1 : 0);
            parcel.writeList(this.f12244g);
        }

        e(Parcel parcel) {
            this.f12238a = parcel.readInt();
            this.f12239b = parcel.readInt();
            int i5 = parcel.readInt();
            this.f12240c = i5;
            if (i5 > 0) {
                int[] iArr = new int[i5];
                this.f12241d = iArr;
                parcel.readIntArray(iArr);
            }
            int i6 = parcel.readInt();
            this.f12242e = i6;
            if (i6 > 0) {
                int[] iArr2 = new int[i6];
                this.f12243f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f12245h = parcel.readInt() == 1;
            this.f12246i = parcel.readInt() == 1;
            this.f12247j = parcel.readInt() == 1;
            this.f12244g = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f12240c = eVar.f12240c;
            this.f12238a = eVar.f12238a;
            this.f12239b = eVar.f12239b;
            this.f12241d = eVar.f12241d;
            this.f12242e = eVar.f12242e;
            this.f12243f = eVar.f12243f;
            this.f12245h = eVar.f12245h;
            this.f12246i = eVar.f12246i;
            this.f12247j = eVar.f12247j;
            this.f12244g = eVar.f12244g;
        }
    }

    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList<View> f12248a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12249b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12250c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12251d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f12252e;

        f(int i5) {
            this.f12252e = i5;
        }

        void a(View view) {
            c cVarN = n(view);
            cVarN.f12230e = this;
            this.f12248a.add(view);
            this.f12250c = Integer.MIN_VALUE;
            if (this.f12248a.size() == 1) {
                this.f12249b = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f12251d += StaggeredGridLayoutManager.this.f12216u.e(view);
            }
        }

        void b(boolean z4, int i5) {
            int iL = z4 ? l(Integer.MIN_VALUE) : p(Integer.MIN_VALUE);
            e();
            if (iL == Integer.MIN_VALUE) {
                return;
            }
            if (!z4 || iL >= StaggeredGridLayoutManager.this.f12216u.i()) {
                if (z4 || iL <= StaggeredGridLayoutManager.this.f12216u.m()) {
                    if (i5 != Integer.MIN_VALUE) {
                        iL += i5;
                    }
                    this.f12250c = iL;
                    this.f12249b = iL;
                }
            }
        }

        void c() {
            d.a aVarF;
            ArrayList<View> arrayList = this.f12248a;
            View view = arrayList.get(arrayList.size() - 1);
            c cVarN = n(view);
            this.f12250c = StaggeredGridLayoutManager.this.f12216u.d(view);
            if (cVarN.f12231f && (aVarF = StaggeredGridLayoutManager.this.f12202E.f(cVarN.a())) != null && aVarF.f12235b == 1) {
                this.f12250c += aVarF.a(this.f12252e);
            }
        }

        void d() {
            d.a aVarF;
            View view = this.f12248a.get(0);
            c cVarN = n(view);
            this.f12249b = StaggeredGridLayoutManager.this.f12216u.g(view);
            if (cVarN.f12231f && (aVarF = StaggeredGridLayoutManager.this.f12202E.f(cVarN.a())) != null && aVarF.f12235b == -1) {
                this.f12249b -= aVarF.a(this.f12252e);
            }
        }

        void e() {
            this.f12248a.clear();
            q();
            this.f12251d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.f12221z ? i(this.f12248a.size() - 1, -1, true) : i(0, this.f12248a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.f12221z ? i(0, this.f12248a.size(), true) : i(this.f12248a.size() - 1, -1, true);
        }

        int h(int i5, int i6, boolean z4, boolean z5, boolean z6) {
            int iM = StaggeredGridLayoutManager.this.f12216u.m();
            int i7 = StaggeredGridLayoutManager.this.f12216u.i();
            int i8 = i6 > i5 ? 1 : -1;
            while (i5 != i6) {
                View view = this.f12248a.get(i5);
                int iG = StaggeredGridLayoutManager.this.f12216u.g(view);
                int iD = StaggeredGridLayoutManager.this.f12216u.d(view);
                boolean z7 = false;
                boolean z8 = !z6 ? iG >= i7 : iG > i7;
                if (!z6 ? iD > iM : iD >= iM) {
                    z7 = true;
                }
                if (z8 && z7) {
                    if (z4 && z5) {
                        if (iG >= iM && iD <= i7) {
                            return StaggeredGridLayoutManager.this.o0(view);
                        }
                    } else {
                        if (z5) {
                            return StaggeredGridLayoutManager.this.o0(view);
                        }
                        if (iG < iM || iD > i7) {
                            return StaggeredGridLayoutManager.this.o0(view);
                        }
                    }
                }
                i5 += i8;
            }
            return -1;
        }

        int i(int i5, int i6, boolean z4) {
            return h(i5, i6, false, false, z4);
        }

        public int j() {
            return this.f12251d;
        }

        int k() {
            int i5 = this.f12250c;
            if (i5 != Integer.MIN_VALUE) {
                return i5;
            }
            c();
            return this.f12250c;
        }

        int l(int i5) {
            int i6 = this.f12250c;
            if (i6 != Integer.MIN_VALUE) {
                return i6;
            }
            if (this.f12248a.size() == 0) {
                return i5;
            }
            c();
            return this.f12250c;
        }

        public View m(int i5, int i6) {
            View view = null;
            if (i6 != -1) {
                int size = this.f12248a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f12248a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f12221z && staggeredGridLayoutManager.o0(view2) >= i5) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f12221z && staggeredGridLayoutManager2.o0(view2) <= i5) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f12248a.size();
            int i7 = 0;
            while (i7 < size2) {
                View view3 = this.f12248a.get(i7);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f12221z && staggeredGridLayoutManager3.o0(view3) <= i5) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f12221z && staggeredGridLayoutManager4.o0(view3) >= i5) || !view3.hasFocusable()) {
                    break;
                }
                i7++;
                view = view3;
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i5 = this.f12249b;
            if (i5 != Integer.MIN_VALUE) {
                return i5;
            }
            d();
            return this.f12249b;
        }

        int p(int i5) {
            int i6 = this.f12249b;
            if (i6 != Integer.MIN_VALUE) {
                return i6;
            }
            if (this.f12248a.size() == 0) {
                return i5;
            }
            d();
            return this.f12249b;
        }

        void q() {
            this.f12249b = Integer.MIN_VALUE;
            this.f12250c = Integer.MIN_VALUE;
        }

        void r(int i5) {
            int i6 = this.f12249b;
            if (i6 != Integer.MIN_VALUE) {
                this.f12249b = i6 + i5;
            }
            int i7 = this.f12250c;
            if (i7 != Integer.MIN_VALUE) {
                this.f12250c = i7 + i5;
            }
        }

        void s() {
            int size = this.f12248a.size();
            View viewRemove = this.f12248a.remove(size - 1);
            c cVarN = n(viewRemove);
            cVarN.f12230e = null;
            if (cVarN.c() || cVarN.b()) {
                this.f12251d -= StaggeredGridLayoutManager.this.f12216u.e(viewRemove);
            }
            if (size == 1) {
                this.f12249b = Integer.MIN_VALUE;
            }
            this.f12250c = Integer.MIN_VALUE;
        }

        void t() {
            View viewRemove = this.f12248a.remove(0);
            c cVarN = n(viewRemove);
            cVarN.f12230e = null;
            if (this.f12248a.size() == 0) {
                this.f12250c = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f12251d -= StaggeredGridLayoutManager.this.f12216u.e(viewRemove);
            }
            this.f12249b = Integer.MIN_VALUE;
        }

        void u(View view) {
            c cVarN = n(view);
            cVarN.f12230e = this;
            this.f12248a.add(0, view);
            this.f12249b = Integer.MIN_VALUE;
            if (this.f12248a.size() == 1) {
                this.f12250c = Integer.MIN_VALUE;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f12251d += StaggeredGridLayoutManager.this.f12216u.e(view);
            }
        }

        void v(int i5) {
            this.f12249b = i5;
            this.f12250c = i5;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        RecyclerView.p.d dVarP0 = RecyclerView.p.p0(context, attributeSet, i5, i6);
        Q2(dVarP0.f12173a);
        S2(dVarP0.f12174b);
        R2(dVarP0.f12175c);
        this.f12220y = new o();
        j2();
    }

    private void D2(View view, int i5, int i6, boolean z4) {
        u(view, this.f12208V);
        c cVar = (c) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.f12208V;
        int iA3 = a3(i5, i7 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i8 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.f12208V;
        int iA4 = a3(i6, i8 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z4 ? Q1(view, iA3, iA4, cVar) : O1(view, iA3, iA4, cVar)) {
            view.measure(iA3, iA4);
        }
    }

    private void E2(View view, c cVar, boolean z4) {
        if (cVar.f12231f) {
            if (this.f12218w == 1) {
                D2(view, this.f12207J, RecyclerView.p.V(h0(), i0(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z4);
                return;
            } else {
                D2(view, RecyclerView.p.V(v0(), w0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.f12207J, z4);
                return;
            }
        }
        if (this.f12218w == 1) {
            D2(view, RecyclerView.p.V(this.f12219x, w0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.p.V(h0(), i0(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z4);
        } else {
            D2(view, RecyclerView.p.V(v0(), w0(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.p.V(this.f12219x, i0(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    private void F2(RecyclerView.w wVar, RecyclerView.B b5, boolean z4) {
        boolean z5;
        e eVar;
        b bVar = this.f12209W;
        if (!(this.f12206I == null && this.f12200C == -1) && b5.b() == 0) {
            t1(wVar);
            bVar.c();
            return;
        }
        boolean z6 = (bVar.f12227e && this.f12200C == -1 && this.f12206I == null) ? false : true;
        if (z6) {
            bVar.c();
            if (this.f12206I != null) {
                W1(bVar);
            } else {
                N2();
                bVar.f12225c = this.f12198A;
            }
            W2(b5, bVar);
            bVar.f12227e = true;
        }
        if (this.f12206I == null && this.f12200C == -1 && (bVar.f12225c != this.f12204G || C2() != this.f12205H)) {
            this.f12202E.b();
            bVar.f12226d = true;
        }
        if (U() > 0 && ((eVar = this.f12206I) == null || eVar.f12240c < 1)) {
            if (bVar.f12226d) {
                for (int i5 = 0; i5 < this.f12214s; i5++) {
                    this.f12215t[i5].e();
                    int i6 = bVar.f12224b;
                    if (i6 != Integer.MIN_VALUE) {
                        this.f12215t[i5].v(i6);
                    }
                }
            } else if (z6 || this.f12209W.f12228f == null) {
                for (int i7 = 0; i7 < this.f12214s; i7++) {
                    this.f12215t[i7].b(this.f12198A, bVar.f12224b);
                }
                this.f12209W.d(this.f12215t);
            } else {
                for (int i8 = 0; i8 < this.f12214s; i8++) {
                    f fVar = this.f12215t[i8];
                    fVar.e();
                    fVar.v(this.f12209W.f12228f[i8]);
                }
            }
        }
        H(wVar);
        this.f12220y.f12489a = false;
        this.f12210X = false;
        Y2(this.f12217v.n());
        X2(bVar.f12223a, b5);
        if (bVar.f12225c) {
            P2(-1);
            k2(wVar, this.f12220y, b5);
            P2(1);
            o oVar = this.f12220y;
            oVar.f12491c = bVar.f12223a + oVar.f12492d;
            k2(wVar, oVar, b5);
        } else {
            P2(1);
            k2(wVar, this.f12220y, b5);
            P2(-1);
            o oVar2 = this.f12220y;
            oVar2.f12491c = bVar.f12223a + oVar2.f12492d;
            k2(wVar, oVar2, b5);
        }
        M2();
        if (U() > 0) {
            if (this.f12198A) {
                q2(wVar, b5, true);
                r2(wVar, b5, false);
            } else {
                r2(wVar, b5, true);
                q2(wVar, b5, false);
            }
        }
        if (z4 && !b5.e() && this.f12203F != 0 && U() > 0 && (this.f12210X || A2() != null)) {
            x1(this.f12213i0);
            z5 = b2();
        }
        if (b5.e()) {
            this.f12209W.c();
        }
        this.f12204G = bVar.f12225c;
        this.f12205H = C2();
        if (z5) {
            this.f12209W.c();
            F2(wVar, b5, false);
        }
    }

    private boolean G2(int i5) {
        if (this.f12218w == 0) {
            return (i5 == -1) != this.f12198A;
        }
        return ((i5 == -1) == this.f12198A) == C2();
    }

    private void I2(View view) {
        for (int i5 = this.f12214s - 1; i5 >= 0; i5--) {
            this.f12215t[i5].u(view);
        }
    }

    private void J2(RecyclerView.w wVar, o oVar) {
        int iMin;
        if (!oVar.f12489a || oVar.f12497i) {
            return;
        }
        if (oVar.f12490b == 0) {
            if (oVar.f12493e == -1) {
                K2(wVar, oVar.f12495g);
                return;
            } else {
                L2(wVar, oVar.f12494f);
                return;
            }
        }
        if (oVar.f12493e == -1) {
            int i5 = oVar.f12494f;
            int iV2 = i5 - v2(i5);
            K2(wVar, iV2 < 0 ? oVar.f12495g : oVar.f12495g - Math.min(iV2, oVar.f12490b));
        } else {
            int iW2 = w2(oVar.f12495g) - oVar.f12495g;
            if (iW2 < 0) {
                iMin = oVar.f12494f;
            } else {
                iMin = Math.min(iW2, oVar.f12490b) + oVar.f12494f;
            }
            L2(wVar, iMin);
        }
    }

    private void K2(RecyclerView.w wVar, int i5) {
        for (int iU = U() - 1; iU >= 0; iU--) {
            View viewT = T(iU);
            if (this.f12216u.g(viewT) < i5 || this.f12216u.q(viewT) < i5) {
                return;
            }
            c cVar = (c) viewT.getLayoutParams();
            if (cVar.f12231f) {
                for (int i6 = 0; i6 < this.f12214s; i6++) {
                    if (this.f12215t[i6].f12248a.size() == 1) {
                        return;
                    }
                }
                for (int i7 = 0; i7 < this.f12214s; i7++) {
                    this.f12215t[i7].s();
                }
            } else if (cVar.f12230e.f12248a.size() == 1) {
                return;
            } else {
                cVar.f12230e.s();
            }
            v1(viewT, wVar);
        }
    }

    private void L2(RecyclerView.w wVar, int i5) {
        while (U() > 0) {
            View viewT = T(0);
            if (this.f12216u.d(viewT) > i5 || this.f12216u.p(viewT) > i5) {
                return;
            }
            c cVar = (c) viewT.getLayoutParams();
            if (cVar.f12231f) {
                for (int i6 = 0; i6 < this.f12214s; i6++) {
                    if (this.f12215t[i6].f12248a.size() == 1) {
                        return;
                    }
                }
                for (int i7 = 0; i7 < this.f12214s; i7++) {
                    this.f12215t[i7].t();
                }
            } else if (cVar.f12230e.f12248a.size() == 1) {
                return;
            } else {
                cVar.f12230e.t();
            }
            v1(viewT, wVar);
        }
    }

    private void M2() {
        if (this.f12217v.k() == 1073741824) {
            return;
        }
        int iU = U();
        float fMax = 0.0f;
        for (int i5 = 0; i5 < iU; i5++) {
            View viewT = T(i5);
            float fE = this.f12217v.e(viewT);
            if (fE >= fMax) {
                if (((c) viewT.getLayoutParams()).e()) {
                    fE = (fE * 1.0f) / this.f12214s;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i6 = this.f12219x;
        int iRound = Math.round(fMax * this.f12214s);
        if (this.f12217v.k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f12217v.n());
        }
        Y2(iRound);
        if (this.f12219x == i6) {
            return;
        }
        for (int i7 = 0; i7 < iU; i7++) {
            View viewT2 = T(i7);
            c cVar = (c) viewT2.getLayoutParams();
            if (!cVar.f12231f) {
                if (C2() && this.f12218w == 1) {
                    int i8 = this.f12214s;
                    int i9 = cVar.f12230e.f12252e;
                    viewT2.offsetLeftAndRight(((-((i8 - 1) - i9)) * this.f12219x) - ((-((i8 - 1) - i9)) * i6));
                } else {
                    int i10 = cVar.f12230e.f12252e;
                    int i11 = this.f12219x * i10;
                    int i12 = i10 * i6;
                    if (this.f12218w == 1) {
                        viewT2.offsetLeftAndRight(i11 - i12);
                    } else {
                        viewT2.offsetTopAndBottom(i11 - i12);
                    }
                }
            }
        }
    }

    private void N2() {
        if (this.f12218w == 1 || !C2()) {
            this.f12198A = this.f12221z;
        } else {
            this.f12198A = !this.f12221z;
        }
    }

    private void P2(int i5) {
        o oVar = this.f12220y;
        oVar.f12493e = i5;
        oVar.f12492d = this.f12198A != (i5 == -1) ? -1 : 1;
    }

    private void T2(int i5, int i6) {
        for (int i7 = 0; i7 < this.f12214s; i7++) {
            if (!this.f12215t[i7].f12248a.isEmpty()) {
                Z2(this.f12215t[i7], i5, i6);
            }
        }
    }

    private boolean U2(RecyclerView.B b5, b bVar) {
        bVar.f12223a = this.f12204G ? p2(b5.b()) : l2(b5.b());
        bVar.f12224b = Integer.MIN_VALUE;
        return true;
    }

    private void V1(View view) {
        for (int i5 = this.f12214s - 1; i5 >= 0; i5--) {
            this.f12215t[i5].a(view);
        }
    }

    private void W1(b bVar) {
        e eVar = this.f12206I;
        int i5 = eVar.f12240c;
        if (i5 > 0) {
            if (i5 == this.f12214s) {
                for (int i6 = 0; i6 < this.f12214s; i6++) {
                    this.f12215t[i6].e();
                    e eVar2 = this.f12206I;
                    int i7 = eVar2.f12241d[i6];
                    if (i7 != Integer.MIN_VALUE) {
                        i7 += eVar2.f12246i ? this.f12216u.i() : this.f12216u.m();
                    }
                    this.f12215t[i6].v(i7);
                }
            } else {
                eVar.b();
                e eVar3 = this.f12206I;
                eVar3.f12238a = eVar3.f12239b;
            }
        }
        e eVar4 = this.f12206I;
        this.f12205H = eVar4.f12247j;
        R2(eVar4.f12245h);
        N2();
        e eVar5 = this.f12206I;
        int i8 = eVar5.f12238a;
        if (i8 != -1) {
            this.f12200C = i8;
            bVar.f12225c = eVar5.f12246i;
        } else {
            bVar.f12225c = this.f12198A;
        }
        if (eVar5.f12242e > 1) {
            d dVar = this.f12202E;
            dVar.f12232a = eVar5.f12243f;
            dVar.f12233b = eVar5.f12244g;
        }
    }

    private void X2(int i5, RecyclerView.B b5) {
        int iN;
        int iN2;
        int iC;
        o oVar = this.f12220y;
        boolean z4 = false;
        oVar.f12490b = 0;
        oVar.f12491c = i5;
        if (!F0() || (iC = b5.c()) == -1) {
            iN = 0;
            iN2 = 0;
        } else {
            if (this.f12198A == (iC < i5)) {
                iN = this.f12216u.n();
                iN2 = 0;
            } else {
                iN2 = this.f12216u.n();
                iN = 0;
            }
        }
        if (X()) {
            this.f12220y.f12494f = this.f12216u.m() - iN2;
            this.f12220y.f12495g = this.f12216u.i() + iN;
        } else {
            this.f12220y.f12495g = this.f12216u.h() + iN;
            this.f12220y.f12494f = -iN2;
        }
        o oVar2 = this.f12220y;
        oVar2.f12496h = false;
        oVar2.f12489a = true;
        if (this.f12216u.k() == 0 && this.f12216u.h() == 0) {
            z4 = true;
        }
        oVar2.f12497i = z4;
    }

    private void Z1(View view, c cVar, o oVar) {
        if (oVar.f12493e == 1) {
            if (cVar.f12231f) {
                V1(view);
                return;
            } else {
                cVar.f12230e.a(view);
                return;
            }
        }
        if (cVar.f12231f) {
            I2(view);
        } else {
            cVar.f12230e.u(view);
        }
    }

    private void Z2(f fVar, int i5, int i6) {
        int iJ = fVar.j();
        if (i5 == -1) {
            if (fVar.o() + iJ <= i6) {
                this.f12199B.set(fVar.f12252e, false);
            }
        } else if (fVar.k() - iJ >= i6) {
            this.f12199B.set(fVar.f12252e, false);
        }
    }

    private int a2(int i5) {
        if (U() == 0) {
            return this.f12198A ? 1 : -1;
        }
        return (i5 < s2()) != this.f12198A ? -1 : 1;
    }

    private int a3(int i5, int i6, int i7) {
        int mode;
        return (!(i6 == 0 && i7 == 0) && ((mode = View.MeasureSpec.getMode(i5)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i5) - i6) - i7), mode) : i5;
    }

    private boolean c2(f fVar) {
        if (this.f12198A) {
            if (fVar.k() < this.f12216u.i()) {
                ArrayList<View> arrayList = fVar.f12248a;
                return !fVar.n(arrayList.get(arrayList.size() - 1)).f12231f;
            }
        } else if (fVar.o() > this.f12216u.m()) {
            return !fVar.n(fVar.f12248a.get(0)).f12231f;
        }
        return false;
    }

    private int d2(RecyclerView.B b5) {
        if (U() == 0) {
            return 0;
        }
        return w.a(b5, this.f12216u, n2(!this.f12211Y), m2(!this.f12211Y), this, this.f12211Y);
    }

    private int e2(RecyclerView.B b5) {
        if (U() == 0) {
            return 0;
        }
        return w.b(b5, this.f12216u, n2(!this.f12211Y), m2(!this.f12211Y), this, this.f12211Y, this.f12198A);
    }

    private int f2(RecyclerView.B b5) {
        if (U() == 0) {
            return 0;
        }
        return w.c(b5, this.f12216u, n2(!this.f12211Y), m2(!this.f12211Y), this, this.f12211Y);
    }

    private int g2(int i5) {
        if (i5 == 1) {
            return (this.f12218w != 1 && C2()) ? 1 : -1;
        }
        if (i5 == 2) {
            return (this.f12218w != 1 && C2()) ? -1 : 1;
        }
        if (i5 == 17) {
            return this.f12218w == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i5 == 33) {
            return this.f12218w == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i5 != 66) {
            return (i5 == 130 && this.f12218w == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f12218w == 0 ? 1 : Integer.MIN_VALUE;
    }

    private d.a h2(int i5) {
        d.a aVar = new d.a();
        aVar.f12236c = new int[this.f12214s];
        for (int i6 = 0; i6 < this.f12214s; i6++) {
            aVar.f12236c[i6] = i5 - this.f12215t[i6].l(i5);
        }
        return aVar;
    }

    private d.a i2(int i5) {
        d.a aVar = new d.a();
        aVar.f12236c = new int[this.f12214s];
        for (int i6 = 0; i6 < this.f12214s; i6++) {
            aVar.f12236c[i6] = this.f12215t[i6].p(i5) - i5;
        }
        return aVar;
    }

    private void j2() {
        this.f12216u = t.b(this, this.f12218w);
        this.f12217v = t.b(this, 1 - this.f12218w);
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
    private int k2(RecyclerView.w wVar, o oVar, RecyclerView.B b5) {
        int i5;
        int iU2;
        f fVarY2;
        int iX2;
        int iE;
        int iM;
        int iE2;
        ?? r5;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r8 = 0;
        staggeredGridLayoutManager.f12199B.set(0, staggeredGridLayoutManager.f12214s, true);
        if (staggeredGridLayoutManager.f12220y.f12497i) {
            i5 = oVar.f12493e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i5 = oVar.f12493e == 1 ? oVar.f12495g + oVar.f12490b : oVar.f12494f - oVar.f12490b;
        }
        int i6 = i5;
        staggeredGridLayoutManager.T2(oVar.f12493e, i6);
        int i7 = staggeredGridLayoutManager.f12198A ? staggeredGridLayoutManager.f12216u.i() : staggeredGridLayoutManager.f12216u.m();
        boolean z4 = false;
        ?? r6 = staggeredGridLayoutManager;
        while (oVar.a(b5) && (r6.f12220y.f12497i || !r6.f12199B.isEmpty())) {
            View viewB = oVar.b(wVar);
            c cVar = (c) viewB.getLayoutParams();
            int iA = cVar.a();
            int iG = r6.f12202E.g(iA);
            ?? r7 = iG == -1 ? 1 : r8;
            if (r7 != 0) {
                fVarY2 = cVar.f12231f ? r6.f12215t[r8] : r6.y2(oVar);
                r6.f12202E.n(iA, fVarY2);
            } else {
                fVarY2 = r6.f12215t[iG];
            }
            f fVar = fVarY2;
            cVar.f12230e = fVar;
            if (oVar.f12493e == 1) {
                r6.o(viewB);
            } else {
                r6.p(viewB, r8);
            }
            r6.E2(viewB, cVar, r8);
            if (oVar.f12493e == 1) {
                iE = cVar.f12231f ? r6.u2(i7) : fVar.l(i7);
                iX2 = r6.f12216u.e(viewB) + iE;
                if (r7 != 0 && cVar.f12231f) {
                    d.a aVarH2 = r6.h2(iE);
                    aVarH2.f12235b = -1;
                    aVarH2.f12234a = iA;
                    r6.f12202E.a(aVarH2);
                }
            } else {
                iX2 = cVar.f12231f ? r6.x2(i7) : fVar.p(i7);
                iE = iX2 - r6.f12216u.e(viewB);
                if (r7 != 0 && cVar.f12231f) {
                    d.a aVarI2 = r6.i2(iX2);
                    aVarI2.f12235b = 1;
                    aVarI2.f12234a = iA;
                    r6.f12202E.a(aVarI2);
                }
            }
            if (cVar.f12231f && oVar.f12492d == -1) {
                if (r7 != 0) {
                    r6.f12210X = true;
                } else {
                    if (!(oVar.f12493e == 1 ? r6.X1() : r6.Y1())) {
                        d.a aVarF = r6.f12202E.f(iA);
                        if (aVarF != null) {
                            aVarF.f12237d = true;
                        }
                        r6.f12210X = true;
                    }
                }
            }
            r6.Z1(viewB, cVar, oVar);
            if (r6.C2() && r6.f12218w == 1) {
                iE2 = cVar.f12231f ? r6.f12217v.i() : r6.f12217v.i() - (((r6.f12214s - 1) - fVar.f12252e) * r6.f12219x);
                iM = iE2 - r6.f12217v.e(viewB);
            } else {
                iM = cVar.f12231f ? r6.f12217v.m() : (fVar.f12252e * r6.f12219x) + r6.f12217v.m();
                iE2 = r6.f12217v.e(viewB) + iM;
            }
            int i8 = iE2;
            int i9 = iM;
            if (r6.f12218w == 1) {
                r6.H0(viewB, i9, iE, i8, iX2);
                r5 = this;
            } else {
                r6.H0(viewB, iE, i9, iX2, i8);
                r5 = r6;
            }
            if (cVar.f12231f) {
                r5.T2(r5.f12220y.f12493e, i6);
            } else {
                r5.Z2(fVar, r5.f12220y.f12493e, i6);
            }
            r5.J2(wVar, r5.f12220y);
            if (r5.f12220y.f12496h && viewB.hasFocusable()) {
                if (cVar.f12231f) {
                    r5.f12199B.clear();
                } else {
                    r5.f12199B.set(fVar.f12252e, false);
                }
            }
            z4 = true;
            r8 = 0;
            r6 = r5;
        }
        if (!z4) {
            r6.J2(wVar, r6.f12220y);
        }
        if (r6.f12220y.f12493e == -1) {
            iU2 = r6.f12216u.m() - r6.x2(r6.f12216u.m());
        } else {
            iU2 = r6.u2(r6.f12216u.i()) - r6.f12216u.i();
        }
        if (iU2 > 0) {
            return Math.min(oVar.f12490b, iU2);
        }
        return 0;
    }

    private int l2(int i5) {
        int iU = U();
        for (int i6 = 0; i6 < iU; i6++) {
            int iO0 = o0(T(i6));
            if (iO0 >= 0 && iO0 < i5) {
                return iO0;
            }
        }
        return 0;
    }

    private int p2(int i5) {
        for (int iU = U() - 1; iU >= 0; iU--) {
            int iO0 = o0(T(iU));
            if (iO0 >= 0 && iO0 < i5) {
                return iO0;
            }
        }
        return 0;
    }

    private void q2(RecyclerView.w wVar, RecyclerView.B b5, boolean z4) {
        int i5;
        int iU2 = u2(Integer.MIN_VALUE);
        if (iU2 != Integer.MIN_VALUE && (i5 = this.f12216u.i() - iU2) > 0) {
            int i6 = i5 - (-O2(-i5, wVar, b5));
            if (!z4 || i6 <= 0) {
                return;
            }
            this.f12216u.r(i6);
        }
    }

    private void r2(RecyclerView.w wVar, RecyclerView.B b5, boolean z4) {
        int iM;
        int iX2 = x2(Integer.MAX_VALUE);
        if (iX2 != Integer.MAX_VALUE && (iM = iX2 - this.f12216u.m()) > 0) {
            int iO2 = iM - O2(iM, wVar, b5);
            if (!z4 || iO2 <= 0) {
                return;
            }
            this.f12216u.r(-iO2);
        }
    }

    private int u2(int i5) {
        int iL = this.f12215t[0].l(i5);
        for (int i6 = 1; i6 < this.f12214s; i6++) {
            int iL2 = this.f12215t[i6].l(i5);
            if (iL2 > iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int v2(int i5) {
        int iP = this.f12215t[0].p(i5);
        for (int i6 = 1; i6 < this.f12214s; i6++) {
            int iP2 = this.f12215t[i6].p(i5);
            if (iP2 > iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private int w2(int i5) {
        int iL = this.f12215t[0].l(i5);
        for (int i6 = 1; i6 < this.f12214s; i6++) {
            int iL2 = this.f12215t[i6].l(i5);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int x2(int i5) {
        int iP = this.f12215t[0].p(i5);
        for (int i6 = 1; i6 < this.f12214s; i6++) {
            int iP2 = this.f12215t[i6].p(i5);
            if (iP2 < iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private f y2(o oVar) {
        int i5;
        int i6;
        int i7;
        if (G2(oVar.f12493e)) {
            i6 = this.f12214s - 1;
            i5 = -1;
            i7 = -1;
        } else {
            i5 = this.f12214s;
            i6 = 0;
            i7 = 1;
        }
        f fVar = null;
        if (oVar.f12493e == 1) {
            int iM = this.f12216u.m();
            int i8 = Integer.MAX_VALUE;
            while (i6 != i5) {
                f fVar2 = this.f12215t[i6];
                int iL = fVar2.l(iM);
                if (iL < i8) {
                    fVar = fVar2;
                    i8 = iL;
                }
                i6 += i7;
            }
            return fVar;
        }
        int i9 = this.f12216u.i();
        int i10 = Integer.MIN_VALUE;
        while (i6 != i5) {
            f fVar3 = this.f12215t[i6];
            int iP = fVar3.p(i9);
            if (iP > i10) {
                fVar = fVar3;
                i10 = iP;
            }
            i6 += i7;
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
    private void z2(int i5, int i6, int i7) {
        int i8;
        int i9;
        int iT2;
        int iT3 = this.f12198A ? t2() : s2();
        if (i7 == 8) {
            if (i5 < i6) {
                i8 = i6 + 1;
            } else {
                i8 = i5 + 1;
                i9 = i6;
            }
            this.f12202E.h(i9);
            if (i7 != 1) {
                this.f12202E.j(i5, i6);
            } else if (i7 != 2) {
                this.f12202E.k(i5, i6);
            } else if (i7 == 8) {
                this.f12202E.k(i5, 1);
                this.f12202E.j(i6, 1);
            }
            if (i8 <= iT3) {
                return;
            }
            if (this.f12198A) {
                iT2 = s2();
            } else {
                iT2 = t2();
            }
            if (i9 <= iT2) {
                C1();
            }
        }
        i8 = i5 + i6;
        i9 = i5;
        this.f12202E.h(i9);
        if (i7 != 1) {
            this.f12202E.j(i5, i6);
        } else if (i7 != 2) {
            this.f12202E.k(i5, i6);
        } else if (i7 == 8) {
            this.f12202E.k(i5, 1);
            this.f12202E.j(i6, 1);
        }
        if (i8 <= iT3) {
            return;
        }
        if (this.f12198A) {
            iT2 = s2();
        } else {
            iT2 = t2();
        }
        if (i9 <= iT2) {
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
        int i5;
        View viewT;
        int iG;
        int iG2;
        boolean z4;
        boolean z5;
        int iD;
        int iD2;
        int iU = U();
        int i6 = iU - 1;
        BitSet bitSet = new BitSet(this.f12214s);
        bitSet.set(0, this.f12214s, true);
        byte b5 = (this.f12218w == 1 && C2()) ? (byte) 1 : (byte) -1;
        if (this.f12198A) {
            iU = -1;
        } else {
            i6 = 0;
        }
        int i7 = i6 < iU ? 1 : -1;
        while (i6 != iU) {
            View viewT2 = T(i6);
            c cVar = (c) viewT2.getLayoutParams();
            if (!bitSet.get(cVar.f12230e.f12252e)) {
                if (!cVar.f12231f && (i5 = i6 + i7) != iU) {
                    viewT = T(i5);
                    if (this.f12198A) {
                        iD = this.f12216u.d(viewT2);
                        iD2 = this.f12216u.d(viewT);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (cVar.f12230e.f12252e - ((c) viewT.getLayoutParams()).f12230e.f12252e < 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (b5 < 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z4 != z5) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = this.f12216u.g(viewT2);
                        iG2 = this.f12216u.g(viewT);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (cVar.f12230e.f12252e - ((c) viewT.getLayoutParams()).f12230e.f12252e < 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (b5 < 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z4 != z5) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i6 += i7;
            } else if (!c2(cVar.f12230e)) {
                bitSet.clear(cVar.f12230e.f12252e);
                if (!cVar.f12231f) {
                    viewT = T(i5);
                    if (this.f12198A) {
                        iD = this.f12216u.d(viewT2);
                        iD2 = this.f12216u.d(viewT);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (cVar.f12230e.f12252e - ((c) viewT.getLayoutParams()).f12230e.f12252e < 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (b5 < 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z4 != z5) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = this.f12216u.g(viewT2);
                        iG2 = this.f12216u.g(viewT);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (cVar.f12230e.f12252e - ((c) viewT.getLayoutParams()).f12230e.f12252e < 0) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                if (b5 < 0) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                                if (z4 != z5) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i6 += i7;
            }
            return viewT2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int B(RecyclerView.B b5) {
        return d2(b5);
    }

    public void B2() {
        this.f12202E.b();
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int C(RecyclerView.B b5) {
        return e2(b5);
    }

    boolean C2() {
        return k0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int D(RecyclerView.B b5) {
        return f2(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int E(RecyclerView.B b5) {
        return d2(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int F(RecyclerView.B b5) {
        return e2(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int F1(int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        return O2(i5, wVar, b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int G(RecyclerView.B b5) {
        return f2(b5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G1(int i5) {
        e eVar = this.f12206I;
        if (eVar != null && eVar.f12238a != i5) {
            eVar.a();
        }
        this.f12200C = i5;
        this.f12201D = Integer.MIN_VALUE;
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int H1(int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        return O2(i5, wVar, b5);
    }

    void H2(int i5, RecyclerView.B b5) {
        int iS2;
        int i6;
        if (i5 > 0) {
            iS2 = t2();
            i6 = 1;
        } else {
            iS2 = s2();
            i6 = -1;
        }
        this.f12220y.f12489a = true;
        X2(iS2, b5);
        P2(i6);
        o oVar = this.f12220y;
        oVar.f12491c = iS2 + oVar.f12492d;
        oVar.f12490b = Math.abs(i5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void K0(int i5) {
        super.K0(i5);
        for (int i6 = 0; i6 < this.f12214s; i6++) {
            this.f12215t[i6].r(i5);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void L0(int i5) {
        super.L0(i5);
        for (int i6 = 0; i6 < this.f12214s; i6++) {
            this.f12215t[i6].r(i5);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void L1(Rect rect, int i5, int i6) {
        int iY;
        int iY2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f12218w == 1) {
            iY2 = RecyclerView.p.y(i6, rect.height() + paddingTop, m0());
            iY = RecyclerView.p.y(i5, (this.f12219x * this.f12214s) + paddingLeft, n0());
        } else {
            iY = RecyclerView.p.y(i5, rect.width() + paddingLeft, n0());
            iY2 = RecyclerView.p.y(i6, (this.f12219x * this.f12214s) + paddingTop, m0());
        }
        K1(iY, iY2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M0(RecyclerView.h hVar, RecyclerView.h hVar2) {
        this.f12202E.b();
        for (int i5 = 0; i5 < this.f12214s; i5++) {
            this.f12215t[i5].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q O() {
        return this.f12218w == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    int O2(int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        if (U() == 0 || i5 == 0) {
            return 0;
        }
        H2(i5, b5);
        int iK2 = k2(wVar, this.f12220y, b5);
        if (this.f12220y.f12490b >= iK2) {
            i5 = i5 < 0 ? -iK2 : iK2;
        }
        this.f12216u.r(-i5);
        this.f12204G = this.f12198A;
        o oVar = this.f12220y;
        oVar.f12490b = 0;
        J2(wVar, oVar);
        return i5;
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
        x1(this.f12213i0);
        for (int i5 = 0; i5 < this.f12214s; i5++) {
            this.f12215t[i5].e();
        }
        recyclerView.requestLayout();
    }

    public void Q2(int i5) {
        if (i5 != 0 && i5 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        r(null);
        if (i5 == this.f12218w) {
            return;
        }
        this.f12218w = i5;
        t tVar = this.f12216u;
        this.f12216u = this.f12217v;
        this.f12217v = tVar;
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View R0(View view, int i5, RecyclerView.w wVar, RecyclerView.B b5) {
        View viewM;
        View viewM2;
        if (U() == 0 || (viewM = M(view)) == null) {
            return null;
        }
        N2();
        int iG2 = g2(i5);
        if (iG2 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewM.getLayoutParams();
        boolean z4 = cVar.f12231f;
        f fVar = cVar.f12230e;
        int iT2 = iG2 == 1 ? t2() : s2();
        X2(iT2, b5);
        P2(iG2);
        o oVar = this.f12220y;
        oVar.f12491c = oVar.f12492d + iT2;
        oVar.f12490b = (int) (this.f12216u.n() * 0.33333334f);
        o oVar2 = this.f12220y;
        oVar2.f12496h = true;
        oVar2.f12489a = false;
        k2(wVar, oVar2, b5);
        this.f12204G = this.f12198A;
        if (!z4 && (viewM2 = fVar.m(iT2, iG2)) != null && viewM2 != viewM) {
            return viewM2;
        }
        if (G2(iG2)) {
            for (int i6 = this.f12214s - 1; i6 >= 0; i6--) {
                View viewM3 = this.f12215t[i6].m(iT2, iG2);
                if (viewM3 != null && viewM3 != viewM) {
                    return viewM3;
                }
            }
        } else {
            for (int i7 = 0; i7 < this.f12214s; i7++) {
                View viewM4 = this.f12215t[i7].m(iT2, iG2);
                if (viewM4 != null && viewM4 != viewM) {
                    return viewM4;
                }
            }
        }
        boolean z5 = (this.f12221z ^ true) == (iG2 == -1);
        if (!z4) {
            View viewN = N(z5 ? fVar.f() : fVar.g());
            if (viewN != null && viewN != viewM) {
                return viewN;
            }
        }
        if (G2(iG2)) {
            for (int i8 = this.f12214s - 1; i8 >= 0; i8--) {
                if (i8 != fVar.f12252e) {
                    View viewN2 = N(z5 ? this.f12215t[i8].f() : this.f12215t[i8].g());
                    if (viewN2 != null && viewN2 != viewM) {
                        return viewN2;
                    }
                }
            }
        } else {
            for (int i9 = 0; i9 < this.f12214s; i9++) {
                View viewN3 = N(z5 ? this.f12215t[i9].f() : this.f12215t[i9].g());
                if (viewN3 != null && viewN3 != viewM) {
                    return viewN3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void R1(RecyclerView recyclerView, RecyclerView.B b5, int i5) {
        p pVar = new p(recyclerView.getContext());
        pVar.p(i5);
        S1(pVar);
    }

    public void R2(boolean z4) {
        r(null);
        e eVar = this.f12206I;
        if (eVar != null && eVar.f12245h != z4) {
            eVar.f12245h = z4;
        }
        this.f12221z = z4;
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

    public void S2(int i5) {
        r(null);
        if (i5 != this.f12214s) {
            B2();
            this.f12214s = i5;
            this.f12199B = new BitSet(this.f12214s);
            this.f12215t = new f[this.f12214s];
            for (int i6 = 0; i6 < this.f12214s; i6++) {
                this.f12215t[i6] = new f(i6);
            }
            C1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean U1() {
        return this.f12206I == null;
    }

    boolean V2(RecyclerView.B b5, b bVar) {
        int i5;
        if (!b5.e() && (i5 = this.f12200C) != -1) {
            if (i5 >= 0 && i5 < b5.b()) {
                e eVar = this.f12206I;
                if (eVar == null || eVar.f12238a == -1 || eVar.f12240c < 1) {
                    View viewN = N(this.f12200C);
                    if (viewN != null) {
                        bVar.f12223a = this.f12198A ? t2() : s2();
                        if (this.f12201D != Integer.MIN_VALUE) {
                            if (bVar.f12225c) {
                                bVar.f12224b = (this.f12216u.i() - this.f12201D) - this.f12216u.d(viewN);
                            } else {
                                bVar.f12224b = (this.f12216u.m() + this.f12201D) - this.f12216u.g(viewN);
                            }
                            return true;
                        }
                        if (this.f12216u.e(viewN) > this.f12216u.n()) {
                            bVar.f12224b = bVar.f12225c ? this.f12216u.i() : this.f12216u.m();
                            return true;
                        }
                        int iG = this.f12216u.g(viewN) - this.f12216u.m();
                        if (iG < 0) {
                            bVar.f12224b = -iG;
                            return true;
                        }
                        int i6 = this.f12216u.i() - this.f12216u.d(viewN);
                        if (i6 < 0) {
                            bVar.f12224b = i6;
                            return true;
                        }
                        bVar.f12224b = Integer.MIN_VALUE;
                    } else {
                        int i7 = this.f12200C;
                        bVar.f12223a = i7;
                        int i8 = this.f12201D;
                        if (i8 == Integer.MIN_VALUE) {
                            bVar.f12225c = a2(i7) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i8);
                        }
                        bVar.f12226d = true;
                    }
                } else {
                    bVar.f12224b = Integer.MIN_VALUE;
                    bVar.f12223a = this.f12200C;
                }
                return true;
            }
            this.f12200C = -1;
            this.f12201D = Integer.MIN_VALUE;
        }
        return false;
    }

    void W2(RecyclerView.B b5, b bVar) {
        if (V2(b5, bVar) || U2(b5, bVar)) {
            return;
        }
        bVar.a();
        bVar.f12223a = 0;
    }

    boolean X1() {
        int iL = this.f12215t[0].l(Integer.MIN_VALUE);
        for (int i5 = 1; i5 < this.f12214s; i5++) {
            if (this.f12215t[i5].l(Integer.MIN_VALUE) != iL) {
                return false;
            }
        }
        return true;
    }

    boolean Y1() {
        int iP = this.f12215t[0].p(Integer.MIN_VALUE);
        for (int i5 = 1; i5 < this.f12214s; i5++) {
            if (this.f12215t[i5].p(Integer.MIN_VALUE) != iP) {
                return false;
            }
        }
        return true;
    }

    void Y2(int i5) {
        this.f12219x = i5 / this.f12214s;
        this.f12207J = View.MeasureSpec.makeMeasureSpec(i5, this.f12217v.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Z0(RecyclerView recyclerView, int i5, int i6) {
        z2(i5, i6, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A.b
    public PointF a(int i5) {
        int iA2 = a2(i5);
        PointF pointF = new PointF();
        if (iA2 == 0) {
            return null;
        }
        if (this.f12218w == 0) {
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
        this.f12202E.b();
        C1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView recyclerView, int i5, int i6, int i7) {
        z2(i5, i6, 8);
    }

    boolean b2() {
        int iS2;
        int iT2;
        if (U() == 0 || this.f12203F == 0 || !y0()) {
            return false;
        }
        if (this.f12198A) {
            iS2 = t2();
            iT2 = s2();
        } else {
            iS2 = s2();
            iT2 = t2();
        }
        if (iS2 == 0 && A2() != null) {
            this.f12202E.b();
            D1();
            C1();
            return true;
        }
        if (!this.f12210X) {
            return false;
        }
        int i5 = this.f12198A ? -1 : 1;
        int i6 = iT2 + 1;
        d.a aVarE = this.f12202E.e(iS2, i6, i5, true);
        if (aVarE == null) {
            this.f12210X = false;
            this.f12202E.d(i6);
            return false;
        }
        d.a aVarE2 = this.f12202E.e(iS2, aVarE.f12234a, i5 * (-1), true);
        if (aVarE2 == null) {
            this.f12202E.d(aVarE.f12234a);
        } else {
            this.f12202E.d(aVarE2.f12234a + 1);
        }
        D1();
        C1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView recyclerView, int i5, int i6) {
        z2(i5, i6, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void e1(RecyclerView recyclerView, int i5, int i6, Object obj) {
        z2(i5, i6, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void f1(RecyclerView.w wVar, RecyclerView.B b5) {
        F2(wVar, b5, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void g1(RecyclerView.B b5) {
        super.g1(b5);
        this.f12200C = -1;
        this.f12201D = Integer.MIN_VALUE;
        this.f12206I = null;
        this.f12209W.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void k1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            e eVar = (e) parcelable;
            this.f12206I = eVar;
            if (this.f12200C != -1) {
                eVar.a();
                this.f12206I.b();
            }
            C1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public Parcelable l1() {
        int iP;
        int iM;
        int[] iArr;
        if (this.f12206I != null) {
            return new e(this.f12206I);
        }
        e eVar = new e();
        eVar.f12245h = this.f12221z;
        eVar.f12246i = this.f12204G;
        eVar.f12247j = this.f12205H;
        d dVar = this.f12202E;
        if (dVar == null || (iArr = dVar.f12232a) == null) {
            eVar.f12242e = 0;
        } else {
            eVar.f12243f = iArr;
            eVar.f12242e = iArr.length;
            eVar.f12244g = dVar.f12233b;
        }
        if (U() <= 0) {
            eVar.f12238a = -1;
            eVar.f12239b = -1;
            eVar.f12240c = 0;
            return eVar;
        }
        eVar.f12238a = this.f12204G ? t2() : s2();
        eVar.f12239b = o2();
        int i5 = this.f12214s;
        eVar.f12240c = i5;
        eVar.f12241d = new int[i5];
        for (int i6 = 0; i6 < this.f12214s; i6++) {
            if (this.f12204G) {
                iP = this.f12215t[i6].l(Integer.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.f12216u.i();
                    iP -= iM;
                }
            } else {
                iP = this.f12215t[i6].p(Integer.MIN_VALUE);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.f12216u.m();
                    iP -= iM;
                }
            }
            eVar.f12241d[i6] = iP;
        }
        return eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void m1(int i5) {
        if (i5 == 0) {
            b2();
        }
    }

    View m2(boolean z4) {
        int iM = this.f12216u.m();
        int i5 = this.f12216u.i();
        View view = null;
        for (int iU = U() - 1; iU >= 0; iU--) {
            View viewT = T(iU);
            int iG = this.f12216u.g(viewT);
            int iD = this.f12216u.d(viewT);
            if (iD > iM && iG < i5) {
                if (iD <= i5 || !z4) {
                    return viewT;
                }
                if (view == null) {
                    view = viewT;
                }
            }
        }
        return view;
    }

    View n2(boolean z4) {
        int iM = this.f12216u.m();
        int i5 = this.f12216u.i();
        int iU = U();
        View view = null;
        for (int i6 = 0; i6 < iU; i6++) {
            View viewT = T(i6);
            int iG = this.f12216u.g(viewT);
            if (this.f12216u.d(viewT) > iM && iG < i5) {
                if (iG >= iM || !z4) {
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
        View viewM2 = this.f12198A ? m2(true) : n2(true);
        if (viewM2 == null) {
            return -1;
        }
        return o0(viewM2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void r(String str) {
        if (this.f12206I == null) {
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
        return this.f12218w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w() {
        return this.f12218w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean x(RecyclerView.q qVar) {
        return qVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void z(int i5, int i6, RecyclerView.B b5, RecyclerView.p.c cVar) {
        int iL;
        int iP;
        if (this.f12218w != 0) {
            i5 = i6;
        }
        if (U() == 0 || i5 == 0) {
            return;
        }
        H2(i5, b5);
        int[] iArr = this.f12212Z;
        if (iArr == null || iArr.length < this.f12214s) {
            this.f12212Z = new int[this.f12214s];
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f12214s; i8++) {
            o oVar = this.f12220y;
            if (oVar.f12492d == -1) {
                iL = oVar.f12494f;
                iP = this.f12215t[i8].p(iL);
            } else {
                iL = this.f12215t[i8].l(oVar.f12495g);
                iP = this.f12220y.f12495g;
            }
            int i9 = iL - iP;
            if (i9 >= 0) {
                this.f12212Z[i7] = i9;
                i7++;
            }
        }
        Arrays.sort(this.f12212Z, 0, i7);
        for (int i10 = 0; i10 < i7 && this.f12220y.a(b5); i10++) {
            cVar.a(this.f12220y.f12491c, this.f12212Z[i10]);
            o oVar2 = this.f12220y;
            oVar2.f12491c += oVar2.f12492d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean z0() {
        return this.f12203F != 0;
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f12232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List<a> f12233b;

        d() {
        }

        private int i(int i5) {
            if (this.f12233b == null) {
                return -1;
            }
            a aVarF = f(i5);
            if (aVarF != null) {
                this.f12233b.remove(aVarF);
            }
            int size = this.f12233b.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    i6 = -1;
                    break;
                }
                if (this.f12233b.get(i6).f12234a >= i5) {
                    break;
                }
                i6++;
            }
            if (i6 == -1) {
                return -1;
            }
            a aVar = this.f12233b.get(i6);
            this.f12233b.remove(i6);
            return aVar.f12234a;
        }

        private void l(int i5, int i6) {
            List<a> list = this.f12233b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f12233b.get(size);
                int i7 = aVar.f12234a;
                if (i7 >= i5) {
                    aVar.f12234a = i7 + i6;
                }
            }
        }

        private void m(int i5, int i6) {
            List<a> list = this.f12233b;
            if (list == null) {
                return;
            }
            int i7 = i5 + i6;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f12233b.get(size);
                int i8 = aVar.f12234a;
                if (i8 >= i5) {
                    if (i8 < i7) {
                        this.f12233b.remove(size);
                    } else {
                        aVar.f12234a = i8 - i6;
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f12233b == null) {
                this.f12233b = new ArrayList();
            }
            int size = this.f12233b.size();
            for (int i5 = 0; i5 < size; i5++) {
                a aVar2 = this.f12233b.get(i5);
                if (aVar2.f12234a == aVar.f12234a) {
                    this.f12233b.remove(i5);
                }
                if (aVar2.f12234a >= aVar.f12234a) {
                    this.f12233b.add(i5, aVar);
                    return;
                }
            }
            this.f12233b.add(aVar);
        }

        void b() {
            int[] iArr = this.f12232a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f12233b = null;
        }

        void c(int i5) {
            int[] iArr = this.f12232a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i5, 10) + 1];
                this.f12232a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i5 >= iArr.length) {
                int[] iArr3 = new int[o(i5)];
                this.f12232a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f12232a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i5) {
            List<a> list = this.f12233b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f12233b.get(size).f12234a >= i5) {
                        this.f12233b.remove(size);
                    }
                }
            }
            return h(i5);
        }

        public a e(int i5, int i6, int i7, boolean z4) {
            List<a> list = this.f12233b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                a aVar = this.f12233b.get(i8);
                int i9 = aVar.f12234a;
                if (i9 >= i6) {
                    return null;
                }
                if (i9 >= i5 && (i7 == 0 || aVar.f12235b == i7 || (z4 && aVar.f12237d))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i5) {
            List<a> list = this.f12233b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f12233b.get(size);
                if (aVar.f12234a == i5) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i5) {
            int[] iArr = this.f12232a;
            if (iArr == null || i5 >= iArr.length) {
                return -1;
            }
            return iArr[i5];
        }

        int h(int i5) {
            int[] iArr = this.f12232a;
            if (iArr == null || i5 >= iArr.length) {
                return -1;
            }
            int i6 = i(i5);
            if (i6 == -1) {
                int[] iArr2 = this.f12232a;
                Arrays.fill(iArr2, i5, iArr2.length, -1);
                return this.f12232a.length;
            }
            int iMin = Math.min(i6 + 1, this.f12232a.length);
            Arrays.fill(this.f12232a, i5, iMin, -1);
            return iMin;
        }

        void j(int i5, int i6) {
            int[] iArr = this.f12232a;
            if (iArr == null || i5 >= iArr.length) {
                return;
            }
            int i7 = i5 + i6;
            c(i7);
            int[] iArr2 = this.f12232a;
            System.arraycopy(iArr2, i5, iArr2, i7, (iArr2.length - i5) - i6);
            Arrays.fill(this.f12232a, i5, i7, -1);
            l(i5, i6);
        }

        void k(int i5, int i6) {
            int[] iArr = this.f12232a;
            if (iArr == null || i5 >= iArr.length) {
                return;
            }
            int i7 = i5 + i6;
            c(i7);
            int[] iArr2 = this.f12232a;
            System.arraycopy(iArr2, i7, iArr2, i5, (iArr2.length - i5) - i6);
            int[] iArr3 = this.f12232a;
            Arrays.fill(iArr3, iArr3.length - i6, iArr3.length, -1);
            m(i5, i6);
        }

        void n(int i5, f fVar) {
            c(i5);
            this.f12232a[i5] = fVar.f12252e;
        }

        int o(int i5) {
            int length = this.f12232a.length;
            while (length <= i5) {
                length *= 2;
            }
            return length;
        }

        @SuppressLint({"BanParcelableUsage"})
        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0124a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f12234a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f12235b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int[] f12236c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f12237d;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            class C0124a implements Parcelable.Creator<a> {
                C0124a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i5) {
                    return new a[i5];
                }
            }

            a(Parcel parcel) {
                this.f12234a = parcel.readInt();
                this.f12235b = parcel.readInt();
                this.f12237d = parcel.readInt() == 1;
                int i5 = parcel.readInt();
                if (i5 > 0) {
                    int[] iArr = new int[i5];
                    this.f12236c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int a(int i5) {
                int[] iArr = this.f12236c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i5];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f12234a + ", mGapDir=" + this.f12235b + ", mHasUnwantedGapAfter=" + this.f12237d + ", mGapPerSpan=" + Arrays.toString(this.f12236c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i5) {
                parcel.writeInt(this.f12234a);
                parcel.writeInt(this.f12235b);
                parcel.writeInt(this.f12237d ? 1 : 0);
                int[] iArr = this.f12236c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f12236c);
                }
            }

            a() {
            }
        }
    }
}
