package com.disney.wdpro.facilityui.manager;

import android.text.TextUtils;
import com.disney.wdpro.facility.model.Facility;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
public class k {
    private final com.google.common.base.p<m> facilityTypeOverridingResolver;
    private final List<ro.w> facilityTypes;

    @Inject
    public k(List<ro.w> list, com.google.common.base.p<m> pVar) {
        this.facilityTypes = list;
        this.facilityTypeOverridingResolver = pVar;
    }

    private ro.w b(String str) {
        for (ro.w wVar : this.facilityTypes) {
            if (TextUtils.equals(wVar.getAncestorId(), str)) {
                return wVar;
            }
        }
        return null;
    }

    private ro.w c(Facility facility, Facility.FacilityDataType facilityDataType) {
        ro.w next;
        Iterator<ro.w> it = this.facilityTypes.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.getDatabaseType() == facilityDataType) {
                if (!this.facilityTypeOverridingResolver.d()) {
                    break;
                }
                next = ((m) this.facilityTypeOverridingResolver.c()).a(facility, next);
                break;
            }
        }
        if (next == null) {
            for (ro.w wVar : this.facilityTypes) {
                if (ro.w.a.UNKNOWN == wVar.getType()) {
                    return wVar;
                }
            }
        }
        return next;
    }

    public ro.w a(ro.w.a aVar) {
        for (ro.w wVar : this.facilityTypes) {
            if (wVar.getType() == aVar) {
                return wVar;
            }
        }
        return null;
    }

    public ro.w d(Facility facility) {
        if (facility == null || facility.getType() == null) {
            return null;
        }
        if (facility.getType() != Facility.FacilityDataType.POINT_OF_INTEREST) {
            return c(facility, facility.getType());
        }
        ro.w wVarB = b(facility.getAncestorFacility());
        return wVarB == null ? c(facility, facility.getAncestorFacilityType()) : wVarB;
    }
}
