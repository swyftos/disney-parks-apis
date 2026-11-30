package com.disney.wdpro.shdr_binding_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.shdr_binding_lib.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class FragmentScanBottomHasTorchBinding implements ViewBinding {
    public final ImageView albumIv;
    public final LinearLayout albumLayout;
    public final AppCompatButton completeScan;
    public final LinearLayout inputLayout;
    public final MaterialTextView manualEntryTv;
    private final LinearLayoutCompat rootView;
    public final ImageView torchIv;
    public final LinearLayout torchLayout;

    private FragmentScanBottomHasTorchBinding(LinearLayoutCompat linearLayoutCompat, ImageView imageView, LinearLayout linearLayout, AppCompatButton appCompatButton, LinearLayout linearLayout2, MaterialTextView materialTextView, ImageView imageView2, LinearLayout linearLayout3) {
        this.rootView = linearLayoutCompat;
        this.albumIv = imageView;
        this.albumLayout = linearLayout;
        this.completeScan = appCompatButton;
        this.inputLayout = linearLayout2;
        this.manualEntryTv = materialTextView;
        this.torchIv = imageView2;
        this.torchLayout = linearLayout3;
    }

    public static FragmentScanBottomHasTorchBinding bind(View view) {
        int i = R.id.album_iv;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.album_layout;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.completeScan;
                AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(view, i);
                if (appCompatButton != null) {
                    i = R.id.input_layout;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.manual_entry_tv;
                        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView != null) {
                            i = R.id.torch_iv;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView2 != null) {
                                i = R.id.torch_layout;
                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout3 != null) {
                                    return new FragmentScanBottomHasTorchBinding((LinearLayoutCompat) view, imageView, linearLayout, appCompatButton, linearLayout2, materialTextView, imageView2, linearLayout3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentScanBottomHasTorchBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentScanBottomHasTorchBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_scan_bottom_has_torch, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayoutCompat getRoot() {
        return this.rootView;
    }
}
