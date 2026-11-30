package com.disney.wdpro.locationservices.location_regions.data.storage.remote_config.retriever;

import tk0.e;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class ClientConfigThresholdDTORetriever_Factory implements e<ClientConfigThresholdDTORetriever> {

    private static final class InstanceHolder {
        static final ClientConfigThresholdDTORetriever_Factory INSTANCE = new ClientConfigThresholdDTORetriever_Factory();

        private InstanceHolder() {
        }
    }

    public static ClientConfigThresholdDTORetriever_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ClientConfigThresholdDTORetriever newInstance() {
        return new ClientConfigThresholdDTORetriever();
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ClientConfigThresholdDTORetriever m118get() {
        return newInstance();
    }
}
