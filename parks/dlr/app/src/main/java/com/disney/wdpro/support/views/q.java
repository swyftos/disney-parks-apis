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

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class q extends ScrollingMovementMethod {
    private static final int CLICK = 1;
    private static final int DOWN = 3;
    private static final Object FROM_BELOW = new NoCopySpan.Concrete();
    private static final int UP = 2;
    private static q instance;
    private int drawableIntrinsicWidth;
    private int lastTouchX = -1;
    private a movementMethodListener;

    public interface a {
    }

    private boolean a(int i, TextView textView, Spannable spannable) {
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
        if (iMax < lineStart) {
            iMax = -1;
            iMin = -1;
        }
        if (i == 1) {
            b(spannable, iMin, iMax, textView);
            return false;
        }
        if (i == 2) {
            return d(clickableSpanArr, spannable, iMin, iMax);
        }
        if (i != 3) {
            return false;
        }
        return c(clickableSpanArr, spannable, iMin, iMax);
    }

    private void b(Spannable spannable, int i, int i2, TextView textView) {
        if (i == i2) {
            return;
        }
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(i, i2, ClickableSpan.class);
        if (clickableSpanArr.length != 1) {
            return;
        }
        e(textView, clickableSpanArr[0]);
    }

    private boolean c(ClickableSpan[] clickableSpanArr, Spannable spannable, int i, int i2) {
        int spanEnd = Integer.MAX_VALUE;
        int i3 = Integer.MAX_VALUE;
        for (ClickableSpan clickableSpan : clickableSpanArr) {
            int spanStart = spannable.getSpanStart(clickableSpan);
            if (spanStart > i || (i == i2 && spanStart < i3)) {
                spanEnd = spannable.getSpanEnd(clickableSpan);
                i3 = spanStart;
            }
        }
        if (spanEnd >= Integer.MAX_VALUE || !g()) {
            return false;
        }
        Selection.setSelection(spannable, i3, spanEnd);
        return true;
    }

    private boolean d(ClickableSpan[] clickableSpanArr, Spannable spannable, int i, int i2) {
        int spanStart = -1;
        int i3 = -1;
        for (ClickableSpan clickableSpan : clickableSpanArr) {
            int spanEnd = spannable.getSpanEnd(clickableSpan);
            if ((spanEnd < i2 || i == i2) && spanEnd > i3) {
                spanStart = spannable.getSpanStart(clickableSpan);
                i3 = spanEnd;
            }
        }
        if (spanStart < 0 || !g()) {
            return false;
        }
        Selection.setSelection(spannable, i3, spanStart);
        return true;
    }

    private void e(TextView textView, ClickableSpan clickableSpan) {
        clickableSpan.onClick(textView);
    }

    private boolean g() {
        return this.lastTouchX > this.drawableIntrinsicWidth;
    }

    public static MovementMethod getInstance() {
        if (instance == null) {
            instance = new q();
        }
        return instance;
    }

    @Override // android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean canSelectArbitrarily() {
        return true;
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    protected boolean down(TextView textView, Spannable spannable) {
        if (a(3, textView, spannable)) {
            return true;
        }
        return super.down(textView, spannable);
    }

    public void f(a aVar) {
    }

    @Override // android.text.method.BaseMovementMethod
    protected boolean handleMovementKey(TextView textView, Spannable spannable, int i, int i2, KeyEvent keyEvent) {
        if ((i == 23 || i == 66) && KeyEvent.metaStateHasNoModifiers(i2) && keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0 && a(1, textView, spannable)) {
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
        if (a(2, textView, spannable)) {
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
                    e(textView, clickableSpanArr[0]);
                } else if (g()) {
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
        if (a(3, textView, spannable)) {
            return true;
        }
        return super.right(textView, spannable);
    }

    @Override // android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod
    protected boolean up(TextView textView, Spannable spannable) {
        if (a(2, textView, spannable)) {
            return true;
        }
        return super.up(textView, spannable);
    }
}
