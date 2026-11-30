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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DisneyCheckBoxLinkMovementMethod extends ScrollingMovementMethod {
    private static final int CLICK = 1;
    private static final int DOWN = 3;
    private static Object FROM_BELOW = new NoCopySpan.Concrete();
    private static final int UP = 2;
    private static DisneyCheckBoxLinkMovementMethod instance;
    private int drawableIntrinsicWidth;
    private int lastTouchX = -1;
    private OnLinkMovementMethodListener movementMethodListener;

    public interface OnLinkMovementMethodListener {
        void onDrawableClick();
    }

    private boolean action(int i, TextView textView, Spannable spannable) {
        Layout layout = textView.getLayout();
        int totalPaddingTop = textView.getTotalPaddingTop() + textView.getTotalPaddingBottom();
        int scrollY = textView.getScrollY();
        int height = (textView.getHeight() + scrollY) - totalPaddingTop;
        int lineForVertical = layout.getLineForVertical(scrollY);
        int lineForVertical2 = layout.getLineForVertical(height);
        int lineStart = layout.getLineStart(lineForVertical);
        int lineEnd = layout.getLineEnd(lineForVertical2);
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(lineStart, lineEnd, ClickableSpan.class);
        int selectionStart = Selection.getSelectionStart(spannable);
        int selectionEnd = Selection.getSelectionEnd(spannable);
        int iMin = Math.min(selectionStart, selectionEnd);
        int iMax = Math.max(selectionStart, selectionEnd);
        if (iMin < 0 && spannable.getSpanStart(FROM_BELOW) >= 0) {
            iMin = spannable.length();
            iMax = iMin;
        }
        if (iMin > lineEnd) {
            iMax = Integer.MAX_VALUE;
            iMin = Integer.MAX_VALUE;
        }
        int spanStart = -1;
        if (iMax < lineStart) {
            iMax = -1;
            iMin = -1;
        }
        if (i == 1) {
            if (iMin == iMax) {
                return false;
            }
            ClickableSpan[] clickableSpanArr2 = (ClickableSpan[]) spannable.getSpans(iMin, iMax, ClickableSpan.class);
            if (clickableSpanArr2.length != 1) {
                return false;
            }
            handleTouch(textView, clickableSpanArr2[0]);
        } else if (i == 2) {
            int i2 = -1;
            for (ClickableSpan clickableSpan : clickableSpanArr) {
                int spanEnd = spannable.getSpanEnd(clickableSpan);
                if ((spanEnd < iMax || iMin == iMax) && spanEnd > i2) {
                    spanStart = spannable.getSpanStart(clickableSpan);
                    i2 = spanEnd;
                }
            }
            if (spanStart >= 0 && shouldSelect()) {
                Selection.setSelection(spannable, i2, spanStart);
                return true;
            }
        } else if (i == 3) {
            int spanEnd2 = Integer.MAX_VALUE;
            int i3 = Integer.MAX_VALUE;
            for (ClickableSpan clickableSpan2 : clickableSpanArr) {
                int spanStart2 = spannable.getSpanStart(clickableSpan2);
                if ((spanStart2 > iMin || iMin == iMax) && spanStart2 < i3) {
                    spanEnd2 = spannable.getSpanEnd(clickableSpan2);
                    i3 = spanStart2;
                }
            }
            if (spanEnd2 < Integer.MAX_VALUE && shouldSelect()) {
                Selection.setSelection(spannable, i3, spanEnd2);
                return true;
            }
        }
        return false;
    }

    public static MovementMethod getInstance() {
        if (instance == null) {
            instance = new DisneyCheckBoxLinkMovementMethod();
        }
        return instance;
    }

    private void handleTouch(TextView textView, ClickableSpan clickableSpan) {
        OnLinkMovementMethodListener onLinkMovementMethodListener;
        if (this.lastTouchX >= this.drawableIntrinsicWidth || (onLinkMovementMethodListener = this.movementMethodListener) == null) {
            clickableSpan.onClick(textView);
        } else {
            onLinkMovementMethodListener.onDrawableClick();
            this.lastTouchX = -1;
        }
    }

    private boolean shouldSelect() {
        return this.lastTouchX > this.drawableIntrinsicWidth;
    }

    @Override // android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean canSelectArbitrarily() {
        return true;
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    protected boolean down(TextView textView, Spannable spannable) {
        if (action(3, textView, spannable)) {
            return true;
        }
        return super.down(textView, spannable);
    }

    @Override // android.text.method.BaseMovementMethod
    protected boolean handleMovementKey(TextView textView, Spannable spannable, int i, int i2, KeyEvent keyEvent) {
        if ((i == 23 || i == 66) && KeyEvent.metaStateHasNoModifiers(i2) && keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0 && action(1, textView, spannable)) {
            return true;
        }
        return super.handleMovementKey(textView, spannable, i, i2, keyEvent);
    }

    @Override // android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public void initialize(TextView textView, Spannable spannable) {
        Selection.removeSelection(spannable);
        spannable.removeSpan(FROM_BELOW);
        this.drawableIntrinsicWidth = textView.getCompoundDrawables()[0] != null ? textView.getCompoundDrawables()[0].getIntrinsicWidth() : -1;
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    protected boolean left(TextView textView, Spannable spannable) {
        if (action(2, textView, spannable)) {
            return true;
        }
        return super.left(textView, spannable);
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public void onTakeFocus(TextView textView, Spannable spannable, int i) {
        Selection.removeSelection(spannable);
        if ((i & 1) != 0) {
            spannable.setSpan(FROM_BELOW, 0, 0, 34);
        } else {
            spannable.removeSpan(FROM_BELOW);
        }
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.lastTouchX = x;
            int totalPaddingLeft = x - textView.getTotalPaddingLeft();
            int totalPaddingTop = y - textView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + textView.getScrollX();
            int scrollY = totalPaddingTop + textView.getScrollY();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length > 0) {
                if (action == 1) {
                    handleTouch(textView, clickableSpanArr[0]);
                } else if (shouldSelect()) {
                    Selection.setSelection(spannable, spannable.getSpanStart(clickableSpanArr[0]), spannable.getSpanEnd(clickableSpanArr[0]));
                }
                return true;
            }
            Selection.removeSelection(spannable);
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    protected boolean right(TextView textView, Spannable spannable) {
        if (action(3, textView, spannable)) {
            return true;
        }
        return super.right(textView, spannable);
    }

    public void setMovementMethodListener(OnLinkMovementMethodListener onLinkMovementMethodListener) {
        this.movementMethodListener = onLinkMovementMethodListener;
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    protected boolean up(TextView textView, Spannable spannable) {
        if (action(2, textView, spannable)) {
            return true;
        }
        return super.up(textView, spannable);
    }
}
