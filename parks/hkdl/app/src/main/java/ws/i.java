package ws;

import android.content.Context;
import au.q;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.fragments.y0;
import com.google.common.base.v;
import com.google.common.collect.u0;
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
import js.m;
import qt.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class i implements Serializable {
    private q facilityFilter;
    private m facilityRepository;
    private j facilityTypeContainer;
    private final x time;
    private List<Facility.FacilityDataType> types;
    protected Map<String, WaitTimeInfo> waitTimeInfoMap;
    private final dp.g<WaitTimeInfo> waitTimesInfo;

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

    public i(dp.g<WaitTimeInfo> gVar) {
        this(gVar, null);
    }

    private Date d(x xVar, String str) {
        if (xVar == null || str == null) {
            return null;
        }
        try {
            return xVar.r().parse(str);
        } catch (ParseException unused) {
            return null;
        }
    }

    private WaitTimeInfo k(String str, String str2) {
        WaitTimeInfo waitTimeInfo = this.waitTimeInfoMap.get(str);
        return (waitTimeInfo != null || v.b(str2)) ? waitTimeInfo : this.waitTimeInfoMap.get(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean n(au.x xVar) {
        return xVar != null && this.types.contains(xVar.getType());
    }

    private void p() {
        synchronized (this.waitTimeInfoMap) {
            try {
                this.waitTimeInfoMap.clear();
                dp.g<WaitTimeInfo> gVar = this.waitTimesInfo;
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

    private boolean q(au.x xVar, y0 y0Var) {
        return y0Var.a() && l(xVar);
    }

    public i b() {
        i iVar = new i(this.waitTimesInfo, this.time);
        iVar.waitTimeInfoMap = new HashMap();
        synchronized (this.waitTimeInfoMap) {
            iVar.waitTimeInfoMap.putAll(this.waitTimeInfoMap);
        }
        return iVar;
    }

    public void c(au.x xVar, y0 y0Var, b bVar) {
        if (!m()) {
            bVar.b();
            return;
        }
        boolean zQ = q(xVar, y0Var);
        WaitTimeInfo waitTimeInfoI = i(xVar);
        if (!zQ) {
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
        ArrayList arrayListH = u0.h();
        if (m()) {
            for (Map.Entry<String, WaitTimeInfo> entry : this.waitTimeInfoMap.entrySet()) {
                if (entry.getValue().isDisplayable() || entry.getValue().isDown()) {
                    arrayListH.add(entry.getKey());
                }
            }
        }
        return arrayListH;
    }

    public CharSequence f(Context context, au.x xVar, String str) {
        x xVar2;
        WaitTimeInfo waitTimeInfoI = i(xVar);
        Date dateD = d(this.time, waitTimeInfoI.getFastPassStart());
        Date dateD2 = d(this.time, waitTimeInfoI.getFastPassEnd());
        if (dateD == null || dateD2 == null || (xVar2 = this.time) == null) {
            return "";
        }
        String strD = gu.g.d(context, xVar2, dateD);
        String strD2 = gu.g.d(context, this.time, dateD2);
        if (xVar.getType() == Facility.FacilityDataType.ENTERTAINMENT) {
            return strD2;
        }
        return strD + str + strD2;
    }

    public List<Facility.FacilityDataType> g() {
        return this.types;
    }

    public WaitTimeInfo h(String str) {
        if (m()) {
            return k(str, null);
        }
        return null;
    }

    public WaitTimeInfo i(au.x xVar) {
        if (m()) {
            return k(xVar.getId(), xVar.x1());
        }
        return null;
    }

    public String j(au.x xVar) {
        WaitTimeInfo waitTimeInfoK = k(xVar.getId(), xVar.x1());
        if (waitTimeInfoK == null || !waitTimeInfoK.isDisplayable()) {
            return "";
        }
        return m() ? waitTimeInfoK.getDisplayableWaitTime() : "--";
    }

    public boolean l(au.x xVar) {
        WaitTimeInfo waitTimeInfoI = i(xVar);
        return waitTimeInfoI != null && xVar.hasFastPass() && waitTimeInfoI.isFastPassAvailable();
    }

    public boolean m() {
        return this.waitTimesInfo.z0();
    }

    public List<au.x> o() {
        List<String> listE = e();
        List<Facility> listH = u0.h();
        if (!listE.isEmpty()) {
            listH = this.facilityRepository.l(listE);
        }
        return (List) StreamSupport.stream(this.facilityFilter.g(listH == null ? null : u0.i(qt.i.d(listH, this.facilityTypeContainer)), this.facilityRepository).spliterator(), false).filter(new Predicate() { // from class: ws.h
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return this.a.n((au.x) obj);
            }
        }).collect(Collectors.toList());
    }

    public i(dp.g<WaitTimeInfo> gVar, x xVar) {
        this.waitTimeInfoMap = new HashMap();
        this.waitTimesInfo = gVar;
        this.time = xVar;
        p();
    }

    public i(dp.g<WaitTimeInfo> gVar, x xVar, m mVar, j jVar, q qVar, List<Facility.FacilityDataType> list) {
        this.waitTimeInfoMap = new HashMap();
        this.waitTimesInfo = gVar;
        this.time = xVar;
        this.facilityRepository = mVar;
        this.facilityTypeContainer = jVar;
        this.facilityFilter = qVar;
        this.types = list;
        p();
    }
}
