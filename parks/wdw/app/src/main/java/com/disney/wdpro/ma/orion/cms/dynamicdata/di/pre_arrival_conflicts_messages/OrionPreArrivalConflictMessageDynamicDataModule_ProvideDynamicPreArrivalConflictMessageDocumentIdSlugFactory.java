package com.disney.wdpro.ma.orion.cms.dynamicdata.di.pre_arrival_conflicts_messages;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes9.dex */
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
