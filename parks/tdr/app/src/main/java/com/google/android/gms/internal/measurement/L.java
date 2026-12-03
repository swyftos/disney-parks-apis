package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class L extends AbstractC1028x {
    @Override // com.google.android.gms.internal.measurement.AbstractC1028x
    public final InterfaceC0980q a(String str, C1 c1, List list) {
        if (str == null || str.isEmpty() || !c1.h(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        InterfaceC0980q interfaceC0980qD = c1.d(str);
        if (interfaceC0980qD instanceof AbstractC0928j) {
            return ((AbstractC0928j) interfaceC0980qD).c(c1, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
