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
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.i2;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.support.widget.ExpandableView;
import java.util.List;
import javax.inject.Inject;
import yo.DiningPlansItem;

/* JADX INFO: loaded from: classes3.dex */
public class h implements com.disney.wdpro.commons.adapter.c<a, DiningPlansItem> {
    public static final String EXPANDABLE_VIEW_DINING_PLANS = "DINING_PLANS";
    private final qo.c analyticsTracker;
    private final Context context;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    public class a extends RecyclerView.g0 {
        View collapsedView;
        LinearLayout diningPlansContainer;
        ExpandableView expandableView;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(m2.finderitem_row_accessibility_info, viewGroup, false));
            this.expandableView = ((RecyclerView.g0) this).itemView;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(m2.finder_detail_dining_plans_details, (ViewGroup) this.expandableView, false);
            this.collapsedView = viewInflate;
            this.diningPlansContainer = (LinearLayout) viewInflate.findViewById(k2.finder_detail_dining_plans);
        }
    }

    @Inject
    public h(Context context, qo.c cVar, com.disney.wdpro.commons.utils.l lVar) {
        this.context = context;
        this.analyticsTracker = cVar;
        this.glueTextUtil = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(gp.x xVar, ExpandableView expandableView, boolean z) {
        this.analyticsTracker.b(z ? "DiningPlans_Expand" : "DiningPlans_Collapse", new qo.g(xVar));
    }

    private void e(a aVar, List<FacilityFacet> list) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        aVar.diningPlansContainer.removeAllViews();
        Typeface typefaceG = com.disney.wdpro.support.font.a.g(this.context);
        for (FacilityFacet facilityFacet : list) {
            View viewInflate = layoutInflaterFrom.inflate(m2.finder_detail_expandable_list_item, (ViewGroup) aVar.diningPlansContainer, false);
            TextView textView = (TextView) viewInflate.findViewById(k2.finder_detail_bullet_text);
            TextView textView2 = (TextView) viewInflate.findViewById(k2.finder_detail_bullet);
            textView.setText(facilityFacet.getValue());
            textView.setTypeface(typefaceG);
            textView2.setTypeface(typefaceG);
            aVar.diningPlansContainer.addView(viewInflate);
        }
        aVar.expandableView.setTagString(EXPANDABLE_VIEW_DINING_PLANS);
        aVar.expandableView.p(this.glueTextUtil.c(this.context.getString(o2.cb_finder_detail_dining_plans)), i2.ic_det_arrow_down_blue, i2.ic_det_arrow_up_blue, androidx.core.content.a.getColor(this.context, g2.disney_blue), aVar.collapsedView, new i80.a(aVar.expandableView));
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, DiningPlansItem diningPlansItem) {
        e(aVar, diningPlansItem.getFinderDetailViewModel().g(gp.j.a.DINING_PLAN));
        final gp.x xVarN = diningPlansItem.getFinderDetailViewModel().n();
        aVar.expandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.g
            public final void a(ExpandableView expandableView, boolean z) {
                this.a.b(xVarN, expandableView, z);
            }
        });
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
