package com.disney.wdpro.facilityui.event;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.manager.j;
import com.disney.wdpro.facilityui.manager.k;
import com.google.common.base.y;
import com.google.common.collect.n1;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import ro.q;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class i implements Serializable {
    private q facilityFilter;
    private l facilityRepository;
    private k facilityTypeContainer;
    private final x time;
    private List<Facility.FacilityDataType> types;
    protected Map<String, WaitTimeInfo> waitTimeInfoMap;
    private final com.disney.wdpro.dash.g<WaitTimeInfo> waitTimesInfo;

    public enum a {
        AVAILABLE,
        UNAVAILABLE,
        CONDITIONAL
    }

    public interface b {
        void a();

        void b();

        void c();

        void d();

        void e();
    }

    public i(com.disney.wdpro.dash.g<WaitTimeInfo> gVar) {
        this(gVar, null);
    }

    private Date d(x xVar, String str) {
        if (xVar == null || str == null) {
            return null;
        }
        try {
            return xVar.z().parse(str);
        } catch (ParseException unused) {
            return null;
        }
    }

    private WaitTimeInfo k(String str, String str2) {
        WaitTimeInfo waitTimeInfo = this.waitTimeInfoMap.get(str);
        return (waitTimeInfo != null || y.b(str2)) ? waitTimeInfo : this.waitTimeInfoMap.get(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean o(ro.x xVar) {
        return xVar != null && this.types.contains(xVar.getType());
    }

    private void q() {
        synchronized (this.waitTimeInfoMap) {
            try {
                this.waitTimeInfoMap.clear();
                com.disney.wdpro.dash.g<WaitTimeInfo> gVar = this.waitTimesInfo;
                if (gVar != null) {
                    for (WaitTimeInfo waitTimeInfo : gVar) {
                        this.waitTimeInfoMap.put(waitTimeInfo.getFacilityId(), waitTimeInfo);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean r(ro.x xVar, y0 y0Var) {
        return y0Var.isFastPassReturnTimesBlockEnabled() && m(xVar);
    }

    public i b() {
        i iVar = new i(this.waitTimesInfo, this.time);
        iVar.waitTimeInfoMap = new HashMap();
        synchronized (this.waitTimeInfoMap) {
            iVar.waitTimeInfoMap.putAll(this.waitTimeInfoMap);
        }
        return iVar;
    }

    public void c(ro.x xVar, y0 y0Var, b bVar) {
        if (!n()) {
            bVar.b();
            return;
        }
        boolean zR = r(xVar, y0Var);
        WaitTimeInfo waitTimeInfoI = i(xVar);
        if (!zR) {
            bVar.c();
            return;
        }
        if (waitTimeInfoI == null) {
            bVar.e();
            return;
        }
        if (waitTimeInfoI.isFastPassStartTimeNotAvailable()) {
            bVar.d();
        } else if (waitTimeInfoI.isFastPassStartTimeEmpty()) {
            bVar.a();
        } else {
            bVar.e();
        }
    }

    public List<String> e() {
        ArrayList arrayListI = n1.i();
        if (n()) {
            for (Map.Entry<String, WaitTimeInfo> entry : this.waitTimeInfoMap.entrySet()) {
                if (entry.getValue().isDisplayable() || entry.getValue().isDown()) {
                    arrayListI.add(entry.getKey());
                }
            }
        }
        return arrayListI;
    }

    public CharSequence f(Context context, ro.x xVar, String str) {
        x xVar2;
        WaitTimeInfo waitTimeInfoI = i(xVar);
        Date dateD = d(this.time, waitTimeInfoI.getFastPassStart());
        Date dateD2 = d(this.time, waitTimeInfoI.getFastPassEnd());
        if (dateD == null || dateD2 == null || (xVar2 = this.time) == null) {
            return "";
        }
        String strD = com.disney.wdpro.facilityui.util.g.d(context, xVar2, dateD);
        String strD2 = com.disney.wdpro.facilityui.util.g.d(context, this.time, dateD2);
        if (xVar.getType() == Facility.FacilityDataType.ENTERTAINMENT) {
            return strD2;
        }
        return strD + str + strD2;
    }

    public List<Facility.FacilityDataType> g() {
        return this.types;
    }

    public WaitTimeInfo h(String str) {
        if (n()) {
            return k(str, null);
        }
        return null;
    }

    public WaitTimeInfo i(ro.x xVar) {
        if (n()) {
            return k(xVar.getId(), xVar.n1());
        }
        return null;
    }

    public String j(ro.x xVar) {
        WaitTimeInfo waitTimeInfoK = k(xVar.getId(), xVar.n1());
        if (waitTimeInfoK == null || !waitTimeInfoK.isDisplayable()) {
            return "";
        }
        return n() ? waitTimeInfoK.getDisplayableWaitTime() : "--";
    }

    public List<WaitTimeInfo> l() {
        return this.waitTimesInfo;
    }

    public boolean m(ro.x xVar) {
        WaitTimeInfo waitTimeInfoI = i(xVar);
        return waitTimeInfoI != null && xVar.hasFastPass() && waitTimeInfoI.isFastPassAvailable();
    }

    public boolean n() {
        return this.waitTimesInfo.z0();
    }

    public List<ro.x> p() {
        List<String> listE = e();
        List listI = n1.i();
        if (!listE.isEmpty()) {
            listI = this.facilityRepository.m(listE);
        }
        return (List) StreamSupport.stream(this.facilityFilter.h(listI == null ? null : n1.j(j.e(listI, this.facilityTypeContainer)), this.facilityRepository).spliterator(), false).filter(new Predicate() { // from class: com.disney.wdpro.facilityui.event.h
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.a.o((ro.x) obj);
            }
        }).collect(Collectors.toList());
    }

    public i(com.disney.wdpro.dash.g<WaitTimeInfo> gVar, x xVar) {
        this.waitTimeInfoMap = new HashMap();
        this.waitTimesInfo = gVar;
        this.time = xVar;
        q();
    }

    public i(com.disney.wdpro.dash.g<WaitTimeInfo> gVar, x xVar, l lVar, k kVar, q qVar, List<Facility.FacilityDataType> list) {
        this.waitTimeInfoMap = new HashMap();
        this.waitTimesInfo = gVar;
        this.time = xVar;
        this.facilityRepository = lVar;
        this.facilityTypeContainer = kVar;
        this.facilityFilter = qVar;
        this.types = list;
        q();
    }
}
