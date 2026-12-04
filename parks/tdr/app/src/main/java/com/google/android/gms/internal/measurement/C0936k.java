package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final /* synthetic */ class C0936k {
    public static InterfaceC0980q a(InterfaceC0952m interfaceC0952m, InterfaceC0980q interfaceC0980q, C1 c1, List list) {
        if (interfaceC0952m.g(interfaceC0980q.a())) {
            InterfaceC0980q interfaceC0980qK = interfaceC0952m.k(interfaceC0980q.a());
            if (interfaceC0980qK instanceof AbstractC0928j) {
                return ((AbstractC0928j) interfaceC0980qK).c(c1, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", interfaceC0980q.a()));
        }
        if (!"hasOwnProperty".equals(interfaceC0980q.a())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", interfaceC0980q.a()));
        }
        C0883d2.h("hasOwnProperty", 1, list);
        return interfaceC0952m.g(c1.b((InterfaceC0980q) list.get(0)).a()) ? InterfaceC0980q.S : InterfaceC0980q.T;
    }

    public static Iterator b(Map map) {
        return new C0944l(map.keySet().iterator());
    }
}
