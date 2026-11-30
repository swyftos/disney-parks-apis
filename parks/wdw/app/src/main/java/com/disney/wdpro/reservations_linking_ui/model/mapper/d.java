package com.disney.wdpro.reservations_linking_ui.model.mapper;

import com.disney.wdpro.commons.x;
import oo.m;

/* JADX INFO: loaded from: classes26.dex */
public final class d implements jm0.e<c> {
    private final jm0.j<a> diningPartyMembersMapperProvider;
    private final jm0.j<m> facilityRepositoryProvider;
    private final jm0.j<e> partyMixMapperProvider;
    private final jm0.j<x> timeProvider;

    private d(jm0.j<m> jVar, jm0.j<x> jVar2, jm0.j<e> jVar3, jm0.j<a> jVar4) {
        this.facilityRepositoryProvider = jVar;
        this.timeProvider = jVar2;
        this.partyMixMapperProvider = jVar3;
        this.diningPartyMembersMapperProvider = jVar4;
    }

    public static d a(jm0.j<m> jVar, jm0.j<x> jVar2, jm0.j<e> jVar3, jm0.j<a> jVar4) {
        return new d(jVar, jVar2, jVar3, jVar4);
    }

    public static c c(m mVar, x xVar, e eVar, a aVar) {
        return new c(mVar, xVar, eVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((m) this.facilityRepositoryProvider.get(), (x) this.timeProvider.get(), (e) this.partyMixMapperProvider.get(), (a) this.diningPartyMembersMapperProvider.get());
    }
}
