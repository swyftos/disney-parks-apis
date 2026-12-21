package com.disney.wdpro.mblecore.data.manager;

import android.content.Context;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MbleDataManagerImpl_Factory implements Factory<MbleDataManagerImpl> {
    private final Provider<Context> contextProvider;
    private final Provider<MbleCoreLogger> mbleCoreLoggerProvider;
    private final Provider<MbleCoreToggles> mbleCoreTogglesProvider;

    private MbleDataManagerImpl_Factory(Provider<Context> contextProvider, Provider<MbleCoreToggles> mbleCoreTogglesProvider, Provider<MbleCoreLogger> mbleCoreLoggerProvider) {
        this.contextProvider = contextProvider;
        this.mbleCoreTogglesProvider = mbleCoreTogglesProvider;
        this.mbleCoreLoggerProvider = mbleCoreLoggerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleDataManagerImpl m9798get() {
        return newInstance((Context) this.contextProvider.get(), (MbleCoreToggles) this.mbleCoreTogglesProvider.get(), (MbleCoreLogger) this.mbleCoreLoggerProvider.get());
    }

    public static MbleDataManagerImpl_Factory create(Provider<Context> contextProvider, Provider<MbleCoreToggles> mbleCoreTogglesProvider, Provider<MbleCoreLogger> mbleCoreLoggerProvider) {
        return new MbleDataManagerImpl_Factory(contextProvider, mbleCoreTogglesProvider, mbleCoreLoggerProvider);
    }

    public static MbleDataManagerImpl newInstance(Context context, MbleCoreToggles mbleCoreToggles, MbleCoreLogger mbleCoreLogger) {
        return new MbleDataManagerImpl(context, mbleCoreToggles, mbleCoreLogger);
    }
}
