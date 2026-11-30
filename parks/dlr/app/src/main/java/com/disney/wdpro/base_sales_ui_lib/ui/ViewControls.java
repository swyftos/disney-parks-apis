package com.disney.wdpro.base_sales_ui_lib.ui;

import android.view.View;
import android.widget.ScrollView;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ViewControls {
    private ViewControls() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    public static void requestScrollToPositionY(final ScrollView scrollView, final int i) {
        scrollView.post(new Runnable() { // from class: com.disney.wdpro.base_sales_ui_lib.ui.ViewControls.2
            @Override // java.lang.Runnable
            public void run() {
                scrollView.scrollTo(0, i);
            }
        });
    }

    public static void requestScrollToView(ScrollView scrollView, View view) {
        final View viewFindViewById = scrollView.findViewById(view.getId());
        if (viewFindViewById == null) {
            return;
        }
        scrollView.post(new Runnable() { // from class: com.disney.wdpro.base_sales_ui_lib.ui.ViewControls.1
            @Override // java.lang.Runnable
            public void run() {
                ViewControls.requestViewFocus(viewFindViewById);
            }
        });
    }

    public static void requestViewFocus(View view) {
        if (view.isFocused()) {
            return;
        }
        boolean zIsFocusableInTouchMode = view.isFocusableInTouchMode();
        boolean zIsFocusable = view.isFocusable();
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setFocusableInTouchMode(zIsFocusableInTouchMode);
        view.setFocusable(zIsFocusable);
    }
}
