package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: OrientationHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final RecyclerView.p f12510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Rect f12512c;

    /* JADX INFO: compiled from: OrientationHelper.java */
    class a extends t {
        a(RecyclerView.p pVar) {
            super(pVar, null);
        }

        @Override // androidx.recyclerview.widget.t
        public int d(View view) {
            return this.f12510a.e0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int e(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f12510a.d0(view) + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int f(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f12510a.c0(view) + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int g(View view) {
            return this.f12510a.b0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int h() {
            return this.f12510a.v0();
        }

        @Override // androidx.recyclerview.widget.t
        public int i() {
            return this.f12510a.v0() - this.f12510a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.t
        public int j() {
            return this.f12510a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.t
        public int k() {
            return this.f12510a.w0();
        }

        @Override // androidx.recyclerview.widget.t
        public int l() {
            return this.f12510a.i0();
        }

        @Override // androidx.recyclerview.widget.t
        public int m() {
            return this.f12510a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.t
        public int n() {
            return (this.f12510a.v0() - this.f12510a.getPaddingLeft()) - this.f12510a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.t
        public int p(View view) {
            this.f12510a.u0(view, true, this.f12512c);
            return this.f12512c.right;
        }

        @Override // androidx.recyclerview.widget.t
        public int q(View view) {
            this.f12510a.u0(view, true, this.f12512c);
            return this.f12512c.left;
        }

        @Override // androidx.recyclerview.widget.t
        public void r(int i5) {
            this.f12510a.K0(i5);
        }
    }

    /* JADX INFO: compiled from: OrientationHelper.java */
    class b extends t {
        b(RecyclerView.p pVar) {
            super(pVar, null);
        }

        @Override // androidx.recyclerview.widget.t
        public int d(View view) {
            return this.f12510a.Z(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int e(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f12510a.c0(view) + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int f(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f12510a.d0(view) + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int g(View view) {
            return this.f12510a.f0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int h() {
            return this.f12510a.h0();
        }

        @Override // androidx.recyclerview.widget.t
        public int i() {
            return this.f12510a.h0() - this.f12510a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.t
        public int j() {
            return this.f12510a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.t
        public int k() {
            return this.f12510a.i0();
        }

        @Override // androidx.recyclerview.widget.t
        public int l() {
            return this.f12510a.w0();
        }

        @Override // androidx.recyclerview.widget.t
        public int m() {
            return this.f12510a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.t
        public int n() {
            return (this.f12510a.h0() - this.f12510a.getPaddingTop()) - this.f12510a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.t
        public int p(View view) {
            this.f12510a.u0(view, true, this.f12512c);
            return this.f12512c.bottom;
        }

        @Override // androidx.recyclerview.widget.t
        public int q(View view) {
            this.f12510a.u0(view, true, this.f12512c);
            return this.f12512c.top;
        }

        @Override // androidx.recyclerview.widget.t
        public void r(int i5) {
            this.f12510a.L0(i5);
        }
    }

    /* synthetic */ t(RecyclerView.p pVar, a aVar) {
        this(pVar);
    }

    public static t a(RecyclerView.p pVar) {
        return new a(pVar);
    }

    public static t b(RecyclerView.p pVar, int i5) {
        if (i5 == 0) {
            return a(pVar);
        }
        if (i5 == 1) {
            return c(pVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static t c(RecyclerView.p pVar) {
        return new b(pVar);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f12511b) {
            return 0;
        }
        return n() - this.f12511b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i5);

    public void s() {
        this.f12511b = n();
    }

    private t(RecyclerView.p pVar) {
        this.f12511b = Integer.MIN_VALUE;
        this.f12512c = new Rect();
        this.f12510a = pVar;
    }
}
