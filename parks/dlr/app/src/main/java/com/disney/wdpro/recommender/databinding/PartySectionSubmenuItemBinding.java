package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.ui.common.compose.RecommenderAvatarStackComposeUI;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class PartySectionSubmenuItemBinding implements a {
    public final HyperionButton ctaButton;
    public final RecommenderAvatarStackComposeUI partySection;
    private final LinearLayout rootView;
    public final LinearLayout submenuContainer;
    public final TextView submenuDescription;
    public final TextView submenuTitle;

    private PartySectionSubmenuItemBinding(LinearLayout linearLayout, HyperionButton hyperionButton, RecommenderAvatarStackComposeUI recommenderAvatarStackComposeUI, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.ctaButton = hyperionButton;
        this.partySection = recommenderAvatarStackComposeUI;
        this.submenuContainer = linearLayout2;
        this.submenuDescription = textView;
        this.submenuTitle = textView2;
    }

    public static PartySectionSubmenuItemBinding bind(View view) {
        RecommenderAvatarStackComposeUI recommenderAvatarStackComposeUIA;
        int i = R.id.cta_button;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null && (recommenderAvatarStackComposeUIA = b.a(view, (i = R.id.party_section))) != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.submenu_description;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.submenu_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new PartySectionSubmenuItemBinding(linearLayout, hyperionButtonA, recommenderAvatarStackComposeUIA, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PartySectionSubmenuItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PartySectionSubmenuItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.party_section_submenu_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
