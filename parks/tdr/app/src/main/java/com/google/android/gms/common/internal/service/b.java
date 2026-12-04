package com.google.android.gms.common.internal.service;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC0785d;
import com.google.android.gms.common.api.internal.InterfaceC0792k;
import com.google.android.gms.common.internal.C0810d;
import com.google.android.gms.common.internal.C0825t;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class b extends com.google.android.gms.common.api.a.AbstractC0051a {
    b() {
    }

    @Override // com.google.android.gms.common.api.a.AbstractC0051a
    public final /* synthetic */ com.google.android.gms.common.api.a.f b(Context context, Looper looper, C0810d c0810d, Object obj, InterfaceC0785d interfaceC0785d, InterfaceC0792k interfaceC0792k) {
        return new d(context, looper, c0810d, (C0825t) obj, interfaceC0785d, interfaceC0792k);
    }
}
