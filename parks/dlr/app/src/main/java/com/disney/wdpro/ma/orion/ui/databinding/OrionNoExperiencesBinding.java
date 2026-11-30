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
public final class OrionNoExperiencesBinding implements a {
    public final ConstraintLayout clTextContainer;
    public final TextView noExperiencesCta;
    public final TextView noExperiencesText;
    private final ConstraintLayout rootView;

    private OrionNoExperiencesBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.clTextContainer = constraintLayout2;
        this.noExperiencesCta = textView;
        this.noExperiencesText = textView2;
    }

    public static OrionNoExperiencesBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.noExperiencesCta;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.noExperiencesText;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new OrionNoExperiencesBinding(constraintLayout, constraintLayout, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionNoExperiencesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionNoExperiencesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_no_experiences, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
