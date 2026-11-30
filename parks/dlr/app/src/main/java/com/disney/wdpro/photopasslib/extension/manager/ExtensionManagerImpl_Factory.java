package com.disney.wdpro.photopasslib.extension.manager;

import com.disney.wdpro.photopass.services.apiclient.ExtensionApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ExtensionManagerImpl_Factory implements e<ExtensionManagerImpl> {
    private final j<ExtensionApiClient> extensionApiClientProvider;

    private ExtensionManagerImpl_Factory(j<ExtensionApiClient> jVar) {
        this.extensionApiClientProvider = jVar;
    }

    public static ExtensionManagerImpl_Factory create(j<ExtensionApiClient> jVar) {
        return new ExtensionManagerImpl_Factory(jVar);
    }

    public static ExtensionManagerImpl newInstance(ExtensionApiClient extensionApiClient) {
        return new ExtensionManagerImpl(extensionApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExtensionManagerImpl m216get() {
        return newInstance((ExtensionApiClient) this.extensionApiClientProvider.get());
    }
}
