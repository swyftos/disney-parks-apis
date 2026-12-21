package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: OrientationHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final RecyclerView.p f21862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Rect f21864c;

    /* JADX INFO: compiled from: OrientationHelper.java */
    class a extends t {
        a(RecyclerView.p pVar) {
            super(pVar, null);
        }

        @Override // androidx.recyclerview.widget.t
        public int d(View view) {
            return this.f21862a.e0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int e(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f21862a.d0(view) + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int f(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f21862a.c0(view) + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int g(View view) {
            return this.f21862a.b0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int h() {
            return this.f21862a.v0();
        }

        @Override // androidx.recyclerview.widget.t
        public int i() {
            return this.f21862a.v0() - this.f21862a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.t
        public int j() {
            return this.f21862a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.t
        public int k() {
            return this.f21862a.w0();
        }

        @Override // androidx.recyclerview.widget.t
        public int l() {
            return this.f21862a.i0();
        }

        @Override // androidx.recyclerview.widget.t
        public int m() {
            return this.f21862a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.t
        public int n() {
            return (this.f21862a.v0() - this.f21862a.getPaddingLeft()) - this.f21862a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.t
        public int p(View view) {
            this.f21862a.u0(view, true, this.f21864c);
            return this.f21864c.right;
        }

        @Override // androidx.recyclerview.widget.t
        public int q(View view) {
            this.f21862a.u0(view, true, this.f21864c);
            return this.f21864c.left;
        }

        @Override // androidx.recyclerview.widget.t
        public void r(int i10) {
            this.f21862a.K0(i10);
        }
    }

    /* JADX INFO: compiled from: OrientationHelper.java */
    class b extends t {
        b(RecyclerView.p pVar) {
            super(pVar, null);
        }

        @Override // androidx.recyclerview.widget.t
        public int d(View view) {
            return this.f21862a.Z(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int e(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f21862a.c0(view) + ((ViewGroup.MarginLayoutParams) qVar).topMargin + ((ViewGroup.MarginLayoutParams) qVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int f(View view) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return this.f21862a.d0(view) + ((ViewGroup.MarginLayoutParams) qVar).leftMargin + ((ViewGroup.MarginLayoutParams) qVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int g(View view) {
            return this.f21862a.f0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.q) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.t
        public int h() {
            return this.f21862a.h0();
        }

        @Override // androidx.recyclerview.widget.t
        public int i() {
            return this.f21862a.h0() - this.f21862a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.t
        public int j() {
            return this.f21862a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.t
        public int k() {
            return this.f21862a.i0();
        }

        @Override // androidx.recyclerview.widget.t
        public int l() {
            return this.f21862a.w0();
        }

        @Override // androidx.recyclerview.widget.t
        public int m() {
            return this.f21862a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.t
        public int n() {
            return (this.f21862a.h0() - this.f21862a.getPaddingTop()) - this.f21862a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.t
        public int p(View view) {
            this.f21862a.u0(view, true, this.f21864c);
            return this.f21864c.bottom;
        }

        @Override // androidx.recyclerview.widget.t
        public int q(View view) {
            this.f21862a.u0(view, true, this.f21864c);
            return this.f21864c.top;
        }

        @Override // androidx.recyclerview.widget.t
        public void r(int i10) {
            this.f21862a.L0(i10);
        }
    }

    /* synthetic */ t(RecyclerView.p pVar, a aVar) {
        this(pVar);
    }

    public static t a(RecyclerView.p pVar) {
        return new a(pVar);
    }

    public static t b(RecyclerView.p pVar, int i10) {
        if (i10 == 0) {
            return a(pVar);
        }
        if (i10 == 1) {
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
        if (Integer.MIN_VALUE == this.f21863b) {
            return 0;
        }
        return n() - this.f21863b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i10);

    public void s() {
        this.f21863b = n();
    }

    private t(RecyclerView.p pVar) {
        this.f21863b = Integer.MIN_VALUE;
        this.f21864c = new Rect();
        this.f21862a = pVar;
    }
}
