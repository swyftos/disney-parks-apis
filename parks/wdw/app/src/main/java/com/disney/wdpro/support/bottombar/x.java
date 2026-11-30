package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.park.domain.interactors.b;
import com.disney.wdpro.park.domain.interactors.c;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class x implements e<b> {
    private final j<z80.b> mapFeatureToggleProvider;
    private final w module;
    private final j<c> updateGuestGoogleMapPreferenceInteractorProvider;

    private x(w wVar, j<c> jVar, j<z80.b> jVar2) {
        this.module = wVar;
        this.updateGuestGoogleMapPreferenceInteractorProvider = jVar;
        this.mapFeatureToggleProvider = jVar2;
    }

    public static x a(w wVar, j<c> jVar, j<z80.b> jVar2) {
        return new x(wVar, jVar, jVar2);
    }

    public static b c(w wVar, c cVar, z80.b bVar) {
        return (b) i.e(wVar.a(cVar, bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c(this.module, (c) this.updateGuestGoogleMapPreferenceInteractorProvider.get(), (z80.b) this.mapFeatureToggleProvider.get());
    }
}
