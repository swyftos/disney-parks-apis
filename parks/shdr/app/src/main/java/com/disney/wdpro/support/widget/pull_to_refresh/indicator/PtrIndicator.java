package com.disney.wdpro.support.widget.pull_to_refresh.indicator;

import android.graphics.PointF;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class PtrIndicator {
    public static final int DEFAULT_CURRENT_POSITION = 0;
    public static final boolean DEFAULT_IS_UNDER_TOUCH = false;
    public static final int DEFAULT_LAST_POSITION = 0;
    public static final int DEFAULT_OFFSET_TO_KEEP_HEADER_WHILE_LOADING = -1;
    public static final int DEFAULT_OFFSET_TO_REFRESH = 0;
    public static final int DEFAULT_PRESSED_POSITION = 0;
    public static final float DEFAULT_RATIO_OF_HEADER_HEIGHT_TO_REFRESH = 1.2f;
    public static final int DEFAULT_REFRESH_COMPLETE_Y = 0;
    public static final int DEFAULT_RELEASE_TO_REFRESH = 400;
    public static final float DEFAULT_RESISTANCE = 1.7f;
    public static final int DEFAULT_START_POSITION = 0;
    public static final int POS_START = 0;
    private int headerHeight;
    private float offsetX;
    private float offsetY;
    protected int offsetToRefresh = 0;
    private PointF pointLastMove = new PointF();
    private int currentPos = 0;
    private int lastPos = 0;
    private int pressedPos = 0;
    private float ratioOfHeaderHeightToRefresh = 1.2f;
    private float resistance = 1.7f;
    private boolean underTouch = false;
    private int offsetToKeepHeaderWhileLoading = -1;
    private int refreshCompleteY = 0;

    public void convertFrom(PtrIndicator ptrIndicator) {
        this.currentPos = ptrIndicator.currentPos;
        this.lastPos = ptrIndicator.lastPos;
        this.headerHeight = ptrIndicator.headerHeight;
    }

    public boolean crossRefreshLineFromTopToBottom() {
        return this.lastPos < getOffsetToRefresh() && this.currentPos >= getOffsetToRefresh();
    }

    public float getCurrentPercent() {
        int i = this.headerHeight;
        if (i == 0) {
            return 0.0f;
        }
        return (this.currentPos * 1.0f) / i;
    }

    public int getCurrentPosY() {
        return this.currentPos;
    }

    public int getHeaderHeight() {
        return this.headerHeight;
    }

    public float getLastPercent() {
        int i = this.headerHeight;
        if (i == 0) {
            return 0.0f;
        }
        return (this.lastPos * 1.0f) / i;
    }

    public int getLastPosY() {
        return this.lastPos;
    }

    public int getOffsetToKeepHeaderWhileLoading() {
        int i = this.offsetToKeepHeaderWhileLoading;
        return i >= 0 ? i : this.headerHeight;
    }

    public int getOffsetToRefresh() {
        return this.offsetToRefresh;
    }

    public float getOffsetX() {
        return this.offsetX;
    }

    public float getOffsetY() {
        return this.offsetY;
    }

    public float getRatioOfHeaderToHeightRefresh() {
        return this.ratioOfHeaderHeightToRefresh;
    }

    public float getResistance() {
        return this.resistance;
    }

    public boolean goDownCrossFinishPosition() {
        return this.currentPos >= this.refreshCompleteY;
    }

    public boolean hasJustBackToStartPosition() {
        return this.lastPos != 0 && isInStartPosition();
    }

    public boolean hasJustLeftStartPosition() {
        return this.lastPos == 0 && hasLeftStartPosition();
    }

    public boolean hasJustReachedHeaderHeightFromTopToBottom() {
        int i = this.lastPos;
        int i2 = this.headerHeight;
        return i < i2 && this.currentPos >= i2;
    }

    public boolean hasLeftStartPosition() {
        return this.currentPos > 0;
    }

    public boolean hasMovedAfterPressedDown() {
        return this.currentPos != this.pressedPos;
    }

    public boolean isAlreadyHere(int i) {
        return this.currentPos == i;
    }

    public boolean isInStartPosition() {
        return this.currentPos == 0;
    }

    public boolean isOverOffsetToKeepHeaderWhileLoading() {
        return this.currentPos > getOffsetToKeepHeaderWhileLoading();
    }

    public boolean isOverOffsetToRefresh() {
        return this.currentPos >= getOffsetToRefresh();
    }

    public boolean isUnderTouch() {
        return this.underTouch;
    }

    public final void onMove(float f, float f2) {
        PointF pointF = this.pointLastMove;
        processOnMove(f, f2, f - pointF.x, f2 - pointF.y);
        this.pointLastMove.set(f, f2);
    }

    public void onPressDown(float f, float f2) {
        this.underTouch = true;
        this.pressedPos = this.currentPos;
        this.pointLastMove.set(f, f2);
    }

    public void onRelease() {
        this.underTouch = false;
    }

    public void onUIRefreshComplete() {
        this.refreshCompleteY = this.currentPos;
    }

    protected void onUpdatePos(int i, int i2) {
    }

    protected void processOnMove(float f, float f2, float f3, float f4) {
        setOffset(f3, f4 / this.resistance);
    }

    public final void setCurrentPos(int i) {
        int i2 = this.currentPos;
        this.lastPos = i2;
        this.currentPos = i;
        onUpdatePos(i, i2);
    }

    public void setHeaderHeight(int i) {
        this.headerHeight = i;
        updateHeight();
    }

    protected void setOffset(float f, float f2) {
        this.offsetX = f;
        this.offsetY = f2;
    }

    public void setOffsetToKeepHeaderWhileLoading(int i) {
        this.offsetToKeepHeaderWhileLoading = i;
    }

    public void setOffsetToRefresh(int i) {
        this.ratioOfHeaderHeightToRefresh = (this.headerHeight * 1.0f) / i;
        this.offsetToRefresh = i;
    }

    public void setRatioOfHeaderHeightToRefresh(float f) {
        this.ratioOfHeaderHeightToRefresh = f;
        this.offsetToRefresh = (int) (this.headerHeight * f);
    }

    public void setResistance(float f) {
        this.resistance = f;
    }

    protected void updateHeight() {
        this.offsetToRefresh = (int) (this.ratioOfHeaderHeightToRefresh * this.headerHeight);
    }

    public boolean willOverTop(int i) {
        return i < 0;
    }
}
