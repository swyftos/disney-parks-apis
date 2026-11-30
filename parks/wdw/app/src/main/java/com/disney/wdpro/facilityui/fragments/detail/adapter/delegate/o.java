package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityPolicy;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.i2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.facilityui.p2;
import com.disney.wdpro.support.widget.ExpandableView;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import yo.AccessibilityInfoItem;

/* JADX INFO: loaded from: classes3.dex */
public class o implements com.disney.wdpro.commons.adapter.c<a, AccessibilityInfoItem> {
    public static final String EXPANDABLE_VIEW_GUEST_POLICY_TYPE = "GUEST_PASS";
    private final qo.c analyticsTracker;
    private final Context context;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;
    private Typeface twdcFontRomanTypeface;

    public class a extends RecyclerView.g0 {
        LinearLayout accessibilityContainer;
        View accessibilityHeader;
        View collapsedView;
        ExpandableView expandableView;
        LinearLayout guestPoliciesContainer;
        View guestPoliciesHeader;
        LinearLayout interestsContainer;
        View interestsHeader;
        LinearLayout thrillLevelWarningContainer;
        TextView txtWarningMessage;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(m2.finderitem_row_accessibility_info, viewGroup, false));
            this.expandableView = ((RecyclerView.g0) this).itemView;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(m2.finder_detail_guest_policies_details, (ViewGroup) this.expandableView, false);
            this.collapsedView = viewInflate;
            this.accessibilityContainer = (LinearLayout) viewInflate.findViewById(k2.finder_detail_guest_policies_accessibility_container);
            this.interestsContainer = (LinearLayout) this.collapsedView.findViewById(k2.finder_detail_guest_policies_interests);
            LinearLayout linearLayout = (LinearLayout) this.collapsedView.findViewById(k2.finder_detail_health_warning_container);
            this.thrillLevelWarningContainer = linearLayout;
            this.txtWarningMessage = (TextView) linearLayout.findViewById(k2.finder_detail_health_warning_text);
            this.interestsHeader = this.collapsedView.findViewById(k2.finder_detail_guest_policies_interests_header);
            this.accessibilityHeader = this.collapsedView.findViewById(k2.finder_detail_guest_policies_accessibility_header);
            this.guestPoliciesContainer = (LinearLayout) this.collapsedView.findViewById(k2.finder_detail_guest_policies_container);
            this.guestPoliciesHeader = this.collapsedView.findViewById(k2.finder_detail_guest_policies_header);
        }
    }

    @Inject
    public o(Context context, qo.c cVar, com.disney.wdpro.commons.utils.l lVar) {
        this.context = context;
        this.analyticsTracker = cVar;
        this.glueTextUtil = lVar;
    }

    private void b(ViewGroup viewGroup, gp.a aVar, LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(m2.finder_detail_guest_policies_accessibility_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(k2.finder_detail_bullet_text);
        TextView textView2 = (TextView) viewInflate.findViewById(k2.finder_detail_guest_policies_icon);
        textView.setText(aVar.getDisplayString());
        textView.setTypeface(this.twdcFontRomanTypeface);
        textView2.setText(aVar.getIconResourceId());
        textView2.setTextColor(androidx.core.content.a.getColor(this.context, g2.text_dark_blue));
        textView2.setTypeface(l4.h.h(this.context, j2.peptasia), p2.Peptasia_DetailHeader);
        viewGroup.addView(viewInflate);
    }

    private void c(ViewGroup viewGroup, FacilityPolicy facilityPolicy, LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(m2.finder_detail_expandable_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(k2.finder_detail_bullet_text);
        TextView textView2 = (TextView) viewInflate.findViewById(k2.finder_detail_bullet);
        textView.setText(facilityPolicy.getText());
        textView.setTypeface(this.twdcFontRomanTypeface);
        textView2.setTypeface(this.twdcFontRomanTypeface);
        viewGroup.addView(viewInflate);
    }

    private void d(ViewGroup viewGroup, FacilityFacet facilityFacet, LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(m2.finder_detail_expandable_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(k2.finder_detail_bullet);
        TextView textView2 = (TextView) viewInflate.findViewById(k2.finder_detail_bullet_text);
        textView2.setText(facilityFacet.getValue());
        textView2.setTypeface(this.twdcFontRomanTypeface);
        textView.setTypeface(this.twdcFontRomanTypeface);
        viewGroup.addView(viewInflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(gp.x xVar, ExpandableView expandableView, boolean z) {
        this.analyticsTracker.b(z ? "GuestPoliciesAndAccess_Expand" : "GuestPoliciesAndAccess_Collapse", new qo.g(xVar));
    }

    private void h(a aVar, List<gp.a> list, List<FacilityFacet> list2, List<FacilityPolicy> list3, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        this.twdcFontRomanTypeface = com.disney.wdpro.support.font.a.g(this.context);
        if (list.isEmpty()) {
            aVar.accessibilityHeader.setVisibility(8);
            aVar.accessibilityContainer.setVisibility(8);
        } else {
            aVar.accessibilityContainer.removeAllViews();
            Iterator<gp.a> it = list.iterator();
            while (it.hasNext()) {
                b(aVar.accessibilityContainer, it.next(), layoutInflaterFrom);
            }
        }
        if (list2 == null || list2.isEmpty()) {
            aVar.interestsHeader.setVisibility(8);
            aVar.interestsContainer.setVisibility(8);
        } else {
            aVar.interestsContainer.removeAllViews();
            Iterator<FacilityFacet> it2 = list2.iterator();
            while (it2.hasNext()) {
                d(aVar.interestsContainer, it2.next(), layoutInflaterFrom);
            }
        }
        if (list3 == null || list3.isEmpty()) {
            aVar.guestPoliciesHeader.setVisibility(8);
            aVar.guestPoliciesContainer.setVisibility(8);
        } else {
            aVar.guestPoliciesContainer.removeAllViews();
            Iterator<FacilityPolicy> it3 = list3.iterator();
            while (it3.hasNext()) {
                c(aVar.guestPoliciesContainer, it3.next(), layoutInflaterFrom);
            }
        }
        if (i != -1) {
            aVar.thrillLevelWarningContainer.setVisibility(0);
            TextView textView = aVar.txtWarningMessage;
            if (textView != null) {
                textView.setText(this.glueTextUtil.c(this.context.getString(i)));
            }
        }
        aVar.expandableView.setTagString(EXPANDABLE_VIEW_GUEST_POLICY_TYPE);
        aVar.expandableView.p(this.glueTextUtil.c(this.context.getString(o2.cb_finder_detail_guest_policy)), i2.ic_det_arrow_down_blue, i2.ic_det_arrow_up_blue, androidx.core.content.a.getColor(this.context, g2.disney_blue), aVar.collapsedView, new i80.a(aVar.expandableView));
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, AccessibilityInfoItem accessibilityInfoItem) {
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel = accessibilityInfoItem.getFinderDetailViewModel();
        h(aVar, finderDetailViewModel.c(), finderDetailViewModel.g(gp.j.a.INTERESTS), finderDetailViewModel.m().d(), finderDetailViewModel.t());
        final gp.x xVarN = finderDetailViewModel.n();
        aVar.expandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.n
            public final void a(ExpandableView expandableView, boolean z) {
                this.a.e(xVarN, expandableView, z);
            }
        });
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
