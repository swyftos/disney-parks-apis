package com.disney.wdpro.base_sales_ui_lib.ui;

import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class FocusAwareListeners {

    public static final class FocusAwareClickableSpan extends ClickableSpan {
        private final ClickableSpan clickableSpan;

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            ViewControls.requestViewFocus(view);
            ClickableSpan clickableSpan = this.clickableSpan;
            if (clickableSpan != null) {
                clickableSpan.onClick(view);
            }
        }

        private FocusAwareClickableSpan(ClickableSpan clickableSpan) {
            this.clickableSpan = clickableSpan;
        }
    }

    public static final class FocusAwareOnClickListener implements View.OnClickListener {
        private final View.OnClickListener onClickListener;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewControls.requestViewFocus(view);
            View.OnClickListener onClickListener = this.onClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }

        private FocusAwareOnClickListener(View.OnClickListener onClickListener) {
            this.onClickListener = onClickListener;
        }
    }

    private FocusAwareListeners() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FocusAwareClickableSpan newClickableSpan() {
        return new FocusAwareClickableSpan(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FocusAwareOnClickListener newViewClickListener() {
        return new FocusAwareOnClickListener(null);
    }

    public static FocusAwareClickableSpan newClickableSpan(ClickableSpan clickableSpan) {
        return new FocusAwareClickableSpan(clickableSpan);
    }

    public static FocusAwareOnClickListener newViewClickListener(View.OnClickListener onClickListener) {
        return new FocusAwareOnClickListener(onClickListener);
    }
}
