package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionContactUsSectionBinding implements a {
    public final TextView contactUsDescriptionTextView;
    public final TextView contactUsTextView;
    private final ConstraintLayout rootView;

    private OrionContactUsSectionBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.contactUsDescriptionTextView = textView;
        this.contactUsTextView = textView2;
    }

    public static OrionContactUsSectionBinding bind(View view) {
        int i = R.id.contactUsDescriptionTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.contactUsTextView;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OrionContactUsSectionBinding((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionContactUsSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionContactUsSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_contact_us_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
