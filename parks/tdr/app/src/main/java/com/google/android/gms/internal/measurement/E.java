package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class E extends AbstractC1028x {
    protected E() {
        this.a.add(N.AND);
        this.a.add(N.NOT);
        this.a.add(N.OR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1028x
    public final InterfaceC0980q a(String str, C1 c1, List list) {
        N n = N.ADD;
        int iOrdinal = C0883d2.e(str).ordinal();
        if (iOrdinal == 1) {
            C0883d2.h(N.AND.name(), 2, list);
            InterfaceC0980q interfaceC0980qB = c1.b((InterfaceC0980q) list.get(0));
            return !interfaceC0980qB.h().booleanValue() ? interfaceC0980qB : c1.b((InterfaceC0980q) list.get(1));
        }
        if (iOrdinal == 47) {
            C0883d2.h(N.NOT.name(), 1, list);
            return new C0904g(Boolean.valueOf(!c1.b((InterfaceC0980q) list.get(0)).h().booleanValue()));
        }
        if (iOrdinal != 50) {
            return super.b(str);
        }
        C0883d2.h(N.OR.name(), 2, list);
        InterfaceC0980q interfaceC0980qB2 = c1.b((InterfaceC0980q) list.get(0));
        return interfaceC0980qB2.h().booleanValue() ? interfaceC0980qB2 : c1.b((InterfaceC0980q) list.get(1));
    }
}
