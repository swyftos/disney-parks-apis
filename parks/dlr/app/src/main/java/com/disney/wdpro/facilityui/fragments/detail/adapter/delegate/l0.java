package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import java.util.List;
import javax.inject.Inject;
import jo.HeightItem;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class l0 implements com.disney.wdpro.commons.adapter.c<a, HeightItem> {
    private static final String REGEX_SEPARATOR = "\\(";
    private final Context context;
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    public class a extends RecyclerView.g0 {
        TextView guestsMustBeCm;
        TextView guestsMustBeInches;
        TextView header;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_facet_height, viewGroup, false));
            this.header = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finderitem_row_height_header);
            this.guestsMustBeInches = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finderitem_row_height_inches);
            this.guestsMustBeCm = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.finderitem_row_height_cm);
        }
    }

    @Inject
    public l0(Context context, com.disney.wdpro.commons.utils.l lVar) {
        this.context = context;
        this.glueTextUtil = lVar;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, HeightItem heightItem) {
        List<FacilityFacet> listG = heightItem.getFinderDetailViewModel().g(ro.j.a.HEIGHT);
        String value = listG.get(0).getValue();
        String facetId = listG.get(0).getFacetId();
        aVar.guestsMustBeCm.setVisibility(8);
        if (heightItem.getFinderDetailViewModel().i(ro.j.a.ANY_HEIGHT).equals(facetId)) {
            aVar.guestsMustBeInches.setText(value);
            aVar.header.setText(this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_guests_can_be)));
            return;
        }
        String strC = this.glueTextUtil.c(this.context.getResources().getString(n2.cb_finder_detail_guests_must_be));
        aVar.header.setText(strC);
        if (!value.contains("(")) {
            aVar.guestsMustBeInches.setText(value);
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
            dVar.f(strC).f(value);
            ((RecyclerView.g0) aVar).itemView.setContentDescription(dVar.toString());
            return;
        }
        String[] strArrSplit = value.split(REGEX_SEPARATOR);
        aVar.guestsMustBeInches.setText(strArrSplit[0].trim());
        aVar.guestsMustBeCm.setText(String.format("%s%s", "(", strArrSplit[1].trim()));
        aVar.guestsMustBeCm.setVisibility(0);
        ((RecyclerView.g0) aVar).itemView.setContentDescription(new com.disney.wdpro.support.accessibility.d(this.context).f(strC).f(value).toString());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
