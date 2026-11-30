package com.disney.wdpro.hybrid_framework.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.hybrid_framework.R;
import com.disney.wdpro.hybrid_framework.ui.util.AdjustHeightWebView;
import com.disney.wdpro.support.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DialogHybridBinding implements ViewBinding {
    public final TextView hybridDialogContent;
    public final AutofitTextView hybridDialogTitle;
    public final AdjustHeightWebView hybridWebviewDialogContent;
    public final TextView leftButton;
    public final TextView rightButton;
    private final RelativeLayout rootView;

    private DialogHybridBinding(RelativeLayout relativeLayout, TextView textView, AutofitTextView autofitTextView, AdjustHeightWebView adjustHeightWebView, TextView textView2, TextView textView3) {
        this.rootView = relativeLayout;
        this.hybridDialogContent = textView;
        this.hybridDialogTitle = autofitTextView;
        this.hybridWebviewDialogContent = adjustHeightWebView;
        this.leftButton = textView2;
        this.rightButton = textView3;
    }

    public static DialogHybridBinding bind(View view) {
        int i = R.id.hybrid_dialog_content;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.hybrid_dialog_title;
            AutofitTextView autofitTextView = (AutofitTextView) ViewBindings.findChildViewById(view, i);
            if (autofitTextView != null) {
                i = R.id.hybrid_webview_dialog_content;
                AdjustHeightWebView adjustHeightWebView = (AdjustHeightWebView) ViewBindings.findChildViewById(view, i);
                if (adjustHeightWebView != null) {
                    i = R.id.left_button;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.right_button;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            return new DialogHybridBinding((RelativeLayout) view, textView, autofitTextView, adjustHeightWebView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DialogHybridBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogHybridBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_hybrid, viewGroup, false);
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
