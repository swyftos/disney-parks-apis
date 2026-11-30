package com.disney.wdpro.mmdp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class MmdpChangeDesignBottomSheetBinding implements a {
    public final RecyclerView designCategoryListRecycler;
    public final FrameLayout headerContainer;
    private final ConstraintLayout rootView;
    public final TextView selectThemeTitle;
    public final TextView submitChangesButton;

    private MmdpChangeDesignBottomSheetBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView, FrameLayout frameLayout, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.designCategoryListRecycler = recyclerView;
        this.headerContainer = frameLayout;
        this.selectThemeTitle = textView;
        this.submitChangesButton = textView2;
    }

    public static MmdpChangeDesignBottomSheetBinding bind(View view) {
        int i = R.id.designCategoryListRecycler;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            i = R.id.headerContainer;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                i = R.id.selectThemeTitle;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.submitChangesButton;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        return new MmdpChangeDesignBottomSheetBinding((ConstraintLayout) view, recyclerViewA, frameLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MmdpChangeDesignBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MmdpChangeDesignBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.mmdp_change_design_bottom_sheet, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
