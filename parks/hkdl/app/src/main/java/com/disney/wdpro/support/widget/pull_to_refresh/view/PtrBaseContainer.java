package com.disney.wdpro.support.widget.pull_to_refresh.view;

import a90.e;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Scroller;
import android.widget.TextView;
import com.disney.wdpro.service.business.dining.DiningApiClientImpl;
import com.google.android.gms.common.ConnectionResult;
import j70.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class PtrBaseContainer extends ViewGroup {
    private int containerId;
    protected View content;
    private boolean disableWhenHorizontalMove;
    private int durationToClose;
    private int durationToCloseHeader;
    private boolean enablePtr;
    private int flag;
    private boolean hasSendCancelEvent;
    private int headerHeight;
    private int headerId;
    private View headerView;
    private boolean keepHeaderWhenRefresh;
    private MotionEvent lastMoveEvent;
    private int loadingMinTime;
    private long loadingStartTime;
    private final int pagingTouchSlop;
    private boolean pendingCallToShowLoadingHeader;
    private boolean preventForHorizontal;
    private a90.b ptrHandler;
    private b90.a ptrIndicator;
    private a90.d ptrUIHandlerHolder;
    private boolean pullToRefresh;
    private final b scrollChecker;
    private boolean shouldDelayClose;
    private byte status;
    private boolean stickyHeaderOnScroll;

    public static class a extends ViewGroup.MarginLayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i, int i2) {
            super(i, i2);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    class b implements Runnable {
        private int lastFlingY;
        private boolean running = false;
        private final Scroller scroller;

        public b() {
            this.scroller = new Scroller(PtrBaseContainer.this.getContext());
        }

        private void c() {
            d();
            PtrBaseContainer.this.z();
        }

        private void d() {
            this.running = false;
            this.lastFlingY = 0;
            PtrBaseContainer.this.removeCallbacks(this);
        }

        public void b() {
            if (this.running) {
                if (!this.scroller.isFinished()) {
                    this.scroller.forceFinished(true);
                }
                PtrBaseContainer.this.y();
                d();
            }
        }

        public void e(int i, int i2) {
            if (PtrBaseContainer.this.ptrIndicator.q(i)) {
                return;
            }
            int iC = i - PtrBaseContainer.this.ptrIndicator.c();
            PtrBaseContainer.this.removeCallbacks(this);
            this.lastFlingY = 0;
            if (!this.scroller.isFinished()) {
                this.scroller.forceFinished(true);
            }
            this.scroller.startScroll(0, 0, 0, iC, i2);
            PtrBaseContainer.this.post(this);
            this.running = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = !this.scroller.computeScrollOffset() || this.scroller.isFinished();
            int currY = this.scroller.getCurrY();
            int i = currY - this.lastFlingY;
            if (z) {
                c();
                return;
            }
            this.lastFlingY = currY;
            PtrBaseContainer.this.v(i);
            PtrBaseContainer.this.post(this);
        }
    }

    public PtrBaseContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void A(boolean z) {
        N();
        byte b2 = this.status;
        if (b2 != 3) {
            if (b2 == 4) {
                w(false);
                return;
            } else {
                J();
                return;
            }
        }
        if (!this.keepHeaderWhenRefresh) {
            L();
        } else {
            if (!this.ptrIndicator.s() || z) {
                return;
            }
            this.scrollChecker.e(this.ptrIndicator.e(), this.durationToClose);
        }
    }

    private boolean B() {
        return (this.flag & 3) == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        this.status = (byte) 4;
        if (this.scrollChecker.running && n()) {
            return;
        }
        w(false);
    }

    private void F() {
        MotionEvent motionEvent = this.lastMoveEvent;
        if (motionEvent == null) {
            return;
        }
        l(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime() + ((long) ViewConfiguration.getLongPressTimeout()), 3, motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState()));
    }

    private void G() {
        MotionEvent motionEvent = this.lastMoveEvent;
        l(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 0, motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState()));
    }

    private void I() {
        if (this.ptrIndicator.u()) {
            return;
        }
        this.scrollChecker.e(0, this.durationToCloseHeader);
    }

    private void J() {
        I();
    }

    private void K() {
        I();
    }

    private void L() {
        I();
    }

    private boolean M() {
        byte b2 = this.status;
        if ((b2 != 4 && b2 != 2) || !this.ptrIndicator.r()) {
            return false;
        }
        if (this.ptrUIHandlerHolder.e()) {
            this.ptrUIHandlerHolder.onUIReset(this);
        }
        a90.b bVar = this.ptrHandler;
        if (bVar != null) {
            bVar.onRefreshFinish();
        }
        this.status = (byte) 1;
        i();
        return true;
    }

    private void N() {
        if (this.status != 2) {
            return;
        }
        if ((this.ptrIndicator.s() && n()) || this.ptrIndicator.t()) {
            this.status = (byte) 3;
            C(true);
        }
    }

    private void O(int i) {
        if (i == 0) {
            return;
        }
        boolean zU = this.ptrIndicator.u();
        if (zU && !this.hasSendCancelEvent && this.ptrIndicator.p()) {
            this.hasSendCancelEvent = true;
            F();
        }
        if ((this.ptrIndicator.m() && this.status == 1) || (this.ptrIndicator.k() && this.status == 4 && o())) {
            this.status = (byte) 2;
            this.ptrUIHandlerHolder.onUIRefreshPrepare(this);
        }
        if (this.ptrIndicator.l()) {
            P(zU);
        }
        if (this.status == 2) {
            Q(zU);
        }
        this.headerView.offsetTopAndBottom(i);
        if (!p()) {
            this.content.offsetTopAndBottom(i);
        }
        invalidate();
        if (this.ptrUIHandlerHolder.e()) {
            this.ptrUIHandlerHolder.onUIPositionChange(this, zU, this.status, this.ptrIndicator);
        }
    }

    private void P(boolean z) {
        M();
        if (z) {
            G();
        }
    }

    private void Q(boolean z) {
        if (z && !n() && this.pullToRefresh && this.ptrIndicator.b()) {
            N();
        }
        if (B() && this.ptrIndicator.n()) {
            N();
        }
    }

    private void i() {
        this.flag &= -4;
    }

    private boolean j(MotionEvent motionEvent) {
        if (!this.enablePtr) {
            return true;
        }
        this.hasSendCancelEvent = false;
        this.ptrIndicator.w(motionEvent.getX(), motionEvent.getY());
        this.scrollChecker.b();
        this.preventForHorizontal = false;
        l(motionEvent);
        return true;
    }

    private boolean k(MotionEvent motionEvent) {
        a90.b bVar;
        if (!this.enablePtr) {
            return l(motionEvent);
        }
        this.lastMoveEvent = motionEvent;
        this.ptrIndicator.v(motionEvent.getX(), motionEvent.getY());
        float fG = this.ptrIndicator.g();
        float fH = this.ptrIndicator.h();
        if (this.disableWhenHorizontalMove && !this.preventForHorizontal && Math.abs(fG) > this.pagingTouchSlop && Math.abs(fG) > Math.abs(fH)) {
            this.preventForHorizontal = true;
        }
        if (this.preventForHorizontal) {
            return l(motionEvent);
        }
        boolean z = fH > 0.0f;
        boolean zO = this.ptrIndicator.o();
        if (z && (bVar = this.ptrHandler) != null && !bVar.checkCanDoRefresh(this, this.content, this.headerView)) {
            return l(motionEvent);
        }
        if ((z || !zO) && !z) {
            return l(motionEvent);
        }
        if (this.stickyHeaderOnScroll && this.ptrIndicator.c() >= this.headerHeight && !z) {
            return l(motionEvent);
        }
        v(fH);
        return true;
    }

    private boolean m(MotionEvent motionEvent) {
        this.ptrIndicator.x();
        if (this.ptrIndicator.o()) {
            A(false);
            if (this.ptrIndicator.p()) {
                F();
                return true;
            }
        }
        return l(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        K();
        M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        w(true);
    }

    private void t() {
        int iC = this.ptrIndicator.c();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        View view = this.headerView;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int i = marginLayoutParams.leftMargin + paddingLeft;
            int i2 = ((marginLayoutParams.topMargin + paddingTop) + iC) - this.headerHeight;
            this.headerView.layout(i, i2, this.headerView.getMeasuredWidth() + i, this.headerView.getMeasuredHeight() + i2);
        }
        if (this.content != null) {
            if (p()) {
                iC = 0;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.content.getLayoutParams();
            int i3 = paddingLeft + marginLayoutParams2.leftMargin;
            int i4 = paddingTop + marginLayoutParams2.topMargin + iC;
            this.content.layout(i3, i4, this.content.getMeasuredWidth() + i3, this.content.getMeasuredHeight() + i4);
        }
    }

    private void u(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin, marginLayoutParams.height));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(float f) {
        if (f >= 0.0f || !this.ptrIndicator.r()) {
            int iC = this.ptrIndicator.c() + ((int) f);
            if (this.ptrIndicator.J(iC)) {
                iC = 0;
            }
            this.ptrIndicator.B(iC);
            O(iC - this.ptrIndicator.d());
        }
    }

    private void w(boolean z) {
        this.ptrIndicator.o();
        if (this.ptrUIHandlerHolder.e()) {
            this.ptrUIHandlerHolder.onUIRefreshComplete(this);
        }
        int i = this.shouldDelayClose ? ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED : 0;
        this.ptrIndicator.y();
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.widget.pull_to_refresh.view.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r();
            }
        }, i);
    }

    private void x(View view, View view2) {
        View view3 = this.content;
        if ((view3 == null && this.headerView == null) || (view instanceof a90.c)) {
            this.headerView = view;
            this.content = view2;
            return;
        }
        if (view2 instanceof a90.c) {
            this.headerView = view2;
            this.content = view;
            return;
        }
        View view4 = this.headerView;
        if (view4 == null) {
            if (view3 == view) {
                view = view2;
            }
            this.headerView = view;
        } else {
            if (view4 == view) {
                view = view2;
            }
            this.content = view;
        }
    }

    public void C(boolean z) {
        this.loadingStartTime = System.currentTimeMillis();
        if (z) {
            if (this.ptrUIHandlerHolder.e()) {
                this.ptrUIHandlerHolder.onUIRefreshBegin(this);
            }
            a90.b bVar = this.ptrHandler;
            if (bVar != null) {
                bVar.onRefreshBegin(this);
            }
        }
    }

    public final void E() {
        int iCurrentTimeMillis = (int) (((long) this.loadingMinTime) - (System.currentTimeMillis() - this.loadingStartTime));
        if (iCurrentTimeMillis <= 0) {
            D();
        } else {
            postDelayed(new Runnable() { // from class: com.disney.wdpro.support.widget.pull_to_refresh.view.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.D();
                }
            }, iCurrentTimeMillis);
        }
    }

    public void H() {
        this.shouldDelayClose = true;
        this.stickyHeaderOnScroll = true;
        if (this.headerHeight <= 0) {
            this.pendingCallToShowLoadingHeader = true;
        } else {
            g(false);
            this.pendingCallToShowLoadingHeader = false;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || this.content == null || this.headerView == null) {
            return l(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            return j(motionEvent);
        }
        if (action != 1) {
            if (action == 2) {
                return k(motionEvent);
            }
            if (action != 3) {
                return l(motionEvent);
            }
        }
        return m(motionEvent);
    }

    public void f(a90.c cVar) {
        a90.d.a(this.ptrUIHandlerHolder, cVar);
    }

    public void g(boolean z) {
        h(true, this.durationToCloseHeader, z);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public View getContentView() {
        return this.content;
    }

    public float getDurationToClose() {
        return this.durationToClose;
    }

    public long getDurationToCloseHeader() {
        return this.durationToCloseHeader;
    }

    public int getHeaderHeight() {
        return this.headerHeight;
    }

    public View getHeaderView() {
        return this.headerView;
    }

    public int getOffsetToKeepHeaderWhileLoading() {
        return this.ptrIndicator.e();
    }

    public int getOffsetToRefresh() {
        return this.ptrIndicator.f();
    }

    public float getRatioOfHeaderToHeightRefresh() {
        return this.ptrIndicator.i();
    }

    public float getResistance() {
        return this.ptrIndicator.j();
    }

    public void h(boolean z, int i, boolean z2) {
        if (this.status != 1) {
            return;
        }
        this.flag |= z ? 1 : 2;
        this.status = (byte) 2;
        if (this.ptrUIHandlerHolder.e()) {
            this.ptrUIHandlerHolder.onUIRefreshPrepare(this);
        }
        this.scrollChecker.e(this.ptrIndicator.f(), i);
        if (z) {
            this.status = (byte) 3;
            C(z2);
        }
    }

    public boolean l(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean n() {
        return (this.flag & 3) > 0;
    }

    public boolean o() {
        return (this.flag & 4) > 0;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        int childCount = getChildCount();
        if (childCount > 2) {
            throw new IllegalStateException("PtrFrameLayout only can host 2 elements");
        }
        if (childCount == 2) {
            int i = this.headerId;
            if (i != 0 && this.headerView == null) {
                this.headerView = findViewById(i);
            }
            int i2 = this.containerId;
            if (i2 != 0 && this.content == null) {
                this.content = findViewById(i2);
            }
            if (this.content == null || this.headerView == null) {
                x(getChildAt(0), getChildAt(1));
            }
        } else if (childCount == 1) {
            this.content = getChildAt(0);
        } else {
            TextView textView = new TextView(getContext());
            textView.setClickable(true);
            textView.setTextColor(-39424);
            textView.setGravity(17);
            textView.setTextSize(20.0f);
            textView.setText("The content view in PtrFrameLayout is empty. Do you forget to specify its id in xml layout file?");
            this.content = textView;
            addView(textView);
        }
        View view = this.headerView;
        if (view != null) {
            view.bringToFront();
        }
        super.onFinishInflate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        t();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        PtrBaseContainer ptrBaseContainer;
        int i3;
        int i4;
        super.onMeasure(i, i2);
        View view = this.headerView;
        if (view != null) {
            ptrBaseContainer = this;
            i3 = i;
            i4 = i2;
            ptrBaseContainer.measureChildWithMargins(view, i3, 0, i4, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ptrBaseContainer.headerView.getLayoutParams();
            int measuredHeight = ptrBaseContainer.headerView.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            ptrBaseContainer.headerHeight = measuredHeight;
            ptrBaseContainer.ptrIndicator.C(measuredHeight);
        } else {
            ptrBaseContainer = this;
            i3 = i;
            i4 = i2;
        }
        View view2 = ptrBaseContainer.content;
        if (view2 != null) {
            ptrBaseContainer.u(view2, i3, i4);
        }
        if (ptrBaseContainer.pendingCallToShowLoadingHeader) {
            ptrBaseContainer.H();
        }
    }

    public boolean p() {
        return (this.flag & 8) > 0;
    }

    public boolean q() {
        return this.pullToRefresh;
    }

    public void setDurationToClose(int i) {
        this.durationToClose = i;
    }

    public void setDurationToCloseHeader(int i) {
        this.durationToCloseHeader = i;
    }

    public void setEnablePtr(boolean z) {
        this.enablePtr = z;
    }

    public void setEnabledNextPtrAtOnce(boolean z) {
        if (z) {
            this.flag |= 4;
        } else {
            this.flag &= -5;
        }
    }

    public void setHeaderView(View view) {
        if (view == null) {
            return;
        }
        View view2 = this.headerView;
        if (view2 != null && view2 != view) {
            removeView(view2);
        }
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new a(-1, -2));
        }
        this.headerView = view;
        addView(view);
    }

    @Deprecated
    public void setInterceptEventWhileWorking(boolean z) {
    }

    public void setKeepHeaderWhenRefresh(boolean z) {
        this.keepHeaderWhenRefresh = z;
    }

    public void setLoadingMinTime(int i) {
        this.loadingMinTime = i;
    }

    public void setOffsetToKeepHeaderWhileLoading(int i) {
        this.ptrIndicator.E(i);
    }

    public void setOffsetToRefresh(int i) {
        this.ptrIndicator.F(i);
    }

    public void setPinContent(boolean z) {
        if (z) {
            this.flag |= 8;
        } else {
            this.flag &= -9;
        }
    }

    public void setPtrHandler(a90.b bVar) {
        this.ptrHandler = bVar;
    }

    public void setPtrIndicator(b90.a aVar) {
        b90.a aVar2 = this.ptrIndicator;
        if (aVar2 != null && aVar2 != aVar) {
            aVar.a(aVar2);
        }
        this.ptrIndicator = aVar;
    }

    public void setPullToRefresh(boolean z) {
        this.pullToRefresh = z;
    }

    public void setRatioOfHeaderHeightToRefresh(float f) {
        this.ptrIndicator.G(f);
    }

    public void setRefreshCompleteHook(e eVar) {
        new Runnable() { // from class: com.disney.wdpro.support.widget.pull_to_refresh.view.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s();
            }
        };
        throw null;
    }

    public void setResistance(float f) {
        this.ptrIndicator.H(f);
    }

    protected void y() {
        if (this.ptrIndicator.o() && n()) {
            A(true);
        }
    }

    protected void z() {
        if (this.ptrIndicator.o() && n()) {
            A(true);
        }
    }

    public PtrBaseContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.headerId = 0;
        this.containerId = 0;
        this.durationToClose = DiningApiClientImpl.STATUS_CODE_OK;
        this.durationToCloseHeader = 1000;
        this.keepHeaderWhenRefresh = true;
        this.pullToRefresh = false;
        this.ptrUIHandlerHolder = a90.d.c();
        this.status = (byte) 1;
        this.disableWhenHorizontalMove = false;
        this.flag = 0;
        this.preventForHorizontal = false;
        this.loadingMinTime = 500;
        this.loadingStartTime = 0L;
        this.hasSendCancelEvent = false;
        this.enablePtr = true;
        this.ptrIndicator = new b90.a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.PtrBaseContainer, 0, 0);
        this.headerId = typedArrayObtainStyledAttributes.getResourceId(n.PtrBaseContainer_ptr_header, this.headerId);
        this.containerId = typedArrayObtainStyledAttributes.getResourceId(n.PtrBaseContainer_ptr_content, this.containerId);
        b90.a aVar = this.ptrIndicator;
        aVar.H(typedArrayObtainStyledAttributes.getFloat(n.PtrBaseContainer_ptr_resistance, aVar.j()));
        this.durationToClose = typedArrayObtainStyledAttributes.getInt(n.PtrBaseContainer_ptr_duration_to_close, this.durationToClose);
        this.durationToCloseHeader = typedArrayObtainStyledAttributes.getInt(n.PtrBaseContainer_ptr_duration_to_close_header, this.durationToCloseHeader);
        this.ptrIndicator.G(typedArrayObtainStyledAttributes.getFloat(n.PtrBaseContainer_ptr_ratio_of_header_height_to_refresh, this.ptrIndicator.i()));
        this.keepHeaderWhenRefresh = typedArrayObtainStyledAttributes.getBoolean(n.PtrBaseContainer_ptr_keep_header_when_refresh, this.keepHeaderWhenRefresh);
        this.pullToRefresh = typedArrayObtainStyledAttributes.getBoolean(n.PtrBaseContainer_ptr_pull_to_fresh, this.pullToRefresh);
        typedArrayObtainStyledAttributes.recycle();
        this.scrollChecker = new b();
        this.pagingTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }
}
