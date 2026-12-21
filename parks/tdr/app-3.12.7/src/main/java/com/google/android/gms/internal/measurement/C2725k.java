package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final /* synthetic */ class C2725k {
    public static InterfaceC2769q a(InterfaceC2741m interfaceC2741m, InterfaceC2769q interfaceC2769q, C1 c10, List list) {
        if (interfaceC2741m.g(interfaceC2769q.a())) {
            InterfaceC2769q interfaceC2769qK = interfaceC2741m.k(interfaceC2769q.a());
            if (interfaceC2769qK instanceof AbstractC2717j) {
                return ((AbstractC2717j) interfaceC2769qK).c(c10, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", interfaceC2769q.a()));
        }
        if (!"hasOwnProperty".equals(interfaceC2769q.a())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", interfaceC2769q.a()));
        }
        C2672d2.h("hasOwnProperty", 1, list);
        return interfaceC2741m.g(c10.b((InterfaceC2769q) list.get(0)).a()) ? InterfaceC2769q.f27562S : InterfaceC2769q.f27563T;
    }

    public static Iterator b(Map map) {
        return new C2733l(map.keySet().iterator());
    }
}
