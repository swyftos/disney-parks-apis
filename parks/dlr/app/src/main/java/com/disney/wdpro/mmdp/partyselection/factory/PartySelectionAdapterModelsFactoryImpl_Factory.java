package com.disney.wdpro.mmdp.partyselection.factory;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
public final class PartySelectionAdapterModelsFactoryImpl_Factory implements e<PartySelectionAdapterModelsFactoryImpl> {

    private static final class InstanceHolder {
        static final PartySelectionAdapterModelsFactoryImpl_Factory INSTANCE = new PartySelectionAdapterModelsFactoryImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PartySelectionAdapterModelsFactoryImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PartySelectionAdapterModelsFactoryImpl newInstance() {
        return new PartySelectionAdapterModelsFactoryImpl();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartySelectionAdapterModelsFactoryImpl m283get() {
        return newInstance();
    }
}
