package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.ui.utils.LockSwipeViewPager;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class FragmentPreplanningBinding implements a {
    public final TextView fragmentNameDisplay;
    public final FrameLayout problemFragmentContainer;
    private final ConstraintLayout rootView;
    public final LockSwipeViewPager viewPager;

    private FragmentPreplanningBinding(ConstraintLayout constraintLayout, TextView textView, FrameLayout frameLayout, LockSwipeViewPager lockSwipeViewPager) {
        this.rootView = constraintLayout;
        this.fragmentNameDisplay = textView;
        this.problemFragmentContainer = frameLayout;
        this.viewPager = lockSwipeViewPager;
    }

    public static FragmentPreplanningBinding bind(View view) {
        LockSwipeViewPager lockSwipeViewPagerA;
        int i = R.id.fragment_name_display;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.problem_fragment_container;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null && (lockSwipeViewPagerA = b.a(view, (i = R.id.view_pager))) != null) {
                return new FragmentPreplanningBinding((ConstraintLayout) view, textView, frameLayout, lockSwipeViewPagerA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentPreplanningBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPreplanningBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_preplanning, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
