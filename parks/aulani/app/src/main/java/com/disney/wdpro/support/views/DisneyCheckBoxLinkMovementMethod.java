package com.disney.wdpro.support.views;

import android.text.Layout;
import android.text.NoCopySpan;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.MovementMethod;
import android.text.method.ScrollingMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class DisneyCheckBoxLinkMovementMethod extends ScrollingMovementMethod {
    private static final int CLICK = 1;
    private static final int DOWN = 3;
    private static final Object FROM_BELOW = new NoCopySpan.Concrete();
    private static final int UP = 2;
    private static DisneyCheckBoxLinkMovementMethod instance;
    private int drawableIntrinsicWidth;
    private int lastTouchX = -1;
    private OnLinkMovementMethodListener movementMethodListener;

    public interface OnLinkMovementMethodListener {
        void onDrawableClick();
    }

    @Override // android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean canSelectArbitrarily() {
        return true;
    }

    public static MovementMethod getInstance() {
        if (instance == null) {
            instance = new DisneyCheckBoxLinkMovementMethod();
        }
        return instance;
    }

    @Override // android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public void initialize(TextView widget, Spannable text) {
        Selection.removeSelection(text);
        text.removeSpan(FROM_BELOW);
        this.drawableIntrinsicWidth = widget.getCompoundDrawables()[0] != null ? widget.getCompoundDrawables()[0].getIntrinsicWidth() : -1;
    }

    public void setMovementMethodListener(OnLinkMovementMethodListener movementMethodListener) {
        this.movementMethodListener = movementMethodListener;
    }

    @Override // android.text.method.BaseMovementMethod
    protected boolean handleMovementKey(TextView widget, Spannable buffer, int keyCode, int movementMetaState, KeyEvent event) {
        if ((keyCode == 23 || keyCode == 66) && KeyEvent.metaStateHasNoModifiers(movementMetaState) && event.getAction() == 0 && event.getRepeatCount() == 0 && action(1, widget, buffer)) {
            return true;
        }
        return super.handleMovementKey(widget, buffer, keyCode, movementMetaState, event);
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    protected boolean up(TextView widget, Spannable buffer) {
        if (action(2, widget, buffer)) {
            return true;
        }
        return super.up(widget, buffer);
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    protected boolean down(TextView widget, Spannable buffer) {
        if (action(3, widget, buffer)) {
            return true;
        }
        return super.down(widget, buffer);
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    protected boolean left(TextView widget, Spannable buffer) {
        if (action(2, widget, buffer)) {
            return true;
        }
        return super.left(widget, buffer);
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    protected boolean right(TextView widget, Spannable buffer) {
        if (action(3, widget, buffer)) {
            return true;
        }
        return super.right(widget, buffer);
    }

    private boolean action(int what, TextView widget, Spannable buffer) {
        Layout layout = widget.getLayout();
        int totalPaddingTop = widget.getTotalPaddingTop() + widget.getTotalPaddingBottom();
        int scrollY = widget.getScrollY();
        int height = (widget.getHeight() + scrollY) - totalPaddingTop;
        int lineForVertical = layout.getLineForVertical(scrollY);
        int lineForVertical2 = layout.getLineForVertical(height);
        int lineStart = layout.getLineStart(lineForVertical);
        int lineEnd = layout.getLineEnd(lineForVertical2);
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) buffer.getSpans(lineStart, lineEnd, ClickableSpan.class);
        int selectionStart = Selection.getSelectionStart(buffer);
        int selectionEnd = Selection.getSelectionEnd(buffer);
        int iMin = Math.min(selectionStart, selectionEnd);
        int iMax = Math.max(selectionStart, selectionEnd);
        if (iMin < 0 && buffer.getSpanStart(FROM_BELOW) >= 0) {
            iMin = buffer.length();
            iMax = iMin;
        }
        if (iMin > lineEnd) {
            iMax = Integer.MAX_VALUE;
            iMin = Integer.MAX_VALUE;
        }
        if (iMax < lineStart) {
            iMax = -1;
            iMin = -1;
        }
        if (what == 1) {
            actionClick(buffer, iMin, iMax, widget);
            return false;
        }
        if (what == 2) {
            return actionUp(clickableSpanArr, buffer, iMin, iMax);
        }
        if (what != 3) {
            return false;
        }
        return actionDown(clickableSpanArr, buffer, iMin, iMax);
    }

    private void actionClick(Spannable buffer, int selStart, int selEnd, TextView widget) {
        if (selStart == selEnd) {
            return;
        }
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) buffer.getSpans(selStart, selEnd, ClickableSpan.class);
        if (clickableSpanArr.length != 1) {
            return;
        }
        handleTouch(widget, clickableSpanArr[0]);
    }

    private boolean actionUp(ClickableSpan[] candidates, Spannable buffer, int selStart, int selEnd) {
        int spanStart = -1;
        int i = -1;
        for (ClickableSpan clickableSpan : candidates) {
            int spanEnd = buffer.getSpanEnd(clickableSpan);
            if ((spanEnd < selEnd || selStart == selEnd) && spanEnd > i) {
                spanStart = buffer.getSpanStart(clickableSpan);
                i = spanEnd;
            }
        }
        if (spanStart < 0 || !shouldSelect()) {
            return false;
        }
        Selection.setSelection(buffer, i, spanStart);
        return true;
    }

    private boolean actionDown(ClickableSpan[] candidates, Spannable buffer, int selStart, int selEnd) {
        int spanEnd = Integer.MAX_VALUE;
        int i = Integer.MAX_VALUE;
        for (ClickableSpan clickableSpan : candidates) {
            int spanStart = buffer.getSpanStart(clickableSpan);
            if (spanStart > selStart || (selStart == selEnd && spanStart < i)) {
                spanEnd = buffer.getSpanEnd(clickableSpan);
                i = spanStart;
            }
        }
        if (spanEnd >= Integer.MAX_VALUE || !shouldSelect()) {
            return false;
        }
        Selection.setSelection(buffer, i, spanEnd);
        return true;
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
        int action = event.getAction();
        if (action == 1 || action == 0) {
            int x = (int) event.getX();
            int y = (int) event.getY();
            this.lastTouchX = x;
            int totalPaddingLeft = x - widget.getTotalPaddingLeft();
            int totalPaddingTop = y - widget.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + widget.getScrollX();
            int scrollY = totalPaddingTop + widget.getScrollY();
            Layout layout = widget.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) buffer.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length > 0) {
                if (action == 1) {
                    handleTouch(widget, clickableSpanArr[0]);
                } else if (shouldSelect()) {
                    Selection.setSelection(buffer, buffer.getSpanStart(clickableSpanArr[0]), buffer.getSpanEnd(clickableSpanArr[0]));
                }
                return true;
            }
            Selection.removeSelection(buffer);
        }
        return super.onTouchEvent(widget, buffer, event);
    }

    private boolean shouldSelect() {
        return this.lastTouchX > this.drawableIntrinsicWidth;
    }

    private void handleTouch(TextView textView, ClickableSpan link) {
        OnLinkMovementMethodListener onLinkMovementMethodListener;
        if (this.lastTouchX < this.drawableIntrinsicWidth && (onLinkMovementMethodListener = this.movementMethodListener) != null) {
            onLinkMovementMethodListener.onDrawableClick();
            this.lastTouchX = -1;
        } else {
            link.onClick(textView);
        }
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public void onTakeFocus(TextView view, Spannable text, int dir) {
        Selection.removeSelection(text);
        if ((dir & 1) != 0) {
            text.setSpan(FROM_BELOW, 0, 0, 34);
        } else {
            text.removeSpan(FROM_BELOW);
        }
    }
}
