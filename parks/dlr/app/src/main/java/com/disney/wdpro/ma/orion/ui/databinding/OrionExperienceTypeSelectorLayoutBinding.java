package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.disney.wdpro.ma.orion.ui.R;
import com.google.android.material.tabs.TabLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceTypeSelectorLayoutBinding implements a {
    public final TabLayout experienceTabLayout;
    private final FrameLayout rootView;

    private OrionExperienceTypeSelectorLayoutBinding(FrameLayout frameLayout, TabLayout tabLayout) {
        this.rootView = frameLayout;
        this.experienceTabLayout = tabLayout;
    }

    public static OrionExperienceTypeSelectorLayoutBinding bind(View view) {
        int i = R.id.experienceTabLayout;
        TabLayout tabLayoutA = b.a(view, i);
        if (tabLayoutA != null) {
            return new OrionExperienceTypeSelectorLayoutBinding((FrameLayout) view, tabLayoutA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OrionExperienceTypeSelectorLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OrionExperienceTypeSelectorLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.orion_experience_type_selector_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
