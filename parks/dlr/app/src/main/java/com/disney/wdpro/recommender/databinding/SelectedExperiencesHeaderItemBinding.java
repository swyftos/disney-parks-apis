package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class SelectedExperiencesHeaderItemBinding implements a {
    public final ConstraintLayout noSelectionsDescriptionContainer;
    private final LinearLayout rootView;
    public final TextView selectedExperiencesHeaderTitle;
    public final TextView selectionsDescription;

    private SelectedExperiencesHeaderItemBinding(LinearLayout linearLayout, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.noSelectionsDescriptionContainer = constraintLayout;
        this.selectedExperiencesHeaderTitle = textView;
        this.selectionsDescription = textView2;
    }

    public static SelectedExperiencesHeaderItemBinding bind(View view) {
        int i = R.id.no_selections_description_container;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null) {
            i = R.id.selectedExperiencesHeaderTitle;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.selections_description;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new SelectedExperiencesHeaderItemBinding((LinearLayout) view, constraintLayoutA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SelectedExperiencesHeaderItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SelectedExperiencesHeaderItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.selected_experiences_header_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
