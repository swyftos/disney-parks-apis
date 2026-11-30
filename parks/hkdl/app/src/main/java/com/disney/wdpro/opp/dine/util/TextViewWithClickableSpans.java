package com.disney.wdpro.opp.dine.util;

import android.content.Context;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.x;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class TextViewWithClickableSpans extends AppCompatTextView {
    private AccessibilityManager mAccessibilityManager;

    class a implements View.OnLongClickListener {
        a() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (!TextViewWithClickableSpans.this.mAccessibilityManager.isTouchExplorationEnabled()) {
                return false;
            }
            TextViewWithClickableSpans.this.h();
            return true;
        }
    }

    class b implements MenuItem.OnMenuItemClickListener {
        final /* synthetic */ ClickableSpan val$clickableSpan;

        b(ClickableSpan clickableSpan) {
            this.val$clickableSpan = clickableSpan;
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            this.val$clickableSpan.onClick(TextViewWithClickableSpans.this);
            return true;
        }
    }

    public TextViewWithClickableSpans(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void g() {
        ClickableSpan[] clickableSpans = getClickableSpans();
        if (clickableSpans == null || clickableSpans.length == 0) {
            return;
        }
        if (clickableSpans.length == 1) {
            clickableSpans[0].onClick(this);
        } else {
            h();
        }
    }

    private ClickableSpan[] getClickableSpans() {
        CharSequence text = getText();
        if (!(text instanceof SpannableString)) {
            return null;
        }
        SpannableString spannableString = (SpannableString) text;
        return (ClickableSpan[]) spannableString.getSpans(0, spannableString.length(), ClickableSpan.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void h() {
        ClickableSpan[] clickableSpans = getClickableSpans();
        if (clickableSpans == null || clickableSpans.length == 0) {
            return;
        }
        SpannableString spannableString = (SpannableString) getText();
        x xVar = new x(getContext(), this);
        Menu menuA = xVar.a();
        for (ClickableSpan clickableSpan : clickableSpans) {
            menuA.add(spannableString.subSequence(spannableString.getSpanStart(clickableSpan), spannableString.getSpanEnd(clickableSpan))).setOnMenuItemClickListener(new b(clickableSpan));
        }
        xVar.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean i(MotionEvent motionEvent) {
        CharSequence text = getText();
        if (!(text instanceof SpannableString)) {
            return false;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int totalPaddingLeft = x - getTotalPaddingLeft();
        int totalPaddingTop = y - getTotalPaddingTop();
        int scrollX = totalPaddingLeft + getScrollX();
        int scrollY = totalPaddingTop + getScrollY();
        Layout layout = getLayout();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
        return ((ClickableSpan[]) ((SpannableString) text).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class)).length > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void init() {
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setOnLongClickListener(new a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super/*android.view.View*/.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 1 || !this.mAccessibilityManager.isTouchExplorationEnabled() || i(motionEvent)) {
            return zOnTouchEvent;
        }
        g();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        if (i != 16) {
            return super/*android.view.View*/.performAccessibilityAction(i, bundle);
        }
        g();
        return true;
    }
}
