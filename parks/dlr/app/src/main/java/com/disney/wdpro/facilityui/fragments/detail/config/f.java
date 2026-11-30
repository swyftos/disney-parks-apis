package com.disney.wdpro.facilityui.fragments.detail.config;

import java.util.LinkedHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Singleton
public class f implements z1 {
    private final ro.l facilityDetailScreenConfigsWrapper;

    @Inject
    public f(ro.l lVar) {
        this.facilityDetailScreenConfigsWrapper = lVar;
    }

    private h b(com.disney.wdpro.facilityui.fragments.detail.q qVar) {
        return this.facilityDetailScreenConfigsWrapper.a(qVar.n().v1().getType());
    }

    @Override // com.disney.wdpro.facilityui.fragments.detail.config.z1
    public LinkedHashMap<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c> a(com.disney.wdpro.facilityui.fragments.detail.q qVar) {
        LinkedHashMap<com.disney.wdpro.commons.adapter.g, com.disney.wdpro.commons.adapter.c> linkedHashMap = new LinkedHashMap<>();
        for (com.disney.wdpro.commons.adapter.g gVar : b(qVar).a(qVar)) {
            linkedHashMap.put(gVar, this.facilityDetailScreenConfigsWrapper.b(gVar));
        }
        return linkedHashMap;
    }
}
