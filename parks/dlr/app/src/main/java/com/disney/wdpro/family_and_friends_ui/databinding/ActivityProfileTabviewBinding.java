package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.SlidingTabLayout;
import com.disney.wdpro.support.widget.SnowballHeader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ActivityProfileTabviewBinding implements a {
    public final FrameLayout fragmentContainer;
    private final FrameLayout rootView;
    public final SnowballHeader snowballHeader;
    public final FrameLayout tabContainer;
    public final SlidingTabLayout tabs;
    public final ViewPager vpProfileLanding;

    private ActivityProfileTabviewBinding(FrameLayout frameLayout, FrameLayout frameLayout2, SnowballHeader snowballHeader, FrameLayout frameLayout3, SlidingTabLayout slidingTabLayout, ViewPager viewPager) {
        this.rootView = frameLayout;
        this.fragmentContainer = frameLayout2;
        this.snowballHeader = snowballHeader;
        this.tabContainer = frameLayout3;
        this.tabs = slidingTabLayout;
        this.vpProfileLanding = viewPager;
    }

    public static ActivityProfileTabviewBinding bind(View view) {
        SnowballHeader snowballHeaderA;
        ViewPager viewPagerA;
        int i = R.id.fragment_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null && (snowballHeaderA = b.a(view, (i = R.id.snowball_header))) != null) {
            i = R.id.tabContainer;
            FrameLayout frameLayout2 = (FrameLayout) b.a(view, i);
            if (frameLayout2 != null) {
                i = R.id.tabs;
                SlidingTabLayout slidingTabLayout = (SlidingTabLayout) b.a(view, i);
                if (slidingTabLayout != null && (viewPagerA = b.a(view, (i = R.id.vp_profile_landing))) != null) {
                    return new ActivityProfileTabviewBinding((FrameLayout) view, frameLayout, snowballHeaderA, frameLayout2, slidingTabLayout, viewPagerA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityProfileTabviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityProfileTabviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_profile_tabview, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
