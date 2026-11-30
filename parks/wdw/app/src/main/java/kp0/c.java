package kp0;

import java.io.Serializable;
import java.util.HashMap;
import org.altbeacon.beacon.Beacon;

/* JADX INFO: loaded from: classes7.dex */
public class c implements Serializable {
    private final HashMap<String, HashMap<Integer, Beacon>> a;
    private final boolean b;

    public c() {
        this(true);
    }

    private String a(Beacon beacon) {
        if (!this.b) {
            return beacon.b();
        }
        return beacon.b() + beacon.q();
    }

    private Beacon c(Beacon beacon) {
        if (beacon.s()) {
            d(beacon);
            return null;
        }
        String strA = a(beacon);
        HashMap<Integer, Beacon> map = this.a.get(strA);
        if (map == null) {
            map = new HashMap<>();
        } else {
            beacon.v(map.values().iterator().next().f());
        }
        map.put(Integer.valueOf(beacon.hashCode()), beacon);
        this.a.put(strA, map);
        return beacon;
    }

    private void d(Beacon beacon) {
        HashMap<Integer, Beacon> map = this.a.get(a(beacon));
        if (map != null) {
            for (Beacon beacon2 : map.values()) {
                beacon2.A(beacon.p());
                beacon2.v(beacon.c());
            }
        }
    }

    public synchronized Beacon b(Beacon beacon) {
        try {
            if (beacon.t() || beacon.q() != -1) {
                beacon = c(beacon);
            }
        } catch (Throwable th) {
            throw th;
        }
        return beacon;
    }

    public c(boolean z) {
        this.a = new HashMap<>();
        this.b = z;
    }
}
