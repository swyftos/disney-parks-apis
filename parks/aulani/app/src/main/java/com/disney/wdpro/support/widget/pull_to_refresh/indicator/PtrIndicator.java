package com.disney.wdpro.support.widget.pull_to_refresh.indicator;

import android.graphics.PointF;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class PtrIndicator {
    public static final int DEFAULT_CURRENT_POSITION = 0;
    public static final boolean DEFAULT_IS_UNDER_TOUCH = false;
    public static final int DEFAULT_LAST_POSITION = 0;
    public static final int DEFAULT_OFFSET_TO_KEEP_HEADER_WHILE_LOADING = -1;
    public static final int DEFAULT_OFFSET_TO_REFRESH = 0;
    public static final int DEFAULT_PRESSED_POSITION = 0;
    public static final float DEFAULT_RATIO_OF_HEADER_HEIGHT_TO_REFRESH = 1.2f;
    public static final int DEFAULT_REFRESH_COMPLETE_Y = 0;
    public static final float DEFAULT_RESISTANCE = 1.7f;
    public static final int DEFAULT_START_POSITION = 0;
    public static final int POS_START = 0;
    private int headerHeight;
    private float offsetX;
    private float offsetY;
    protected int offsetToRefresh = 0;
    private final PointF pointLastMove = new PointF();
    private int currentPos = 0;
    private int lastPos = 0;
    private int pressedPos = 0;
    private float ratioOfHeaderHeightToRefresh = 1.2f;
    private float resistance = 1.7f;
    private boolean underTouch = false;
    private int offsetToKeepHeaderWhileLoading = -1;
    private int refreshCompleteY = 0;

    protected void onUpdatePos(int current, int last) {
    }

    public boolean willOverTop(int to) {
        return to < 0;
    }

    public boolean isUnderTouch() {
        return this.underTouch;
    }

    public float getResistance() {
        return this.resistance;
    }

    public void setResistance(float resistance) {
        this.resistance = resistance;
    }

    public void onRelease() {
        this.underTouch = false;
    }

    public void onUIRefreshComplete() {
        this.refreshCompleteY = this.currentPos;
    }

    public boolean goDownCrossFinishPosition() {
        return this.currentPos >= this.refreshCompleteY;
    }

    protected void processOnMove(float offsetX, float offsetY) {
        setOffset(offsetX, offsetY / this.resistance);
    }

    public void setRatioOfHeaderHeightToRefresh(float ratio) {
        this.ratioOfHeaderHeightToRefresh = ratio;
        this.offsetToRefresh = (int) (this.headerHeight * ratio);
    }

    public float getRatioOfHeaderToHeightRefresh() {
        return this.ratioOfHeaderHeightToRefresh;
    }

    public int getOffsetToRefresh() {
        return this.offsetToRefresh;
    }

    public void setOffsetToRefresh(int offset) {
        this.ratioOfHeaderHeightToRefresh = (this.headerHeight * 1.0f) / offset;
        this.offsetToRefresh = offset;
    }

    public void onPressDown(float x, float y) {
        this.underTouch = true;
        this.pressedPos = this.currentPos;
        this.pointLastMove.set(x, y);
    }

    public final void onMove(float x, float y) {
        processOnMove(x - this.pointLastMove.x, y - this.pointLastMove.y);
        this.pointLastMove.set(x, y);
    }

    protected void setOffset(float x, float y) {
        this.offsetX = x;
        this.offsetY = y;
    }

    public float getOffsetX() {
        return this.offsetX;
    }

    public float getOffsetY() {
        return this.offsetY;
    }

    public int getLastPosY() {
        return this.lastPos;
    }

    public int getCurrentPosY() {
        return this.currentPos;
    }

    public final void setCurrentPos(int current) {
        int i = this.currentPos;
        this.lastPos = i;
        this.currentPos = current;
        onUpdatePos(current, i);
    }

    public int getHeaderHeight() {
        return this.headerHeight;
    }

    public void setHeaderHeight(int height) {
        this.headerHeight = height;
        updateHeight();
    }

    protected void updateHeight() {
        this.offsetToRefresh = (int) (this.ratioOfHeaderHeightToRefresh * this.headerHeight);
    }

    public void convertFrom(PtrIndicator ptrSlider) {
        this.currentPos = ptrSlider.currentPos;
        this.lastPos = ptrSlider.lastPos;
        this.headerHeight = ptrSlider.headerHeight;
    }

    public boolean hasLeftStartPosition() {
        return this.currentPos > 0;
    }

    public boolean hasJustLeftStartPosition() {
        return this.lastPos == 0 && hasLeftStartPosition();
    }

    public boolean hasJustBackToStartPosition() {
        return this.lastPos != 0 && isInStartPosition();
    }

    public boolean isOverOffsetToRefresh() {
        return this.currentPos >= getOffsetToRefresh();
    }

    public boolean hasMovedAfterPressedDown() {
        return this.currentPos != this.pressedPos;
    }

    public boolean isInStartPosition() {
        return this.currentPos == 0;
    }

    public boolean crossRefreshLineFromTopToBottom() {
        return this.lastPos < getOffsetToRefresh() && this.currentPos >= getOffsetToRefresh();
    }

    public boolean hasJustReachedHeaderHeightFromTopToBottom() {
        int i = this.lastPos;
        int i2 = this.headerHeight;
        return i < i2 && this.currentPos >= i2;
    }

    public boolean isOverOffsetToKeepHeaderWhileLoading() {
        return this.currentPos > getOffsetToKeepHeaderWhileLoading();
    }

    public void setOffsetToKeepHeaderWhileLoading(int offset) {
        this.offsetToKeepHeaderWhileLoading = offset;
    }

    public int getOffsetToKeepHeaderWhileLoading() {
        int i = this.offsetToKeepHeaderWhileLoading;
        return i >= 0 ? i : this.headerHeight;
    }

    public boolean isAlreadyHere(int to) {
        return this.currentPos == to;
    }

    public float getLastPercent() {
        int i = this.headerHeight;
        if (i == 0) {
            return 0.0f;
        }
        return (this.lastPos * 1.0f) / i;
    }

    public float getCurrentPercent() {
        int i = this.headerHeight;
        if (i == 0) {
            return 0.0f;
        }
        return (this.currentPos * 1.0f) / i;
    }
}
