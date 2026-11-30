package com.disney.wdpro.eservices_ui.dine_plans.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.disney.wdpro.eservices_ui.dine_plans.R;
import com.disney.wdpro.eservices_ui.dine_plans.detail.views.EntitlementsLayout;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.GlueTextView;
import com.disney.wdpro.support.widget.SnowballHeader;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes37.dex */
public final class FragmentDinePlansDetailBinding implements a {
    public final Group dinePlansActiveData;
    public final TextView dinePlansDescription;
    public final EntitlementsLayout dinePlansEntitlements;
    public final Group dinePlansHistoryCta;
    public final GlueTextView dinePlansLastUpdated;
    public final VistaRadialLoader dinePlansLoader;
    public final GlueTextView diningPlanHistoryCta;
    public final GlueTextView emptyDinePlans;
    public final Group errorDinePlans;
    public final GlueTextView errorText;
    public final ImageView imageView;
    public final Group lastUpdatedContainer;
    private final NestedScrollView rootView;
    public final SnowballHeader snowballHeader;
    public final View viewDivider2;
    public final View viewDivider3;
    public final View viewDivider4;

    private FragmentDinePlansDetailBinding(NestedScrollView nestedScrollView, Group group, TextView textView, EntitlementsLayout entitlementsLayout, Group group2, GlueTextView glueTextView, VistaRadialLoader vistaRadialLoader, GlueTextView glueTextView2, GlueTextView glueTextView3, Group group3, GlueTextView glueTextView4, ImageView imageView, Group group4, SnowballHeader snowballHeader, View view, View view2, View view3) {
        this.rootView = nestedScrollView;
        this.dinePlansActiveData = group;
        this.dinePlansDescription = textView;
        this.dinePlansEntitlements = entitlementsLayout;
        this.dinePlansHistoryCta = group2;
        this.dinePlansLastUpdated = glueTextView;
        this.dinePlansLoader = vistaRadialLoader;
        this.diningPlanHistoryCta = glueTextView2;
        this.emptyDinePlans = glueTextView3;
        this.errorDinePlans = group3;
        this.errorText = glueTextView4;
        this.imageView = imageView;
        this.lastUpdatedContainer = group4;
        this.snowballHeader = snowballHeader;
        this.viewDivider2 = view;
        this.viewDivider3 = view2;
        this.viewDivider4 = view3;
    }

    public static FragmentDinePlansDetailBinding bind(View view) {
        Group groupA;
        GlueTextView glueTextViewA;
        VistaRadialLoader vistaRadialLoaderA;
        GlueTextView glueTextViewA2;
        GlueTextView glueTextViewA3;
        Group groupA2;
        GlueTextView glueTextViewA4;
        Group groupA3;
        SnowballHeader snowballHeaderA;
        View viewA;
        View viewA2;
        View viewA3;
        int i = R.id.dine_plans_active_data;
        Group groupA4 = b.a(view, i);
        if (groupA4 != null) {
            i = R.id.dine_plans_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.dine_plans_entitlements;
                EntitlementsLayout entitlementsLayout = (EntitlementsLayout) b.a(view, i);
                if (entitlementsLayout != null && (groupA = b.a(view, (i = R.id.dine_plans_history_cta))) != null && (glueTextViewA = b.a(view, (i = R.id.dine_plans_last_updated))) != null && (vistaRadialLoaderA = b.a(view, (i = R.id.dine_plans_loader))) != null && (glueTextViewA2 = b.a(view, (i = R.id.dining_plan_history_cta))) != null && (glueTextViewA3 = b.a(view, (i = R.id.empty_dine_plans))) != null && (groupA2 = b.a(view, (i = R.id.error_dine_plans))) != null && (glueTextViewA4 = b.a(view, (i = R.id.errorText))) != null) {
                    i = R.id.imageView;
                    ImageView imageView = (ImageView) b.a(view, i);
                    if (imageView != null && (groupA3 = b.a(view, (i = R.id.last_updated_container))) != null && (snowballHeaderA = b.a(view, (i = R.id.snowball_header))) != null && (viewA = b.a(view, (i = R.id.view_divider2))) != null && (viewA2 = b.a(view, (i = R.id.view_divider3))) != null && (viewA3 = b.a(view, (i = R.id.view_divider4))) != null) {
                        return new FragmentDinePlansDetailBinding((NestedScrollView) view, groupA4, textView, entitlementsLayout, groupA, glueTextViewA, vistaRadialLoaderA, glueTextViewA2, glueTextViewA3, groupA2, glueTextViewA4, imageView, groupA3, snowballHeaderA, viewA, viewA2, viewA3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentDinePlansDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentDinePlansDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_dine_plans_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public NestedScrollView getRoot() {
        return this.rootView;
    }
}
