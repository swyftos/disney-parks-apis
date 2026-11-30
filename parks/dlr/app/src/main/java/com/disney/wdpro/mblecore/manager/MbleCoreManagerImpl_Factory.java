package com.disney.wdpro.mblecore.manager;

import android.content.Context;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import com.disney.wdpro.mblecore.data.MbleTokenManager;
import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import com.disney.wdpro.mblecore.events.MbleEventPoster;
import com.squareup.otto.StickyEventBus;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCoreManagerImpl_Factory implements e<MbleCoreManagerImpl> {
    private final j<Context> contextProvider;
    private final j<MbleCoreLogger> mbleCoreLoggerProvider;
    private final j<MbleDataManager> mbleDataManagerProvider;
    private final j<MbleEventPoster> mbleEventPosterProvider;
    private final j<MbleTokenManager> mbleTokenManagerProvider;
    private final j<MbleUserInfo> mbleUserInfoProvider;
    private final j<StickyEventBus> stickyEventBusProvider;

    private MbleCoreManagerImpl_Factory(j<Context> jVar, j<StickyEventBus> jVar2, j<MbleTokenManager> jVar3, j<MbleDataManager> jVar4, j<MbleEventPoster> jVar5, j<MbleUserInfo> jVar6, j<MbleCoreLogger> jVar7) {
        this.contextProvider = jVar;
        this.stickyEventBusProvider = jVar2;
        this.mbleTokenManagerProvider = jVar3;
        this.mbleDataManagerProvider = jVar4;
        this.mbleEventPosterProvider = jVar5;
        this.mbleUserInfoProvider = jVar6;
        this.mbleCoreLoggerProvider = jVar7;
    }

    public static MbleCoreManagerImpl_Factory create(j<Context> jVar, j<StickyEventBus> jVar2, j<MbleTokenManager> jVar3, j<MbleDataManager> jVar4, j<MbleEventPoster> jVar5, j<MbleUserInfo> jVar6, j<MbleCoreLogger> jVar7) {
        return new MbleCoreManagerImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static MbleCoreManagerImpl newInstance(Context context, StickyEventBus stickyEventBus, MbleTokenManager mbleTokenManager, MbleDataManager mbleDataManager, MbleEventPoster mbleEventPoster, MbleUserInfo mbleUserInfo, MbleCoreLogger mbleCoreLogger) {
        return new MbleCoreManagerImpl(context, stickyEventBus, mbleTokenManager, mbleDataManager, mbleEventPoster, mbleUserInfo, mbleCoreLogger);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleCoreManagerImpl m63get() {
        return newInstance((Context) this.contextProvider.get(), (StickyEventBus) this.stickyEventBusProvider.get(), (MbleTokenManager) this.mbleTokenManagerProvider.get(), (MbleDataManager) this.mbleDataManagerProvider.get(), (MbleEventPoster) this.mbleEventPosterProvider.get(), (MbleUserInfo) this.mbleUserInfoProvider.get(), (MbleCoreLogger) this.mbleCoreLoggerProvider.get());
    }
}
