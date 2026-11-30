package com.disney.wdpro.eservices_ui.resort.self_encode.data.remote.impl;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.resort.self_encode.utils.MagicBandEnvironment;
import com.disney.wdpro.httpclient.x;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class MagicBandApiClientImpl_Factory implements e<MagicBandApiClientImpl> {
    private final j<x> clientProvider;
    private final j<MagicBandEnvironment> magicBandPlusEnvironmentProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private MagicBandApiClientImpl_Factory(j<x> jVar, j<MagicBandEnvironment> jVar2, j<ProfileUserInfoManager> jVar3) {
        this.clientProvider = jVar;
        this.magicBandPlusEnvironmentProvider = jVar2;
        this.profileUserInfoManagerProvider = jVar3;
    }

    public static MagicBandApiClientImpl_Factory create(j<x> jVar, j<MagicBandEnvironment> jVar2, j<ProfileUserInfoManager> jVar3) {
        return new MagicBandApiClientImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MagicBandApiClientImpl newInstance(x xVar, MagicBandEnvironment magicBandEnvironment, ProfileUserInfoManager profileUserInfoManager) {
        return new MagicBandApiClientImpl(xVar, magicBandEnvironment, profileUserInfoManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicBandApiClientImpl m352get() {
        return newInstance((x) this.clientProvider.get(), (MagicBandEnvironment) this.magicBandPlusEnvironmentProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get());
    }
}
