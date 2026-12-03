package com.google.android.gms.maps;

import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.model.C1312f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zzf extends com.google.android.gms.maps.internal.zzh {
    final /* synthetic */ c.b f;

    zzf(c cVar, c.b bVar) {
        this.f = bVar;
    }

    @Override // com.google.android.gms.maps.internal.zzi
    public final IObjectWrapper C(com.google.android.gms.internal.maps.zzaa zzaaVar) {
        return ObjectWrapper.r4(this.f.e(new C1312f(zzaaVar)));
    }

    @Override // com.google.android.gms.maps.internal.zzi
    public final IObjectWrapper j(com.google.android.gms.internal.maps.zzaa zzaaVar) {
        return ObjectWrapper.r4(this.f.b(new C1312f(zzaaVar)));
    }
}
