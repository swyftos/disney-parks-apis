package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemAffiliationBinding implements a {
    public final RadioButton radiobuttonAffiliation;
    private final RelativeLayout rootView;
    public final TextView textViewDescription;
    public final TextView textviewTitle;

    private ItemAffiliationBinding(RelativeLayout relativeLayout, RadioButton radioButton, TextView textView, TextView textView2) {
        this.rootView = relativeLayout;
        this.radiobuttonAffiliation = radioButton;
        this.textViewDescription = textView;
        this.textviewTitle = textView2;
    }

    public static ItemAffiliationBinding bind(View view) {
        int i = R.id.radiobutton_affiliation;
        RadioButton radioButton = (RadioButton) b.a(view, i);
        if (radioButton != null) {
            i = R.id.textView_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.textview_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new ItemAffiliationBinding((RelativeLayout) view, radioButton, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemAffiliationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemAffiliationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_affiliation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
