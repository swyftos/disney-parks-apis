package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTipboardSmartBannerCtaBinding implements a {
    public final LinearLayout orionCtaContainer;
    public final TextView orionCtaMessage;
    public final MAAssetView orionCtaRightCaret;
    private final LinearLayout rootView;

    private OrionTipboardSmartBannerCtaBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, MAAssetView mAAssetView) {
        this.rootView = linearLayout;
        this.orionCtaContainer = linearLayout2;
        this.orionCtaMessage = textView;
        this.orionCtaRightCaret = mAAssetView;
    }

    public static OrionTipboardSmartBannerCtaBinding bind(View view) {
        MAAssetView mAAssetViewA;
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.orion_cta_message;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null || (mAAssetViewA = b.a(view, (i = R.id.orion_cta_right_caret))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new OrionTipboardSmartBannerCtaBinding(linearLayout, linearLayout, textView, mAAssetViewA);
    }

    public static OrionTipboardSmartBannerCtaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionTipboardSmartBannerCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_tipboard_smart_banner_cta, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
