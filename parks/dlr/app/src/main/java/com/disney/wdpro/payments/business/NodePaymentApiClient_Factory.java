package com.disney.wdpro.payments.business;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.httpclient.l;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class NodePaymentApiClient_Factory implements e<NodePaymentApiClient> {
    private final j<String> baseUrlProvider;
    private final j<String> baseWalletURLProvider;
    private final j<String> clientVersionProvider;
    private final j<a> disneyLocaleProvider;
    private final j<l> httpApiClientProvider;

    private NodePaymentApiClient_Factory(j<l> jVar, j<String> jVar2, j<String> jVar3, j<String> jVar4, j<a> jVar5) {
        this.httpApiClientProvider = jVar;
        this.baseUrlProvider = jVar2;
        this.baseWalletURLProvider = jVar3;
        this.clientVersionProvider = jVar4;
        this.disneyLocaleProvider = jVar5;
    }

    public static NodePaymentApiClient_Factory create(j<l> jVar, j<String> jVar2, j<String> jVar3, j<String> jVar4, j<a> jVar5) {
        return new NodePaymentApiClient_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static NodePaymentApiClient newInstance(l lVar, String str, String str2, String str3, a aVar) {
        return new NodePaymentApiClient(lVar, str, str2, str3, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public NodePaymentApiClient m11get() {
        return newInstance((l) this.httpApiClientProvider.get(), (String) this.baseUrlProvider.get(), (String) this.baseWalletURLProvider.get(), (String) this.clientVersionProvider.get(), (a) this.disneyLocaleProvider.get());
    }
}
