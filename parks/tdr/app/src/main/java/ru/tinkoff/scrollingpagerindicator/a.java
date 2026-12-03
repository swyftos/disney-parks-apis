package ru.tinkoff.scrollingpagerindicator;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: RecyclerViewAttacher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class a implements ScrollingPagerIndicator.b<RecyclerView> {
    private ScrollingPagerIndicator a;
    private RecyclerView b;
    private LinearLayoutManager c;
    private RecyclerView.h<?> d;
    private RecyclerView.u e;
    private RecyclerView.j f;
    private int i;
    private int j;
    private final int h = 0;
    private final boolean g = true;

    /* JADX INFO: renamed from: ru.tinkoff.scrollingpagerindicator.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RecyclerViewAttacher.java */
    class C0184a extends RecyclerView.j {
        final /* synthetic */ ScrollingPagerIndicator a;

        C0184a(ScrollingPagerIndicator scrollingPagerIndicator) {
            this.a = scrollingPagerIndicator;
        }

        public void a() {
            this.a.setDotCount(a.this.d.getItemCount());
            a.this.q();
        }

        public void b(int i, int i2) {
            a();
        }

        public void c(int i, int i2, Object obj) {
            a();
        }

        public void d(int i, int i2) {
            a();
        }

        public void e(int i, int i2, int i3) {
            a();
        }

        public void f(int i, int i2) {
            a();
        }
    }

    /* JADX INFO: compiled from: RecyclerViewAttacher.java */
    class b extends RecyclerView.u {
        final /* synthetic */ ScrollingPagerIndicator a;

        b(ScrollingPagerIndicator scrollingPagerIndicator) {
            this.a = scrollingPagerIndicator;
        }

        public void a(RecyclerView recyclerView, int i) {
            int iH;
            if (i == 0 && a.this.p() && (iH = a.this.h()) != -1) {
                this.a.setDotCount(a.this.d.getItemCount());
                if (iH < a.this.d.getItemCount()) {
                    this.a.setCurrentPosition(iH);
                }
            }
        }

        public void b(RecyclerView recyclerView, int i, int i2) {
            a.this.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int h() {
        RecyclerView.F fD0;
        for (int i = 0; i < this.b.getChildCount(); i++) {
            View childAt = this.b.getChildAt(i);
            float x = childAt.getX();
            int measuredWidth = childAt.getMeasuredWidth();
            float fM = m();
            float fN = n();
            if (this.c.w2() == 1) {
                x = childAt.getY();
                measuredWidth = childAt.getMeasuredHeight();
                fM = o();
                fN = l();
            }
            if (x >= fM && x + measuredWidth <= fN && (fD0 = this.b.d0(childAt)) != null && fD0.getAdapterPosition() != -1) {
                return fD0.getAdapterPosition();
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0053 A[PHI: r5
  0x0053: PHI (r5v4 int) = (r5v3 int), (r5v6 int) binds: [B:17:0x0051, B:12:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    private View i() {
        int y;
        int iU = this.c.U();
        View view = null;
        if (iU == 0) {
            return null;
        }
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iU; i2++) {
            View viewT = this.c.T(i2);
            if (this.c.w2() == 0) {
                y = (int) viewT.getX();
                if (viewT.getMeasuredWidth() + y < i && viewT.getMeasuredWidth() + y >= m()) {
                    view = viewT;
                    i = y;
                }
            } else {
                y = (int) viewT.getY();
                if (viewT.getMeasuredHeight() + y < i && viewT.getMeasuredHeight() + y >= l()) {
                    view = viewT;
                    i = y;
                }
            }
        }
        return view;
    }

    private float j() {
        if (this.j == 0) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt.getMeasuredHeight() != 0) {
                    int measuredHeight = childAt.getMeasuredHeight();
                    this.j = measuredHeight;
                    return measuredHeight;
                }
            }
        }
        return this.j;
    }

    private float k() {
        if (this.i == 0) {
            for (int i = 0; i < this.b.getChildCount(); i++) {
                View childAt = this.b.getChildAt(i);
                if (childAt.getMeasuredWidth() != 0) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    this.i = measuredWidth;
                    return measuredWidth;
                }
            }
        }
        return this.i;
    }

    private float l() {
        float measuredHeight;
        float fJ;
        if (this.g) {
            measuredHeight = (this.b.getMeasuredHeight() - j()) / 2.0f;
            fJ = j();
        } else {
            measuredHeight = this.h;
            fJ = j();
        }
        return measuredHeight + fJ;
    }

    private float m() {
        return this.g ? (this.b.getMeasuredWidth() - k()) / 2.0f : this.h;
    }

    private float n() {
        float measuredWidth;
        float fK;
        if (this.g) {
            measuredWidth = (this.b.getMeasuredWidth() - k()) / 2.0f;
            fK = k();
        } else {
            measuredWidth = this.h;
            fK = k();
        }
        return measuredWidth + fK;
    }

    private float o() {
        return this.g ? (this.b.getMeasuredHeight() - j()) / 2.0f : this.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        return h() != -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        int iP0;
        float fL;
        int measuredHeight;
        View viewI = i();
        if (viewI == null || (iP0 = this.b.p0(viewI)) == -1) {
            return;
        }
        int itemCount = this.d.getItemCount();
        if (iP0 >= itemCount && itemCount != 0) {
            iP0 %= itemCount;
        }
        if (this.c.w2() == 0) {
            fL = m() - viewI.getX();
            measuredHeight = viewI.getMeasuredWidth();
        } else {
            fL = l() - viewI.getY();
            measuredHeight = viewI.getMeasuredHeight();
        }
        float f = fL / measuredHeight;
        if (f < 0.0f || f > 1.0f || iP0 >= itemCount) {
            return;
        }
        this.a.j(iP0, f);
    }

    @Override // ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator.b
    public void a() {
        this.d.unregisterAdapterDataObserver(this.f);
        this.b.t1(this.e);
        this.i = 0;
    }

    @Override // ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(ScrollingPagerIndicator scrollingPagerIndicator, RecyclerView recyclerView) {
        if (!(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            throw new IllegalStateException("Only LinearLayoutManager is supported");
        }
        if (recyclerView.getAdapter() == null) {
            throw new IllegalStateException("RecyclerView has not Adapter attached");
        }
        this.c = recyclerView.getLayoutManager();
        this.b = recyclerView;
        this.d = recyclerView.getAdapter();
        this.a = scrollingPagerIndicator;
        C0184a c0184a = new C0184a(scrollingPagerIndicator);
        this.f = c0184a;
        this.d.registerAdapterDataObserver(c0184a);
        scrollingPagerIndicator.setDotCount(this.d.getItemCount());
        q();
        b bVar = new b(scrollingPagerIndicator);
        this.e = bVar;
        this.b.r(bVar);
    }
}
