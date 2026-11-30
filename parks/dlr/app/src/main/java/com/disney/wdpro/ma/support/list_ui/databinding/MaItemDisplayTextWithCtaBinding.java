package com.disney.wdpro.ma.support.list_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.list_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaItemDisplayTextWithCtaBinding implements a {
    public final ConstraintLayout clTextContainer;
    public final TextView maCtaText;
    private final ConstraintLayout rootView;
    public final TextView tvTextToDisplay;

    private MaItemDisplayTextWithCtaBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.clTextContainer = constraintLayout2;
        this.maCtaText = textView;
        this.tvTextToDisplay = textView2;
    }

    public static MaItemDisplayTextWithCtaBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.ma_cta_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.tv_text_to_display;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new MaItemDisplayTextWithCtaBinding(constraintLayout, constraintLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaItemDisplayTextWithCtaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaItemDisplayTextWithCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_item_display_text_with_cta, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
