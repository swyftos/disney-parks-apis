package com.disney.wdpro.mblecore.api;

import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class VmmsApiClientImpl_Factory implements e<VmmsApiClientImpl> {
    private final j<l> httpApiClientProvider;
    private final j<UrlBuilder> urlBuilderProvider;
    private final j<MbleUserInfo> userInfoProvider;

    private VmmsApiClientImpl_Factory(j<UrlBuilder> jVar, j<l> jVar2, j<MbleUserInfo> jVar3) {
        this.urlBuilderProvider = jVar;
        this.httpApiClientProvider = jVar2;
        this.userInfoProvider = jVar3;
    }

    public static VmmsApiClientImpl_Factory create(j<UrlBuilder> jVar, j<l> jVar2, j<MbleUserInfo> jVar3) {
        return new VmmsApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static VmmsApiClientImpl newInstance(UrlBuilder urlBuilder, l lVar, MbleUserInfo mbleUserInfo) {
        return new VmmsApiClientImpl(urlBuilder, lVar, mbleUserInfo);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VmmsApiClientImpl m40get() {
        return newInstance((UrlBuilder) this.urlBuilderProvider.get(), (l) this.httpApiClientProvider.get(), (MbleUserInfo) this.userInfoProvider.get());
    }
}
