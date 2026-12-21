package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.D5;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class P1 implements D5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f29683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Q1 f29684b;

    P1(Q1 q10, String str) {
        this.f29684b = q10;
        this.f29683a = str;
    }

    @Override // com.google.android.gms.internal.measurement.D5
    public final String l(String str) {
        Map map = (Map) this.f29684b.f29696d.get(this.f29683a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
