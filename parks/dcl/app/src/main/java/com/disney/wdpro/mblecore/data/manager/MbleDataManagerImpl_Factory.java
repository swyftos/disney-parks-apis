package com.disney.wdpro.mblecore.data.manager;

import android.content.Context;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MbleDataManagerImpl_Factory implements Factory<MbleDataManagerImpl> {
    private final Provider<Context> contextProvider;
    private final Provider<MbleCoreLogger> mbleCoreLoggerProvider;
    private final Provider<MbleCoreToggles> mbleCoreTogglesProvider;

    private MbleDataManagerImpl_Factory(Provider<Context> contextProvider, Provider<MbleCoreToggles> mbleCoreTogglesProvider, Provider<MbleCoreLogger> mbleCoreLoggerProvider) {
        this.contextProvider = contextProvider;
        this.mbleCoreTogglesProvider = mbleCoreTogglesProvider;
        this.mbleCoreLoggerProvider = mbleCoreLoggerProvider;
    }

    @Override // javax.inject.Provider
    public MbleDataManagerImpl get() {
        return newInstance(this.contextProvider.get(), this.mbleCoreTogglesProvider.get(), this.mbleCoreLoggerProvider.get());
    }

    public static MbleDataManagerImpl_Factory create(Provider<Context> contextProvider, Provider<MbleCoreToggles> mbleCoreTogglesProvider, Provider<MbleCoreLogger> mbleCoreLoggerProvider) {
        return new MbleDataManagerImpl_Factory(contextProvider, mbleCoreTogglesProvider, mbleCoreLoggerProvider);
    }

    public static MbleDataManagerImpl newInstance(Context context, MbleCoreToggles mbleCoreToggles, MbleCoreLogger mbleCoreLogger) {
        return new MbleDataManagerImpl(context, mbleCoreToggles, mbleCoreLogger);
    }
}
