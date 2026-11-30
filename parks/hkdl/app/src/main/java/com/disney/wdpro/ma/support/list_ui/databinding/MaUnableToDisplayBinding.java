package com.disney.wdpro.ma.support.list_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.list_ui.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
public final class MaUnableToDisplayBinding implements a {
    public final TextView iconDescription;
    public final MAAssetView iconImageView;
    private final LinearLayout rootView;

    private MaUnableToDisplayBinding(LinearLayout linearLayout, TextView textView, MAAssetView mAAssetView) {
        this.rootView = linearLayout;
        this.iconDescription = textView;
        this.iconImageView = mAAssetView;
    }

    public static MaUnableToDisplayBinding bind(View view) {
        MAAssetView mAAssetViewA;
        int i = R.id.iconDescription;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null || (mAAssetViewA = b.a(view, (i = R.id.iconImageView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new MaUnableToDisplayBinding((LinearLayout) view, textView, mAAssetViewA);
    }

    public static MaUnableToDisplayBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaUnableToDisplayBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_unable_to_display, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
