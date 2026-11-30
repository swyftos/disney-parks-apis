package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.facilityui.maps.provider.google.a0;
import com.disney.wdpro.facilityui.maps.provider.google.t0;
import com.disney.wdpro.facilityui.maps.provider.i;
import com.disney.wdpro.park.settings.u;
import javax.inject.Provider;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class b0 implements e<i> {
    private final j<a0> fakeMapProvider;
    private final j<com.disney.wdpro.facilityui.maps.provider.e> genericMapUnavailableMapProvider;
    private final j<t0> googleMapProvider;
    private final j<com.disney.wdpro.facilityui.maps.provider.j> mapStatusProvider;
    private final w module;
    private final j<u> secretConfigProvider;

    public static i b(w wVar, u uVar, Provider<t0> provider, Provider<a0> provider2, Provider<com.disney.wdpro.facilityui.maps.provider.e> provider3, com.disney.wdpro.facilityui.maps.provider.j jVar) {
        return (i) jm0.i.e(wVar.e(uVar, provider, provider2, provider3, jVar));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public i get() {
        return b(this.module, (u) this.secretConfigProvider.get(), this.googleMapProvider, this.fakeMapProvider, this.genericMapUnavailableMapProvider, (com.disney.wdpro.facilityui.maps.provider.j) this.mapStatusProvider.get());
    }
}
