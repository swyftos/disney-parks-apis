package at;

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
import com.disney.wdpro.support.widget.ExpandableView;
import ft.AccessibilityInfoItem;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import ls.f2;
import ls.h2;
import ls.i2;
import ls.j2;
import ls.l2;
import ls.n2;
import ls.o2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class o implements com.disney.wdpro.commons.adapter.c<a, AccessibilityInfoItem> {
    private final ps.c analyticsTracker;
    private final Context context;
    private final bp.l glueTextUtil;
    private Typeface twdcFontRomanTypeface;

    public class a extends RecyclerView.f0 {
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
            this.expandableView = ((RecyclerView.f0) this).itemView;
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
    public o(Context context, ps.c cVar, bp.l lVar) {
        this.context = context;
        this.analyticsTracker = cVar;
        this.glueTextUtil = lVar;
    }

    private void d(ViewGroup viewGroup, au.a aVar, LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(l2.finder_detail_guest_policies_accessibility_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(j2.finder_detail_bullet_text);
        TextView textView2 = (TextView) viewInflate.findViewById(j2.finder_detail_guest_policies_icon);
        textView.setText(aVar.getDisplayString());
        textView.setTypeface(this.twdcFontRomanTypeface);
        textView2.setText(aVar.getIconResourceId());
        textView2.setTextColor(androidx.core.content.a.getColor(this.context, f2.text_dark_blue));
        textView2.setTypeface(h4.h.h(this.context, i2.peptasia), o2.Peptasia_DetailHeader);
        viewGroup.addView(viewInflate);
    }

    private void e(ViewGroup viewGroup, FacilityPolicy facilityPolicy, LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(l2.finder_detail_expandable_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(j2.finder_detail_bullet_text);
        TextView textView2 = (TextView) viewInflate.findViewById(j2.finder_detail_bullet);
        textView.setText(facilityPolicy.getText());
        textView.setTypeface(this.twdcFontRomanTypeface);
        textView2.setTypeface(this.twdcFontRomanTypeface);
        viewGroup.addView(viewInflate);
    }

    private void f(ViewGroup viewGroup, FacilityFacet facilityFacet, LayoutInflater layoutInflater) {
        View viewInflate = layoutInflater.inflate(l2.finder_detail_expandable_list_item, viewGroup, false);
        TextView textView = (TextView) viewInflate.findViewById(j2.finder_detail_bullet);
        TextView textView2 = (TextView) viewInflate.findViewById(j2.finder_detail_bullet_text);
        textView2.setText(facilityFacet.getValue());
        textView2.setTypeface(this.twdcFontRomanTypeface);
        textView.setTypeface(this.twdcFontRomanTypeface);
        viewGroup.addView(viewInflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(au.x xVar, ExpandableView expandableView, boolean z) {
        this.analyticsTracker.b(z ? "GuestPoliciesAndAccess_Expand" : "GuestPoliciesAndAccess_Collapse", new ps.f(xVar));
    }

    private void j(a aVar, List<au.a> list, List<FacilityFacet> list2, List<FacilityPolicy> list3, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        this.twdcFontRomanTypeface = com.disney.wdpro.support.font.a.e(this.context);
        if (list.isEmpty()) {
            aVar.accessibilityHeader.setVisibility(8);
            aVar.accessibilityContainer.setVisibility(8);
        } else {
            aVar.accessibilityContainer.removeAllViews();
            Iterator<au.a> it = list.iterator();
            while (it.hasNext()) {
                d(aVar.accessibilityContainer, it.next(), layoutInflaterFrom);
            }
        }
        if (list2 == null || list2.isEmpty()) {
            aVar.interestsHeader.setVisibility(8);
            aVar.interestsContainer.setVisibility(8);
        } else {
            aVar.interestsContainer.removeAllViews();
            Iterator<FacilityFacet> it2 = list2.iterator();
            while (it2.hasNext()) {
                f(aVar.interestsContainer, it2.next(), layoutInflaterFrom);
            }
        }
        if (list3 == null || list3.isEmpty()) {
            aVar.guestPoliciesHeader.setVisibility(8);
            aVar.guestPoliciesContainer.setVisibility(8);
        } else {
            aVar.guestPoliciesContainer.removeAllViews();
            Iterator<FacilityPolicy> it3 = list3.iterator();
            while (it3.hasNext()) {
                e(aVar.guestPoliciesContainer, it3.next(), layoutInflaterFrom);
            }
        }
        if (i != -1) {
            aVar.thrillLevelWarningContainer.setVisibility(0);
            TextView textView = aVar.txtWarningMessage;
            if (textView != null) {
                textView.setText(this.glueTextUtil.c(this.context.getString(i)));
            }
        }
        aVar.expandableView.setTagString("GUEST_PASS");
        aVar.expandableView.j(this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_guest_policy)), h2.ic_det_arrow_down_blue, h2.ic_det_arrow_up_blue, androidx.core.content.a.getColor(this.context, f2.disney_blue), aVar.collapsedView, new l70.a(aVar.expandableView));
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, AccessibilityInfoItem accessibilityInfoItem) {
        zs.n finderDetailViewModel = accessibilityInfoItem.getFinderDetailViewModel();
        j(aVar, finderDetailViewModel.c(), finderDetailViewModel.g(au.j.a.INTERESTS), finderDetailViewModel.m().d(), finderDetailViewModel.t());
        final au.x xVarN = finderDetailViewModel.n();
        aVar.expandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: at.n
            public final void a(ExpandableView expandableView, boolean z) {
                this.a.g(xVarN, expandableView, z);
            }
        });
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
