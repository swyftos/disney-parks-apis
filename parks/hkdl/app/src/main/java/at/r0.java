package at;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.FacilityFacet;
import ft.PriceRangeItem;
import java.util.List;
import javax.inject.Inject;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class r0 implements com.disney.wdpro.commons.adapter.c<a, PriceRangeItem> {
    private final Context context;
    private final bp.l glueTextUtil;

    public class a extends RecyclerView.f0 {
        TextView header;
        TextView subHeader;
        TextView value;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finder_detail_module_three_line_facet, viewGroup, false));
            this.header = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_three_line_heading);
            this.value = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_three_line_middle);
            this.subHeader = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finder_detail_three_line_sub_heading);
        }
    }

    @Inject
    public r0(Context context, bp.l lVar) {
        this.context = context;
        this.glueTextUtil = lVar;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, PriceRangeItem priceRangeItem) {
        List<FacilityFacet> listG = priceRangeItem.getFinderDetailViewModel().g(au.j.a.PRICE_RANGE);
        String strC = this.glueTextUtil.c(this.context.getString(n2.cb_facet_category_price_range_type));
        aVar.header.setText(strC);
        k70.d dVar = new k70.d(this.context);
        dVar.l(strC);
        dVar.l(ns.d.f(this.context, listG, true));
        if (listG.size() > 1) {
            String strE = com.google.common.base.i.i(" - ").e(com.google.common.collect.r0.r(listG, new com.google.common.base.h() { // from class: at.q0
                public final Object apply(Object obj) {
                    return ((FacilityFacet) obj).getUrlFriendlyId();
                }
            }));
            if (!TextUtils.isEmpty(strE)) {
                aVar.value.setText(strE);
                aVar.subHeader.setVisibility(8);
            }
        } else {
            String[] strArrSplit = listG.get(0).getValue().split("\\(|\\)");
            if (strArrSplit.length > 0) {
                aVar.value.setText(strArrSplit[0].trim());
                aVar.subHeader.setVisibility(8);
            }
            if (strArrSplit.length > 1) {
                aVar.subHeader.setText(strArrSplit[1]);
                aVar.subHeader.setVisibility(0);
            }
        }
        ((RecyclerView.f0) aVar).itemView.setContentDescription(dVar.toString());
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
