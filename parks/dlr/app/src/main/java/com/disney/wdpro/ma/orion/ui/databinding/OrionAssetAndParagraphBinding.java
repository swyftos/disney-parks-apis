package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionAssetAndParagraphBinding implements a {
    public final MAAssetView bulletIcon;
    public final TextView paragraphBody;
    public final TextView paragraphHeader;
    public final LinearLayout paragraphId;
    public final TextView paragraphLink;
    private final ConstraintLayout rootView;

    private OrionAssetAndParagraphBinding(ConstraintLayout constraintLayout, MAAssetView mAAssetView, TextView textView, TextView textView2, LinearLayout linearLayout, TextView textView3) {
        this.rootView = constraintLayout;
        this.bulletIcon = mAAssetView;
        this.paragraphBody = textView;
        this.paragraphHeader = textView2;
        this.paragraphId = linearLayout;
        this.paragraphLink = textView3;
    }

    public static OrionAssetAndParagraphBinding bind(View view) {
        int i = R.id.bulletIcon;
        MAAssetView mAAssetViewA = b.a(view, i);
        if (mAAssetViewA != null) {
            i = R.id.paragraphBody;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.paragraphHeader;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.paragraphId;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.paragraphLink;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new OrionAssetAndParagraphBinding((ConstraintLayout) view, mAAssetViewA, textView, textView2, linearLayout, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionAssetAndParagraphBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionAssetAndParagraphBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_asset_and_paragraph, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
