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
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.views.SlidingUpPanelLayout;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandlerHolder;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandlerHook;
import com.disney.wdpro.support.widget.pull_to_refresh.indicator.PtrIndicator;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PtrBaseContainer extends ViewGroup {
    public static final int DEFAULT_CONTAINER_ID = 0;
    public static final boolean DEFAULT_DISABLE_WHEN_HORIZONTAL_MOVE = false;
    public static final int DEFAULT_DURATION_TO_CLOSE = 200;
    public static final int DEFAULT_DURATION_TO_CLOSE_HEADER = 1000;
    public static final int DEFAULT_FLAG = 0;
    public static final boolean DEFAULT_HANDLE_SLIDE_ENABLE = false;
    public static final boolean DEFAULT_HAS_SEND_CANCEL_EVENT = false;
    public static final int DEFAULT_HEADER_ID = 0;
    public static final boolean DEFAULT_KEEP_HEADER_WHEN_REFRESH = true;
    public static final int DEFAULT_LOADING_MIN_TIME = 500;
    public static final long DEFAULT_LOADING_START_TIME = 0;
    public static final boolean DEFAULT_PREVENT_FOR_HORIZONTAL = false;
    public static final boolean DEFAULT_PULL_TO_REFRESH = false;
    private static byte FLAG_AUTO_REFRESH_AT_ONCE = 1;
    private static byte FLAG_AUTO_REFRESH_BUT_LATER = 2;
    private static byte FLAG_ENABLE_NEXT_PTR_AT_ONCE = 4;
    private static byte FLAG_PIN_CONTENT = 8;
    private static int ID = 1;
    private static byte MASK_AUTO_REFRESH = 3;
    public static final byte PTR_STATUS_COMPLETE = 4;
    public static final byte PTR_STATUS_INIT = 1;
    public static final byte PTR_STATUS_LOADING = 3;
    public static final byte PTR_STATUS_PREPARE = 2;
    protected final String LOG_TAG;
    private int containerId;
    protected View content;
    private boolean disableWhenHorizontalMove;
    private int durationToClose;
    private int durationToCloseHeader;
    private boolean enablePtr;
    private int flag;
    private boolean handleSlideEnable;
    private boolean hasSendCancelEvent;
    private int headerHeight;
    private int headerId;
    private View headerView;
    private boolean keepHeaderWhenRefresh;
    private MotionEvent lastMoveEvent;
    private int loadingMinTime;
    private long loadingStartTime;
    private int pagingTouchSlop;
    private boolean preventForHorizontal;
    private PtrHandler ptrHandler;
    private PtrIndicator ptrIndicator;
    private PtrUIHandlerHolder ptrUIHandlerHolder;
    private boolean pullToRefresh;
    private PtrUIHandlerHook refreshCompleteHook;
    private ScrollChecker scrollChecker;
    private SlidingUpPanelLayout slidingPanel;
    private byte status;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    @NBSInstrumented
    class ScrollChecker implements Runnable {
        private int lastFlingY;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private boolean running = false;
        private Scroller scroller;
        private int start;
        private int to;

        public ScrollChecker() {
            this.scroller = new Scroller(PtrBaseContainer.this.getContext());
        }

        private void finish() {
            reset();
            PtrBaseContainer.this.onPtrScrollFinish();
        }

        private void reset() {
            this.running = false;
            this.lastFlingY = 0;
            PtrBaseContainer.this.removeCallbacks(this);
        }

        public void abortIfWorking() {
            if (this.running) {
                if (!this.scroller.isFinished()) {
                    this.scroller.forceFinished(true);
                }
                PtrBaseContainer.this.onPtrScrollAbort();
                reset();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean z = !this.scroller.computeScrollOffset() || this.scroller.isFinished();
            int currY = this.scroller.getCurrY();
            int i = currY - this.lastFlingY;
            if (z) {
                finish();
            } else {
                this.lastFlingY = currY;
                PtrBaseContainer.this.movePos(i);
                PtrBaseContainer.this.post(this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void tryToScrollTo(int i, int i2) {
            if (PtrBaseContainer.this.ptrIndicator.isAlreadyHere(i)) {
                return;
            }
            int currentPosY = PtrBaseContainer.this.ptrIndicator.getCurrentPosY();
            this.start = currentPosY;
            this.to = i;
            int i3 = i - currentPosY;
            PtrBaseContainer.this.removeCallbacks(this);
            this.lastFlingY = 0;
            if (!this.scroller.isFinished()) {
                this.scroller.forceFinished(true);
            }
            this.scroller.startScroll(0, 0, 0, i3, i2);
            PtrBaseContainer.this.post(this);
            this.running = true;
        }
    }

    public PtrBaseContainer(Context context) {
        this(context, null);
    }

    public PtrBaseContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PtrBaseContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        StringBuilder sb = new StringBuilder();
        sb.append("ptr-frame-");
        int i2 = ID + 1;
        ID = i2;
        sb.append(i2);
        this.LOG_TAG = sb.toString();
        this.headerId = 0;
        this.containerId = 0;
        this.durationToClose = 200;
        this.durationToCloseHeader = 1000;
        this.keepHeaderWhenRefresh = true;
        this.pullToRefresh = false;
        this.handleSlideEnable = false;
        this.ptrUIHandlerHolder = PtrUIHandlerHolder.create();
        this.status = (byte) 1;
        this.disableWhenHorizontalMove = false;
        this.flag = 0;
        this.preventForHorizontal = false;
        this.loadingMinTime = 500;
        this.loadingStartTime = 0L;
        this.hasSendCancelEvent = false;
        this.enablePtr = true;
        this.ptrIndicator = new PtrIndicator();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PtrBaseContainer, 0, 0);
        if (typedArrayObtainStyledAttributes != null) {
            this.headerId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PtrBaseContainer_ptr_header, this.headerId);
            this.containerId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PtrBaseContainer_ptr_content, this.containerId);
            PtrIndicator ptrIndicator = this.ptrIndicator;
            ptrIndicator.setResistance(typedArrayObtainStyledAttributes.getFloat(R.styleable.PtrBaseContainer_ptr_resistance, ptrIndicator.getResistance()));
            this.durationToClose = typedArrayObtainStyledAttributes.getInt(R.styleable.PtrBaseContainer_ptr_duration_to_close, this.durationToClose);
            this.durationToCloseHeader = typedArrayObtainStyledAttributes.getInt(R.styleable.PtrBaseContainer_ptr_duration_to_close_header, this.durationToCloseHeader);
            this.ptrIndicator.setRatioOfHeaderHeightToRefresh(typedArrayObtainStyledAttributes.getFloat(R.styleable.PtrBaseContainer_ptr_ratio_of_header_height_to_refresh, this.ptrIndicator.getRatioOfHeaderToHeightRefresh()));
            this.keepHeaderWhenRefresh = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PtrBaseContainer_ptr_keep_header_when_refresh, this.keepHeaderWhenRefresh);
            this.handleSlideEnable = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PtrBaseContainer_ptr_handle_slide_enable, this.handleSlideEnable);
            this.pullToRefresh = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PtrBaseContainer_ptr_pull_to_fresh, this.pullToRefresh);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.scrollChecker = new ScrollChecker();
        this.pagingTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2;
    }

    private void clearFlag() {
        this.flag &= ~MASK_AUTO_REFRESH;
    }

    private void layoutChildren() {
        int currentPosY = this.ptrIndicator.getCurrentPosY();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        View view = this.headerView;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int i = marginLayoutParams.leftMargin + paddingLeft;
            int i2 = ((marginLayoutParams.topMargin + paddingTop) + currentPosY) - this.headerHeight;
            this.headerView.layout(i, i2, this.headerView.getMeasuredWidth() + i, this.headerView.getMeasuredHeight() + i2);
        }
        if (this.content != null) {
            if (isPinContent()) {
                currentPosY = 0;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.content.getLayoutParams();
            int i3 = paddingLeft + marginLayoutParams2.leftMargin;
            int i4 = paddingTop + marginLayoutParams2.topMargin + currentPosY;
            this.content.layout(i3, i4, this.content.getMeasuredWidth() + i3, this.content.getMeasuredHeight() + i4);
        }
    }

    private void measureContentView(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin, marginLayoutParams.height));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void movePos(float f) {
        if (f >= 0.0f || !this.ptrIndicator.isInStartPosition()) {
            int currentPosY = this.ptrIndicator.getCurrentPosY() + ((int) f);
            if (this.ptrIndicator.willOverTop(currentPosY)) {
                currentPosY = 0;
            }
            this.ptrIndicator.setCurrentPos(currentPosY);
            updatePos(currentPosY - this.ptrIndicator.getLastPosY());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyUIRefreshComplete(boolean z) {
        PtrUIHandlerHook ptrUIHandlerHook;
        if (this.ptrIndicator.hasLeftStartPosition() && !z && (ptrUIHandlerHook = this.refreshCompleteHook) != null) {
            ptrUIHandlerHook.takeOver();
            return;
        }
        if (this.ptrUIHandlerHolder.hasHandler()) {
            this.ptrUIHandlerHolder.onUIRefreshComplete(this);
        }
        this.ptrIndicator.onUIRefreshComplete();
        tryScrollBackToTopAfterComplete();
        tryToNotifyReset();
    }

    private void onRelease(boolean z) {
        tryToPerformRefresh();
        byte b = this.status;
        if (b != 3) {
            if (b == 4) {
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
            if (!this.ptrIndicator.isOverOffsetToKeepHeaderWhileLoading() || z) {
                return;
            }
            this.scrollChecker.tryToScrollTo(this.ptrIndicator.getOffsetToKeepHeaderWhileLoading(), this.durationToClose);
        }
    }

    private boolean performAutoRefreshButLater() {
        return (this.flag & MASK_AUTO_REFRESH) == FLAG_AUTO_REFRESH_BUT_LATER;
    }

    private void performRefresh() {
        this.loadingStartTime = System.currentTimeMillis();
        if (this.ptrUIHandlerHolder.hasHandler()) {
            this.ptrUIHandlerHolder.onUIRefreshBegin(this);
        }
        PtrHandler ptrHandler = this.ptrHandler;
        if (ptrHandler != null) {
            ptrHandler.onRefreshBegin(this);
        }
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
        if (this.ptrIndicator.isUnderTouch()) {
            return;
        }
        this.scrollChecker.tryToScrollTo(0, this.durationToCloseHeader);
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
        byte b = this.status;
        if ((b != 4 && b != 2) || !this.ptrIndicator.isInStartPosition()) {
            return false;
        }
        if (this.ptrUIHandlerHolder.hasHandler()) {
            this.ptrUIHandlerHolder.onUIReset(this);
        }
        this.status = (byte) 1;
        clearFlag();
        return true;
    }

    private boolean tryToPerformRefresh() {
        if (this.status != 2) {
            return false;
        }
        if ((this.ptrIndicator.isOverOffsetToKeepHeaderWhileLoading() && isAutoRefresh()) || this.ptrIndicator.isOverOffsetToRefresh()) {
            this.status = (byte) 3;
            performRefresh();
        }
        return false;
    }

    private void updatePos(int i) {
        if (i == 0) {
            return;
        }
        boolean zIsUnderTouch = this.ptrIndicator.isUnderTouch();
        if (zIsUnderTouch && !this.hasSendCancelEvent && this.ptrIndicator.hasMovedAfterPressedDown()) {
            this.hasSendCancelEvent = true;
            sendCancelEvent();
        }
        if ((this.ptrIndicator.hasJustLeftStartPosition() && this.status == 1) || (this.ptrIndicator.goDownCrossFinishPosition() && this.status == 4 && isEnabledNextPtrAtOnce())) {
            this.status = (byte) 2;
            this.ptrUIHandlerHolder.onUIRefreshPrepare(this);
        }
        if (this.ptrIndicator.hasJustBackToStartPosition()) {
            tryToNotifyReset();
            if (zIsUnderTouch) {
                sendDownEvent();
            }
        }
        if (this.status == 2) {
            if (zIsUnderTouch && !isAutoRefresh() && this.pullToRefresh && this.ptrIndicator.crossRefreshLineFromTopToBottom()) {
                tryToPerformRefresh();
            }
            if (performAutoRefreshButLater() && this.ptrIndicator.hasJustReachedHeaderHeightFromTopToBottom()) {
                tryToPerformRefresh();
            }
        }
        this.headerView.offsetTopAndBottom(i);
        if (!isPinContent()) {
            this.content.offsetTopAndBottom(i);
        }
        invalidate();
        if (this.ptrUIHandlerHolder.hasHandler()) {
            this.ptrUIHandlerHolder.onUIPositionChange(this, zIsUnderTouch, this.status, this.ptrIndicator);
        }
    }

    public void addPtrUIHandler(PtrUIHandler ptrUIHandler) {
        PtrUIHandlerHolder.addHandler(this.ptrUIHandlerHolder, ptrUIHandler);
    }

    public void autoRefresh() {
        autoRefresh(true, this.durationToCloseHeader);
    }

    public void autoRefresh(boolean z) {
        autoRefresh(z, this.durationToCloseHeader);
    }

    public void autoRefresh(boolean z, int i) {
        if (this.status != 1) {
            return;
        }
        this.flag |= z ? FLAG_AUTO_REFRESH_AT_ONCE : FLAG_AUTO_REFRESH_BUT_LATER;
        this.status = (byte) 2;
        if (this.ptrUIHandlerHolder.hasHandler()) {
            this.ptrUIHandlerHolder.onUIRefreshPrepare(this);
        }
        this.scrollChecker.tryToScrollTo(this.ptrIndicator.getOffsetToRefresh(), i);
        if (z) {
            this.status = (byte) 3;
            performRefresh();
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void disableWhenHorizontalMove(boolean z) {
        this.disableWhenHorizontalMove = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        if (r0 != 3) goto L69;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean dispatchTouchEventSupper(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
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
        return this.ptrIndicator.getOffsetToKeepHeaderWhileLoading();
    }

    public int getOffsetToRefresh() {
        return this.ptrIndicator.getOffsetToRefresh();
    }

    public float getRatioOfHeaderToHeightRefresh() {
        return this.ptrIndicator.getRatioOfHeaderToHeightRefresh();
    }

    public float getResistance() {
        return this.ptrIndicator.getResistance();
    }

    public boolean isAutoRefresh() {
        return (this.flag & MASK_AUTO_REFRESH) > 0;
    }

    public boolean isEnabledNextPtrAtOnce() {
        return (this.flag & FLAG_ENABLE_NEXT_PTR_AT_ONCE) > 0;
    }

    public boolean isKeepHeaderWhenRefresh() {
        return this.keepHeaderWhenRefresh;
    }

    public boolean isPinContent() {
        return (this.flag & FLAG_PIN_CONTENT) > 0;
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
                View childAt = getChildAt(0);
                View childAt2 = getChildAt(1);
                if (childAt instanceof PtrUIHandler) {
                    this.headerView = childAt;
                    this.content = childAt2;
                } else if (childAt2 instanceof PtrUIHandler) {
                    this.headerView = childAt2;
                    this.content = childAt;
                } else {
                    View view = this.content;
                    if (view == null && this.headerView == null) {
                        this.headerView = childAt;
                        this.content = childAt2;
                    } else {
                        View view2 = this.headerView;
                        if (view2 == null) {
                            if (view == childAt) {
                                childAt = childAt2;
                            }
                            this.headerView = childAt;
                        } else {
                            if (view2 == childAt) {
                                childAt = childAt2;
                            }
                            this.content = childAt;
                        }
                    }
                }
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
        View view3 = this.headerView;
        if (view3 != null) {
            view3.bringToFront();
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
            ptrBaseContainer.ptrIndicator.setHeaderHeight(measuredHeight);
        } else {
            ptrBaseContainer = this;
            i3 = i;
            i4 = i2;
        }
        View view2 = ptrBaseContainer.content;
        if (view2 != null) {
            ptrBaseContainer.measureContentView(view2, i3, i4);
        }
    }

    protected void onPtrScrollAbort() {
        if (this.ptrIndicator.hasLeftStartPosition() && isAutoRefresh()) {
            onRelease(true);
        }
    }

    protected void onPtrScrollFinish() {
        if (this.ptrIndicator.hasLeftStartPosition() && isAutoRefresh()) {
            onRelease(true);
        }
    }

    public final void refreshComplete() {
        PtrUIHandlerHook ptrUIHandlerHook = this.refreshCompleteHook;
        if (ptrUIHandlerHook != null) {
            ptrUIHandlerHook.reset();
        }
        int iCurrentTimeMillis = (int) (((long) this.loadingMinTime) - (System.currentTimeMillis() - this.loadingStartTime));
        if (iCurrentTimeMillis <= 0) {
            performRefreshComplete();
        } else {
            postDelayed(new Runnable() { // from class: com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    PtrBaseContainer.this.performRefreshComplete();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, iCurrentTimeMillis);
        }
    }

    public void removePtrUIHandler(PtrUIHandler ptrUIHandler) {
        this.ptrUIHandlerHolder = PtrUIHandlerHolder.removeHandler(this.ptrUIHandlerHolder, ptrUIHandler);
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
            this.flag |= FLAG_ENABLE_NEXT_PTR_AT_ONCE;
        } else {
            this.flag &= ~FLAG_ENABLE_NEXT_PTR_AT_ONCE;
        }
    }

    public void setHeaderView(View view) {
        View view2 = this.headerView;
        if (view2 != null && view != null && view2 != view) {
            removeView(view2);
        }
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new LayoutParams(-1, -2));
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
        this.ptrIndicator.setOffsetToKeepHeaderWhileLoading(i);
    }

    public void setOffsetToRefresh(int i) {
        this.ptrIndicator.setOffsetToRefresh(i);
    }

    public void setPinContent(boolean z) {
        if (z) {
            this.flag |= FLAG_PIN_CONTENT;
        } else {
            this.flag &= ~FLAG_PIN_CONTENT;
        }
    }

    public void setPtrHandler(PtrHandler ptrHandler) {
        this.ptrHandler = ptrHandler;
    }

    public void setPtrIndicator(PtrIndicator ptrIndicator) {
        PtrIndicator ptrIndicator2 = this.ptrIndicator;
        if (ptrIndicator2 != null && ptrIndicator2 != ptrIndicator) {
            ptrIndicator.convertFrom(ptrIndicator2);
        }
        this.ptrIndicator = ptrIndicator;
    }

    public void setPullToRefresh(boolean z) {
        this.pullToRefresh = z;
    }

    public void setRatioOfHeaderHeightToRefresh(float f) {
        this.ptrIndicator.setRatioOfHeaderHeightToRefresh(f);
    }

    public void setRefreshCompleteHook(PtrUIHandlerHook ptrUIHandlerHook) {
        this.refreshCompleteHook = ptrUIHandlerHook;
        ptrUIHandlerHook.setResumeAction(new Runnable() { // from class: com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PtrBaseContainer.this.notifyUIRefreshComplete(true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void setResistance(float f) {
        this.ptrIndicator.setResistance(f);
    }

    public void setSlidingPanel(SlidingUpPanelLayout slidingUpPanelLayout) {
        this.slidingPanel = slidingUpPanelLayout;
    }
}
