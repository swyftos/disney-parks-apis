package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class CommonSectionHeaderBinding implements a {
    public final View bottomShadow;
    private final LinearLayout rootView;
    public final LinearLayout sectionHeader;
    public final LinearLayout sectionHeaderInnerLayout;
    public final TextView subtitleText;
    public final TextView titleText;

    private CommonSectionHeaderBinding(LinearLayout linearLayout, View view, LinearLayout linearLayout2, LinearLayout linearLayout3, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.bottomShadow = view;
        this.sectionHeader = linearLayout2;
        this.sectionHeaderInnerLayout = linearLayout3;
        this.subtitleText = textView;
        this.titleText = textView2;
    }

    public static CommonSectionHeaderBinding bind(View view) {
        int i = R.id.bottomShadow;
        View viewA = b.a(view, i);
        if (viewA != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.sectionHeaderInnerLayout;
            LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
            if (linearLayout2 != null) {
                i = R.id.subtitleText;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.titleText;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new CommonSectionHeaderBinding(linearLayout, viewA, linearLayout, linearLayout2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommonSectionHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommonSectionHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.common_section_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
