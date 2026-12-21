package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2658b4 extends C2748n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C2661c f27366b;

    public C2658b4(C2661c c2661c) {
        this.f27366b = c2661c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    @Override // com.google.android.gms.internal.measurement.C2748n, com.google.android.gms.internal.measurement.InterfaceC2769q
    public final InterfaceC2769q j(String str, C1 c10, List list) {
        byte b10;
        switch (str) {
            case "getEventName":
                b10 = 0;
                break;
            case "getTimestamp":
                b10 = 3;
                break;
            case "getParamValue":
                b10 = 1;
                break;
            case "getParams":
                b10 = 2;
                break;
            case "setParamValue":
                b10 = 5;
                break;
            case "setEventName":
                b10 = 4;
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 == 0) {
            C2672d2.h("getEventName", 0, list);
            return new C2796u(this.f27366b.b().d());
        }
        if (b10 == 1) {
            C2672d2.h("getParamValue", 1, list);
            return E2.b(this.f27366b.b().c(c10.b((InterfaceC2769q) list.get(0)).a()));
        }
        if (b10 == 2) {
            C2672d2.h("getParams", 0, list);
            Map mapE = this.f27366b.b().e();
            C2748n c2748n = new C2748n();
            for (String str2 : mapE.keySet()) {
                c2748n.i(str2, E2.b(mapE.get(str2)));
            }
            return c2748n;
        }
        if (b10 == 3) {
            C2672d2.h("getTimestamp", 0, list);
            return new C2709i(Double.valueOf(this.f27366b.b().a()));
        }
        if (b10 != 4) {
            if (b10 != 5) {
                return super.j(str, c10, list);
            }
            C2672d2.h("setParamValue", 2, list);
            String strA = c10.b((InterfaceC2769q) list.get(0)).a();
            InterfaceC2769q interfaceC2769qB = c10.b((InterfaceC2769q) list.get(1));
            this.f27366b.b().g(strA, C2672d2.f(interfaceC2769qB));
            return interfaceC2769qB;
        }
        C2672d2.h("setEventName", 1, list);
        InterfaceC2769q interfaceC2769qB2 = c10.b((InterfaceC2769q) list.get(0));
        if (InterfaceC2769q.f27557N.equals(interfaceC2769qB2) || InterfaceC2769q.f27558O.equals(interfaceC2769qB2)) {
            throw new IllegalArgumentException("Illegal event name");
        }
        this.f27366b.b().f(interfaceC2769qB2.a());
        return new C2796u(interfaceC2769qB2.a());
    }
}
