package Lb;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: RangeState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class g implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f7329c = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f7330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<org.altbeacon.beacon.c, h> f7331b = new HashMap();

    public g(a aVar) {
        this.f7330a = aVar;
    }

    public static boolean d() {
        return f7329c;
    }

    public static void e(boolean z10) {
        f7329c = z10;
    }

    public void a(org.altbeacon.beacon.c cVar) {
        h hVar = this.f7331b.get(cVar);
        if (hVar != null) {
            if (Jb.d.e()) {
                Jb.d.a("RangeState", "adding %s to existing range for: %s", cVar, hVar);
            }
            hVar.j(cVar);
        } else {
            if (Jb.d.e()) {
                Jb.d.a("RangeState", "adding %s to new rangedBeacon", cVar);
            }
            this.f7331b.put(cVar, new h(cVar));
        }
    }

    public synchronized Collection<org.altbeacon.beacon.c> b() {
        ArrayList arrayList;
        HashMap map = new HashMap();
        arrayList = new ArrayList();
        synchronized (this.f7331b) {
            try {
                for (org.altbeacon.beacon.c cVar : this.f7331b.keySet()) {
                    h hVar = this.f7331b.get(cVar);
                    if (hVar != null) {
                        if (hVar.g()) {
                            hVar.b();
                            if (!hVar.h()) {
                                arrayList.add(hVar.c());
                            }
                        }
                        if (!hVar.h()) {
                            if (!f7329c || hVar.f()) {
                                hVar.i(false);
                            }
                            map.put(cVar, hVar);
                        } else {
                            Jb.d.a("RangeState", "Dumping beacon from RangeState because it has no recent measurements.", new Object[0]);
                        }
                    }
                }
                this.f7331b = map;
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public a c() {
        return this.f7330a;
    }
}
