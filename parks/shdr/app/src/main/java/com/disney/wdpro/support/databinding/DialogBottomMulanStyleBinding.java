package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class DialogBottomMulanStyleBinding implements ViewBinding {
    public final MaterialTextView cancelText;
    public final Button closeBtn;
    public final MaterialTextView dialogContent;
    public final MaterialTextView dialogTitle;
    public final Button positiveButton;
    private final LinearLayout rootView;
    public final ScrollView scrollViewContent;

    private DialogBottomMulanStyleBinding(LinearLayout linearLayout, MaterialTextView materialTextView, Button button, MaterialTextView materialTextView2, MaterialTextView materialTextView3, Button button2, ScrollView scrollView) {
        this.rootView = linearLayout;
        this.cancelText = materialTextView;
        this.closeBtn = button;
        this.dialogContent = materialTextView2;
        this.dialogTitle = materialTextView3;
        this.positiveButton = button2;
        this.scrollViewContent = scrollView;
    }

    public static DialogBottomMulanStyleBinding bind(View view) {
        int i = R.id.cancelText;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R.id.closeBtn;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null) {
                i = R.id.dialogContent;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView2 != null) {
                    i = R.id.dialogTitle;
                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView3 != null) {
                        i = R.id.positiveButton;
                        Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                        if (button2 != null) {
                            i = R.id.scrollViewContent;
                            ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                            if (scrollView != null) {
                                return new DialogBottomMulanStyleBinding((LinearLayout) view, materialTextView, button, materialTextView2, materialTextView3, button2, scrollView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DialogBottomMulanStyleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogBottomMulanStyleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_bottom_mulan_style, viewGroup, false);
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
