package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dialog.CustomRecyclerView;
import com.disney.wdpro.support.views.AvenirTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class CustomDialogViewBinding implements ViewBinding {
    public final ImageView cancel;
    public final AvenirTextView clear;
    public final AvenirTextView inventoryNotEnoughAvenirTextView;
    private final LinearLayout rootView;
    public final AvenirTextView selectAvenirTextView;
    public final CustomRecyclerView timeListRecyclerView;

    private CustomDialogViewBinding(LinearLayout linearLayout, ImageView imageView, AvenirTextView avenirTextView, AvenirTextView avenirTextView2, AvenirTextView avenirTextView3, CustomRecyclerView customRecyclerView) {
        this.rootView = linearLayout;
        this.cancel = imageView;
        this.clear = avenirTextView;
        this.inventoryNotEnoughAvenirTextView = avenirTextView2;
        this.selectAvenirTextView = avenirTextView3;
        this.timeListRecyclerView = customRecyclerView;
    }

    public static CustomDialogViewBinding bind(View view) {
        int i = R.id.cancel;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.clear;
            AvenirTextView avenirTextView = (AvenirTextView) ViewBindings.findChildViewById(view, i);
            if (avenirTextView != null) {
                i = R.id.inventoryNotEnoughAvenirTextView;
                AvenirTextView avenirTextView2 = (AvenirTextView) ViewBindings.findChildViewById(view, i);
                if (avenirTextView2 != null) {
                    i = R.id.selectAvenirTextView;
                    AvenirTextView avenirTextView3 = (AvenirTextView) ViewBindings.findChildViewById(view, i);
                    if (avenirTextView3 != null) {
                        i = R.id.timeListRecyclerView;
                        CustomRecyclerView customRecyclerView = (CustomRecyclerView) ViewBindings.findChildViewById(view, i);
                        if (customRecyclerView != null) {
                            return new CustomDialogViewBinding((LinearLayout) view, imageView, avenirTextView, avenirTextView2, avenirTextView3, customRecyclerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CustomDialogViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CustomDialogViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.custom_dialog_view, viewGroup, false);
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
