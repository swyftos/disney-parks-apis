package com.disney.wdpro.support.bottombar;

import androidx.lifecycle.r1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.park.domain.interactors.b;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class z0 implements e<r1> {
    private final j<b> enableMapPrivacyPermissionInteractorProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<z70.b> mapFeatureToggleProvider;
    private final y0 module;

    private z0(y0 y0Var, j<z70.b> jVar, j<LiveConfigurations> jVar2, j<b> jVar3) {
        this.module = y0Var;
        this.mapFeatureToggleProvider = jVar;
        this.liveConfigurationsProvider = jVar2;
        this.enableMapPrivacyPermissionInteractorProvider = jVar3;
    }

    public static z0 a(y0 y0Var, j<z70.b> jVar, j<LiveConfigurations> jVar2, j<b> jVar3) {
        return new z0(y0Var, jVar, jVar2, jVar3);
    }

    public static r1 c(y0 y0Var, z70.b bVar, LiveConfigurations liveConfigurations, b bVar2) {
        return (r1) i.e(y0Var.a(bVar, liveConfigurations, bVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (z70.b) this.mapFeatureToggleProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (b) this.enableMapPrivacyPermissionInteractorProvider.get());
    }
}
