package com.disney.wdpro.facilityui.model.parkhours;

import android.content.Context;
import android.text.TextUtils;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.n2;
import com.google.common.base.s;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class a extends f {
    private String facilityHours;

    public a(Facility facility) {
        this.facility = (Facility) s.t(facility, "Facility cannot be null");
    }

    @Override // com.disney.wdpro.facilityui.model.parkhours.f
    public String a(Context context) {
        com.disney.wdpro.support.accessibility.d dVarF = new com.disney.wdpro.support.accessibility.d(context).f(this.facility.getName());
        String list = this.facility.getLocations().getList();
        if (!TextUtils.isEmpty(list)) {
            dVarF.m(list);
        }
        dVarF.m(this.facilityHours);
        dVarF.k(n2.accessibility_button_suffix);
        return dVarF.toString();
    }

    @Override // com.disney.wdpro.facilityui.model.parkhours.f
    public String c() {
        return this.facilityHours;
    }

    @Override // com.disney.wdpro.facilityui.model.parkhours.f
    public String e() {
        return this.facility.getType().name();
    }

    public int getViewType() {
        return 15504;
    }

    public a(Facility facility, String str) {
        this(facility);
        this.facilityHours = str;
    }
}
