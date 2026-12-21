package com.google.android.gms.common.api;

import android.text.TextUtils;
import com.google.android.gms.common.api.internal.C2572b;
import com.google.android.gms.common.internal.C2608m;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class AvailabilityException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S.a f26346a;

    public AvailabilityException(S.a aVar) {
        this.f26346a = aVar;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z10 = true;
        for (C2572b c2572b : this.f26346a.keySet()) {
            com.google.android.gms.common.b bVar = (com.google.android.gms.common.b) C2608m.l((com.google.android.gms.common.b) this.f26346a.get(c2572b));
            z10 &= !bVar.a0();
            arrayList.add(c2572b.b() + ": " + String.valueOf(bVar));
        }
        StringBuilder sb2 = new StringBuilder();
        if (z10) {
            sb2.append("None of the queried APIs are available. ");
        } else {
            sb2.append("Some of the queried APIs are unavailable. ");
        }
        sb2.append(TextUtils.join("; ", arrayList));
        return sb2.toString();
    }
}
