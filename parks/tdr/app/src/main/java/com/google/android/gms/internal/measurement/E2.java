package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class E2 {
    public static InterfaceC0980q a(C0859a2 c0859a2) {
        if (c0859a2 == null) {
            return InterfaceC0980q.N;
        }
        int iF = c0859a2.F() - 1;
        if (iF == 1) {
            return c0859a2.E() ? new C1007u(c0859a2.z()) : InterfaceC0980q.U;
        }
        if (iF == 2) {
            return c0859a2.D() ? new C0920i(Double.valueOf(c0859a2.w())) : new C0920i(null);
        }
        if (iF == 3) {
            return c0859a2.C() ? new C0904g(Boolean.valueOf(c0859a2.B())) : new C0904g(null);
        }
        if (iF != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listA = c0859a2.A();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(a((C0859a2) it.next()));
        }
        return new r(c0859a2.y(), arrayList);
    }

    public static InterfaceC0980q b(Object obj) {
        if (obj == null) {
            return InterfaceC0980q.O;
        }
        if (obj instanceof String) {
            return new C1007u((String) obj);
        }
        if (obj instanceof Double) {
            return new C0920i((Double) obj);
        }
        if (obj instanceof Long) {
            return new C0920i(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C0920i(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C0904g((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            C0896f c0896f = new C0896f();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c0896f.C(c0896f.s(), b(it.next()));
            }
            return c0896f;
        }
        C0959n c0959n = new C0959n();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            InterfaceC0980q interfaceC0980qB = b(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                c0959n.i((String) string, interfaceC0980qB);
            }
        }
        return c0959n;
    }
}
