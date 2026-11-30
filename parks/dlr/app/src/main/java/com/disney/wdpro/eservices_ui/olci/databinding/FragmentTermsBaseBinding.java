package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.eservices_ui.olci.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class FragmentTermsBaseBinding implements a {
    public final TextView baseTxtTermsConditions;
    private final ScrollView rootView;

    private FragmentTermsBaseBinding(ScrollView scrollView, TextView textView) {
        this.rootView = scrollView;
        this.baseTxtTermsConditions = textView;
    }

    public static FragmentTermsBaseBinding bind(View view) {
        int i = R.id.base_txt_terms_conditions;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new FragmentTermsBaseBinding((ScrollView) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentTermsBaseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentTermsBaseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_terms_base, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
