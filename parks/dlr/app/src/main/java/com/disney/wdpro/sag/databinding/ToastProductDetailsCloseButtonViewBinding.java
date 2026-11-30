package com.disney.wdpro.sag.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.disney.wdpro.sag.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ToastProductDetailsCloseButtonViewBinding implements a {
    public final Button buttonClose;
    private final Button rootView;

    private ToastProductDetailsCloseButtonViewBinding(Button button, Button button2) {
        this.rootView = button;
        this.buttonClose = button2;
    }

    public static ToastProductDetailsCloseButtonViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        Button button = (Button) view;
        return new ToastProductDetailsCloseButtonViewBinding(button, button);
    }

    public static ToastProductDetailsCloseButtonViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ToastProductDetailsCloseButtonViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.toast_product_details_close_button_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public Button getRoot() {
        return this.rootView;
    }
}
