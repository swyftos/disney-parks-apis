package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.mmdp.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpBulletPointsItemBinding implements a {
    public final TextView landingFeatureItemTitle;
    private final LinearLayout rootView;

    private MmdpBulletPointsItemBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.landingFeatureItemTitle = textView;
    }

    public static MmdpBulletPointsItemBinding bind(View view) {
        int i = R.id.landingFeatureItemTitle;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new MmdpBulletPointsItemBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpBulletPointsItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpBulletPointsItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_bullet_points_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
