package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import com.disney.wdpro.support.dashboard.PillButton;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class FragmentArBipaConsentBinding implements a {
    public final PillButton buttonAccept;
    public final HyperionButton buttonDecline;
    public final DisneyCheckBox checkBoxTerms;
    private final ConstraintLayout rootView;
    public final NestedScrollView scrollViewTerms;
    public final TextView textViewBody;
    public final TextView textViewTitle;

    private FragmentArBipaConsentBinding(ConstraintLayout constraintLayout, PillButton pillButton, HyperionButton hyperionButton, DisneyCheckBox disneyCheckBox, NestedScrollView nestedScrollView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.buttonAccept = pillButton;
        this.buttonDecline = hyperionButton;
        this.checkBoxTerms = disneyCheckBox;
        this.scrollViewTerms = nestedScrollView;
        this.textViewBody = textView;
        this.textViewTitle = textView2;
    }

    public static FragmentArBipaConsentBinding bind(View view) {
        HyperionButton hyperionButtonA;
        DisneyCheckBox disneyCheckBoxA;
        NestedScrollView nestedScrollViewA;
        int i = R.id.buttonAccept;
        PillButton pillButtonA = b.a(view, i);
        if (pillButtonA != null && (hyperionButtonA = b.a(view, (i = R.id.buttonDecline))) != null && (disneyCheckBoxA = b.a(view, (i = R.id.checkBoxTerms))) != null && (nestedScrollViewA = b.a(view, (i = R.id.scrollViewTerms))) != null) {
            i = R.id.textViewBody;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.textViewTitle;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new FragmentArBipaConsentBinding((ConstraintLayout) view, pillButtonA, hyperionButtonA, disneyCheckBoxA, nestedScrollViewA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentArBipaConsentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentArBipaConsentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ar_bipa_consent, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
