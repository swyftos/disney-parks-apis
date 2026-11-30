package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewMagicBandsBinding implements a {
    public final Button btnEditMagicBandsOptOut;
    public final TextView reviewMagicBandsDescription;
    public final TextView reviewMbTitle;
    private final ConstraintLayout rootView;

    private ReviewMagicBandsBinding(ConstraintLayout constraintLayout, Button button, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.btnEditMagicBandsOptOut = button;
        this.reviewMagicBandsDescription = textView;
        this.reviewMbTitle = textView2;
    }

    public static ReviewMagicBandsBinding bind(View view) {
        int i = R.id.btn_edit_magic_bands_opt_out;
        Button button = (Button) b.a(view, i);
        if (button != null) {
            i = R.id.review_magic_bands_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.review_mb_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new ReviewMagicBandsBinding((ConstraintLayout) view, button, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ReviewMagicBandsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ReviewMagicBandsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.review_magic_bands, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
