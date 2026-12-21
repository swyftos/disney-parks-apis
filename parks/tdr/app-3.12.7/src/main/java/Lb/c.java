package Lb;

import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: compiled from: ExtraDataBeaconTracker.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class c implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, HashMap<Integer, org.altbeacon.beacon.c>> f7319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f7320b;

    public c() {
        this(true);
    }

    private String a(org.altbeacon.beacon.c cVar) {
        if (!this.f7320b) {
            return cVar.b();
        }
        return cVar.b() + cVar.E();
    }

    private org.altbeacon.beacon.c c(org.altbeacon.beacon.c cVar) {
        if (cVar.F()) {
            d(cVar);
            return null;
        }
        String strA = a(cVar);
        HashMap<Integer, org.altbeacon.beacon.c> map = this.f7319a.get(strA);
        if (map == null) {
            map = new HashMap<>();
        } else {
            cVar.N(map.values().iterator().next().f());
        }
        map.put(Integer.valueOf(cVar.hashCode()), cVar);
        this.f7319a.put(strA, map);
        return cVar;
    }

    private void d(org.altbeacon.beacon.c cVar) {
        HashMap<Integer, org.altbeacon.beacon.c> map = this.f7319a.get(a(cVar));
        if (map != null) {
            for (org.altbeacon.beacon.c cVar2 : map.values()) {
                cVar2.a0(cVar.A());
                cVar2.N(cVar.c());
            }
        }
    }

    public synchronized org.altbeacon.beacon.c b(org.altbeacon.beacon.c cVar) {
        try {
            if (cVar.G() || cVar.E() != -1) {
                cVar = c(cVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return cVar;
    }

    public c(boolean z10) {
        this.f7319a = new HashMap<>();
        this.f7320b = z10;
    }
}
