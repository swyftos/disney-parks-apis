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
public final class MaImageWithMessageBinding implements a {
    public final MAAssetView maImageWithMessageImage;
    public final LinearLayout maImageWithMessageItemContainer;
    public final TextView maImageWithMessageText;
    private final LinearLayout rootView;

    private MaImageWithMessageBinding(LinearLayout linearLayout, MAAssetView mAAssetView, LinearLayout linearLayout2, TextView textView) {
        this.rootView = linearLayout;
        this.maImageWithMessageImage = mAAssetView;
        this.maImageWithMessageItemContainer = linearLayout2;
        this.maImageWithMessageText = textView;
    }

    public static MaImageWithMessageBinding bind(View view) {
        int i = R.id.ma_image_with_message_image;
        MAAssetView mAAssetViewA = b.a(view, i);
        if (mAAssetViewA != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i2 = R.id.ma_image_with_message_text;
            TextView textView = (TextView) b.a(view, i2);
            if (textView != null) {
                return new MaImageWithMessageBinding(linearLayout, mAAssetViewA, linearLayout, textView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaImageWithMessageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaImageWithMessageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_image_with_message, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
