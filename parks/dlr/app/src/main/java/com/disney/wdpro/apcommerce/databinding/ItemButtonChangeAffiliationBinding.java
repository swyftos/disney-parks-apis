package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemButtonChangeAffiliationBinding implements a {
    public final TextView buttonChangeAffiliation;
    public final View headerTopLine;
    public final ConstraintLayout itemButtonFloridaResidentLayout;
    private final ConstraintLayout rootView;
    public final TextView textviewAffiliationTitle;

    private ItemButtonChangeAffiliationBinding(ConstraintLayout constraintLayout, TextView textView, View view, ConstraintLayout constraintLayout2, TextView textView2) {
        this.rootView = constraintLayout;
        this.buttonChangeAffiliation = textView;
        this.headerTopLine = view;
        this.itemButtonFloridaResidentLayout = constraintLayout2;
        this.textviewAffiliationTitle = textView2;
    }

    public static ItemButtonChangeAffiliationBinding bind(View view) {
        View viewA;
        int i = R.id.button_change_affiliation;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (viewA = b.a(view, (i = R.id.header_top_line))) != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.textview_affiliation_title;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new ItemButtonChangeAffiliationBinding(constraintLayout, textView, viewA, constraintLayout, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemButtonChangeAffiliationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemButtonChangeAffiliationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_button_change_affiliation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
