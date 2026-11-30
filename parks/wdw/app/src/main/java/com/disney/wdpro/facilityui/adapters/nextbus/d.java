package com.disney.wdpro.facilityui.adapters.nextbus;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.NextBusArrival;
import com.disney.wdpro.facility.model.NextBusDestination;
import com.disney.wdpro.facility.model.NextBusService;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.m2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.o2;
import gp.a0;
import gp.z;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class d implements com.disney.wdpro.commons.adapter.c<a, i> {
    private static final String RESERVATION_TIME_FORMAT = "h:mm a";
    private final z config;
    private final Context context;

    @Inject
    l glueTextUtil;
    private final SimpleDateFormat inputDateFormat;
    private final SimpleDateFormat outputDateFormat;
    private final List<a0> parkHourEntries;

    public static class a extends RecyclerView.g0 {
        public final TextView destinationDetail;
        public final TextView destinationImage;
        public final TextView destinationName;
        public final View separator;

        public a(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(m2.view_bus_stop_cell, viewGroup, false));
            this.destinationImage = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.icon);
            this.destinationName = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.cell_header_text);
            this.destinationDetail = (TextView) ((RecyclerView.g0) this).itemView.findViewById(k2.cell_detail_text);
            this.separator = ((RecyclerView.g0) this).itemView.findViewById(k2.bus_stop_separator);
        }
    }

    @Inject
    public d(Context context, x xVar, List<a0> list, z zVar) {
        this.context = context;
        this.parkHourEntries = list;
        this.inputDateFormat = xVar.m();
        this.outputDateFormat = xVar.b(RESERVATION_TIME_FORMAT);
        this.config = zVar;
    }

    public static /* synthetic */ String a(NextBusService nextBusService) {
        if (nextBusService.isAvailable()) {
            return nextBusService.getType();
        }
        return null;
    }

    private String b(List<NextBusArrival> list, Resources resources, a0 a0Var) {
        String str = null;
        for (NextBusArrival nextBusArrival : list) {
            try {
                if (this.inputDateFormat.parse(nextBusArrival.getAtStop()).after(x.v())) {
                    str = String.format(this.glueTextUtil.c(resources.getString(this.config.a(a0Var) ? o2.cb_next_bus_arrival_area : o2.cb_next_bus_arrival_park)), x.g(nextBusArrival.getAtStop(), this.inputDateFormat, this.outputDateFormat), x.g(nextBusArrival.getAtDestination(), this.inputDateFormat, this.outputDateFormat));
                }
            } catch (ParseException unused) {
            }
        }
        return str;
    }

    private String c(NextBusDestination nextBusDestination, a0 a0Var) {
        Resources resources = this.context.getResources();
        String strC = this.glueTextUtil.c(resources.getString(o2.cb_next_bus_default));
        if (nextBusDestination.getArrivals() != null && !nextBusDestination.getArrivals().isEmpty()) {
            String strB = b(nextBusDestination.getArrivals(), resources, d(nextBusDestination.getId()));
            if (strB != null) {
                return strB;
            }
        } else if (nextBusDestination.getTransfers() != null && !nextBusDestination.getTransfers().isEmpty()) {
            a0 a0VarD = d(nextBusDestination.getTransfers().get(0).getId());
            if (a0VarD != null) {
                return String.format(this.glueTextUtil.c(resources.getString(o2.cb_transfer_at)), resources.getString(a0VarD.getNameResourceId()), resources.getString(a0Var.getNameResourceId()));
            }
        } else if (nextBusDestination.getServices() != null && !nextBusDestination.getServices().isEmpty()) {
            String strE = e(nextBusDestination.getServices(), resources);
            if (!TextUtils.isEmpty(strE)) {
                return strE;
            }
        }
        return strC;
    }

    private a0 d(String str) {
        a0 a0Var = null;
        for (a0 a0Var2 : this.parkHourEntries) {
            if (a0Var2.getFacilityId().equals(str)) {
                a0Var = a0Var2;
            }
        }
        return a0Var;
    }

    private String e(List<NextBusService> list, Resources resources) {
        if (list.isEmpty()) {
            return null;
        }
        String strF = com.google.common.base.l.k(this.glueTextUtil.c(resources.getString(o2.cb_next_bus_service_seperator))).l().f((Iterable) list.stream().map(new Function() { // from class: com.disney.wdpro.facilityui.adapters.nextbus.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return d.a((NextBusService) obj);
            }
        }).collect(Collectors.toList()));
        if (TextUtils.isEmpty(strF)) {
            return null;
        }
        return strF + resources.getQuantityString(n2.next_bus_services_text, list.size());
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, i iVar) {
        NextBusDestination nextBusDestinationA = iVar.a();
        a0 a0VarD = d(nextBusDestinationA.getId());
        if (a0VarD != null) {
            aVar.destinationName.setText(this.context.getString(a0VarD.getNameResourceId()));
            aVar.destinationImage.setText(a0VarD.getIconResourceId());
            aVar.destinationDetail.setText(c(nextBusDestinationA, a0VarD));
        } else {
            aVar.destinationName.setText("");
            aVar.destinationImage.setText("");
            aVar.destinationDetail.setText("");
        }
        aVar.separator.setVisibility(iVar.b() != iVar.c() ? 0 : 8);
        ((RecyclerView.g0) aVar).itemView.setContentDescription(new com.disney.wdpro.support.accessibility.d(this.context).m(aVar.destinationName.getText().toString()).m(aVar.destinationDetail.getText().toString()).j(iVar.b(), iVar.c()).toString());
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup) {
        return new a(viewGroup);
    }
}
