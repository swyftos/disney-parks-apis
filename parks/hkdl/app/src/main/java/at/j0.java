package at;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.FacilityFacet;
import ft.HeightItem;
import java.util.List;
import javax.inject.Inject;
import ls.j2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class j0 implements com.disney.wdpro.commons.adapter.c<a, HeightItem> {
    private final Context context;
    private final bp.l glueTextUtil;

    public class a extends RecyclerView.f0 {
        TextView guestsMustBeCm;
        TextView guestsMustBeInches;
        TextView header;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_facet_height, viewGroup, false));
            this.header = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finderitem_row_height_header);
            this.guestsMustBeInches = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finderitem_row_height_inches);
            this.guestsMustBeCm = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finderitem_row_height_cm);
        }
    }

    @Inject
    public j0(Context context, bp.l lVar) {
        this.context = context;
        this.glueTextUtil = lVar;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, HeightItem heightItem) {
        List<FacilityFacet> listG = heightItem.getFinderDetailViewModel().g(au.j.a.HEIGHT);
        String value = listG.get(0).getValue();
        String facetId = listG.get(0).getFacetId();
        aVar.guestsMustBeCm.setVisibility(8);
        if (heightItem.getFinderDetailViewModel().i(au.j.a.ANY_HEIGHT).equals(facetId)) {
            aVar.guestsMustBeInches.setText(value);
            aVar.header.setText(this.glueTextUtil.c(this.context.getString(n2.cb_finder_detail_guests_can_be)));
            return;
        }
        String strC = this.glueTextUtil.c(this.context.getResources().getString(n2.cb_finder_detail_guests_must_be));
        aVar.header.setText(strC);
        if (!value.contains("(")) {
            aVar.guestsMustBeInches.setText(value);
            k70.d dVar = new k70.d(this.context);
            dVar.e(strC).e(value);
            ((RecyclerView.f0) aVar).itemView.setContentDescription(dVar.toString());
            return;
        }
        String[] strArrSplit = value.split("\\(");
        aVar.guestsMustBeInches.setText(strArrSplit[0].trim());
        aVar.guestsMustBeCm.setText(String.format("%s%s", "(", strArrSplit[1].trim()));
        aVar.guestsMustBeCm.setVisibility(0);
        ((RecyclerView.f0) aVar).itemView.setContentDescription(new k70.d(this.context).e(strC).e(value).toString());
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
