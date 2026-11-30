package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.disney.wdpro.ma.orion.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MaReviewExperienceDetailsViewBinding implements a {
    public final TextView experienceInformation;
    public final TextView experienceName;
    public final TextView heightRequirement;
    public final TextView importantDetails;
    public final TextView parkName;
    public final TextView productType;
    private final ConstraintLayout rootView;
    public final Group unavailableGroup;
    public final TextView validOn;

    private MaReviewExperienceDetailsViewBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, Group group, TextView textView7) {
        this.rootView = constraintLayout;
        this.experienceInformation = textView;
        this.experienceName = textView2;
        this.heightRequirement = textView3;
        this.importantDetails = textView4;
        this.parkName = textView5;
        this.productType = textView6;
        this.unavailableGroup = group;
        this.validOn = textView7;
    }

    public static MaReviewExperienceDetailsViewBinding bind(View view) {
        Group groupA;
        int i = R.id.experienceInformation;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.experienceName;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.heightRequirement;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.importantDetails;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R.id.parkName;
                        TextView textView5 = (TextView) b.a(view, i);
                        if (textView5 != null) {
                            i = R.id.productType;
                            TextView textView6 = (TextView) b.a(view, i);
                            if (textView6 != null && (groupA = b.a(view, (i = R.id.unavailableGroup))) != null) {
                                i = R.id.validOn;
                                TextView textView7 = (TextView) b.a(view, i);
                                if (textView7 != null) {
                                    return new MaReviewExperienceDetailsViewBinding((ConstraintLayout) view, textView, textView2, textView3, textView4, textView5, textView6, groupA, textView7);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaReviewExperienceDetailsViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaReviewExperienceDetailsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_review_experience_details_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
