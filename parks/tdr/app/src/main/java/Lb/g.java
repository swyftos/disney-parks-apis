package Lb;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: RangeState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class g implements Serializable {
    private static boolean c = false;
    private a a;
    private Map<org.altbeacon.beacon.c, h> b = new HashMap();

    public g(a aVar) {
        this.a = aVar;
    }

    public static boolean d() {
        return c;
    }

    public static void e(boolean z) {
        c = z;
    }

    public void a(org.altbeacon.beacon.c cVar) {
        h hVar = this.b.get(cVar);
        if (hVar != null) {
            if (Jb.d.e()) {
                Jb.d.a("RangeState", "adding %s to existing range for: %s", cVar, hVar);
            }
            hVar.j(cVar);
        } else {
            if (Jb.d.e()) {
                Jb.d.a("RangeState", "adding %s to new rangedBeacon", cVar);
            }
            this.b.put(cVar, new h(cVar));
        }
    }

    public synchronized Collection<org.altbeacon.beacon.c> b() {
        ArrayList arrayList;
        HashMap map = new HashMap();
        arrayList = new ArrayList();
        synchronized (this.b) {
            try {
                for (org.altbeacon.beacon.c cVar : this.b.keySet()) {
                    h hVar = this.b.get(cVar);
                    if (hVar != null) {
                        if (hVar.g()) {
                            hVar.b();
                            if (!hVar.h()) {
                                arrayList.add(hVar.c());
                            }
                        }
                        if (!hVar.h()) {
                            if (!c || hVar.f()) {
                                hVar.i(false);
                            }
                            map.put(cVar, hVar);
                        } else {
                            Jb.d.a("RangeState", "Dumping beacon from RangeState because it has no recent measurements.", new Object[0]);
                        }
                    }
                }
                this.b = map;
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public a c() {
        return this.a;
    }
}
