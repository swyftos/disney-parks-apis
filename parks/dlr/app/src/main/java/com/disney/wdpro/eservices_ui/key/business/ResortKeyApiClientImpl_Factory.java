package com.disney.wdpro.eservices_ui.key.business;

import com.disney.wdpro.eservices_ui.commons.component.ResortConfiguration;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.key.utils.DeviceUtils;
import com.disney.wdpro.eservices_ui.key.utils.StringUtils;
import com.disney.wdpro.httpclient.y;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortKeyApiClientImpl_Factory implements e<ResortKeyApiClientImpl> {
    private final j<y> clientProvider;
    private final j<DeviceUtils> deviceUtilsProvider;
    private final j<ResortKeyEnvironment> environmentProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;
    private final j<ResortConfiguration> resortConfigurationProvider;
    private final j<StringUtils> stringUtilsProvider;

    private ResortKeyApiClientImpl_Factory(j<ResortKeyEnvironment> jVar, j<y> jVar2, j<StringUtils> jVar3, j<ProfileUserInfoManager> jVar4, j<DeviceUtils> jVar5, j<ResortConfiguration> jVar6) {
        this.environmentProvider = jVar;
        this.clientProvider = jVar2;
        this.stringUtilsProvider = jVar3;
        this.profileUserInfoManagerProvider = jVar4;
        this.deviceUtilsProvider = jVar5;
        this.resortConfigurationProvider = jVar6;
    }

    public static ResortKeyApiClientImpl_Factory create(j<ResortKeyEnvironment> jVar, j<y> jVar2, j<StringUtils> jVar3, j<ProfileUserInfoManager> jVar4, j<DeviceUtils> jVar5, j<ResortConfiguration> jVar6) {
        return new ResortKeyApiClientImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static ResortKeyApiClientImpl newInstance(ResortKeyEnvironment resortKeyEnvironment, y yVar, StringUtils stringUtils, ProfileUserInfoManager profileUserInfoManager, DeviceUtils deviceUtils, ResortConfiguration resortConfiguration) {
        return new ResortKeyApiClientImpl(resortKeyEnvironment, yVar, stringUtils, profileUserInfoManager, deviceUtils, resortConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortKeyApiClientImpl m51get() {
        return newInstance((ResortKeyEnvironment) this.environmentProvider.get(), (y) this.clientProvider.get(), (StringUtils) this.stringUtilsProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (DeviceUtils) this.deviceUtilsProvider.get(), (ResortConfiguration) this.resortConfigurationProvider.get());
    }
}
