package com.disney.wdpro.mblecore.manager;

import android.content.Context;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import com.disney.wdpro.mblecore.data.MbleTokenManager;
import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import com.disney.wdpro.mblecore.events.MbleEventPoster;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MbleCoreManagerImpl_Factory implements Factory<MbleCoreManagerImpl> {
    private final Provider<Context> contextProvider;
    private final Provider<MbleCoreLogger> mbleCoreLoggerProvider;
    private final Provider<MbleDataManager> mbleDataManagerProvider;
    private final Provider<MbleEventPoster> mbleEventPosterProvider;
    private final Provider<MbleTokenManager> mbleTokenManagerProvider;
    private final Provider<MbleUserInfo> mbleUserInfoProvider;
    private final Provider<StickyEventBus> stickyEventBusProvider;

    private MbleCoreManagerImpl_Factory(Provider<Context> contextProvider, Provider<StickyEventBus> stickyEventBusProvider, Provider<MbleTokenManager> mbleTokenManagerProvider, Provider<MbleDataManager> mbleDataManagerProvider, Provider<MbleEventPoster> mbleEventPosterProvider, Provider<MbleUserInfo> mbleUserInfoProvider, Provider<MbleCoreLogger> mbleCoreLoggerProvider) {
        this.contextProvider = contextProvider;
        this.stickyEventBusProvider = stickyEventBusProvider;
        this.mbleTokenManagerProvider = mbleTokenManagerProvider;
        this.mbleDataManagerProvider = mbleDataManagerProvider;
        this.mbleEventPosterProvider = mbleEventPosterProvider;
        this.mbleUserInfoProvider = mbleUserInfoProvider;
        this.mbleCoreLoggerProvider = mbleCoreLoggerProvider;
    }

    @Override // javax.inject.Provider
    public MbleCoreManagerImpl get() {
        return newInstance(this.contextProvider.get(), this.stickyEventBusProvider.get(), this.mbleTokenManagerProvider.get(), this.mbleDataManagerProvider.get(), this.mbleEventPosterProvider.get(), this.mbleUserInfoProvider.get(), this.mbleCoreLoggerProvider.get());
    }

    public static MbleCoreManagerImpl_Factory create(Provider<Context> contextProvider, Provider<StickyEventBus> stickyEventBusProvider, Provider<MbleTokenManager> mbleTokenManagerProvider, Provider<MbleDataManager> mbleDataManagerProvider, Provider<MbleEventPoster> mbleEventPosterProvider, Provider<MbleUserInfo> mbleUserInfoProvider, Provider<MbleCoreLogger> mbleCoreLoggerProvider) {
        return new MbleCoreManagerImpl_Factory(contextProvider, stickyEventBusProvider, mbleTokenManagerProvider, mbleDataManagerProvider, mbleEventPosterProvider, mbleUserInfoProvider, mbleCoreLoggerProvider);
    }

    public static MbleCoreManagerImpl newInstance(Context context, StickyEventBus stickyEventBus, MbleTokenManager mbleTokenManager, MbleDataManager mbleDataManager, MbleEventPoster mbleEventPoster, MbleUserInfo mbleUserInfo, MbleCoreLogger mbleCoreLogger) {
        return new MbleCoreManagerImpl(context, stickyEventBus, mbleTokenManager, mbleDataManager, mbleEventPoster, mbleUserInfo, mbleCoreLogger);
    }
}
