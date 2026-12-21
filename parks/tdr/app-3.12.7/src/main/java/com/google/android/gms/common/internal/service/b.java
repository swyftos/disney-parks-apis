package com.google.android.gms.common.internal.service;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC2574d;
import com.google.android.gms.common.api.internal.InterfaceC2581k;
import com.google.android.gms.common.internal.C2599d;
import com.google.android.gms.common.internal.C2614t;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class b extends com.google.android.gms.common.api.a.AbstractC0285a {
    b() {
    }

    @Override // com.google.android.gms.common.api.a.AbstractC0285a
    public final /* synthetic */ com.google.android.gms.common.api.a.f b(Context context, Looper looper, C2599d c2599d, Object obj, InterfaceC2574d interfaceC2574d, InterfaceC2581k interfaceC2581k) {
        return new d(context, looper, c2599d, (C2614t) obj, interfaceC2574d, interfaceC2581k);
    }
}
