package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineReviewAlcoholCheckBinding implements a {
    public final TextView alcoholCheckText;
    public final CheckBox alcoholCheckbox;
    private final LinearLayout rootView;

    private OppDineReviewAlcoholCheckBinding(LinearLayout linearLayout, TextView textView, CheckBox checkBox) {
        this.rootView = linearLayout;
        this.alcoholCheckText = textView;
        this.alcoholCheckbox = checkBox;
    }

    public static OppDineReviewAlcoholCheckBinding bind(View view) {
        int i = R.id.alcohol_check_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.alcohol_checkbox;
            CheckBox checkBox = (CheckBox) b.a(view, i);
            if (checkBox != null) {
                return new OppDineReviewAlcoholCheckBinding((LinearLayout) view, textView, checkBox);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineReviewAlcoholCheckBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineReviewAlcoholCheckBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_review_alcohol_check, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
