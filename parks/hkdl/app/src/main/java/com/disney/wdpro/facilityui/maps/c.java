package com.disney.wdpro.facilityui.maps;

import javax.inject.Named;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class c implements bl0.b<b> {
    public static void a(b bVar, st.b bVar2) {
        bVar.mapPermissionLifecycleObserverFactory = bVar2;
    }

    @Named("legacyDisneyMapProviderDelegate")
    public static void b(b bVar, wt.i iVar) {
        bVar.mapProviderDelegate = iVar;
    }
}
