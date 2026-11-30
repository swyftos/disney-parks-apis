package com.disney.wdpro.eservices_ui.resort.self_encode.utils;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class SelfEncodeNewRelicUtils_Factory implements e<SelfEncodeNewRelicUtils> {
    private final j<o> crashHelperProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<ProfileUserInfoManager> profileUserInfoManagerProvider;

    private SelfEncodeNewRelicUtils_Factory(j<o> jVar, j<ProfileUserInfoManager> jVar2, j<DateTimeUtils> jVar3) {
        this.crashHelperProvider = jVar;
        this.profileUserInfoManagerProvider = jVar2;
        this.dateTimeUtilsProvider = jVar3;
    }

    public static SelfEncodeNewRelicUtils_Factory create(j<o> jVar, j<ProfileUserInfoManager> jVar2, j<DateTimeUtils> jVar3) {
        return new SelfEncodeNewRelicUtils_Factory(jVar, jVar2, jVar3);
    }

    public static SelfEncodeNewRelicUtils newInstance(o oVar, ProfileUserInfoManager profileUserInfoManager, DateTimeUtils dateTimeUtils) {
        return new SelfEncodeNewRelicUtils(oVar, profileUserInfoManager, dateTimeUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SelfEncodeNewRelicUtils m364get() {
        return newInstance((o) this.crashHelperProvider.get(), (ProfileUserInfoManager) this.profileUserInfoManagerProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get());
    }
}
