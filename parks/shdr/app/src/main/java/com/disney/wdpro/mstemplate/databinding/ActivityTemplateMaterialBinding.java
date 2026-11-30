package com.disney.wdpro.mstemplate.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.view.DynamicSizingTextView;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityTemplateMaterialBinding implements ViewBinding {
    public final ConstraintLayout constraintLayoutClipLayout;
    public final IncludeBaseTitleBinding includeTitle;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final TabLayout tabLayout;
    public final DynamicSizingTextView textNext;
    public final AppCompatTextView textSelectClipCount;
    public final ViewPager2 viewPager2;

    private ActivityTemplateMaterialBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, IncludeBaseTitleBinding includeBaseTitleBinding, RecyclerView recyclerView, TabLayout tabLayout, DynamicSizingTextView dynamicSizingTextView, AppCompatTextView appCompatTextView, ViewPager2 viewPager2) {
        this.rootView = constraintLayout;
        this.constraintLayoutClipLayout = constraintLayout2;
        this.includeTitle = includeBaseTitleBinding;
        this.recyclerView = recyclerView;
        this.tabLayout = tabLayout;
        this.textNext = dynamicSizingTextView;
        this.textSelectClipCount = appCompatTextView;
        this.viewPager2 = viewPager2;
    }

    public static ActivityTemplateMaterialBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.constraintLayout_clip_layout;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.include_title))) != null) {
            IncludeBaseTitleBinding includeBaseTitleBindingBind = IncludeBaseTitleBinding.bind(viewFindChildViewById);
            i = R.id.recyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.tabLayout;
                TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i);
                if (tabLayout != null) {
                    i = R.id.text_next;
                    DynamicSizingTextView dynamicSizingTextView = (DynamicSizingTextView) ViewBindings.findChildViewById(view, i);
                    if (dynamicSizingTextView != null) {
                        i = R.id.text_select_clip_count;
                        AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                        if (appCompatTextView != null) {
                            i = R.id.viewPager2;
                            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i);
                            if (viewPager2 != null) {
                                return new ActivityTemplateMaterialBinding((ConstraintLayout) view, constraintLayout, includeBaseTitleBindingBind, recyclerView, tabLayout, dynamicSizingTextView, appCompatTextView, viewPager2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityTemplateMaterialBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityTemplateMaterialBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_template_material, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
