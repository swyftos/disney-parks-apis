package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludeAdmissionViewBinding implements a {
    public final LinearLayout admissionContainer;
    public final TextView admissionCtaDescription;
    public final TextView admissionCtaIcon;
    public final LinearLayout admissionCtaLayout;
    public final TextView admissionHeader;
    public final TextView noAdmissionMessage;
    private final LinearLayout rootView;

    private IncludeAdmissionViewBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, LinearLayout linearLayout3, TextView textView3, TextView textView4) {
        this.rootView = linearLayout;
        this.admissionContainer = linearLayout2;
        this.admissionCtaDescription = textView;
        this.admissionCtaIcon = textView2;
        this.admissionCtaLayout = linearLayout3;
        this.admissionHeader = textView3;
        this.noAdmissionMessage = textView4;
    }

    public static IncludeAdmissionViewBinding bind(View view) {
        int i = R.id.admission_container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.admission_cta_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.admission_cta_icon;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.admission_cta_layout;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.admission_header;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.no_admission_message;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                return new IncludeAdmissionViewBinding((LinearLayout) view, linearLayout, textView, textView2, linearLayout2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeAdmissionViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeAdmissionViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_admission_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
