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
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandler;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandlerHolder;
import com.disney.wdpro.support.widget.pull_to_refresh.handler.PtrUIHandlerHook;
import com.disney.wdpro.support.widget.pull_to_refresh.indicator.PtrIndicator;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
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
    private PtrHandler ptrHandler;
    private PtrIndicator ptrIndicator;
    private PtrUIHandlerHolder ptrUIHandlerHolder;
    private boolean pullToRefresh;
    private PtrUIHandlerHook refreshCompleteHook;
    private final ScrollChecker scrollChecker;
    private boolean shouldDelayClose;
    private byte status;
    private boolean stickyHeaderOnScroll;

    @Deprecated
    public void setInterceptEventWhileWorking(boolean yes) {
    }

    public PtrBaseContainer(Context context) {
        this(context, null);
    }

    public PtrBaseContainer(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PtrBaseContainer(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.headerId = 0;
        this.containerId = 0;
        this.durationToClose = 200;
        this.durationToCloseHeader = 1000;
        this.keepHeaderWhenRefresh = true;
        this.pullToRefresh = false;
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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.PtrBaseContainer, 0, 0);
        this.headerId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PtrBaseContainer_ptr_header, this.headerId);
        this.containerId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.PtrBaseContainer_ptr_content, this.containerId);
        this.ptrIndicator.setResistance(typedArrayObtainStyledAttributes.getFloat(R.styleable.PtrBaseContainer_ptr_resistance, this.ptrIndicator.getResistance()));
        this.durationToClose = typedArrayObtainStyledAttributes.getInt(R.styleable.PtrBaseContainer_ptr_duration_to_close, this.durationToClose);
        this.durationToCloseHeader = typedArrayObtainStyledAttributes.getInt(R.styleable.PtrBaseContainer_ptr_duration_to_close_header, this.durationToCloseHeader);
        this.ptrIndicator.setRatioOfHeaderHeightToRefresh(typedArrayObtainStyledAttributes.getFloat(R.styleable.PtrBaseContainer_ptr_ratio_of_header_height_to_refresh, this.ptrIndicator.getRatioOfHeaderToHeightRefresh()));
        this.keepHeaderWhenRefresh = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PtrBaseContainer_ptr_keep_header_when_refresh, this.keepHeaderWhenRefresh);
        this.pullToRefresh = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PtrBaseContainer_ptr_pull_to_fresh, this.pullToRefresh);
        typedArrayObtainStyledAttributes.recycle();
        this.scrollChecker = new ScrollChecker();
        this.pagingTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop() * 2;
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

    private void onFinishInflateNotSpecified(View child1, View child2) {
        View view = this.content;
        if ((view == null && this.headerView == null) || (child1 instanceof PtrUIHandler)) {
            this.headerView = child1;
            this.content = child2;
            return;
        }
        if (child2 instanceof PtrUIHandler) {
            this.headerView = child2;
            this.content = child1;
            return;
        }
        View view2 = this.headerView;
        if (view2 == null) {
            if (view == child1) {
                child1 = child2;
            }
            this.headerView = child1;
        } else {
            if (view2 == child1) {
                child1 = child2;
            }
            this.content = child1;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        PtrBaseContainer ptrBaseContainer;
        int i;
        int i2;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        View view = this.headerView;
        if (view != null) {
            ptrBaseContainer = this;
            i = widthMeasureSpec;
            i2 = heightMeasureSpec;
            ptrBaseContainer.measureChildWithMargins(view, i, 0, i2, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ptrBaseContainer.headerView.getLayoutParams();
            int measuredHeight = ptrBaseContainer.headerView.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            ptrBaseContainer.headerHeight = measuredHeight;
            ptrBaseContainer.ptrIndicator.setHeaderHeight(measuredHeight);
        } else {
            ptrBaseContainer = this;
            i = widthMeasureSpec;
            i2 = heightMeasureSpec;
        }
        View view2 = ptrBaseContainer.content;
        if (view2 != null) {
            ptrBaseContainer.measureContentView(view2, i, i2);
        }
        if (ptrBaseContainer.pendingCallToShowLoadingHeader) {
            ptrBaseContainer.showLoadingHeader();
        }
    }

    private void measureContentView(View child, int parentWidthMeasureSpec, int parentHeightMeasureSpec) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) child.getLayoutParams();
        child.measure(getChildMeasureSpec(parentWidthMeasureSpec, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, marginLayoutParams.width), getChildMeasureSpec(parentHeightMeasureSpec, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin, marginLayoutParams.height));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean flag, int i, int j, int k, int l) {
        layoutChildren();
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

    public boolean dispatchTouchEventSupper(MotionEvent e) {
        return super.dispatchTouchEvent(e);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent e) {
        if (!isEnabled() || this.content == null || this.headerView == null) {
            return dispatchTouchEventSupper(e);
        }
        int action = e.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    return dispatchTouchEventMove(e);
                }
                if (action != 3) {
                    return dispatchTouchEventSupper(e);
                }
            }
            return dispatchTouchEventUp(e);
        }
        return dispatchTouchEventDown(e);
    }

    private boolean dispatchTouchEventUp(MotionEvent e) {
        this.ptrIndicator.onRelease();
        if (this.ptrIndicator.hasLeftStartPosition()) {
            onRelease(false);
            if (this.ptrIndicator.hasMovedAfterPressedDown()) {
                sendCancelEvent();
                return true;
            }
        }
        return dispatchTouchEventSupper(e);
    }

    private boolean dispatchTouchEventDown(MotionEvent e) {
        if (!this.enablePtr) {
            return true;
        }
        this.hasSendCancelEvent = false;
        this.ptrIndicator.onPressDown(e.getX(), e.getY());
        this.scrollChecker.abortIfWorking();
        this.preventForHorizontal = false;
        dispatchTouchEventSupper(e);
        return true;
    }

    private boolean dispatchTouchEventMove(MotionEvent e) {
        PtrHandler ptrHandler;
        if (!this.enablePtr) {
            return dispatchTouchEventSupper(e);
        }
        this.lastMoveEvent = e;
        this.ptrIndicator.onMove(e.getX(), e.getY());
        float offsetX = this.ptrIndicator.getOffsetX();
        float offsetY = this.ptrIndicator.getOffsetY();
        if (this.disableWhenHorizontalMove && !this.preventForHorizontal && Math.abs(offsetX) > this.pagingTouchSlop && Math.abs(offsetX) > Math.abs(offsetY)) {
            this.preventForHorizontal = true;
        }
        if (this.preventForHorizontal) {
            return dispatchTouchEventSupper(e);
        }
        boolean z = offsetY > 0.0f;
        boolean zHasLeftStartPosition = this.ptrIndicator.hasLeftStartPosition();
        if (z && (ptrHandler = this.ptrHandler) != null && !ptrHandler.checkCanDoRefresh(this, this.content, this.headerView)) {
            return dispatchTouchEventSupper(e);
        }
        if ((!z && zHasLeftStartPosition) || z) {
            if (this.stickyHeaderOnScroll && this.ptrIndicator.getCurrentPosY() >= this.headerHeight && !z) {
                return dispatchTouchEventSupper(e);
            }
            movePos(offsetY);
            return true;
        }
        return dispatchTouchEventSupper(e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void movePos(float deltaY) {
        if (deltaY >= 0.0f || !this.ptrIndicator.isInStartPosition()) {
            int currentPosY = this.ptrIndicator.getCurrentPosY() + ((int) deltaY);
            if (this.ptrIndicator.willOverTop(currentPosY)) {
                currentPosY = 0;
            }
            this.ptrIndicator.setCurrentPos(currentPosY);
            updatePos(currentPosY - this.ptrIndicator.getLastPosY());
        }
    }

    private void updatePos(int change) {
        if (change == 0) {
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
            updatePosBackToInitPosition(zIsUnderTouch);
        }
        if (this.status == 2) {
            updatePosPullToRefresh(zIsUnderTouch);
        }
        this.headerView.offsetTopAndBottom(change);
        if (!isPinContent()) {
            this.content.offsetTopAndBottom(change);
        }
        invalidate();
        if (this.ptrUIHandlerHolder.hasHandler()) {
            this.ptrUIHandlerHolder.onUIPositionChange(this, zIsUnderTouch, this.status, this.ptrIndicator);
        }
    }

    private void updatePosBackToInitPosition(boolean isUnderTouch) {
        tryToNotifyReset();
        if (isUnderTouch) {
            sendDownEvent();
        }
    }

    private void updatePosPullToRefresh(boolean isUnderTouch) {
        if (isUnderTouch && !isAutoRefresh() && this.pullToRefresh && this.ptrIndicator.crossRefreshLineFromTopToBottom()) {
            tryToPerformRefresh();
        }
        if (performAutoRefreshButLater() && this.ptrIndicator.hasJustReachedHeaderHeightFromTopToBottom()) {
            tryToPerformRefresh();
        }
    }

    public int getHeaderHeight() {
        return this.headerHeight;
    }

    private void onRelease(boolean stayForLoading) {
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
        if (this.keepHeaderWhenRefresh) {
            if (!this.ptrIndicator.isOverOffsetToKeepHeaderWhileLoading() || stayForLoading) {
                return;
            }
            this.scrollChecker.tryToScrollTo(this.ptrIndicator.getOffsetToKeepHeaderWhileLoading(), this.durationToClose);
            return;
        }
        tryScrollBackToTopWhileLoading();
    }

    public void setRefreshCompleteHook(PtrUIHandlerHook hook) {
        this.refreshCompleteHook = hook;
        hook.setResumeAction(new Runnable() { // from class: com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m177x83e70077();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setRefreshCompleteHook$0$com-disney-wdpro-support-widget-pull_to_refresh-view-PtrBaseContainer, reason: not valid java name */
    /* synthetic */ void m177x83e70077() {
        notifyUIRefreshComplete(true);
    }

    private void tryScrollBackToTop() {
        if (this.ptrIndicator.isUnderTouch()) {
            return;
        }
        this.scrollChecker.tryToScrollTo(0, this.durationToCloseHeader);
    }

    private void tryScrollBackToTopWhileLoading() {
        tryScrollBackToTop();
    }

    private void tryScrollBackToTopAfterComplete() {
        tryScrollBackToTop();
    }

    private void tryScrollBackToTopAbortRefresh() {
        tryScrollBackToTop();
    }

    private void tryToPerformRefresh() {
        if (this.status != 2) {
            return;
        }
        if ((this.ptrIndicator.isOverOffsetToKeepHeaderWhileLoading() && isAutoRefresh()) || this.ptrIndicator.isOverOffsetToRefresh()) {
            this.status = (byte) 3;
            performRefresh(true);
        }
    }

    public void performRefresh(boolean notifyHandlers) {
        this.loadingStartTime = System.currentTimeMillis();
        if (notifyHandlers) {
            if (this.ptrUIHandlerHolder.hasHandler()) {
                this.ptrUIHandlerHolder.onUIRefreshBegin(this);
            }
            PtrHandler ptrHandler = this.ptrHandler;
            if (ptrHandler != null) {
                ptrHandler.onRefreshBegin(this);
            }
        }
    }

    private boolean tryToNotifyReset() {
        byte b = this.status;
        if ((b != 4 && b != 2) || !this.ptrIndicator.isInStartPosition()) {
            return false;
        }
        if (this.ptrUIHandlerHolder.hasHandler()) {
            this.ptrUIHandlerHolder.onUIReset(this);
        }
        PtrHandler ptrHandler = this.ptrHandler;
        if (ptrHandler != null) {
            ptrHandler.onRefreshFinish();
        }
        this.status = (byte) 1;
        clearFlag();
        return true;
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

    public boolean isRefreshing() {
        return this.status == 3;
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
            postDelayed(new Runnable() { // from class: com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.performRefreshComplete();
                }
            }, iCurrentTimeMillis);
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

    private void notifyUIRefreshComplete(boolean ignoreHook) {
        PtrUIHandlerHook ptrUIHandlerHook;
        if (this.ptrIndicator.hasLeftStartPosition() && !ignoreHook && (ptrUIHandlerHook = this.refreshCompleteHook) != null) {
            ptrUIHandlerHook.takeOver();
            return;
        }
        if (this.ptrUIHandlerHolder.hasHandler()) {
            this.ptrUIHandlerHolder.onUIRefreshComplete(this);
        }
        int i = this.shouldDelayClose ? 1500 : 0;
        this.ptrIndicator.onUIRefreshComplete();
        postDelayed(new Runnable() { // from class: com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m176xf87ab380();
            }
        }, i);
    }

    /* JADX INFO: renamed from: lambda$notifyUIRefreshComplete$1$com-disney-wdpro-support-widget-pull_to_refresh-view-PtrBaseContainer, reason: not valid java name */
    /* synthetic */ void m176xf87ab380() {
        tryScrollBackToTopAfterComplete();
        tryToNotifyReset();
    }

    public void autoRefresh(boolean notifyHandlers) {
        autoRefresh(true, this.durationToCloseHeader, notifyHandlers);
    }

    public void autoRefresh(boolean atOnce, boolean notifyHandlers) {
        autoRefresh(atOnce, this.durationToCloseHeader, notifyHandlers);
    }

    private void clearFlag() {
        this.flag &= -4;
    }

    public void autoRefresh(boolean atOnce, int duration, boolean notifyHandlers) {
        if (this.status != 1) {
            return;
        }
        this.flag |= atOnce ? 1 : 2;
        this.status = (byte) 2;
        if (this.ptrUIHandlerHolder.hasHandler()) {
            this.ptrUIHandlerHolder.onUIRefreshPrepare(this);
        }
        this.scrollChecker.tryToScrollTo(this.ptrIndicator.getOffsetToRefresh(), duration);
        if (atOnce) {
            this.status = (byte) 3;
            performRefresh(notifyHandlers);
        }
    }

    public boolean isAutoRefresh() {
        return (this.flag & 3) > 0;
    }

    private boolean performAutoRefreshButLater() {
        return (this.flag & 3) == 2;
    }

    public void setEnabledNextPtrAtOnce(boolean enable) {
        if (enable) {
            this.flag |= 4;
        } else {
            this.flag &= -5;
        }
    }

    public boolean isEnabledNextPtrAtOnce() {
        return (this.flag & 4) > 0;
    }

    public void setPinContent(boolean pinContent) {
        if (pinContent) {
            this.flag |= 8;
        } else {
            this.flag &= -9;
        }
    }

    public boolean isPinContent() {
        return (this.flag & 8) > 0;
    }

    public void disableWhenHorizontalMove(boolean disable) {
        this.disableWhenHorizontalMove = disable;
    }

    public void setLoadingMinTime(int time) {
        this.loadingMinTime = time;
    }

    public View getContentView() {
        return this.content;
    }

    public void setPtrHandler(PtrHandler ptrHandler) {
        this.ptrHandler = ptrHandler;
    }

    public void addPtrUIHandler(PtrUIHandler ptrUIHandler) {
        PtrUIHandlerHolder.addHandler(this.ptrUIHandlerHolder, ptrUIHandler);
    }

    public void removePtrUIHandler(PtrUIHandler ptrUIHandler) {
        this.ptrUIHandlerHolder = PtrUIHandlerHolder.removeHandler(this.ptrUIHandlerHolder, ptrUIHandler);
    }

    public void setPtrIndicator(PtrIndicator slider) {
        PtrIndicator ptrIndicator = this.ptrIndicator;
        if (ptrIndicator != null && ptrIndicator != slider) {
            slider.convertFrom(ptrIndicator);
        }
        this.ptrIndicator = slider;
    }

    public float getResistance() {
        return this.ptrIndicator.getResistance();
    }

    public void setResistance(float resistance) {
        this.ptrIndicator.setResistance(resistance);
    }

    public float getDurationToClose() {
        return this.durationToClose;
    }

    public void setDurationToClose(int duration) {
        this.durationToClose = duration;
    }

    public long getDurationToCloseHeader() {
        return this.durationToCloseHeader;
    }

    public void setDurationToCloseHeader(int duration) {
        this.durationToCloseHeader = duration;
    }

    public void setRatioOfHeaderHeightToRefresh(float ratio) {
        this.ptrIndicator.setRatioOfHeaderHeightToRefresh(ratio);
    }

    public int getOffsetToRefresh() {
        return this.ptrIndicator.getOffsetToRefresh();
    }

    public void setOffsetToRefresh(int offset) {
        this.ptrIndicator.setOffsetToRefresh(offset);
    }

    public float getRatioOfHeaderToHeightRefresh() {
        return this.ptrIndicator.getRatioOfHeaderToHeightRefresh();
    }

    public void setOffsetToKeepHeaderWhileLoading(int offset) {
        this.ptrIndicator.setOffsetToKeepHeaderWhileLoading(offset);
    }

    public int getOffsetToKeepHeaderWhileLoading() {
        return this.ptrIndicator.getOffsetToKeepHeaderWhileLoading();
    }

    public boolean isKeepHeaderWhenRefresh() {
        return this.keepHeaderWhenRefresh;
    }

    public void setKeepHeaderWhenRefresh(boolean keepOrNot) {
        this.keepHeaderWhenRefresh = keepOrNot;
    }

    public boolean isPullToRefresh() {
        return this.pullToRefresh;
    }

    public void setPullToRefresh(boolean pullToRefresh) {
        this.pullToRefresh = pullToRefresh;
    }

    public View getHeaderView() {
        return this.headerView;
    }

    public void setHeaderView(View header) {
        if (header == null) {
            return;
        }
        View view = this.headerView;
        if (view != null && view != header) {
            removeView(view);
        }
        if (header.getLayoutParams() == null) {
            header.setLayoutParams(new LayoutParams(-1, -2));
        }
        this.headerView = header;
        addView(header);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams p) {
        return p instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p) {
        return new LayoutParams(p);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attrs) {
        return new LayoutParams(getContext(), attrs);
    }

    public void setEnablePtr(boolean enablePtr) {
        this.enablePtr = enablePtr;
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

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context c, AttributeSet attrs) {
            super(c, attrs);
        }

        public LayoutParams(int width, int height) {
            super(width, height);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams source) {
            super(source);
        }

        public LayoutParams(ViewGroup.LayoutParams source) {
            super(source);
        }
    }

    class ScrollChecker implements Runnable {
        private int lastFlingY;
        private boolean running = false;
        private final Scroller scroller;

        public ScrollChecker() {
            this.scroller = new Scroller(PtrBaseContainer.this.getContext());
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z = !this.scroller.computeScrollOffset() || this.scroller.isFinished();
            int currY = this.scroller.getCurrY();
            int i = currY - this.lastFlingY;
            if (!z) {
                this.lastFlingY = currY;
                PtrBaseContainer.this.movePos(i);
                PtrBaseContainer.this.post(this);
                return;
            }
            finish();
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

        public void tryToScrollTo(int to, int duration) {
            if (PtrBaseContainer.this.ptrIndicator.isAlreadyHere(to)) {
                return;
            }
            int currentPosY = to - PtrBaseContainer.this.ptrIndicator.getCurrentPosY();
            PtrBaseContainer.this.removeCallbacks(this);
            this.lastFlingY = 0;
            if (!this.scroller.isFinished()) {
                this.scroller.forceFinished(true);
            }
            this.scroller.startScroll(0, 0, 0, currentPosY, duration);
            PtrBaseContainer.this.post(this);
            this.running = true;
        }
    }

    public void showLoadingHeader() {
        this.shouldDelayClose = true;
        this.stickyHeaderOnScroll = true;
        if (this.headerHeight > 0) {
            autoRefresh(false);
            this.pendingCallToShowLoadingHeader = false;
        } else {
            this.pendingCallToShowLoadingHeader = true;
        }
    }
}
