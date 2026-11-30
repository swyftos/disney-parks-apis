package com.disney.wdpro.eservices_ui.olci.mvp.model;

import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.olci.manager.AvatarManager;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class PinsModel_Factory implements e<PinsModel> {
    private final j<OlciAnalyticsUtils> analyticsUtilsProvider;
    private final j<AvatarManager> avatarManagerProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private PinsModel_Factory(j<ProfileUserInfoManager> jVar, j<AvatarManager> jVar2, j<OlciAnalyticsUtils> jVar3) {
        this.profileUserInfoManagerProvider = jVar;
        this.avatarManagerProvider = jVar2;
        this.analyticsUtilsProvider = jVar3;
    }

    public static PinsModel_Factory create(j<ProfileUserInfoManager> jVar, j<AvatarManager> jVar2, j<OlciAnalyticsUtils> jVar3) {
        return new PinsModel_Factory(jVar, jVar2, jVar3);
    }

    public static PinsModel newInstance(ProfileUserInfoManager profileUserInfoManager, AvatarManager avatarManager, OlciAnalyticsUtils olciAnalyticsUtils) {
        return new PinsModel(profileUserInfoManager, avatarManager, olciAnalyticsUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PinsModel m254get() {
        return newInstance((ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (AvatarManager) this.avatarManagerProvider.get(), (OlciAnalyticsUtils) this.analyticsUtilsProvider.get());
    }
}
