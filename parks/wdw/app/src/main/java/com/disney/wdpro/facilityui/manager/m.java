package com.disney.wdpro.facilityui.manager;

import android.text.TextUtils;
import com.disney.wdpro.facility.model.Facility;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class m {
    private final com.google.common.base.p<o> facilityTypeOverridingResolver;
    private final List<gp.w> facilityTypes;

    @Inject
    public m(List<gp.w> list, com.google.common.base.p<o> pVar) {
        this.facilityTypes = list;
        this.facilityTypeOverridingResolver = pVar;
    }

    private gp.w b(String str) {
        for (gp.w wVar : this.facilityTypes) {
            if (TextUtils.equals(wVar.getAncestorId(), str)) {
                return wVar;
            }
        }
        return null;
    }

    private gp.w c(Facility facility, Facility.FacilityDataType facilityDataType) {
        gp.w next;
        Iterator<gp.w> it = this.facilityTypes.iterator();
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
                next = ((o) this.facilityTypeOverridingResolver.c()).a(facility, next);
                break;
            }
        }
        if (next == null) {
            for (gp.w wVar : this.facilityTypes) {
                if (gp.w.a.UNKNOWN == wVar.getType()) {
                    return wVar;
                }
            }
        }
        return next;
    }

    public gp.w a(gp.w.a aVar) {
        for (gp.w wVar : this.facilityTypes) {
            if (wVar.getType() == aVar) {
                return wVar;
            }
        }
        return null;
    }

    public gp.w d(Facility facility) {
        if (facility == null || facility.getType() == null) {
            return null;
        }
        if (facility.getType() != Facility.FacilityDataType.POINT_OF_INTEREST) {
            return c(facility, facility.getType());
        }
        gp.w wVarB = b(facility.getAncestorFacility());
        return wVarB == null ? c(facility, facility.getAncestorFacilityType()) : wVarB;
    }
}
