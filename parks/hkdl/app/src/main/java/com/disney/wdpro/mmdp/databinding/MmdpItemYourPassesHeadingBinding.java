package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import com.disney.wdpro.mmdp.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpItemYourPassesHeadingBinding implements a {
    public final TextView headerTv;
    private final ConstraintLayout rootView;
    public final MAHyperionButton seePassesInWalletBtn;

    private MmdpItemYourPassesHeadingBinding(ConstraintLayout constraintLayout, TextView textView, MAHyperionButton mAHyperionButton) {
        this.rootView = constraintLayout;
        this.headerTv = textView;
        this.seePassesInWalletBtn = mAHyperionButton;
    }

    public static MmdpItemYourPassesHeadingBinding bind(View view) {
        MAHyperionButton mAHyperionButtonA;
        int i = R.id.headerTv;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null || (mAHyperionButtonA = b.a(view, (i = R.id.seePassesInWalletBtn))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new MmdpItemYourPassesHeadingBinding((ConstraintLayout) view, textView, mAHyperionButtonA);
    }

    public static MmdpItemYourPassesHeadingBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpItemYourPassesHeadingBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_item_your_passes_heading, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
