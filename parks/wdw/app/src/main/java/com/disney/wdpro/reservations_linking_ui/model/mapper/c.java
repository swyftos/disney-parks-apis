package com.disney.wdpro.reservations_linking_ui.model.mapper;

import android.text.TextUtils;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import javax.inject.Singleton;
import oo.m;

/* JADX INFO: loaded from: classes26.dex */
@Singleton
public class c {
    private static final String SELF_LINK = "self";
    private final a diningPartyMembersMapper;
    private final m facilityRepository;
    private final e partyMixMapper;
    private final x time;

    @Inject
    public c(m mVar, x xVar, e eVar, a aVar) {
        this.partyMixMapper = eVar;
        this.diningPartyMembersMapper = aVar;
        this.facilityRepository = mVar;
        this.time = xVar;
    }

    public com.disney.wdpro.reservations_linking_ui.model.f a(x60.a aVar) {
        x60.a.b bVar;
        Map<String, x60.c> map;
        x60.c cVar;
        com.disney.wdpro.reservations_linking_ui.model.f fVar = new com.disney.wdpro.reservations_linking_ui.model.f();
        if (aVar != null) {
            fVar.A(aVar.status);
            fVar.f(aVar.reservationNumber);
            x60.a.C0024a c0024a = aVar.eventDining;
            if (c0024a == null && (c0024a = aVar.showDining) == null && (c0024a = aVar.tableDining) == null) {
                c0024a = null;
            }
            if (c0024a != null) {
                fVar.v(this.partyMixMapper.a(c0024a.partyMix));
                x60.a.f fVar2 = c0024a.wdproEnterpriseDiningFacility;
                if (fVar2 != null && (map = fVar2.links) != null && map.containsKey(SELF_LINK) && (cVar = c0024a.wdproEnterpriseDiningFacility.links.get(SELF_LINK)) != null) {
                    String strJ = com.disney.wdpro.reservations_linking_ui.util.f.j(cVar.a(), Facility.FacilityDataType.DINING);
                    fVar.d(strJ);
                    Facility facilityFindWithId = this.facilityRepository.findWithId(strJ);
                    if (facilityFindWithId != null) {
                        fVar.e(facilityFindWithId.getName());
                    }
                }
                if (TextUtils.isEmpty(fVar.b()) && (bVar = c0024a.enterpriseDiningFacility) != null && !TextUtils.isEmpty(bVar.name)) {
                    fVar.e(c0024a.enterpriseDiningFacility.name);
                }
                if (!TextUtils.isEmpty(c0024a.startDateTime)) {
                    SimpleDateFormat simpleDateFormatG = this.time.G();
                    simpleDateFormatG.setTimeZone(TimeZone.getTimeZone("UTC"));
                    try {
                        fVar.z(simpleDateFormatG.parse(c0024a.startDateTime));
                    } catch (ParseException unused) {
                    }
                }
            }
            fVar.s(this.diningPartyMembersMapper.b(aVar.partyMembers));
        }
        return fVar;
    }
}
