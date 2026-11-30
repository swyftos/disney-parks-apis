package com.disney.hkdlcore.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class TermsAndConditionsFragmentBinding implements a {
    public final TextView content;
    public final ScrollView contentContainer;
    public final EmptyViewBinding emptyView;
    private final ConstraintLayout rootView;
    public final HKDLToolbar toolBar;

    private TermsAndConditionsFragmentBinding(ConstraintLayout constraintLayout, TextView textView, ScrollView scrollView, EmptyViewBinding emptyViewBinding, HKDLToolbar hKDLToolbar) {
        this.rootView = constraintLayout;
        this.content = textView;
        this.contentContainer = scrollView;
        this.emptyView = emptyViewBinding;
        this.toolBar = hKDLToolbar;
    }

    public static TermsAndConditionsFragmentBinding bind(View view) {
        View viewA;
        int i = R.id.content;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.contentContainer;
            ScrollView scrollView = (ScrollView) b.a(view, i);
            if (scrollView != null && (viewA = b.a(view, (i = R.id.emptyView))) != null) {
                EmptyViewBinding emptyViewBindingBind = EmptyViewBinding.bind(viewA);
                i = R.id.toolBar;
                HKDLToolbar hKDLToolbar = (HKDLToolbar) b.a(view, i);
                if (hKDLToolbar != null) {
                    return new TermsAndConditionsFragmentBinding((ConstraintLayout) view, textView, scrollView, emptyViewBindingBind, hKDLToolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static TermsAndConditionsFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TermsAndConditionsFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.terms_and_conditions_fragment, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
