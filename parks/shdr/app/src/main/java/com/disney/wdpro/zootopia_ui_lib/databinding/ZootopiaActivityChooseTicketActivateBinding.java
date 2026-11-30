package com.disney.wdpro.zootopia_ui_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.zootopia_ui_lib.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ZootopiaActivityChooseTicketActivateBinding implements ViewBinding {
    public final ImageView backIcon;
    public final FrameLayout fragmentContainer;
    public final MaterialTextView pageTitle;
    private final ConstraintLayout rootView;
    public final View view;

    private ZootopiaActivityChooseTicketActivateBinding(ConstraintLayout constraintLayout, ImageView imageView, FrameLayout frameLayout, MaterialTextView materialTextView, View view) {
        this.rootView = constraintLayout;
        this.backIcon = imageView;
        this.fragmentContainer = frameLayout;
        this.pageTitle = materialTextView;
        this.view = view;
    }

    public static ZootopiaActivityChooseTicketActivateBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.backIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.fragment_container;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.pageTitle;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                if (materialTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view))) != null) {
                    return new ZootopiaActivityChooseTicketActivateBinding((ConstraintLayout) view, imageView, frameLayout, materialTextView, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ZootopiaActivityChooseTicketActivateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ZootopiaActivityChooseTicketActivateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.zootopia_activity_choose_ticket_activate, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
