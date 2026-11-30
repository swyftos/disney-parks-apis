package un0;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.altbeacon.beacon.Beacon;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class g implements Serializable {
    private static boolean c = false;
    private a a;
    private Map<Beacon, h> b = new HashMap();

    public g(a aVar) {
        this.a = aVar;
    }

    public static boolean d() {
        return c;
    }

    public static void e(boolean z) {
        c = z;
    }

    public void a(Beacon beacon) {
        h hVar = this.b.get(beacon);
        if (hVar != null) {
            if (sn0.e.e()) {
                sn0.e.a("RangeState", "adding %s to existing range for: %s", beacon, hVar);
            }
            hVar.j(beacon);
        } else {
            if (sn0.e.e()) {
                sn0.e.a("RangeState", "adding %s to new rangedBeacon", beacon);
            }
            this.b.put(beacon, new h(beacon));
        }
    }

    public synchronized Collection<Beacon> b() {
        ArrayList arrayList;
        HashMap map = new HashMap();
        arrayList = new ArrayList();
        synchronized (this.b) {
            try {
                for (Beacon beacon : this.b.keySet()) {
                    h hVar = this.b.get(beacon);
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
                            map.put(beacon, hVar);
                        } else {
                            sn0.e.a("RangeState", "Dumping beacon from RangeState because it has no recent measurements.", new Object[0]);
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
