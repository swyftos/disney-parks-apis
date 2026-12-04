package com.google.android.gms.common.api;

import android.text.TextUtils;
import com.google.android.gms.common.api.internal.C0783b;
import com.google.android.gms.common.internal.C0819m;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class AvailabilityException extends Exception {
    private final S.a a;

    public AvailabilityException(S.a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (C0783b c0783b : this.a.keySet()) {
            com.google.android.gms.common.b bVar = (com.google.android.gms.common.b) C0819m.l((com.google.android.gms.common.b) this.a.get(c0783b));
            z &= !bVar.a0();
            arrayList.add(c0783b.b() + ": " + String.valueOf(bVar));
        }
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("None of the queried APIs are available. ");
        } else {
            sb.append("Some of the queried APIs are unavailable. ");
        }
        sb.append(TextUtils.join("; ", arrayList));
        return sb.toString();
    }
}
