package com.disney.wdpro.facilityui.fragments.detail.config;

import java.util.LinkedHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
public class e implements x1 {
    private final gp.l facilityDetailScreenConfigsWrapper;

    @Inject
    public e(gp.l lVar) {
        this.facilityDetailScreenConfigsWrapper = lVar;
    }

    private g b(com.disney.wdpro.facilityui.fragments.detail.q qVar) {
        return this.facilityDetailScreenConfigsWrapper.a(qVar.n().getFacilityType().getType());
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.config.x1
    public LinkedHashMap<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c> a(com.disney.wdpro.facilityui.fragments.detail.q qVar) {
        LinkedHashMap<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c> linkedHashMap = new LinkedHashMap<>();
        for (com.disney.wdpro.commons.adapter.g gVar : b(qVar).a(qVar)) {
            linkedHashMap.put(gVar, this.facilityDetailScreenConfigsWrapper.b(gVar));
        }
        return linkedHashMap;
    }
}
