package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLandingBulletBinding implements a {
    public final ConstraintLayout bulletContainer;
    public final MAAssetView bulletIcon;
    public final TextView bulletText;
    private final ConstraintLayout rootView;

    private OrionLandingBulletBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, MAAssetView mAAssetView, TextView textView) {
        this.rootView = constraintLayout;
        this.bulletContainer = constraintLayout2;
        this.bulletIcon = mAAssetView;
        this.bulletText = textView;
    }

    public static OrionLandingBulletBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.bulletIcon;
        MAAssetView mAAssetViewA = b.a(view, i);
        if (mAAssetViewA != null) {
            i = R.id.bulletText;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new OrionLandingBulletBinding(constraintLayout, constraintLayout, mAAssetViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionLandingBulletBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionLandingBulletBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_landing_bullet, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
