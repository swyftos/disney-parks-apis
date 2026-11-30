package com.disney.wdpro.mblecore.manager;

import android.content.Context;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import com.disney.wdpro.mblecore.data.MbleTokenManager;
import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import com.disney.wdpro.mblecore.events.MbleEventPoster;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleAdvertisingManagerImpl_Factory implements e<MbleAdvertisingManagerImpl> {
    private final j<Context> contextProvider;
    private final j<MbleCoreLogger> mbleCoreLoggerProvider;
    private final j<MbleCoreToggles> mbleCoreTogglesProvider;
    private final j<MbleDataManager> mbleDataManagerProvider;
    private final j<MbleEventPoster> mbleEventPosterProvider;
    private final j<MbleTokenManager> mbleTokenManagerProvider;
    private final j<MbleUserInfo> mbleUserInfoProvider;

    private MbleAdvertisingManagerImpl_Factory(j<Context> jVar, j<MbleDataManager> jVar2, j<MbleTokenManager> jVar3, j<MbleUserInfo> jVar4, j<MbleCoreToggles> jVar5, j<MbleEventPoster> jVar6, j<MbleCoreLogger> jVar7) {
        this.contextProvider = jVar;
        this.mbleDataManagerProvider = jVar2;
        this.mbleTokenManagerProvider = jVar3;
        this.mbleUserInfoProvider = jVar4;
        this.mbleCoreTogglesProvider = jVar5;
        this.mbleEventPosterProvider = jVar6;
        this.mbleCoreLoggerProvider = jVar7;
    }

    public static MbleAdvertisingManagerImpl_Factory create(j<Context> jVar, j<MbleDataManager> jVar2, j<MbleTokenManager> jVar3, j<MbleUserInfo> jVar4, j<MbleCoreToggles> jVar5, j<MbleEventPoster> jVar6, j<MbleCoreLogger> jVar7) {
        return new MbleAdvertisingManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static MbleAdvertisingManagerImpl newInstance(Context context, MbleDataManager mbleDataManager, MbleTokenManager mbleTokenManager, MbleUserInfo mbleUserInfo, MbleCoreToggles mbleCoreToggles, MbleEventPoster mbleEventPoster, MbleCoreLogger mbleCoreLogger) {
        return new MbleAdvertisingManagerImpl(context, mbleDataManager, mbleTokenManager, mbleUserInfo, mbleCoreToggles, mbleEventPoster, mbleCoreLogger);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleAdvertisingManagerImpl m62get() {
        return newInstance((Context) this.contextProvider.get(), (MbleDataManager) this.mbleDataManagerProvider.get(), (MbleTokenManager) this.mbleTokenManagerProvider.get(), (MbleUserInfo) this.mbleUserInfoProvider.get(), (MbleCoreToggles) this.mbleCoreTogglesProvider.get(), (MbleEventPoster) this.mbleEventPosterProvider.get(), (MbleCoreLogger) this.mbleCoreLoggerProvider.get());
    }
}
