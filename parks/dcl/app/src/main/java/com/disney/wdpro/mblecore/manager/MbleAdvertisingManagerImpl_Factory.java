package com.disney.wdpro.mblecore.manager;

import android.content.Context;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import com.disney.wdpro.mblecore.data.MbleTokenManager;
import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import com.disney.wdpro.mblecore.events.MbleEventPoster;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MbleAdvertisingManagerImpl_Factory implements Factory<MbleAdvertisingManagerImpl> {
    private final Provider<Context> contextProvider;
    private final Provider<MbleCoreLogger> mbleCoreLoggerProvider;
    private final Provider<MbleCoreToggles> mbleCoreTogglesProvider;
    private final Provider<MbleDataManager> mbleDataManagerProvider;
    private final Provider<MbleEventPoster> mbleEventPosterProvider;
    private final Provider<MbleTokenManager> mbleTokenManagerProvider;
    private final Provider<MbleUserInfo> mbleUserInfoProvider;

    private MbleAdvertisingManagerImpl_Factory(Provider<Context> contextProvider, Provider<MbleDataManager> mbleDataManagerProvider, Provider<MbleTokenManager> mbleTokenManagerProvider, Provider<MbleUserInfo> mbleUserInfoProvider, Provider<MbleCoreToggles> mbleCoreTogglesProvider, Provider<MbleEventPoster> mbleEventPosterProvider, Provider<MbleCoreLogger> mbleCoreLoggerProvider) {
        this.contextProvider = contextProvider;
        this.mbleDataManagerProvider = mbleDataManagerProvider;
        this.mbleTokenManagerProvider = mbleTokenManagerProvider;
        this.mbleUserInfoProvider = mbleUserInfoProvider;
        this.mbleCoreTogglesProvider = mbleCoreTogglesProvider;
        this.mbleEventPosterProvider = mbleEventPosterProvider;
        this.mbleCoreLoggerProvider = mbleCoreLoggerProvider;
    }

    @Override // javax.inject.Provider
    public MbleAdvertisingManagerImpl get() {
        return newInstance(this.contextProvider.get(), this.mbleDataManagerProvider.get(), this.mbleTokenManagerProvider.get(), this.mbleUserInfoProvider.get(), this.mbleCoreTogglesProvider.get(), this.mbleEventPosterProvider.get(), this.mbleCoreLoggerProvider.get());
    }

    public static MbleAdvertisingManagerImpl_Factory create(Provider<Context> contextProvider, Provider<MbleDataManager> mbleDataManagerProvider, Provider<MbleTokenManager> mbleTokenManagerProvider, Provider<MbleUserInfo> mbleUserInfoProvider, Provider<MbleCoreToggles> mbleCoreTogglesProvider, Provider<MbleEventPoster> mbleEventPosterProvider, Provider<MbleCoreLogger> mbleCoreLoggerProvider) {
        return new MbleAdvertisingManagerImpl_Factory(contextProvider, mbleDataManagerProvider, mbleTokenManagerProvider, mbleUserInfoProvider, mbleCoreTogglesProvider, mbleEventPosterProvider, mbleCoreLoggerProvider);
    }

    public static MbleAdvertisingManagerImpl newInstance(Context context, MbleDataManager mbleDataManager, MbleTokenManager mbleTokenManager, MbleUserInfo mbleUserInfo, MbleCoreToggles mbleCoreToggles, MbleEventPoster mbleEventPoster, MbleCoreLogger mbleCoreLogger) {
        return new MbleAdvertisingManagerImpl(context, mbleDataManager, mbleTokenManager, mbleUserInfo, mbleCoreToggles, mbleEventPoster, mbleCoreLogger);
    }
}
