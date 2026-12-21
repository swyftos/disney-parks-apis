package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class E2 {
    public static InterfaceC2769q a(C2648a2 c2648a2) {
        if (c2648a2 == null) {
            return InterfaceC2769q.f27557N;
        }
        int iF = c2648a2.F() - 1;
        if (iF == 1) {
            return c2648a2.E() ? new C2796u(c2648a2.z()) : InterfaceC2769q.f27564U;
        }
        if (iF == 2) {
            return c2648a2.D() ? new C2709i(Double.valueOf(c2648a2.w())) : new C2709i(null);
        }
        if (iF == 3) {
            return c2648a2.C() ? new C2693g(Boolean.valueOf(c2648a2.B())) : new C2693g(null);
        }
        if (iF != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listA = c2648a2.A();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(a((C2648a2) it.next()));
        }
        return new r(c2648a2.y(), arrayList);
    }

    public static InterfaceC2769q b(Object obj) {
        if (obj == null) {
            return InterfaceC2769q.f27558O;
        }
        if (obj instanceof String) {
            return new C2796u((String) obj);
        }
        if (obj instanceof Double) {
            return new C2709i((Double) obj);
        }
        if (obj instanceof Long) {
            return new C2709i(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C2709i(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C2693g((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            C2685f c2685f = new C2685f();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c2685f.C(c2685f.s(), b(it.next()));
            }
            return c2685f;
        }
        C2748n c2748n = new C2748n();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            InterfaceC2769q interfaceC2769qB = b(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                c2748n.i((String) string, interfaceC2769qB);
            }
        }
        return c2748n;
    }
}
