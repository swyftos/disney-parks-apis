package qt;

import android.text.TextUtils;
import com.disney.wdpro.facility.model.Facility;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Singleton
public class j {
    private final com.google.common.base.m<l> facilityTypeOverridingResolver;
    private final List<au.w> facilityTypes;

    @Inject
    public j(List<au.w> list, com.google.common.base.m<l> mVar) {
        this.facilityTypes = list;
        this.facilityTypeOverridingResolver = mVar;
    }

    private au.w b(String str) {
        for (au.w wVar : this.facilityTypes) {
            if (TextUtils.equals(wVar.getAncestorId(), str)) {
                return wVar;
            }
        }
        return null;
    }

    private au.w c(Facility facility, Facility.FacilityDataType facilityDataType) {
        au.w next;
        Iterator<au.w> it = this.facilityTypes.iterator();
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
                next = ((l) this.facilityTypeOverridingResolver.c()).a(facility, next);
                break;
            }
        }
        if (next == null) {
            for (au.w wVar : this.facilityTypes) {
                if (au.w.a.UNKNOWN == wVar.getType()) {
                    return wVar;
                }
            }
        }
        return next;
    }

    public au.w a(au.w.a aVar) {
        for (au.w wVar : this.facilityTypes) {
            if (wVar.getType() == aVar) {
                return wVar;
            }
        }
        return null;
    }

    public au.w d(Facility facility) {
        if (facility == null || facility.getType() == null) {
            return null;
        }
        if (facility.getType() != Facility.FacilityDataType.POINT_OF_INTEREST) {
            return c(facility, facility.getType());
        }
        au.w wVarB = b(facility.getAncestorFacility());
        return wVarB == null ? c(facility, facility.getAncestorFacilityType()) : wVarB;
    }
}
