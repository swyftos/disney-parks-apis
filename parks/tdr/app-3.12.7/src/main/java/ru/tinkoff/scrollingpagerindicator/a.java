package ru.tinkoff.scrollingpagerindicator;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: RecyclerViewAttacher.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class a implements ScrollingPagerIndicator.b<RecyclerView> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScrollingPagerIndicator f51234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RecyclerView f51235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinearLayoutManager f51236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RecyclerView.h<?> f51237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RecyclerView.u f51238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView.j f51239f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f51242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f51243j;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f51241h = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f51240g = true;

    /* JADX INFO: renamed from: ru.tinkoff.scrollingpagerindicator.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RecyclerViewAttacher.java */
    class C0485a extends RecyclerView.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScrollingPagerIndicator f51244a;

        C0485a(ScrollingPagerIndicator scrollingPagerIndicator) {
            this.f51244a = scrollingPagerIndicator;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void a() {
            this.f51244a.setDotCount(a.this.f51237d.getGlobalSize());
            a.this.q();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void b(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void c(int i10, int i11, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void d(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void e(int i10, int i11, int i12) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.j
        public void f(int i10, int i11) {
            a();
        }
    }

    /* JADX INFO: compiled from: RecyclerViewAttacher.java */
    class b extends RecyclerView.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ScrollingPagerIndicator f51246a;

        b(ScrollingPagerIndicator scrollingPagerIndicator) {
            this.f51246a = scrollingPagerIndicator;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void a(RecyclerView recyclerView, int i10) {
            int iH;
            if (i10 == 0 && a.this.p() && (iH = a.this.h()) != -1) {
                this.f51246a.setDotCount(a.this.f51237d.getGlobalSize());
                if (iH < a.this.f51237d.getGlobalSize()) {
                    this.f51246a.setCurrentPosition(iH);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void b(RecyclerView recyclerView, int i10, int i11) {
            a.this.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int h() {
        RecyclerView.F fG0;
        for (int i10 = 0; i10 < this.f51235b.getChildCount(); i10++) {
            View childAt = this.f51235b.getChildAt(i10);
            float x10 = childAt.getX();
            int measuredWidth = childAt.getMeasuredWidth();
            float fM = m();
            float fN = n();
            if (this.f51236c.w2() == 1) {
                x10 = childAt.getY();
                measuredWidth = childAt.getMeasuredHeight();
                fM = o();
                fN = l();
            }
            if (x10 >= fM && x10 + measuredWidth <= fN && (fG0 = this.f51235b.g0(childAt)) != null && fG0.getAdapterPosition() != -1) {
                return fG0.getAdapterPosition();
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0053 A[PHI: r5
  0x0053: PHI (r5v4 int) = (r5v3 int), (r5v6 int) binds: [B:17:0x0051, B:12:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    private View i() {
        int y10;
        int iU = this.f51236c.U();
        View view = null;
        if (iU == 0) {
            return null;
        }
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < iU; i11++) {
            View viewT = this.f51236c.T(i11);
            if (this.f51236c.w2() == 0) {
                y10 = (int) viewT.getX();
                if (viewT.getMeasuredWidth() + y10 < i10 && viewT.getMeasuredWidth() + y10 >= m()) {
                    view = viewT;
                    i10 = y10;
                }
            } else {
                y10 = (int) viewT.getY();
                if (viewT.getMeasuredHeight() + y10 < i10 && viewT.getMeasuredHeight() + y10 >= l()) {
                    view = viewT;
                    i10 = y10;
                }
            }
        }
        return view;
    }

    private float j() {
        if (this.f51243j == 0) {
            for (int i10 = 0; i10 < this.f51235b.getChildCount(); i10++) {
                View childAt = this.f51235b.getChildAt(i10);
                if (childAt.getMeasuredHeight() != 0) {
                    int measuredHeight = childAt.getMeasuredHeight();
                    this.f51243j = measuredHeight;
                    return measuredHeight;
                }
            }
        }
        return this.f51243j;
    }

    private float k() {
        if (this.f51242i == 0) {
            for (int i10 = 0; i10 < this.f51235b.getChildCount(); i10++) {
                View childAt = this.f51235b.getChildAt(i10);
                if (childAt.getMeasuredWidth() != 0) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    this.f51242i = measuredWidth;
                    return measuredWidth;
                }
            }
        }
        return this.f51242i;
    }

    private float l() {
        float measuredHeight;
        float fJ;
        if (this.f51240g) {
            measuredHeight = (this.f51235b.getMeasuredHeight() - j()) / 2.0f;
            fJ = j();
        } else {
            measuredHeight = this.f51241h;
            fJ = j();
        }
        return measuredHeight + fJ;
    }

    private float m() {
        return this.f51240g ? (this.f51235b.getMeasuredWidth() - k()) / 2.0f : this.f51241h;
    }

    private float n() {
        float measuredWidth;
        float fK;
        if (this.f51240g) {
            measuredWidth = (this.f51235b.getMeasuredWidth() - k()) / 2.0f;
            fK = k();
        } else {
            measuredWidth = this.f51241h;
            fK = k();
        }
        return measuredWidth + fK;
    }

    private float o() {
        return this.f51240g ? (this.f51235b.getMeasuredHeight() - j()) / 2.0f : this.f51241h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        return h() != -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        int iR0;
        float fL;
        int measuredHeight;
        View viewI = i();
        if (viewI == null || (iR0 = this.f51235b.r0(viewI)) == -1) {
            return;
        }
        int itemCount = this.f51237d.getGlobalSize();
        if (iR0 >= itemCount && itemCount != 0) {
            iR0 %= itemCount;
        }
        if (this.f51236c.w2() == 0) {
            fL = m() - viewI.getX();
            measuredHeight = viewI.getMeasuredWidth();
        } else {
            fL = l() - viewI.getY();
            measuredHeight = viewI.getMeasuredHeight();
        }
        float f10 = fL / measuredHeight;
        if (f10 < 0.0f || f10 > 1.0f || iR0 >= itemCount) {
            return;
        }
        this.f51234a.j(iR0, f10);
    }

    @Override // ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator.b
    public void a() {
        this.f51237d.unregisterAdapterDataObserver(this.f51239f);
        this.f51235b.t1(this.f51238e);
        this.f51242i = 0;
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
        this.f51236c = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f51235b = recyclerView;
        this.f51237d = recyclerView.getAdapter();
        this.f51234a = scrollingPagerIndicator;
        C0485a c0485a = new C0485a(scrollingPagerIndicator);
        this.f51239f = c0485a;
        this.f51237d.registerAdapterDataObserver(c0485a);
        scrollingPagerIndicator.setDotCount(this.f51237d.getGlobalSize());
        q();
        b bVar = new b(scrollingPagerIndicator);
        this.f51238e = bVar;
        this.f51235b.s(bVar);
    }
}
