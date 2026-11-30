package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppDineMenuFooterDinePlansSectionBinding implements a {
    public final TextView menuFooterDinePlanDesc1;
    public final TextView menuFooterDinePlanDesc2;
    public final LinearLayout menuFooterDinePlanPolicyContainer;
    public final View menuFooterDinePlanPolicyContainerTopDivider;
    public final TextView menuFooterDinePlanTitle;
    private final LinearLayout rootView;

    private OppDineMenuFooterDinePlansSectionBinding(LinearLayout linearLayout, TextView textView, TextView textView2, LinearLayout linearLayout2, View view, TextView textView3) {
        this.rootView = linearLayout;
        this.menuFooterDinePlanDesc1 = textView;
        this.menuFooterDinePlanDesc2 = textView2;
        this.menuFooterDinePlanPolicyContainer = linearLayout2;
        this.menuFooterDinePlanPolicyContainerTopDivider = view;
        this.menuFooterDinePlanTitle = textView3;
    }

    public static OppDineMenuFooterDinePlansSectionBinding bind(View view) {
        View viewA;
        int i = R.id.menu_footer_dine_plan_desc_1;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.menu_footer_dine_plan_desc_2;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.menu_footer_dine_plan_policy_container;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null && (viewA = b.a(view, (i = R.id.menu_footer_dine_plan_policy_container_top_divider))) != null) {
                    i = R.id.menu_footer_dine_plan_title;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new OppDineMenuFooterDinePlansSectionBinding((LinearLayout) view, textView, textView2, linearLayout, viewA, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static OppDineMenuFooterDinePlansSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OppDineMenuFooterDinePlansSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.opp_dine_menu_footer_dine_plans_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
