package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0869b4 extends C0959n {
    private final C0872c b;

    public C0869b4(C0872c c0872c) {
        this.b = c0872c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    @Override // com.google.android.gms.internal.measurement.C0959n, com.google.android.gms.internal.measurement.InterfaceC0980q
    public final InterfaceC0980q j(String str, C1 c1, List list) {
        byte b;
        switch (str) {
            case "getEventName":
                b = 0;
                break;
            case "getTimestamp":
                b = 3;
                break;
            case "getParamValue":
                b = 1;
                break;
            case "getParams":
                b = 2;
                break;
            case "setParamValue":
                b = 5;
                break;
            case "setEventName":
                b = 4;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0) {
            C0883d2.h("getEventName", 0, list);
            return new C1007u(this.b.b().d());
        }
        if (b == 1) {
            C0883d2.h("getParamValue", 1, list);
            return E2.b(this.b.b().c(c1.b((InterfaceC0980q) list.get(0)).a()));
        }
        if (b == 2) {
            C0883d2.h("getParams", 0, list);
            Map mapE = this.b.b().e();
            C0959n c0959n = new C0959n();
            for (String str2 : mapE.keySet()) {
                c0959n.i(str2, E2.b(mapE.get(str2)));
            }
            return c0959n;
        }
        if (b == 3) {
            C0883d2.h("getTimestamp", 0, list);
            return new C0920i(Double.valueOf(this.b.b().a()));
        }
        if (b != 4) {
            if (b != 5) {
                return super.j(str, c1, list);
            }
            C0883d2.h("setParamValue", 2, list);
            String strA = c1.b((InterfaceC0980q) list.get(0)).a();
            InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) list.get(1));
            this.b.b().g(strA, C0883d2.f(interfaceC0980qB));
            return interfaceC0980qB;
        }
        C0883d2.h("setEventName", 1, list);
        InterfaceC0980q interfaceC0980qB2 = c1.b((InterfaceC0980q) list.get(0));
        if (InterfaceC0980q.N.equals(interfaceC0980qB2) || InterfaceC0980q.O.equals(interfaceC0980qB2)) {
            throw new IllegalArgumentException("Illegal event name");
        }
        this.b.b().f(interfaceC0980qB2.a());
        return new C1007u(interfaceC0980qB2.a());
    }
}
