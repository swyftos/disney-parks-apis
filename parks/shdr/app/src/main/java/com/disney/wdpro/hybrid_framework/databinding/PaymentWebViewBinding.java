package com.disney.wdpro.hybrid_framework.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.hybrid_framework.R;
import com.disney.wdpro.support.views.TitleBarWithCloseButtonLayout;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PaymentWebViewBinding implements ViewBinding {
    public final LinearLayout grayAreaLayout;
    public final View networkErrorLayout;
    private final LinearLayout rootView;
    public final TitleBarWithCloseButtonLayout titleBar;
    public final LinearLayout webViewLayout;
    public final Loader webViewLoader;

    private PaymentWebViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, View view, TitleBarWithCloseButtonLayout titleBarWithCloseButtonLayout, LinearLayout linearLayout3, Loader loader) {
        this.rootView = linearLayout;
        this.grayAreaLayout = linearLayout2;
        this.networkErrorLayout = view;
        this.titleBar = titleBarWithCloseButtonLayout;
        this.webViewLayout = linearLayout3;
        this.webViewLoader = loader;
    }

    public static PaymentWebViewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.grayAreaLayout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.networkErrorLayout))) != null) {
            i = R.id.titleBar;
            TitleBarWithCloseButtonLayout titleBarWithCloseButtonLayout = (TitleBarWithCloseButtonLayout) ViewBindings.findChildViewById(view, i);
            if (titleBarWithCloseButtonLayout != null) {
                LinearLayout linearLayout2 = (LinearLayout) view;
                i = R.id.webViewLoader;
                Loader loader = (Loader) ViewBindings.findChildViewById(view, i);
                if (loader != null) {
                    return new PaymentWebViewBinding(linearLayout2, linearLayout, viewFindChildViewById, titleBarWithCloseButtonLayout, linearLayout2, loader);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PaymentWebViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PaymentWebViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.payment_web_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
