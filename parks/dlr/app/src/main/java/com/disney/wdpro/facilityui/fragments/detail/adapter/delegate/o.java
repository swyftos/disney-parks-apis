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
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.h2;
import com.disney.wdpro.facilityui.i2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.support.widget.ExpandableView;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import jo.AccessibilityInfoItem;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class o implements com.disney.wdpro.commons.adapter.c<a, AccessibilityInfoItem> {
    public static final String EXPANDABLE_VIEW_GUEST_POLICY_TYPE = "GUEST_PASS";
    private final ao.c analyticsTracker;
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
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_accessibility_info, viewGroup, false));
            this.expandableView = ((RecyclerView.g0) this).itemView;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_guest_policies_details, (ViewGroup) this.expandableView, false);
            this.collapsedView = viewInflate;
            this.accessibilityContainer = (LinearLayout) viewInflate.findViewById(j2.finder_detail_guest_policies_accessibility_container);
            this.interestsContainer = (LinearLayout) this.collapsedView.findViewById(j2.finder_detail_guest_policies_interests);
            LinearLayout linearLayout = (LinearLayout) this.collapsedView.findViewById(j2.finder_detail_health_warning_container);
            this.thrillLevelWarningContainer = linearLayout;
            this.txtWarningMessage = (TextView) linearLayout.findViewById(j2.finder_detail_health_warning_text);
            this.interestsHeader = this.collapsedView.findViewById(j2.finder_detail_guest_policies_interests_header);
            this.accessibilityHeader = this.collapsedView.findViewById(j2.finder_detail_guest_policies_accessibility_header);
            this.guestPoliciesContainer = (LinearLayout) this.collapsedView.findViewById(j2.finder_detail_guest_policies_container);
            this.guestPoliciesHeader = this.collapsedView.findViewById(j2.finder_detail_guest_policies_header);
        }
    }

    @Inject
    public o(Context context, ao.c cVar, com.disney.wdpro.commons.utils.l lVar) {
        this.context = context;
        this.analyticsTracker = cVar;
        this.glueTextUtil = lVar;
    }

    private void b(ViewGroup viewGroup, ro.a aVar, LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(l2.finder_detail_guest_policies_accessibility_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(j2.finder_detail_bullet_text);
        TextView textView2 = (TextView) viewInflate.findViewById(j2.finder_detail_guest_policies_icon);
        textView.setText(aVar.getDisplayString());
        textView.setTypeface(this.twdcFontRomanTypeface);
        textView2.setText(aVar.getIconResourceId());
        textView2.setTextColor(androidx.core.content.a.getColor(this.context, f2.text_dark_blue));
        textView2.setTypeface(l4.h.h(this.context, i2.peptasia), o2.Peptasia_DetailHeader);
        viewGroup.addView(viewInflate);
    }

    private void d(ViewGroup viewGroup, FacilityPolicy facilityPolicy, LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(l2.finder_detail_expandable_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(j2.finder_detail_bullet_text);
        TextView textView2 = (TextView) viewInflate.findViewById(j2.finder_detail_bullet);
        textView.setText(facilityPolicy.getText());
        textView.setTypeface(this.twdcFontRomanTypeface);
        textView2.setTypeface(this.twdcFontRomanTypeface);
        viewGroup.addView(viewInflate);
    }

    private void e(ViewGroup viewGroup, FacilityFacet facilityFacet, LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(l2.finder_detail_expandable_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(j2.finder_detail_bullet);
        TextView textView2 = (TextView) viewInflate.findViewById(j2.finder_detail_bullet_text);
        textView2.setText(facilityFacet.getValue());
        textView2.setTypeface(this.twdcFontRomanTypeface);
        textView.setTypeface(this.twdcFontRomanTypeface);
        viewGroup.addView(viewInflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(ro.x xVar, ExpandableView expandableView, boolean z) {
        this.analyticsTracker.b(z ? "GuestPoliciesAndAccess_Expand" : "GuestPoliciesAndAccess_Collapse", new ao.g(xVar));
    }

    private void i(a aVar, List<ro.a> list, List<FacilityFacet> list2, List<FacilityPolicy> list3, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        this.twdcFontRomanTypeface = com.disney.wdpro.support.font.a.g(this.context);
        if (list.isEmpty()) {
            aVar.accessibilityHeader.setVisibility(8);
            aVar.accessibilityContainer.setVisibility(8);
        } else {
            aVar.accessibilityContainer.removeAllViews();
            Iterator<ro.a> it = list.iterator();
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
                e(aVar.interestsContainer, it2.next(), layoutInflaterFrom);
            }
        }
        if (list3 == null || list3.isEmpty()) {
            aVar.guestPoliciesHeader.setVisibility(8);
            aVar.guestPoliciesContainer.setVisibility(8);
        } else {
            aVar.guestPoliciesContainer.removeAllViews();
            Iterator<FacilityPolicy> it3 = list3.iterator();
            while (it3.hasNext()) {
                d(aVar.guestPoliciesContainer, it3.next(), layoutInflaterFrom);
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
        aVar.expandableView.p(this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_guest_policy)), h2.ic_det_arrow_down_blue, h2.ic_det_arrow_up_blue, androidx.core.content.a.getColor(this.context, f2.disney_blue), aVar.collapsedView, new i70.a(aVar.expandableView));
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, AccessibilityInfoItem accessibilityInfoItem) {
        com.disney.wdpro.facilityui.fragments.detail.q finderDetailViewModel = accessibilityInfoItem.getFinderDetailViewModel();
        i(aVar, finderDetailViewModel.c(), finderDetailViewModel.g(ro.j.a.INTERESTS), finderDetailViewModel.m().d(), finderDetailViewModel.t());
        final ro.x xVarN = finderDetailViewModel.n();
        aVar.expandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.n
            public final void a(ExpandableView expandableView, boolean z) {
                this.a.f(xVarN, expandableView, z);
            }
        });
    }

    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
