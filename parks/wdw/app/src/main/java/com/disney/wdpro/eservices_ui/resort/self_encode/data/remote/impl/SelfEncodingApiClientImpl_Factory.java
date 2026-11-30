package com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl;

import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.SelfEncodingEnvironment;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class SelfEncodingApiClientImpl_Factory implements e<SelfEncodingApiClientImpl> {
    private final j<x> clientProvider;
    private final j<a> disneyLocaleProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<SelfEncodingEnvironment> selfEncodeEnvironmentProvider;

    private SelfEncodingApiClientImpl_Factory(j<x> jVar, j<SelfEncodingEnvironment> jVar2, j<ProfileUserInfoManager> jVar3, j<a> jVar4) {
        this.clientProvider = jVar;
        this.selfEncodeEnvironmentProvider = jVar2;
        this.profileUserInfoManagerProvider = jVar3;
        this.disneyLocaleProvider = jVar4;
    }

    public static SelfEncodingApiClientImpl_Factory create(j<x> jVar, j<SelfEncodingEnvironment> jVar2, j<ProfileUserInfoManager> jVar3, j<a> jVar4) {
        return new SelfEncodingApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static SelfEncodingApiClientImpl newInstance(x xVar, SelfEncodingEnvironment selfEncodingEnvironment, ProfileUserInfoManager profileUserInfoManager, a aVar) {
        return new SelfEncodingApiClientImpl(xVar, selfEncodingEnvironment, profileUserInfoManager, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelfEncodingApiClientImpl m354get() {
        return newInstance((x) this.clientProvider.get(), (SelfEncodingEnvironment) this.selfEncodeEnvironmentProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (a) this.disneyLocaleProvider.get());
    }
}
