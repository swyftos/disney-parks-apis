package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.D5;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class P1 implements D5 {
    final /* synthetic */ String a;
    final /* synthetic */ Q1 b;

    P1(Q1 q1, String str) {
        this.b = q1;
        this.a = str;
    }

    @Override // com.google.android.gms.internal.measurement.D5
    public final String l(String str) {
        Map map = (Map) this.b.d.get(this.a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
