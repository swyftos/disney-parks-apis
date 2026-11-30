package com.disney.wdpro.wayfindingui.manager;

import android.location.Location;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.SearchItem;
import com.disney.wdpro.facility.model.SearchItemResultsData;
import com.disney.wdpro.facilityui.event.i;
import com.disney.wdpro.wayfindingui.utils.s;
import com.google.common.base.k;
import com.google.common.base.p;
import com.google.common.base.t;
import com.google.common.base.u;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import com.google.common.collect.w2;
import gp.q;
import java.io.IOException;
import java.lang.reflect.UndeclaredThrowableException;
import java.net.URISyntaxException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import ko.h;
import kotlin.Pair;
import oo.e0;
import oo.m;
import oo.n;

/* JADX INFO: loaded from: classes30.dex */
public class f implements com.disney.wdpro.wayfindingui.manager.c {
    private final m facilityRepository;
    private final h facilitySearchApiClient;
    private final n facilityStatusRepository;
    private final o90.a navigationApiClient;
    private e0 schedulesRepository;
    private final com.disney.wdpro.wayfindingui.manager.b wayfindingConfig;

    class a implements k<Facility, String> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(Facility facility) {
            return facility.getAncestorFacility();
        }
    }

    class b implements t<Facility> {
        final /* synthetic */ Set val$ancestorsId;

        b(Set set) {
            this.val$ancestorsId = set;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(Facility facility) {
            return !this.val$ancestorsId.contains(facility.getId());
        }
    }

    class c implements k<Facility, String> {
        c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(Facility facility) {
            return facility.getId();
        }
    }

    class d implements t<Facility> {
        final /* synthetic */ Set val$locationIds;

        d(Set set) {
            this.val$locationIds = set;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(Facility facility) {
            return this.val$locationIds.contains(facility.getAncestorThemeParkId()) || this.val$locationIds.contains(facility.getAncestorWaterParkId()) || this.val$locationIds.contains(facility.getAncestorEntertainmentVenueId()) || this.val$locationIds.contains(facility.getAncestorResortId()) || this.val$locationIds.contains(facility.getAncestorLandId()) || this.val$locationIds.contains(facility.getId());
        }
    }

    @Inject
    public f(n nVar, e0 e0Var, m mVar, com.disney.wdpro.wayfindingui.manager.b bVar, o90.a aVar, h hVar) {
        this.facilityStatusRepository = nVar;
        this.schedulesRepository = e0Var;
        this.facilityRepository = mVar;
        this.facilitySearchApiClient = hVar;
        this.wayfindingConfig = bVar;
        this.navigationApiClient = aVar;
    }

    public static /* synthetic */ boolean i(p pVar, String str) {
        return !((String) pVar.c()).equals(str);
    }

    private com.disney.wdpro.wayfindingui.manager.c.a k(com.disney.wdpro.commons.utils.p pVar, com.disney.wdpro.commons.utils.p pVar2, boolean z, boolean z2, boolean z3) {
        boolean z4;
        com.disney.wdpro.wayfinding.model.a aVarN;
        com.disney.wdpro.wayfindingui.manager.c.a aVar = new com.disney.wdpro.wayfindingui.manager.c.a();
        String strB = com.disney.wdpro.wayfindingui.utils.t.b(pVar);
        String strB2 = com.disney.wdpro.wayfindingui.utils.t.b(pVar2);
        ArrayList arrayListI = q1.i();
        if (z2) {
            try {
                z4 = z;
                com.disney.wdpro.wayfinding.model.a aVarN2 = n(this.navigationApiClient.a(strB, strB2, com.disney.wdpro.wayfinding.model.g.WALKING, z4, s.f()));
                if (aVarN2 != null) {
                    arrayListI.add(aVarN2);
                }
            } catch (IOException e) {
                aVar.setException(e);
            } catch (UndeclaredThrowableException e2) {
                Throwable cause = e2.getCause();
                if ((cause instanceof IOException) || (cause instanceof Exception)) {
                    aVar.setException(cause);
                } else {
                    aVar.setException(new IOException("Proxy invocation failure " + e2.getMessage(), e2));
                }
            } catch (URISyntaxException | InvalidKeyException | NoSuchAlgorithmException | p90.a e3) {
                aVar.setException(e3);
            } catch (Exception e4) {
                aVar.setException(e4);
            }
        } else {
            z4 = z;
        }
        if (z3 && (aVarN = n(this.navigationApiClient.a(strB, strB2, com.disney.wdpro.wayfinding.model.g.TRANSIT, z4, s.f()))) != null) {
            arrayListI.add(aVarN);
        }
        if (arrayListI.isEmpty()) {
            aVar.setException(new p90.a("No directions found for " + strB + " -> " + strB2));
        }
        aVar.c(arrayListI);
        return aVar;
    }

    private List<Facility> l(List<Facility> list) {
        return g0.q(list).k(new b(g0.q(list).y(new a()).k(u.j()).w())).u();
    }

    private List<Facility> m(List<Facility> list, Set<String> set) {
        if (set == null || set.isEmpty()) {
            return q1.i();
        }
        w2.h(set).addAll(g0.q(this.facilityRepository.j(q1.j(set))).y(new c()).w());
        return g0.q(list).k(new d(set)).u();
    }

    private com.disney.wdpro.wayfinding.model.a n(com.disney.wdpro.wayfinding.model.a aVar) {
        ArrayList arrayListI = q1.i();
        for (com.disney.wdpro.wayfinding.model.d dVar : aVar.b()) {
            boolean z = true;
            for (com.disney.wdpro.wayfinding.model.e eVar : dVar.o()) {
                if (eVar.p() && !eVar.o()) {
                    z = false;
                }
            }
            if (z) {
                arrayListI.add(dVar);
            }
        }
        return new com.disney.wdpro.wayfinding.model.a(aVar.getStatus(), arrayListI);
    }

    private List<Facility> o(List<String> list) {
        ArrayList arrayListI = q1.i();
        List<Facility> listC = this.facilityRepository.c(list, false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), new ArrayList());
        }
        for (Facility facility : listC) {
            if (facility.getLatitude() != 0.0d && facility.getLongitude() != 0.0d) {
                ((List) linkedHashMap.get((facility.getAncestorFacility() == null || !linkedHashMap.containsKey(facility.getAncestorFacility())) ? facility.getId() : facility.getAncestorFacility())).add(facility);
            }
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            arrayListI.addAll((List) ((Map.Entry) it2.next()).getValue());
        }
        return arrayListI;
    }

    @Override // com.disney.wdpro.wayfindingui.manager.c
    public com.disney.wdpro.wayfindingui.manager.c.g a(String str, int i) {
        com.disney.wdpro.wayfindingui.manager.c.g gVar = new com.disney.wdpro.wayfindingui.manager.c.g();
        gVar.c(new Pair(this.facilityRepository.findWithId(str), Integer.valueOf(i)));
        return gVar;
    }

    @Override // com.disney.wdpro.wayfindingui.manager.c
    public com.disney.wdpro.wayfindingui.manager.c.a b(com.disney.wdpro.commons.utils.p pVar, com.disney.wdpro.commons.utils.p pVar2, boolean z) {
        return k(pVar, pVar2, z, true, true);
    }

    @Override // com.disney.wdpro.wayfindingui.manager.c
    public com.disney.wdpro.wayfindingui.manager.c.d c(String str, int i, Date date, p<String> pVar) {
        return s(str, null, i, date, pVar);
    }

    @Override // com.disney.wdpro.wayfindingui.manager.c
    public com.disney.wdpro.wayfindingui.manager.c.h d(List<String> list) {
        com.google.common.base.s.s(list);
        com.disney.wdpro.wayfindingui.manager.c.h hVar = new com.disney.wdpro.wayfindingui.manager.c.h();
        ArrayList arrayListI = q1.i();
        for (String str : list) {
            if (str != null && !str.isEmpty()) {
                arrayListI.addAll(this.schedulesRepository.g(str));
            }
        }
        hVar.waitTimesEvent = r(list);
        if (arrayListI.isEmpty()) {
            hVar.d(false);
            return hVar;
        }
        hVar.c(arrayListI);
        return hVar;
    }

    @Override // com.disney.wdpro.wayfindingui.manager.c
    public com.disney.wdpro.wayfindingui.manager.c.f e(String str, q qVar) {
        com.disney.wdpro.wayfindingui.manager.c.f fVar = new com.disney.wdpro.wayfindingui.manager.c.f();
        List<Facility> listN = this.facilityRepository.n(q1.l(new String[]{str}));
        if (listN.size() <= 1 || qVar == null || qVar.j().isEmpty()) {
            fVar.c(l(listN));
            return fVar;
        }
        fVar.c(l(m(listN, qVar.j())));
        return fVar;
    }

    @Override // com.disney.wdpro.wayfindingui.manager.c
    public com.disney.wdpro.wayfindingui.manager.c.a f(com.disney.wdpro.commons.utils.p pVar, com.disney.wdpro.commons.utils.p pVar2) {
        return k(pVar, pVar2, false, true, true);
    }

    @Override // com.disney.wdpro.wayfindingui.manager.c
    public com.disney.wdpro.wayfindingui.manager.c.e g(List<String> list, com.disney.wdpro.wayfinding.model.f fVar) {
        i iVarQ = q(list);
        com.disney.wdpro.wayfindingui.manager.c.e eVar = new com.disney.wdpro.wayfindingui.manager.c.e();
        eVar.transportType = fVar;
        if (iVarQ == null || iVarQ.n() == null || iVarQ.n().isEmpty()) {
            eVar.d(false);
            return eVar;
        }
        eVar.c(iVarQ);
        return eVar;
    }

    @Override // com.disney.wdpro.wayfindingui.manager.c
    public com.disney.wdpro.wayfindingui.manager.c.a h(com.disney.wdpro.commons.utils.p pVar, com.disney.wdpro.commons.utils.p pVar2) {
        return k(pVar, pVar2, false, true, false);
    }

    Map<String, List<Schedule>> p(List<String> list) {
        if (list == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str : list) {
            if (str != null && !str.isEmpty()) {
                map.put(str, this.schedulesRepository.g(str));
            }
        }
        return map;
    }

    i q(List<String> list) {
        if (list == null) {
            return null;
        }
        return new i(this.facilityStatusRepository.c((String[]) list.toArray(new String[0])));
    }

    public i r(List<String> list) {
        if (list == null) {
            return null;
        }
        return new i(this.facilityStatusRepository.b((String[]) list.toArray(new String[0])));
    }

    public com.disney.wdpro.wayfindingui.manager.c.d s(String str, Location location, int i, Date date, final p<String> pVar) {
        String str2;
        SearchItemResultsData searchItemResultsDataD;
        com.disney.wdpro.wayfindingui.manager.c.d dVar = new com.disney.wdpro.wayfindingui.manager.c.d();
        try {
            if (location != null) {
                str2 = str;
                searchItemResultsDataD = this.facilitySearchApiClient.d(this.wayfindingConfig.getDestinationCode(), str2, location.getLatitude(), location.getLongitude());
            } else {
                str2 = str;
                searchItemResultsDataD = this.facilitySearchApiClient.d(this.wayfindingConfig.getDestinationCode(), str2, 0.0d, 0.0d);
            }
            g0 g0VarY = g0.q(searchItemResultsDataD.getItems()).y(new k() { // from class: com.disney.wdpro.wayfindingui.manager.d
                public final Object apply(Object obj) {
                    return ((SearchItem) obj).getId();
                }
            });
            if (pVar.d()) {
                g0VarY = g0VarY.k(new t() { // from class: com.disney.wdpro.wayfindingui.manager.e
                    public final boolean apply(Object obj) {
                        return f.i(pVar, (String) obj);
                    }
                });
            }
            dVar.c(new com.disney.wdpro.wayfindingui.manager.c.b(new com.disney.wdpro.wayfindingui.manager.c.C0003c(o(g0VarY.u()), p(g0VarY.u()), r(g0VarY.u()), searchItemResultsDataD.getSearchId()), date, str2));
            return dVar;
        } catch (IOException unused) {
            dVar.d(false);
            return dVar;
        }
    }
}
