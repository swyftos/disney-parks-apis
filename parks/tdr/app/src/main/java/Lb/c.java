package Lb;

import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: compiled from: ExtraDataBeaconTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class c implements Serializable {
    private final HashMap<String, HashMap<Integer, org.altbeacon.beacon.c>> a;
    private final boolean b;

    public c() {
        this(true);
    }

    private String a(org.altbeacon.beacon.c cVar) {
        if (!this.b) {
            return cVar.b();
        }
        return cVar.b() + cVar.F();
    }

    private org.altbeacon.beacon.c c(org.altbeacon.beacon.c cVar) {
        if (cVar.H()) {
            d(cVar);
            return null;
        }
        String strA = a(cVar);
        HashMap<Integer, org.altbeacon.beacon.c> map = this.a.get(strA);
        if (map == null) {
            map = new HashMap<>();
        } else {
            cVar.S(map.values().iterator().next().f());
        }
        map.put(Integer.valueOf(cVar.hashCode()), cVar);
        this.a.put(strA, map);
        return cVar;
    }

    private void d(org.altbeacon.beacon.c cVar) {
        HashMap<Integer, org.altbeacon.beacon.c> map = this.a.get(a(cVar));
        if (map != null) {
            for (org.altbeacon.beacon.c cVar2 : map.values()) {
                cVar2.a0(cVar.B());
                cVar2.S(cVar.c());
            }
        }
    }

    public synchronized org.altbeacon.beacon.c b(org.altbeacon.beacon.c cVar) {
        try {
            if (cVar.I() || cVar.F() != -1) {
                cVar = c(cVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return cVar;
    }

    public c(boolean z) {
        this.a = new HashMap<>();
        this.b = z;
    }
}
