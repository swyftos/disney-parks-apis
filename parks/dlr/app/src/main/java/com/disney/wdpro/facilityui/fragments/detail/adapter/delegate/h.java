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
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.h2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.widget.ExpandableView;
import java.util.List;
import javax.inject.Inject;
import jo.DiningPlansItem;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class h implements com.disney.wdpro.commons.adapter.c<a, DiningPlansItem> {
    public static final String EXPANDABLE_VIEW_DINING_PLANS = "DINING_PLANS";
    private final ao.c analyticsTracker;
    private final Context context;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    public class a extends RecyclerView.g0 {
        View collapsedView;
        LinearLayout diningPlansContainer;
        ExpandableView expandableView;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_accessibility_info, viewGroup, false));
            this.expandableView = ((RecyclerView.g0) this).itemView;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_dining_plans_details, (ViewGroup) this.expandableView, false);
            this.collapsedView = viewInflate;
            this.diningPlansContainer = (LinearLayout) viewInflate.findViewById(j2.finder_detail_dining_plans);
        }
    }

    @Inject
    public h(Context context, ao.c cVar, com.disney.wdpro.commons.utils.l lVar) {
        this.context = context;
        this.analyticsTracker = cVar;
        this.glueTextUtil = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ro.x xVar, ExpandableView expandableView, boolean z) {
        this.analyticsTracker.b(z ? "DiningPlans_Expand" : "DiningPlans_Collapse", new ao.g(xVar));
    }

    private void f(a aVar, List<FacilityFacet> list) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        aVar.diningPlansContainer.removeAllViews();
        Typeface typefaceG = com.disney.wdpro.support.font.a.g(this.context);
        for (FacilityFacet facilityFacet : list) {
            View viewInflate = layoutInflaterFrom.inflate(l2.finder_detail_expandable_list_item, (ViewGroup) aVar.diningPlansContainer, false);
            TextView textView = (TextView) viewInflate.findViewById(j2.finder_detail_bullet_text);
            TextView textView2 = (TextView) viewInflate.findViewById(j2.finder_detail_bullet);
            textView.setText(facilityFacet.getValue());
            textView.setTypeface(typefaceG);
            textView2.setTypeface(typefaceG);
            aVar.diningPlansContainer.addView(viewInflate);
        }
        aVar.expandableView.setTagString(EXPANDABLE_VIEW_DINING_PLANS);
        aVar.expandableView.p(this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_dining_plans)), h2.ic_det_arrow_down_blue, h2.ic_det_arrow_up_blue, androidx.core.content.a.getColor(this.context, f2.disney_blue), aVar.collapsedView, new i70.a(aVar.expandableView));
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, DiningPlansItem diningPlansItem) {
        f(aVar, diningPlansItem.getFinderDetailViewModel().g(ro.j.a.DINING_PLAN));
        final ro.x xVarN = diningPlansItem.getFinderDetailViewModel().n();
        aVar.expandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.g
            public final void a(ExpandableView expandableView, boolean z) {
                this.a.b(xVarN, expandableView, z);
            }
        });
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
