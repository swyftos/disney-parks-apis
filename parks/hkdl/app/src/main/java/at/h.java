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
import com.disney.wdpro.support.widget.ExpandableView;
import ft.DiningPlansItem;
import java.util.List;
import javax.inject.Inject;
import ls.f2;
import ls.h2;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class h implements com.disney.wdpro.commons.adapter.c<a, DiningPlansItem> {
    private final ps.c analyticsTracker;
    private final Context context;
    private final bp.l glueTextUtil;

    public class a extends RecyclerView.f0 {
        View collapsedView;
        LinearLayout diningPlansContainer;
        ExpandableView expandableView;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_accessibility_info, viewGroup, false));
            this.expandableView = ((RecyclerView.f0) this).itemView;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_dining_plans_details, (ViewGroup) this.expandableView, false);
            this.collapsedView = viewInflate;
            this.diningPlansContainer = (LinearLayout) viewInflate.findViewById(j2.finder_detail_dining_plans);
        }
    }

    @Inject
    public h(Context context, ps.c cVar, bp.l lVar) {
        this.context = context;
        this.analyticsTracker = cVar;
        this.glueTextUtil = lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(au.x xVar, ExpandableView expandableView, boolean z) {
        this.analyticsTracker.b(z ? "DiningPlans_Expand" : "DiningPlans_Collapse", new ps.f(xVar));
    }

    private void g(a aVar, List<FacilityFacet> list) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        aVar.diningPlansContainer.removeAllViews();
        Typeface typefaceE = com.disney.wdpro.support.font.a.e(this.context);
        for (FacilityFacet facilityFacet : list) {
            View viewInflate = layoutInflaterFrom.inflate(l2.finder_detail_expandable_list_item, (ViewGroup) aVar.diningPlansContainer, false);
            TextView textView = (TextView) viewInflate.findViewById(j2.finder_detail_bullet_text);
            TextView textView2 = (TextView) viewInflate.findViewById(j2.finder_detail_bullet);
            textView.setText(facilityFacet.getValue());
            textView.setTypeface(typefaceE);
            textView2.setTypeface(typefaceE);
            aVar.diningPlansContainer.addView(viewInflate);
        }
        aVar.expandableView.setTagString("DINING_PLANS");
        aVar.expandableView.j(this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_dining_plans)), h2.ic_det_arrow_down_blue, h2.ic_det_arrow_up_blue, androidx.core.content.a.getColor(this.context, f2.disney_blue), aVar.collapsedView, new l70.a(aVar.expandableView));
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, DiningPlansItem diningPlansItem) {
        g(aVar, diningPlansItem.getFinderDetailViewModel().g(au.j.a.DINING_PLAN));
        final au.x xVarN = diningPlansItem.getFinderDetailViewModel().n();
        aVar.expandableView.setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: at.g
            public final void a(ExpandableView expandableView, boolean z) {
                this.a.d(xVarN, expandableView, z);
            }
        });
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
