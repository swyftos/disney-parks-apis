package com.disney.wdpro.photopasslib.util.linkhub;

import com.disney.wdpro.photopasslib.PhotoPassConfig;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class LinkHubTabsUtil_Factory implements e<LinkHubTabsUtil> {
    private final j<PhotoPassConfig> photoPassConfigProvider;

    private LinkHubTabsUtil_Factory(j<PhotoPassConfig> jVar) {
        this.photoPassConfigProvider = jVar;
    }

    public static LinkHubTabsUtil_Factory create(j<PhotoPassConfig> jVar) {
        return new LinkHubTabsUtil_Factory(jVar);
    }

    public static LinkHubTabsUtil newInstance(PhotoPassConfig photoPassConfig) {
        return new LinkHubTabsUtil(photoPassConfig);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkHubTabsUtil m479get() {
        return newInstance((PhotoPassConfig) this.photoPassConfigProvider.get());
    }
}
