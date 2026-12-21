package com.disney.wdpro.ma.support.list_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.list_ui.R$id;
import com.disney.wdpro.ma.support.list_ui.R$layout;
import com.disney.wdpro.ma.ui.views.MASwitchWithLoader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MaSwitchWithLoaderAdapterBinding implements ViewBinding {
    public final Flow maFlowHelper;
    public final ConstraintLayout maToggleContainer;
    public final TextView maToggleMessage;
    public final MASwitchWithLoader maToggleSwitchWithLoader;
    public final TextView maToggleTitle;
    private final ConstraintLayout rootView;

    private MaSwitchWithLoaderAdapterBinding(ConstraintLayout constraintLayout, Flow flow, ConstraintLayout constraintLayout2, TextView textView, MASwitchWithLoader mASwitchWithLoader, TextView textView2) {
        this.rootView = constraintLayout;
        this.maFlowHelper = flow;
        this.maToggleContainer = constraintLayout2;
        this.maToggleMessage = textView;
        this.maToggleSwitchWithLoader = mASwitchWithLoader;
        this.maToggleTitle = textView2;
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static MaSwitchWithLoaderAdapterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.ma_switch_with_loader_adapter, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static MaSwitchWithLoaderAdapterBinding bind(View view) {
        int i = R$id.maFlowHelper;
        Flow flowFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (flowFindChildViewById != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R$id.maToggleMessage;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R$id.maToggleSwitchWithLoader;
                MASwitchWithLoader mASwitchWithLoader = (MASwitchWithLoader) ViewBindings.findChildViewById(view, i);
                if (mASwitchWithLoader != null) {
                    i = R$id.maToggleTitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        return new MaSwitchWithLoaderAdapterBinding(constraintLayout, flowFindChildViewById, constraintLayout, textView, mASwitchWithLoader, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
