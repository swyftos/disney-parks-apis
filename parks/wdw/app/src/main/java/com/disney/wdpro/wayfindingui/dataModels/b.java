package com.disney.wdpro.wayfindingui.dataModels;

import android.content.Context;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.wayfindingui.utils.h;
import com.google.common.base.y;
import r90.i;

/* JADX INFO: loaded from: classes30.dex */
public class b {
    private final String instructionsAdditionalInfo;
    private final String instructionsDirection;
    private final String instructionsLocation;
    private final boolean isTransit;
    private final boolean isWalking;
    private String maneuver;
    private c phase;
    private String subtext;
    private String transitArrival;
    private String transitDeparture;
    private final String transitDepartureHeader;
    private final String transitSchedule;
    private final d travelType;
    private e walkingManeuver;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$wayfindingui$dataModels$TravelType;

        static {
            int[] iArr = new int[d.values().length];
            $SwitchMap$com$disney$wdpro$wayfindingui$dataModels$TravelType = iArr;
            try {
                iArr[d.SKYLINER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public b(com.disney.wdpro.wayfinding.model.e eVar, Context context, l lVar) {
        this.subtext = eVar.c();
        this.instructionsDirection = eVar.h();
        this.instructionsLocation = eVar.i();
        this.instructionsAdditionalInfo = eVar.g();
        b();
        this.transitDeparture = String.format(lVar.c(context.getString(i.cb_transit_departure_title)), eVar.b(), eVar.a());
        this.transitArrival = eVar.a();
        d travelType = d.getTravelType(eVar.n().toString());
        this.travelType = travelType;
        boolean zP = eVar.p();
        this.isTransit = zP;
        this.isWalking = eVar.q();
        if (a.$SwitchMap$com$disney$wdpro$wayfindingui$dataModels$TravelType[travelType.ordinal()] != 1) {
            this.transitSchedule = !zP ? "" : String.format(lVar.c(context.getResources().getString(i.cb_transit_frequency_time)), h.a(travelType.getTravelTypeName().toLowerCase()), String.valueOf(context.getResources().getInteger(travelType.getTransportationFrequency())));
        } else {
            this.transitSchedule = lVar.c(context.getResources().getString(i.cb_transit_skyliner_arrives_every_second));
        }
        this.transitDepartureHeader = zP ? String.format(lVar.c(context.getString(i.cb_boardingAt)), h.a(travelType.getTravelTypeName().toLowerCase())) : "";
    }

    private void b() {
        if (!m()) {
            this.walkingManeuver = e.FORWARD;
            return;
        }
        for (int i = 0; i < e.values().length; i++) {
            if (e.values()[i].getManeuverName().equalsIgnoreCase(this.maneuver)) {
                this.walkingManeuver = e.values()[i];
                return;
            }
        }
    }

    public boolean a() {
        return (this.instructionsDirection.isEmpty() && this.instructionsLocation.isEmpty() && this.instructionsAdditionalInfo.isEmpty()) ? false : true;
    }

    public String c() {
        return (!f().isEmpty() ? e().concat(VirtualQueueConstants.SPACE).concat(this.instructionsLocation) : e()).concat(VirtualQueueConstants.SPACE).concat(d());
    }

    public String d() {
        String str = this.instructionsAdditionalInfo;
        return str == null ? "" : str;
    }

    public String e() {
        String str = this.instructionsDirection;
        return str == null ? "" : str;
    }

    public String f() {
        String str = this.instructionsLocation;
        return str == null ? "" : str;
    }

    public String g() {
        return this.transitArrival;
    }

    public String h() {
        return this.transitDeparture;
    }

    public String i() {
        return this.transitDepartureHeader;
    }

    public String j() {
        return this.transitSchedule;
    }

    public d k() {
        return this.travelType;
    }

    public e l() {
        return this.walkingManeuver;
    }

    public boolean m() {
        return !y.b(this.maneuver);
    }

    public boolean n() {
        return this.phase == c.TRIP_END;
    }

    public boolean o() {
        return this.phase == c.TRIP_START;
    }

    public boolean p() {
        return this.isWalking;
    }

    public void q(String str) {
        this.maneuver = str;
        b();
    }

    public void r(c cVar) {
        this.phase = cVar;
    }

    public b(String str, String str2, String str3, String str4, d dVar, String str5, String str6, Context context, l lVar) {
        String str7;
        this.subtext = str4;
        this.travelType = dVar;
        this.instructionsDirection = str;
        this.instructionsLocation = str2;
        this.instructionsAdditionalInfo = str3.substring(0, str3.indexOf(str5)).concat(VirtualQueueConstants.SPACE).concat(str6);
        boolean z = (dVar == d.DEFAULT || dVar == d.WALKING) ? false : true;
        this.isTransit = z;
        this.isWalking = dVar == d.WALKING;
        if (!z) {
            str7 = "";
        } else {
            str7 = String.format(lVar.c(context.getResources().getString(i.cb_transit_frequency_time)), h.a(dVar.getTravelTypeName().toLowerCase()), String.valueOf(context.getResources().getInteger(dVar.getTransportationFrequency())));
        }
        this.transitSchedule = str7;
        this.transitDepartureHeader = z ? String.format(lVar.c(context.getString(i.cb_boardingAt)), h.a(dVar.getTravelTypeName().toLowerCase())) : "";
    }

    public b(String str, Context context, l lVar) {
        this.instructionsLocation = str;
        this.instructionsDirection = lVar.c(context.getString(i.cb_arrive_at));
        this.instructionsAdditionalInfo = "";
        this.phase = c.TRIP_END;
        this.travelType = d.WALKING;
        this.isTransit = false;
        this.isWalking = true;
        this.transitDepartureHeader = "";
        this.transitSchedule = "";
    }
}
