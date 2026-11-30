package com.disney.wdpro.facilityui.adapters.parkhours;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class i implements com.disney.wdpro.commons.adapter.c<b, com.disney.wdpro.commons.adapter.g> {
    private final Context context;

    @Inject
    protected com.disney.wdpro.commons.utils.l glueTextUtil;

    public static class a implements com.disney.wdpro.commons.adapter.g {
        private final int headerType;
        private final int statusResourceString;

        public a(int i, int i2) {
            this.headerType = i;
            this.statusResourceString = i2;
        }

        public int a() {
            return this.statusResourceString;
        }

        public int getViewType() {
            return this.headerType;
        }
    }

    public class b extends RecyclerView.g0 {
        private final TextView title;

        b(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(l2.item_park_hours_header, viewGroup, false));
            this.title = (TextView) ((RecyclerView.g0) this).itemView.findViewById(j2.park_hours_item_header);
        }
    }

    @Inject
    public i(Context context) {
        this.context = context;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, com.disney.wdpro.commons.adapter.g gVar) {
        String strC = this.glueTextUtil.c(this.context.getString(((a) gVar).a()));
        bVar.title.setText(strC);
        bVar.title.setTextColor(androidx.core.content.a.getColor(((RecyclerView.g0) bVar).itemView.getContext(), f2.snowball_alert_orange));
        com.disney.wdpro.support.util.b.g(bVar.title, strC);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(ViewGroup viewGroup) {
        return new b(viewGroup);
    }
}
