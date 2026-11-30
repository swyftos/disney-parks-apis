package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class u {
    protected final RecyclerView.q a;
    private int b;
    final Rect c;

    class a extends u {
        a(RecyclerView.q qVar) {
            super(qVar, null);
        }

        @Override // androidx.recyclerview.widget.u
        public int d(View view) {
            return this.a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.r) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int e(View view) {
            RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
            return this.a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) rVar).leftMargin + ((ViewGroup.MarginLayoutParams) rVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int f(View view) {
            RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
            return this.a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) rVar).topMargin + ((ViewGroup.MarginLayoutParams) rVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int g(View view) {
            return this.a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.r) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int h() {
            return this.a.getWidth();
        }

        @Override // androidx.recyclerview.widget.u
        public int i() {
            return this.a.getWidth() - this.a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.u
        public int j() {
            return this.a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.u
        public int l() {
            return this.a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.u
        public int m() {
            return this.a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.u
        public int n() {
            return this.a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.u
        public int o() {
            return (this.a.getWidth() - this.a.getPaddingLeft()) - this.a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.u
        public int q(View view) {
            this.a.getTransformedBoundingBox(view, true, this.c);
            return this.c.right;
        }

        @Override // androidx.recyclerview.widget.u
        public int r(View view) {
            this.a.getTransformedBoundingBox(view, true, this.c);
            return this.c.left;
        }

        @Override // androidx.recyclerview.widget.u
        public void s(int i) {
            this.a.offsetChildrenHorizontal(i);
        }
    }

    class b extends u {
        b(RecyclerView.q qVar) {
            super(qVar, null);
        }

        @Override // androidx.recyclerview.widget.u
        public int d(View view) {
            return this.a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.r) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int e(View view) {
            RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
            return this.a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) rVar).topMargin + ((ViewGroup.MarginLayoutParams) rVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int f(View view) {
            RecyclerView.r rVar = (RecyclerView.r) view.getLayoutParams();
            return this.a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) rVar).leftMargin + ((ViewGroup.MarginLayoutParams) rVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int g(View view) {
            return this.a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.r) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.u
        public int h() {
            return this.a.getHeight();
        }

        @Override // androidx.recyclerview.widget.u
        public int i() {
            return this.a.getHeight() - this.a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.u
        public int j() {
            return this.a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.u
        public int l() {
            return this.a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.u
        public int m() {
            return this.a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.u
        public int n() {
            return this.a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.u
        public int o() {
            return (this.a.getHeight() - this.a.getPaddingTop()) - this.a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.u
        public int q(View view) {
            this.a.getTransformedBoundingBox(view, true, this.c);
            return this.c.bottom;
        }

        @Override // androidx.recyclerview.widget.u
        public int r(View view) {
            this.a.getTransformedBoundingBox(view, true, this.c);
            return this.c.top;
        }

        @Override // androidx.recyclerview.widget.u
        public void s(int i) {
            this.a.offsetChildrenVertical(i);
        }
    }

    /* synthetic */ u(RecyclerView.q qVar, a aVar) {
        this(qVar);
    }

    public static u a(RecyclerView.q qVar) {
        return new a(qVar);
    }

    public static u b(RecyclerView.q qVar, int i) {
        if (i == 0) {
            return a(qVar);
        }
        if (i == 1) {
            return c(qVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static u c(RecyclerView.q qVar) {
        return new b(qVar);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public RecyclerView.q k() {
        return this.a;
    }

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public abstract int o();

    public int p() {
        if (Integer.MIN_VALUE == this.b) {
            return 0;
        }
        return o() - this.b;
    }

    public abstract int q(View view);

    public abstract int r(View view);

    public abstract void s(int i);

    public void t() {
        this.b = o();
    }

    private u(RecyclerView.q qVar) {
        this.b = LinearLayoutManager.INVALID_OFFSET;
        this.c = new Rect();
        this.a = qVar;
    }
}
