package com.disney.wdpro.facilityui.event;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.facilityui.manager.l;
import com.google.common.base.y;
import com.google.common.collect.q1;
import gp.q;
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
import oo.m;

/* JADX INFO: loaded from: classes3.dex */
public class i implements Serializable {
    private q facilityFilter;
    private m facilityRepository;
    private com.disney.wdpro.facilityui.manager.m facilityTypeContainer;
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

    private WaitTimeInfo l(String str, String str2) {
        WaitTimeInfo waitTimeInfo = this.waitTimeInfoMap.get(str);
        return (waitTimeInfo != null || y.b(str2)) ? waitTimeInfo : this.waitTimeInfoMap.get(str2);
    }

    private WaitTimeInfo m(String str) {
        for (WaitTimeInfo waitTimeInfo : this.waitTimesInfo) {
            if (waitTimeInfo.getAlternateId() != null && waitTimeInfo.getAlternateId().equals(str)) {
                return waitTimeInfo;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean q(gp.x xVar) {
        return xVar != null && this.types.contains(xVar.getType());
    }

    private void s() {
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

    private boolean t(gp.x xVar, y0 y0Var) {
        return y0Var.a() && o(xVar);
    }

    public i b() {
        i iVar = new i(this.waitTimesInfo, this.time);
        iVar.waitTimeInfoMap = new HashMap();
        synchronized (this.waitTimeInfoMap) {
            iVar.waitTimeInfoMap.putAll(this.waitTimeInfoMap);
        }
        return iVar;
    }

    public void c(gp.x xVar, y0 y0Var, b bVar) {
        if (!p()) {
            bVar.b();
            return;
        }
        boolean zT = t(xVar, y0Var);
        WaitTimeInfo waitTimeInfoJ = j(xVar);
        if (!zT) {
            bVar.c();
            return;
        }
        if (waitTimeInfoJ == null) {
            bVar.e();
            return;
        }
        if (waitTimeInfoJ.isFastPassStartTimeNotAvailable()) {
            bVar.d();
        } else if (waitTimeInfoJ.isFastPassStartTimeEmpty()) {
            bVar.a();
        } else {
            bVar.e();
        }
    }

    public List<String> e() {
        ArrayList arrayListI = q1.i();
        if (p()) {
            for (Map.Entry<String, WaitTimeInfo> entry : this.waitTimeInfoMap.entrySet()) {
                if (entry.getValue().isDisplayable() || entry.getValue().isDown()) {
                    arrayListI.add(entry.getKey());
                }
            }
        }
        return arrayListI;
    }

    public CharSequence f(Context context, gp.x xVar, String str) {
        x xVar2;
        WaitTimeInfo waitTimeInfoJ = j(xVar);
        Date dateD = d(this.time, waitTimeInfoJ.getFastPassStart());
        Date dateD2 = d(this.time, waitTimeInfoJ.getFastPassEnd());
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
        if (p()) {
            return m(str);
        }
        return null;
    }

    public WaitTimeInfo i(String str) {
        if (p()) {
            return l(str, null);
        }
        return null;
    }

    public WaitTimeInfo j(gp.x xVar) {
        if (p()) {
            return l(xVar.getId(), xVar.getAncestorFacilityId());
        }
        return null;
    }

    public String k(gp.x xVar) {
        WaitTimeInfo waitTimeInfoL = l(xVar.getId(), xVar.getAncestorFacilityId());
        if (waitTimeInfoL == null || !waitTimeInfoL.isDisplayable()) {
            return "";
        }
        return p() ? waitTimeInfoL.getDisplayableWaitTime() : "--";
    }

    public List<WaitTimeInfo> n() {
        return this.waitTimesInfo;
    }

    public boolean o(gp.x xVar) {
        WaitTimeInfo waitTimeInfoJ = j(xVar);
        return waitTimeInfoJ != null && xVar.hasFastPass() && waitTimeInfoJ.isFastPassAvailable();
    }

    public boolean p() {
        return this.waitTimesInfo.y0();
    }

    public List<gp.x> r() {
        List<String> listE = e();
        List<Facility> listI = q1.i();
        if (!listE.isEmpty()) {
            listI = this.facilityRepository.n(listE);
        }
        return (List) StreamSupport.stream(this.facilityFilter.h(listI == null ? null : q1.j(l.e(listI, this.facilityTypeContainer)), this.facilityRepository).spliterator(), false).filter(new Predicate() { // from class: com.disney.wdpro.facilityui.event.h
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.a.q((gp.x) obj);
            }
        }).collect(Collectors.toList());
    }

    public i(com.disney.wdpro.dash.g<WaitTimeInfo> gVar, x xVar) {
        this.waitTimeInfoMap = new HashMap();
        this.waitTimesInfo = gVar;
        this.time = xVar;
        s();
    }

    public i(com.disney.wdpro.dash.g<WaitTimeInfo> gVar, x xVar, m mVar, com.disney.wdpro.facilityui.manager.m mVar2, q qVar, List<Facility.FacilityDataType> list) {
        this.waitTimeInfoMap = new HashMap();
        this.waitTimesInfo = gVar;
        this.time = xVar;
        this.facilityRepository = mVar;
        this.facilityTypeContainer = mVar2;
        this.facilityFilter = qVar;
        this.types = list;
        s();
    }
}
