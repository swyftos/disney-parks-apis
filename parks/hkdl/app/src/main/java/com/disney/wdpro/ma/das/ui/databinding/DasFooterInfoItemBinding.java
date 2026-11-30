package com.disney.wdpro.ma.das.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasFooterInfoItemBinding implements a {
    public final LinearLayout footerContainer;
    public final MAAssetView footerImage;
    public final TextView footerMessageText;
    private final LinearLayout rootView;

    private DasFooterInfoItemBinding(LinearLayout linearLayout, LinearLayout linearLayout2, MAAssetView mAAssetView, TextView textView) {
        this.rootView = linearLayout;
        this.footerContainer = linearLayout2;
        this.footerImage = mAAssetView;
        this.footerMessageText = textView;
    }

    public static DasFooterInfoItemBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.footer_image;
        MAAssetView mAAssetViewA = b.a(view, i);
        if (mAAssetViewA != null) {
            i = R.id.footer_message_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new DasFooterInfoItemBinding(linearLayout, linearLayout, mAAssetViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DasFooterInfoItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DasFooterInfoItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.das_footer_info_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
