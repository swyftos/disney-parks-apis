package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.support.widget.CircleImageView;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MaReplacementExperienceInfoBinding implements a {
    public final CircleImageView experienceImageView;
    public final Barrier experienceInfoBarrier;
    public final TextView experienceLocation;
    public final TextView experienceNameTextView;
    private final ConstraintLayout rootView;

    private MaReplacementExperienceInfoBinding(ConstraintLayout constraintLayout, CircleImageView circleImageView, Barrier barrier, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.experienceImageView = circleImageView;
        this.experienceInfoBarrier = barrier;
        this.experienceLocation = textView;
        this.experienceNameTextView = textView2;
    }

    public static MaReplacementExperienceInfoBinding bind(View view) {
        Barrier barrierA;
        int i = R.id.experienceImageView;
        CircleImageView circleImageViewA = b.a(view, i);
        if (circleImageViewA != null && (barrierA = b.a(view, (i = R.id.experienceInfoBarrier))) != null) {
            i = R.id.experienceLocation;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.experienceNameTextView;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new MaReplacementExperienceInfoBinding((ConstraintLayout) view, circleImageViewA, barrierA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaReplacementExperienceInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaReplacementExperienceInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_replacement_experience_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
