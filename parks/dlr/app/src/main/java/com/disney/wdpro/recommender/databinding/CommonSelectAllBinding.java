package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class CommonSelectAllBinding implements a {
    public final CheckBox checkBox;
    private final CardView rootView;
    public final CardView selectAllCardview;
    public final LinearLayout selectAllItem;
    public final TextView textView;

    private CommonSelectAllBinding(CardView cardView, CheckBox checkBox, CardView cardView2, LinearLayout linearLayout, TextView textView) {
        this.rootView = cardView;
        this.checkBox = checkBox;
        this.selectAllCardview = cardView2;
        this.selectAllItem = linearLayout;
        this.textView = textView;
    }

    public static CommonSelectAllBinding bind(View view) {
        int i = R.id.checkBox;
        CheckBox checkBox = (CheckBox) b.a(view, i);
        if (checkBox != null) {
            CardView cardView = (CardView) view;
            i = R.id.selectAllItem;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.textView;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    return new CommonSelectAllBinding(cardView, checkBox, cardView, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommonSelectAllBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommonSelectAllBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.common_select_all, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
