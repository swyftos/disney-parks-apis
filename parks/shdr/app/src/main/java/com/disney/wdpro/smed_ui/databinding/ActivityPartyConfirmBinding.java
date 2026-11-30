package com.disney.wdpro.smed_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.smed_ui.R;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ActivityPartyConfirmBinding implements ViewBinding {
    public final View emptyView;
    public final LinearLayoutCompat partyConfirmButton;
    public final MaterialCheckBox partyConfirmCheckbox;
    public final LinearLayoutCompat partyConfirmCheckboxLayout;
    public final MaterialTextView partyConfirmErrorNotice;
    public final RelativeLayout partyConfirmFrameLayout;
    public final MaterialTextView partyConfirmMessage;
    public final RecyclerView partyConfirmRV;
    public final ImageView pastRootView;
    private final FrameLayout rootView;
    public final ImageView titleBackImageView;
    public final LinearLayoutCompat titleBackLinearLayout;

    private ActivityPartyConfirmBinding(FrameLayout frameLayout, View view, LinearLayoutCompat linearLayoutCompat, MaterialCheckBox materialCheckBox, LinearLayoutCompat linearLayoutCompat2, MaterialTextView materialTextView, RelativeLayout relativeLayout, MaterialTextView materialTextView2, RecyclerView recyclerView, ImageView imageView, ImageView imageView2, LinearLayoutCompat linearLayoutCompat3) {
        this.rootView = frameLayout;
        this.emptyView = view;
        this.partyConfirmButton = linearLayoutCompat;
        this.partyConfirmCheckbox = materialCheckBox;
        this.partyConfirmCheckboxLayout = linearLayoutCompat2;
        this.partyConfirmErrorNotice = materialTextView;
        this.partyConfirmFrameLayout = relativeLayout;
        this.partyConfirmMessage = materialTextView2;
        this.partyConfirmRV = recyclerView;
        this.pastRootView = imageView;
        this.titleBackImageView = imageView2;
        this.titleBackLinearLayout = linearLayoutCompat3;
    }

    public static ActivityPartyConfirmBinding bind(View view) {
        int i = R.id.emptyView;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.partyConfirmButton;
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
            if (linearLayoutCompat != null) {
                i = R.id.partyConfirmCheckbox;
                MaterialCheckBox materialCheckBox = (MaterialCheckBox) ViewBindings.findChildViewById(view, i);
                if (materialCheckBox != null) {
                    i = R.id.partyConfirmCheckboxLayout;
                    LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                    if (linearLayoutCompat2 != null) {
                        i = R.id.partyConfirmErrorNotice;
                        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView != null) {
                            i = R.id.partyConfirmFrameLayout;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                            if (relativeLayout != null) {
                                i = R.id.partyConfirmMessage;
                                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView2 != null) {
                                    i = R.id.partyConfirmRV;
                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                    if (recyclerView != null) {
                                        i = R.id.pastRootView;
                                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView != null) {
                                            i = R.id.titleBackImageView;
                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView2 != null) {
                                                i = R.id.titleBackLinearLayout;
                                                LinearLayoutCompat linearLayoutCompat3 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                                                if (linearLayoutCompat3 != null) {
                                                    return new ActivityPartyConfirmBinding((FrameLayout) view, viewFindChildViewById, linearLayoutCompat, materialCheckBox, linearLayoutCompat2, materialTextView, relativeLayout, materialTextView2, recyclerView, imageView, imageView2, linearLayoutCompat3);
                                                }
                                            }
                                        }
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

    public static ActivityPartyConfirmBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityPartyConfirmBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_party_confirm, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
