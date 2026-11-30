package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.ui.views.FacialWebView;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FacialApRedeemWebviewActivityBinding implements ViewBinding {
    public final ImageView bgPrivacyImageview;
    public final FacialWebView facialWebview;
    public final LinearLayout layoutSubmit;
    public final Loader loader;
    public final Button redeemForChildrenButton;
    public final Button redeemForSelfButton;
    private final RelativeLayout rootView;
    public final ImageView titleBackImageView;
    public final RelativeLayout titleBar;

    private FacialApRedeemWebviewActivityBinding(RelativeLayout relativeLayout, ImageView imageView, FacialWebView facialWebView, LinearLayout linearLayout, Loader loader, Button button, Button button2, ImageView imageView2, RelativeLayout relativeLayout2) {
        this.rootView = relativeLayout;
        this.bgPrivacyImageview = imageView;
        this.facialWebview = facialWebView;
        this.layoutSubmit = linearLayout;
        this.loader = loader;
        this.redeemForChildrenButton = button;
        this.redeemForSelfButton = button2;
        this.titleBackImageView = imageView2;
        this.titleBar = relativeLayout2;
    }

    public static FacialApRedeemWebviewActivityBinding bind(View view) {
        int i = R.id.bg_privacy_imageview;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.facial_webview;
            FacialWebView facialWebView = (FacialWebView) ViewBindings.findChildViewById(view, i);
            if (facialWebView != null) {
                i = R.id.layout_submit;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.loader;
                    Loader loader = (Loader) ViewBindings.findChildViewById(view, i);
                    if (loader != null) {
                        i = R.id.redeem_for_children_button;
                        Button button = (Button) ViewBindings.findChildViewById(view, i);
                        if (button != null) {
                            i = R.id.redeem_for_self_button;
                            Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                            if (button2 != null) {
                                i = R.id.titleBackImageView;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView2 != null) {
                                    i = R.id.title_bar;
                                    RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                    if (relativeLayout != null) {
                                        return new FacialApRedeemWebviewActivityBinding((RelativeLayout) view, imageView, facialWebView, linearLayout, loader, button, button2, imageView2, relativeLayout);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FacialApRedeemWebviewActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FacialApRedeemWebviewActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.facial_ap_redeem_webview_activity, viewGroup, false);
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
