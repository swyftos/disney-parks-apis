package qs;

import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public interface x {
    default CharSequence a(au.x xVar, ws.i iVar) {
        return null;
    }

    CharSequence b(au.x xVar, List<FacilityFacet> list, ws.i iVar, ws.g gVar);

    CharSequence c(au.x xVar, ws.i iVar, ws.g gVar);

    CharSequence d(au.x xVar, List<FacilityFacet> list, ws.i iVar, ws.g gVar);

    boolean e(au.x xVar, ws.i iVar, ws.g gVar);

    default CharSequence f(au.x xVar) {
        return "";
    }

    default CharSequence g(au.x xVar) {
        return "";
    }
}
