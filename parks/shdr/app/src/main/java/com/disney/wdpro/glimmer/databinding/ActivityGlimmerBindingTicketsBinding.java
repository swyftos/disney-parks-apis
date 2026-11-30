package com.disney.wdpro.glimmer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.glimmer.R$id;
import com.disney.wdpro.glimmer.R$layout;
import com.disney.wdpro.glimmer.widget.BindTicketAlertView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityGlimmerBindingTicketsBinding implements ViewBinding {
    public final AppCompatButton activateButton;
    public final LinearLayoutCompat activateLayout;
    public final AppCompatButton addTicketButton;
    public final AppCompatImageView backImageView;
    public final MaterialTextView bindedTicketText;
    public final MaterialTextView bindingButton;
    public final RecyclerView bindingListRecycleView;
    public final AppCompatImageView emptyImageView;
    public final MaterialTextView emptyTextView;
    public final BindTicketAlertView errorView;
    public final LinearLayoutCompat layoutEmpty;
    public final LayoutLoadingViewBinding loadingLayout;
    public final BindTicketAlertView reconfirmView;
    private final FrameLayout rootView;

    private ActivityGlimmerBindingTicketsBinding(FrameLayout frameLayout, AppCompatButton appCompatButton, LinearLayoutCompat linearLayoutCompat, AppCompatButton appCompatButton2, AppCompatImageView appCompatImageView, MaterialTextView materialTextView, MaterialTextView materialTextView2, RecyclerView recyclerView, AppCompatImageView appCompatImageView2, MaterialTextView materialTextView3, BindTicketAlertView bindTicketAlertView, LinearLayoutCompat linearLayoutCompat2, LayoutLoadingViewBinding layoutLoadingViewBinding, BindTicketAlertView bindTicketAlertView2) {
        this.rootView = frameLayout;
        this.activateButton = appCompatButton;
        this.activateLayout = linearLayoutCompat;
        this.addTicketButton = appCompatButton2;
        this.backImageView = appCompatImageView;
        this.bindedTicketText = materialTextView;
        this.bindingButton = materialTextView2;
        this.bindingListRecycleView = recyclerView;
        this.emptyImageView = appCompatImageView2;
        this.emptyTextView = materialTextView3;
        this.errorView = bindTicketAlertView;
        this.layoutEmpty = linearLayoutCompat2;
        this.loadingLayout = layoutLoadingViewBinding;
        this.reconfirmView = bindTicketAlertView2;
    }

    public static ActivityGlimmerBindingTicketsBinding bind(View view) {
        View viewFindChildViewById;
        int i = R$id.activate_button;
        AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(view, i);
        if (appCompatButton != null) {
            i = R$id.activate_layout;
            LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
            if (linearLayoutCompat != null) {
                i = R$id.add_ticket_button;
                AppCompatButton appCompatButton2 = (AppCompatButton) ViewBindings.findChildViewById(view, i);
                if (appCompatButton2 != null) {
                    i = R$id.back_image_view;
                    AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                    if (appCompatImageView != null) {
                        i = R$id.binded_ticket_text;
                        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView != null) {
                            i = R$id.binding_button;
                            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView2 != null) {
                                i = R$id.binding_list_recycle_view;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                if (recyclerView != null) {
                                    i = R$id.empty_image_view;
                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                                    if (appCompatImageView2 != null) {
                                        i = R$id.empty_text_view;
                                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                        if (materialTextView3 != null) {
                                            i = R$id.error_view;
                                            BindTicketAlertView bindTicketAlertView = (BindTicketAlertView) ViewBindings.findChildViewById(view, i);
                                            if (bindTicketAlertView != null) {
                                                i = R$id.layout_empty;
                                                LinearLayoutCompat linearLayoutCompat2 = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                                                if (linearLayoutCompat2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.loading_layout))) != null) {
                                                    LayoutLoadingViewBinding layoutLoadingViewBindingBind = LayoutLoadingViewBinding.bind(viewFindChildViewById);
                                                    i = R$id.reconfirm_view;
                                                    BindTicketAlertView bindTicketAlertView2 = (BindTicketAlertView) ViewBindings.findChildViewById(view, i);
                                                    if (bindTicketAlertView2 != null) {
                                                        return new ActivityGlimmerBindingTicketsBinding((FrameLayout) view, appCompatButton, linearLayoutCompat, appCompatButton2, appCompatImageView, materialTextView, materialTextView2, recyclerView, appCompatImageView2, materialTextView3, bindTicketAlertView, linearLayoutCompat2, layoutLoadingViewBindingBind, bindTicketAlertView2);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityGlimmerBindingTicketsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityGlimmerBindingTicketsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.activity_glimmer_binding_tickets, viewGroup, false);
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
