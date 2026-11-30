package com.disney.wdpro.ma.support.list_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.ui.views.MASwitchWithLoader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaSwitchWithLoaderAdapterBinding implements a {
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

    public static MaSwitchWithLoaderAdapterBinding bind(View view) {
        MASwitchWithLoader mASwitchWithLoaderA;
        int i = R.id.maFlowHelper;
        Flow flowA = b.a(view, i);
        if (flowA != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.maToggleMessage;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (mASwitchWithLoaderA = b.a(view, (i = R.id.maToggleSwitchWithLoader))) != null) {
                i = R.id.maToggleTitle;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new MaSwitchWithLoaderAdapterBinding(constraintLayout, flowA, constraintLayout, textView, mASwitchWithLoaderA, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaSwitchWithLoaderAdapterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaSwitchWithLoaderAdapterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_switch_with_loader_adapter, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
