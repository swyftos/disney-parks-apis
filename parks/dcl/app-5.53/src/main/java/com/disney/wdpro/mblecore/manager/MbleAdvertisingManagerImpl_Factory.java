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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleAdvertisingManagerImpl m9812get() {
        return newInstance((Context) this.contextProvider.get(), (MbleDataManager) this.mbleDataManagerProvider.get(), (MbleTokenManager) this.mbleTokenManagerProvider.get(), (MbleUserInfo) this.mbleUserInfoProvider.get(), (MbleCoreToggles) this.mbleCoreTogglesProvider.get(), (MbleEventPoster) this.mbleEventPosterProvider.get(), (MbleCoreLogger) this.mbleCoreLoggerProvider.get());
    }

    public static MbleAdvertisingManagerImpl_Factory create(Provider<Context> contextProvider, Provider<MbleDataManager> mbleDataManagerProvider, Provider<MbleTokenManager> mbleTokenManagerProvider, Provider<MbleUserInfo> mbleUserInfoProvider, Provider<MbleCoreToggles> mbleCoreTogglesProvider, Provider<MbleEventPoster> mbleEventPosterProvider, Provider<MbleCoreLogger> mbleCoreLoggerProvider) {
        return new MbleAdvertisingManagerImpl_Factory(contextProvider, mbleDataManagerProvider, mbleTokenManagerProvider, mbleUserInfoProvider, mbleCoreTogglesProvider, mbleEventPosterProvider, mbleCoreLoggerProvider);
    }

    public static MbleAdvertisingManagerImpl newInstance(Context context, MbleDataManager mbleDataManager, MbleTokenManager mbleTokenManager, MbleUserInfo mbleUserInfo, MbleCoreToggles mbleCoreToggles, MbleEventPoster mbleEventPoster, MbleCoreLogger mbleCoreLogger) {
        return new MbleAdvertisingManagerImpl(context, mbleDataManager, mbleTokenManager, mbleUserInfo, mbleCoreToggles, mbleEventPoster, mbleCoreLogger);
    }
}
