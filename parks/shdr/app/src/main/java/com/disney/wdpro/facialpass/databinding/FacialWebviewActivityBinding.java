package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.ui.views.FacialWebView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacialWebviewActivityBinding implements ViewBinding {
    public final FacialWebView facialWebview;
    public final FrameLayout fragmentContainer;
    public final LinearLayout layoutButton;
    public final RelativeLayout loader;
    public final Button redeemForChildrenButton;
    public final Button redeemForSelfButton;
    private final RelativeLayout rootView;
    public final View titleBar;

    private FacialWebviewActivityBinding(RelativeLayout relativeLayout, FacialWebView facialWebView, FrameLayout frameLayout, LinearLayout linearLayout, RelativeLayout relativeLayout2, Button button, Button button2, View view) {
        this.rootView = relativeLayout;
        this.facialWebview = facialWebView;
        this.fragmentContainer = frameLayout;
        this.layoutButton = linearLayout;
        this.loader = relativeLayout2;
        this.redeemForChildrenButton = button;
        this.redeemForSelfButton = button2;
        this.titleBar = view;
    }

    public static FacialWebviewActivityBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.facial_webview;
        FacialWebView facialWebView = (FacialWebView) ViewBindings.findChildViewById(view, i);
        if (facialWebView != null) {
            i = R.id.fragment_container;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.layout_button;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.loader;
                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                    if (relativeLayout != null) {
                        i = R.id.redeem_for_children_button;
                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                        if (button != null) {
                            i = R.id.redeem_for_self_button;
                            Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                            if (button2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.title_bar))) != null) {
                                return new FacialWebviewActivityBinding((RelativeLayout) view, facialWebView, frameLayout, linearLayout, relativeLayout, button, button2, viewFindChildViewById);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FacialWebviewActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FacialWebviewActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.facial_webview_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
