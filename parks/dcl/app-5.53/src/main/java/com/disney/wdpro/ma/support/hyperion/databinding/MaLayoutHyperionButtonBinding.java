package com.disney.wdpro.ma.support.hyperion.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.hyperion.R$id;
import com.disney.wdpro.ma.support.hyperion.R$layout;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MaLayoutHyperionButtonBinding implements ViewBinding {
    public final MaterialCardView buttonContainerCard;
    public final MAAssetView buttonIcon;
    public final TextView buttonText;
    public final Flow flowHelper;
    private final MaterialCardView rootView;
    public final ConstraintLayout widgetsContainerCl;

    private MaLayoutHyperionButtonBinding(MaterialCardView materialCardView, MaterialCardView materialCardView2, MAAssetView mAAssetView, TextView textView, Flow flow, ConstraintLayout constraintLayout) {
        this.rootView = materialCardView;
        this.buttonContainerCard = materialCardView2;
        this.buttonIcon = mAAssetView;
        this.buttonText = textView;
        this.flowHelper = flow;
        this.widgetsContainerCl = constraintLayout;
    }

    public static MaLayoutHyperionButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.ma_layout_hyperion_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static MaLayoutHyperionButtonBinding bind(View view) {
        Flow flowFindChildViewById;
        ConstraintLayout constraintLayoutFindChildViewById;
        MaterialCardView materialCardView = (MaterialCardView) view;
        int i = R$id.buttonIcon;
        MAAssetView mAAssetView = (MAAssetView) ViewBindings.findChildViewById(view, i);
        if (mAAssetView != null) {
            i = R$id.buttonText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null && (flowFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.flowHelper))) != null && (constraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.widgetsContainerCl))) != null) {
                return new MaLayoutHyperionButtonBinding(materialCardView, materialCardView, mAAssetView, textView, flowFindChildViewById, constraintLayoutFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
