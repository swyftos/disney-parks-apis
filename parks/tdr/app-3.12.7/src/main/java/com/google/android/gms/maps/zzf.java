package com.google.android.gms.maps;

import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.model.C3101f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zzf extends com.google.android.gms.maps.internal.zzh {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ c.b f29464f;

    zzf(c cVar, c.b bVar) {
        this.f29464f = bVar;
    }

    @Override // com.google.android.gms.maps.internal.zzi
    public final IObjectWrapper C(com.google.android.gms.internal.maps.zzaa zzaaVar) {
        return ObjectWrapper.r4(this.f29464f.e(new C3101f(zzaaVar)));
    }

    @Override // com.google.android.gms.maps.internal.zzi
    public final IObjectWrapper j(com.google.android.gms.internal.maps.zzaa zzaaVar) {
        return ObjectWrapper.r4(this.f29464f.b(new C3101f(zzaaVar)));
    }
}
