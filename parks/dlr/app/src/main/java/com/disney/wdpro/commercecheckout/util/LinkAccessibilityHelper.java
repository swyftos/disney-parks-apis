package com.disney.wdpro.commercecheckout.util;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import com.disney.wdpro.support.accessibility.d;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import y4.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Instrumented
public class LinkAccessibilityHelper extends androidx.customview.widget.a {
    private static final int EXTRA_DP = -40;
    private static final String TAG = "LinkAccessibilityHelper";
    private Context context;
    private final boolean enlargeTouchArea;
    private final TextView linkTextView;
    private final Rect viewRect;

    public LinkAccessibilityHelper(TextView textView, Context context, boolean z) {
        super(textView);
        this.viewRect = new Rect();
        this.linkTextView = textView;
        this.context = context;
        this.enlargeTouchArea = z;
    }

    private static float convertToLocalHorizontalCoordinate(TextView textView, float f) {
        return Math.min((textView.getWidth() - textView.getTotalPaddingRight()) - 1, Math.max(0.0f, f - textView.getTotalPaddingLeft())) + textView.getScrollX();
    }

    private int enLargeTouchAreaBehavior(float f, float f2, Spanned spanned) {
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
        if (clickableSpanArr.length != 1) {
            return Integer.MIN_VALUE;
        }
        for (ClickableSpan clickableSpan : clickableSpanArr) {
            Rect boundsForSpan = getBoundsForSpan(clickableSpan, this.viewRect);
            boundsForSpan.inset(EXTRA_DP, EXTRA_DP);
            if (boundsForSpan.contains((int) f, (int) f2)) {
                return spanned.getSpanStart(clickableSpan);
            }
        }
        return Integer.MIN_VALUE;
    }

    private Rect getBoundsForSpan(ClickableSpan clickableSpan, Rect rect) {
        Layout layout;
        CharSequence text = this.linkTextView.getText();
        rect.setEmpty();
        if ((text instanceof Spanned) && (layout = this.linkTextView.getLayout()) != null) {
            Spanned spanned = (Spanned) text;
            int spanStart = spanned.getSpanStart(clickableSpan);
            int spanEnd = spanned.getSpanEnd(clickableSpan);
            float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
            float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
            int lineForOffset = layout.getLineForOffset(spanStart);
            int lineForOffset2 = layout.getLineForOffset(spanEnd);
            layout.getLineBounds(lineForOffset, rect);
            if (lineForOffset2 == lineForOffset) {
                rect.left = (int) Math.min(primaryHorizontal, primaryHorizontal2);
                rect.right = (int) Math.max(primaryHorizontal, primaryHorizontal2);
            } else if (layout.getParagraphDirection(lineForOffset) == -1) {
                rect.right = (int) primaryHorizontal;
            } else {
                rect.left = (int) primaryHorizontal;
            }
            rect.offset(this.linkTextView.getTotalPaddingLeft(), this.linkTextView.getTotalPaddingTop());
        }
        return rect;
    }

    private static int getLineAtCoordinate(TextView textView, float f) {
        return textView.getLayout().getLineForVertical((int) (Math.min((textView.getHeight() - textView.getTotalPaddingBottom()) - 1, Math.max(0.0f, f - textView.getTotalPaddingTop())) + textView.getScrollY()));
    }

    private static int getOffsetAtCoordinate(TextView textView, int i, float f) {
        return textView.getLayout().getOffsetForHorizontal(i, convertToLocalHorizontalCoordinate(textView, f));
    }

    private static int getOffsetForPosition(TextView textView, float f, float f2) {
        if (textView.getLayout() == null) {
            return -1;
        }
        return getOffsetAtCoordinate(textView, getLineAtCoordinate(textView, f2), f);
    }

    private ClickableSpan getSpanForOffset(int i) {
        CharSequence text = this.linkTextView.getText();
        if (!(text instanceof Spanned)) {
            return null;
        }
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(i, i, ClickableSpan.class);
        if (clickableSpanArr.length == 1) {
            return clickableSpanArr[0];
        }
        return null;
    }

    private CharSequence getTextForSpan(ClickableSpan clickableSpan) {
        CharSequence text = this.linkTextView.getText();
        if (!(text instanceof Spanned)) {
            return text;
        }
        Spanned spanned = (Spanned) text;
        return spanned.subSequence(spanned.getSpanStart(clickableSpan), spanned.getSpanEnd(clickableSpan));
    }

    protected int getVirtualViewAt(float f, float f2) {
        CharSequence text = this.linkTextView.getText();
        if (!(text instanceof Spanned)) {
            return Integer.MIN_VALUE;
        }
        Spanned spanned = (Spanned) text;
        int offsetForPosition = getOffsetForPosition(this.linkTextView, f, f2);
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(offsetForPosition, offsetForPosition, ClickableSpan.class);
        if (this.enlargeTouchArea) {
            return enLargeTouchAreaBehavior(f, f2, spanned);
        }
        if (clickableSpanArr.length == 1) {
            return spanned.getSpanStart(clickableSpanArr[0]);
        }
        return Integer.MIN_VALUE;
    }

    protected void getVisibleVirtualViews(List<Integer> list) {
        CharSequence text = this.linkTextView.getText();
        if (text instanceof Spanned) {
            Spanned spanned = (Spanned) text;
            for (ClickableSpan clickableSpan : (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class)) {
                list.add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
            }
        }
    }

    protected boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
        if (i2 != 16) {
            return false;
        }
        ClickableSpan spanForOffset = getSpanForOffset(i);
        if (spanForOffset != null) {
            spanForOffset.onClick(this.linkTextView);
            return true;
        }
        LogInstrumentation.e(TAG, "LinkSpan is null for offset: " + i);
        return false;
    }

    protected void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
        ClickableSpan spanForOffset = getSpanForOffset(i);
        if (spanForOffset != null) {
            accessibilityEvent.setContentDescription(getTextForSpan(spanForOffset).toString() + StringUtils.LINK);
            return;
        }
        LogInstrumentation.e(TAG, "LinkSpan is null for offset: " + i);
        accessibilityEvent.setContentDescription(this.linkTextView.getText());
    }

    protected void onPopulateNodeForVirtualView(int i, j jVar) {
        ClickableSpan spanForOffset = getSpanForOffset(i);
        if (spanForOffset != null) {
            d dVar = new d(this.context);
            dVar.f(getTextForSpan(spanForOffset).toString());
            dVar.m(StringUtils.LINK);
            jVar.u0(dVar.toString());
        } else {
            LogInstrumentation.e(TAG, "LinkSpan is null for offset: " + i);
            jVar.u0(this.linkTextView.getText());
        }
        jVar.B0(true);
        jVar.r0(true);
        getBoundsForSpan(spanForOffset, this.viewRect);
        if (this.enlargeTouchArea) {
            this.viewRect.inset(EXTRA_DP, EXTRA_DP);
        }
        if (this.viewRect.isEmpty()) {
            LogInstrumentation.e(TAG, "LinkSpan bounds is empty for: " + i);
            this.viewRect.set(0, 0, 1, 1);
        }
        jVar.m0(this.viewRect);
        jVar.a(16);
    }
}
