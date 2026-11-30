package com.disney.wdpro.facilityui.maps;

import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g implements bl0.b<f> {
    public static void a(f fVar, st.b bVar) {
        fVar.mapPermissionLifecycleObserverFactory = bVar;
    }

    @Named("genericDisneyMapProviderDelegate")
    public static void b(f fVar, wt.i iVar) {
        fVar.mapProviderDelegate = iVar;
    }
}
