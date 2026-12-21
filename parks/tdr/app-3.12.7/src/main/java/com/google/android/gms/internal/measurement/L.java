package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class L extends AbstractC2817x {
    @Override // com.google.android.gms.internal.measurement.AbstractC2817x
    public final InterfaceC2769q a(String str, C1 c10, List list) {
        if (str == null || str.isEmpty() || !c10.h(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        InterfaceC2769q interfaceC2769qD = c10.d(str);
        if (interfaceC2769qD instanceof AbstractC2717j) {
            return ((AbstractC2717j) interfaceC2769qD).c(c10, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
