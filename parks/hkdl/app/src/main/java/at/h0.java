package at;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.List;
import javax.inject.Inject;
import ls.j2;
import ls.l2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class h0 implements com.disney.wdpro.commons.adapter.c<a, ft.t> {
    protected final au.j.a categoryType;
    protected final Context context;

    public class a extends RecyclerView.f0 {
        public TextView header;
        public TextView value;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.finderitem_row_facet, viewGroup, false));
            this.header = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finderitem_row_facet_header);
            this.value = (TextView) ((RecyclerView.f0) this).itemView.findViewById(j2.finderitem_row_facet_value);
        }
    }

    @Inject
    public h0(Context context, au.j.a aVar) {
        this.categoryType = aVar;
        this.context = context;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, ft.t tVar) {
        aVar.header.setText(tVar.b(this.categoryType));
        List<FacilityFacet> listA = tVar.a(this.categoryType);
        if (listA != null) {
            aVar.value.setText(ns.d.p(com.google.common.collect.r0.r(listA, new f0())));
        }
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
