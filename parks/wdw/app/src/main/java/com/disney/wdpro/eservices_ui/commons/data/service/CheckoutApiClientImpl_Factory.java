package com.disney.wdpro.eservices_ui.commons.data.service;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.commons.business.CheckoutEnvironment;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
public final class CheckoutApiClientImpl_Factory implements e<CheckoutApiClientImpl> {
    private final j<x> clientProvider;
    private final j<a> disneyLocaleProvider;
    private final j<CheckoutEnvironment> environmentProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private CheckoutApiClientImpl_Factory(j<x> jVar, j<CheckoutEnvironment> jVar2, j<ProfileUserInfoManager> jVar3, j<a> jVar4) {
        this.clientProvider = jVar;
        this.environmentProvider = jVar2;
        this.profileUserInfoManagerProvider = jVar3;
        this.disneyLocaleProvider = jVar4;
    }

    public static CheckoutApiClientImpl_Factory create(j<x> jVar, j<CheckoutEnvironment> jVar2, j<ProfileUserInfoManager> jVar3, j<a> jVar4) {
        return new CheckoutApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static CheckoutApiClientImpl newInstance(x xVar, CheckoutEnvironment checkoutEnvironment, ProfileUserInfoManager profileUserInfoManager, a aVar) {
        return new CheckoutApiClientImpl(xVar, checkoutEnvironment, profileUserInfoManager, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckoutApiClientImpl m287get() {
        return newInstance((x) this.clientProvider.get(), (CheckoutEnvironment) this.environmentProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (a) this.disneyLocaleProvider.get());
    }
}
