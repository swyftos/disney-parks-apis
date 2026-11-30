package com.disney.wdpro.support.widget.pull_to_refresh.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Scroller;
import android.widget.TextView;
import d90.e;
import h80.n;

/* JADX INFO: loaded from: classes12.dex */
public class PtrBaseContainer extends ViewGroup {
    public static final int DEFAULT_CONTAINER_ID = 0;
    public static final boolean DEFAULT_DISABLE_WHEN_HORIZONTAL_MOVE = false;
    public static final int DEFAULT_DURATION_TO_CLOSE = 200;
    public static final int DEFAULT_DURATION_TO_CLOSE_HEADER = 1000;
    public static final int DEFAULT_FLAG = 0;
    public static final boolean DEFAULT_HAS_SEND_CANCEL_EVENT = false;
    public static final int DEFAULT_HEADER_ID = 0;
    public static final boolean DEFAULT_KEEP_HEADER_WHEN_REFRESH = true;
    public static final int DEFAULT_LOADING_MIN_TIME = 500;
    public static final long DEFAULT_LOADING_START_TIME = 0;
    public static final boolean DEFAULT_PREVENT_FOR_HORIZONTAL = false;
    public static final boolean DEFAULT_PULL_TO_REFRESH = false;
    public static final int DURATION_TO_CLOSE_HEADER_WITH_DELAY = 1500;
    private static final byte FLAG_AUTO_REFRESH_AT_ONCE = 1;
    private static final byte FLAG_AUTO_REFRESH_BUT_LATER = 2;
    private static final byte FLAG_ENABLE_NEXT_PTR_AT_ONCE = 4;
    private static final byte FLAG_PIN_CONTENT = 8;
    private static final byte MASK_AUTO_REFRESH = 3;
    public static final byte PTR_STATUS_COMPLETE = 4;
    public static final byte PTR_STATUS_INIT = 1;
    public static final byte PTR_STATUS_LOADING = 3;
    public static final byte PTR_STATUS_PREPARE = 2;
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
    private d90.b ptrHandler;
    private com.disney.wdpro.support.widget.pull_to_refresh.indicator.a ptrIndicator;
    private d90.d ptrUIHandlerHolder;
    private boolean pullToRefresh;
    private e refreshCompleteHook;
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
            PtrBaseContainer.this.onPtrScrollFinish();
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
                PtrBaseContainer.this.onPtrScrollAbort();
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
            PtrBaseContainer.this.movePos(i);
            PtrBaseContainer.this.post(this);
        }
    }

    public PtrBaseContainer(Context context) {
        this(context, null);
    }

    private void clearFlag() {
        this.flag &= -4;
    }

    private boolean dispatchTouchEventDown(MotionEvent motionEvent) {
        if (!this.enablePtr) {
            return true;
        }
        this.hasSendCancelEvent = false;
        this.ptrIndicator.w(motionEvent.getX(), motionEvent.getY());
        this.scrollChecker.b();
        this.preventForHorizontal = false;
        dispatchTouchEventSupper(motionEvent);
        return true;
    }

    private boolean dispatchTouchEventMove(MotionEvent motionEvent) {
        d90.b bVar;
        if (!this.enablePtr) {
            return dispatchTouchEventSupper(motionEvent);
        }
        this.lastMoveEvent = motionEvent;
        this.ptrIndicator.v(motionEvent.getX(), motionEvent.getY());
        float fG = this.ptrIndicator.g();
        float fH = this.ptrIndicator.h();
        if (this.disableWhenHorizontalMove && !this.preventForHorizontal && Math.abs(fG) > this.pagingTouchSlop && Math.abs(fG) > Math.abs(fH)) {
            this.preventForHorizontal = true;
        }
        if (this.preventForHorizontal) {
            return dispatchTouchEventSupper(motionEvent);
        }
        boolean z = fH > 0.0f;
        boolean zO = this.ptrIndicator.o();
        if (z && (bVar = this.ptrHandler) != null && !bVar.checkCanDoRefresh(this, this.content, this.headerView)) {
            return dispatchTouchEventSupper(motionEvent);
        }
        if ((z || !zO) && !z) {
            return dispatchTouchEventSupper(motionEvent);
        }
        if (this.stickyHeaderOnScroll && this.ptrIndicator.c() >= this.headerHeight && !z) {
            return dispatchTouchEventSupper(motionEvent);
        }
        movePos(fH);
        return true;
    }

    private boolean dispatchTouchEventUp(MotionEvent motionEvent) {
        this.ptrIndicator.x();
        if (this.ptrIndicator.o()) {
            onRelease(false);
            if (this.ptrIndicator.p()) {
                sendCancelEvent();
                return true;
            }
        }
        return dispatchTouchEventSupper(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyUIRefreshComplete$1() {
        tryScrollBackToTopAfterComplete();
        tryToNotifyReset();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setRefreshCompleteHook$0() {
        notifyUIRefreshComplete(true);
    }

    private void layoutChildren() {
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
            if (isPinContent()) {
                iC = 0;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.content.getLayoutParams();
            int i3 = paddingLeft + marginLayoutParams2.leftMargin;
            int i4 = paddingTop + marginLayoutParams2.topMargin + iC;
            this.content.layout(i3, i4, this.content.getMeasuredWidth() + i3, this.content.getMeasuredHeight() + i4);
        }
    }

    private void measureContentView(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin, marginLayoutParams.height));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void movePos(float f) {
        if (f >= 0.0f || !this.ptrIndicator.r()) {
            int iC = this.ptrIndicator.c() + ((int) f);
            if (this.ptrIndicator.J(iC)) {
                iC = 0;
            }
            this.ptrIndicator.B(iC);
            updatePos(iC - this.ptrIndicator.d());
        }
    }

    private void notifyUIRefreshComplete(boolean z) {
        e eVar;
        if (this.ptrIndicator.o() && !z && (eVar = this.refreshCompleteHook) != null) {
            eVar.d();
            return;
        }
        if (this.ptrUIHandlerHolder.e()) {
            this.ptrUIHandlerHolder.onUIRefreshComplete(this);
        }
        int i = this.shouldDelayClose ? DURATION_TO_CLOSE_HEADER_WITH_DELAY : 0;
        this.ptrIndicator.y();
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.widget.pull_to_refresh.view.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$notifyUIRefreshComplete$1();
            }
        }, i);
    }

    private void onFinishInflateNotSpecified(View view, View view2) {
        View view3 = this.content;
        if ((view3 == null && this.headerView == null) || (view instanceof d90.c)) {
            this.headerView = view;
            this.content = view2;
            return;
        }
        if (view2 instanceof d90.c) {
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

    private void onRelease(boolean z) {
        tryToPerformRefresh();
        byte b2 = this.status;
        if (b2 != 3) {
            if (b2 == 4) {
                notifyUIRefreshComplete(false);
                return;
            } else {
                tryScrollBackToTopAbortRefresh();
                return;
            }
        }
        if (!this.keepHeaderWhenRefresh) {
            tryScrollBackToTopWhileLoading();
        } else {
            if (!this.ptrIndicator.s() || z) {
                return;
            }
            this.scrollChecker.e(this.ptrIndicator.e(), this.durationToClose);
        }
    }

    private boolean performAutoRefreshButLater() {
        return (this.flag & 3) == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performRefreshComplete() {
        this.status = (byte) 4;
        if (this.scrollChecker.running && isAutoRefresh()) {
            return;
        }
        notifyUIRefreshComplete(false);
    }

    private void sendCancelEvent() {
        MotionEvent motionEvent = this.lastMoveEvent;
        if (motionEvent == null) {
            return;
        }
        dispatchTouchEventSupper(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime() + ((long) ViewConfiguration.getLongPressTimeout()), 3, motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState()));
    }

    private void sendDownEvent() {
        MotionEvent motionEvent = this.lastMoveEvent;
        dispatchTouchEventSupper(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), 0, motionEvent.getX(), motionEvent.getY(), motionEvent.getMetaState()));
    }

    private void tryScrollBackToTop() {
        if (this.ptrIndicator.u()) {
            return;
        }
        this.scrollChecker.e(0, this.durationToCloseHeader);
    }

    private void tryScrollBackToTopAbortRefresh() {
        tryScrollBackToTop();
    }

    private void tryScrollBackToTopAfterComplete() {
        tryScrollBackToTop();
    }

    private void tryScrollBackToTopWhileLoading() {
        tryScrollBackToTop();
    }

    private boolean tryToNotifyReset() {
        byte b2 = this.status;
        if ((b2 != 4 && b2 != 2) || !this.ptrIndicator.r()) {
            return false;
        }
        if (this.ptrUIHandlerHolder.e()) {
            this.ptrUIHandlerHolder.onUIReset(this);
        }
        d90.b bVar = this.ptrHandler;
        if (bVar != null) {
            bVar.onRefreshFinish();
        }
        this.status = (byte) 1;
        clearFlag();
        return true;
    }

    private void tryToPerformRefresh() {
        if (this.status != 2) {
            return;
        }
        if ((this.ptrIndicator.s() && isAutoRefresh()) || this.ptrIndicator.t()) {
            this.status = (byte) 3;
            performRefresh(true);
        }
    }

    private void updatePos(int i) {
        if (i == 0) {
            return;
        }
        boolean zU = this.ptrIndicator.u();
        if (zU && !this.hasSendCancelEvent && this.ptrIndicator.p()) {
            this.hasSendCancelEvent = true;
            sendCancelEvent();
        }
        if ((this.ptrIndicator.m() && this.status == 1) || (this.ptrIndicator.k() && this.status == 4 && isEnabledNextPtrAtOnce())) {
            this.status = (byte) 2;
            this.ptrUIHandlerHolder.onUIRefreshPrepare(this);
        }
        if (this.ptrIndicator.l()) {
            updatePosBackToInitPosition(zU);
        }
        if (this.status == 2) {
            updatePosPullToRefresh(zU);
        }
        this.headerView.offsetTopAndBottom(i);
        if (!isPinContent()) {
            this.content.offsetTopAndBottom(i);
        }
        invalidate();
        if (this.ptrUIHandlerHolder.e()) {
            this.ptrUIHandlerHolder.onUIPositionChange(this, zU, this.status, this.ptrIndicator);
        }
    }

    private void updatePosBackToInitPosition(boolean z) {
        tryToNotifyReset();
        if (z) {
            sendDownEvent();
        }
    }

    private void updatePosPullToRefresh(boolean z) {
        if (z && !isAutoRefresh() && this.pullToRefresh && this.ptrIndicator.b()) {
            tryToPerformRefresh();
        }
        if (performAutoRefreshButLater() && this.ptrIndicator.n()) {
            tryToPerformRefresh();
        }
    }

    public void addPtrUIHandler(d90.c cVar) {
        d90.d.a(this.ptrUIHandlerHolder, cVar);
    }

    public void autoRefresh(boolean z) {
        autoRefresh(true, this.durationToCloseHeader, z);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public void disableWhenHorizontalMove(boolean z) {
        this.disableWhenHorizontalMove = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || this.content == null || this.headerView == null) {
            return dispatchTouchEventSupper(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            return dispatchTouchEventDown(motionEvent);
        }
        if (action != 1) {
            if (action == 2) {
                return dispatchTouchEventMove(motionEvent);
            }
            if (action != 3) {
                return dispatchTouchEventSupper(motionEvent);
            }
        }
        return dispatchTouchEventUp(motionEvent);
    }

    public boolean dispatchTouchEventSupper(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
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

    public boolean isAutoRefresh() {
        return (this.flag & 3) > 0;
    }

    public boolean isEnabledNextPtrAtOnce() {
        return (this.flag & 4) > 0;
    }

    public boolean isKeepHeaderWhenRefresh() {
        return this.keepHeaderWhenRefresh;
    }

    public boolean isPinContent() {
        return (this.flag & 8) > 0;
    }

    public boolean isPullToRefresh() {
        return this.pullToRefresh;
    }

    public boolean isRefreshing() {
        return this.status == 3;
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
                onFinishInflateNotSpecified(getChildAt(0), getChildAt(1));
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
        layoutChildren();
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
            ptrBaseContainer.measureContentView(view2, i3, i4);
        }
        if (ptrBaseContainer.pendingCallToShowLoadingHeader) {
            ptrBaseContainer.showLoadingHeader();
        }
    }

    protected void onPtrScrollAbort() {
        if (this.ptrIndicator.o() && isAutoRefresh()) {
            onRelease(true);
        }
    }

    protected void onPtrScrollFinish() {
        if (this.ptrIndicator.o() && isAutoRefresh()) {
            onRelease(true);
        }
    }

    public void performRefresh(boolean z) {
        this.loadingStartTime = System.currentTimeMillis();
        if (z) {
            if (this.ptrUIHandlerHolder.e()) {
                this.ptrUIHandlerHolder.onUIRefreshBegin(this);
            }
            d90.b bVar = this.ptrHandler;
            if (bVar != null) {
                bVar.onRefreshBegin(this);
            }
        }
    }

    public final void refreshComplete() {
        e eVar = this.refreshCompleteHook;
        if (eVar != null) {
            eVar.a();
        }
        int iCurrentTimeMillis = (int) (((long) this.loadingMinTime) - (System.currentTimeMillis() - this.loadingStartTime));
        if (iCurrentTimeMillis <= 0) {
            performRefreshComplete();
        } else {
            postDelayed(new Runnable() { // from class: com.disney.wdpro.support.widget.pull_to_refresh.view.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.performRefreshComplete();
                }
            }, iCurrentTimeMillis);
        }
    }

    public void removePtrUIHandler(d90.c cVar) {
        this.ptrUIHandlerHolder = d90.d.f(this.ptrUIHandlerHolder, cVar);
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

    public void setPtrHandler(d90.b bVar) {
        this.ptrHandler = bVar;
    }

    public void setPtrIndicator(com.disney.wdpro.support.widget.pull_to_refresh.indicator.a aVar) {
        com.disney.wdpro.support.widget.pull_to_refresh.indicator.a aVar2 = this.ptrIndicator;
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
        this.refreshCompleteHook = eVar;
        eVar.c(new Runnable() { // from class: com.disney.wdpro.support.widget.pull_to_refresh.view.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setRefreshCompleteHook$0();
            }
        });
    }

    public void setResistance(float f) {
        this.ptrIndicator.H(f);
    }

    public void showLoadingHeader() {
        this.shouldDelayClose = true;
        this.stickyHeaderOnScroll = true;
        if (this.headerHeight <= 0) {
            this.pendingCallToShowLoadingHeader = true;
        } else {
            autoRefresh(false);
            this.pendingCallToShowLoadingHeader = false;
        }
    }

    public PtrBaseContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void autoRefresh(boolean z, boolean z2) {
        autoRefresh(z, this.durationToCloseHeader, z2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public PtrBaseContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.headerId = 0;
        this.containerId = 0;
        this.durationToClose = DEFAULT_DURATION_TO_CLOSE;
        this.durationToCloseHeader = 1000;
        this.keepHeaderWhenRefresh = true;
        this.pullToRefresh = false;
        this.ptrUIHandlerHolder = d90.d.c();
        this.status = (byte) 1;
        this.disableWhenHorizontalMove = false;
        this.flag = 0;
        this.preventForHorizontal = false;
        this.loadingMinTime = 500;
        this.loadingStartTime = 0L;
        this.hasSendCancelEvent = false;
        this.enablePtr = true;
        this.ptrIndicator = new com.disney.wdpro.support.widget.pull_to_refresh.indicator.a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.PtrBaseContainer, 0, 0);
        this.headerId = typedArrayObtainStyledAttributes.getResourceId(n.PtrBaseContainer_ptr_header, this.headerId);
        this.containerId = typedArrayObtainStyledAttributes.getResourceId(n.PtrBaseContainer_ptr_content, this.containerId);
        com.disney.wdpro.support.widget.pull_to_refresh.indicator.a aVar = this.ptrIndicator;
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

    public void autoRefresh(boolean z, int i, boolean z2) {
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
            performRefresh(z2);
        }
    }
}
