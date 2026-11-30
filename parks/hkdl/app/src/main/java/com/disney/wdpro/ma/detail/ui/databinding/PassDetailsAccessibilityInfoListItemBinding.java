package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.detail.ui.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class PassDetailsAccessibilityInfoListItemBinding implements a {
    public final TextView accessibilityHeading;
    public final RecyclerView accessibilityItemsRecyclerView;
    public final TextView accessibilityNorgieIconView;
    public final View accessibilityOtherInfoHeaderContainer;
    public final TextView accessibilityOtherInfoHeading;
    public final View accessibilityView;
    public final TextView accessibilityWarningDescription;
    public final TextView accessibilityWarningIconView;
    public final TextView accessibilityWarningTitle;
    private final ConstraintLayout rootView;

    private PassDetailsAccessibilityInfoListItemBinding(ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView, TextView textView2, View view, TextView textView3, View view2, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = constraintLayout;
        this.accessibilityHeading = textView;
        this.accessibilityItemsRecyclerView = recyclerView;
        this.accessibilityNorgieIconView = textView2;
        this.accessibilityOtherInfoHeaderContainer = view;
        this.accessibilityOtherInfoHeading = textView3;
        this.accessibilityView = view2;
        this.accessibilityWarningDescription = textView4;
        this.accessibilityWarningIconView = textView5;
        this.accessibilityWarningTitle = textView6;
    }

    public static PassDetailsAccessibilityInfoListItemBinding bind(View view) {
        RecyclerView recyclerViewA;
        View viewA;
        View viewA2;
        int i = R.id.accessibilityHeading;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (recyclerViewA = b.a(view, (i = R.id.accessibilityItemsRecyclerView))) != null) {
            i = R.id.accessibilityNorgieIconView;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null && (viewA = b.a(view, (i = R.id.accessibilityOtherInfoHeaderContainer))) != null) {
                i = R.id.accessibilityOtherInfoHeading;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null && (viewA2 = b.a(view, (i = R.id.accessibilityView))) != null) {
                    i = R.id.accessibilityWarningDescription;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R.id.accessibilityWarningIconView;
                        TextView textView5 = (TextView) b.a(view, i);
                        if (textView5 != null) {
                            i = R.id.accessibilityWarningTitle;
                            TextView textView6 = (TextView) b.a(view, i);
                            if (textView6 != null) {
                                return new PassDetailsAccessibilityInfoListItemBinding((ConstraintLayout) view, textView, recyclerViewA, textView2, viewA, textView3, viewA2, textView4, textView5, textView6);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassDetailsAccessibilityInfoListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassDetailsAccessibilityInfoListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_details_accessibility_info_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
