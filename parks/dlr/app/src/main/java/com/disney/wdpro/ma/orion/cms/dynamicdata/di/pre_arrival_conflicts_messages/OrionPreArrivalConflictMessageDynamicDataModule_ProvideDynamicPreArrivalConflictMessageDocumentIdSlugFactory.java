package com.disney.wdpro.ma.orion.cms.dynamicdata.di.pre_arrival_conflicts_messages;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPreArrivalConflictMessageDynamicDataModule_ProvideDynamicPreArrivalConflictMessageDocumentIdSlugFactory implements e<String> {
    private final OrionPreArrivalConflictMessageDynamicDataModule module;

    private OrionPreArrivalConflictMessageDynamicDataModule_ProvideDynamicPreArrivalConflictMessageDocumentIdSlugFactory(OrionPreArrivalConflictMessageDynamicDataModule orionPreArrivalConflictMessageDynamicDataModule) {
        this.module = orionPreArrivalConflictMessageDynamicDataModule;
    }

    public static OrionPreArrivalConflictMessageDynamicDataModule_ProvideDynamicPreArrivalConflictMessageDocumentIdSlugFactory create(OrionPreArrivalConflictMessageDynamicDataModule orionPreArrivalConflictMessageDynamicDataModule) {
        return new OrionPreArrivalConflictMessageDynamicDataModule_ProvideDynamicPreArrivalConflictMessageDocumentIdSlugFactory(orionPreArrivalConflictMessageDynamicDataModule);
    }

    public static String provideDynamicPreArrivalConflictMessageDocumentIdSlug(OrionPreArrivalConflictMessageDynamicDataModule orionPreArrivalConflictMessageDynamicDataModule) {
        return (String) i.e(orionPreArrivalConflictMessageDynamicDataModule.provideDynamicPreArrivalConflictMessageDocumentIdSlug());
    }

    public String get() {
        return provideDynamicPreArrivalConflictMessageDocumentIdSlug(this.module);
    }
}
