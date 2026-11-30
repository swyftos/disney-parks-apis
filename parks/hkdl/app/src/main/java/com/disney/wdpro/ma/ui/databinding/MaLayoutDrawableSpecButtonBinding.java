package com.disney.wdpro.ma.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.ui.R;
import com.google.android.material.card.MaterialCardView;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class MaLayoutDrawableSpecButtonBinding implements a {
    public final MaterialCardView buttonContainerCard;
    public final MAAssetView buttonIcon;
    public final TextView buttonText;
    public final Flow flowHelper;
    private final MaterialCardView rootView;
    public final ConstraintLayout widgetsContainerCl;

    private MaLayoutDrawableSpecButtonBinding(MaterialCardView materialCardView, MaterialCardView materialCardView2, MAAssetView mAAssetView, TextView textView, Flow flow, ConstraintLayout constraintLayout) {
        this.rootView = materialCardView;
        this.buttonContainerCard = materialCardView2;
        this.buttonIcon = mAAssetView;
        this.buttonText = textView;
        this.flowHelper = flow;
        this.widgetsContainerCl = constraintLayout;
    }

    public static MaLayoutDrawableSpecButtonBinding bind(View view) {
        Flow flowA;
        ConstraintLayout constraintLayoutA;
        MaterialCardView materialCardView = (MaterialCardView) view;
        int i = R.id.buttonIcon;
        MAAssetView mAAssetViewA = b.a(view, i);
        if (mAAssetViewA != null) {
            i = R.id.buttonText;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (flowA = b.a(view, (i = R.id.flowHelper))) != null && (constraintLayoutA = b.a(view, (i = R.id.widgetsContainerCl))) != null) {
                return new MaLayoutDrawableSpecButtonBinding(materialCardView, materialCardView, mAAssetViewA, textView, flowA, constraintLayoutA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaLayoutDrawableSpecButtonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaLayoutDrawableSpecButtonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_layout_drawable_spec_button, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MaterialCardView getRoot() {
        return this.rootView;
    }
}
