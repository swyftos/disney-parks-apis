package com.disney.wdpro.reservations_linking_ui.model.mapper;

import oo.m;

/* JADX INFO: loaded from: classes26.dex */
public final class j implements jm0.e<i> {
    private final jm0.j<m> facilityRepositoryProvider;
    private final jm0.j<e> partyMixMapperProvider;
    private final jm0.j<g> resortGuestsMapperProvider;

    private j(jm0.j<m> jVar, jm0.j<g> jVar2, jm0.j<e> jVar3) {
        this.facilityRepositoryProvider = jVar;
        this.resortGuestsMapperProvider = jVar2;
        this.partyMixMapperProvider = jVar3;
    }

    public static j a(jm0.j<m> jVar, jm0.j<g> jVar2, jm0.j<e> jVar3) {
        return new j(jVar, jVar2, jVar3);
    }

    public static i c(m mVar, g gVar, e eVar) {
        return new i(mVar, gVar, eVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((m) this.facilityRepositoryProvider.get(), (g) this.resortGuestsMapperProvider.get(), (e) this.partyMixMapperProvider.get());
    }
}
