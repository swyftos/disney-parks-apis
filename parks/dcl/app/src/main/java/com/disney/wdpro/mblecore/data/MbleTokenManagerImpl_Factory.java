package com.disney.wdpro.mblecore.data;

import android.content.Context;
import com.disney.wdpro.mblecore.api.VmmsManager;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MbleTokenManagerImpl_Factory implements Factory<MbleTokenManagerImpl> {
    private final Provider<Context> contextProvider;
    private final Provider<MbleCoreLogger> mbleCoreLoggerProvider;
    private final Provider<MbleDataManager> mbleDataManagerProvider;
    private final Provider<VmmsManager> vmmsManagerProvider;

    private MbleTokenManagerImpl_Factory(Provider<Context> contextProvider, Provider<VmmsManager> vmmsManagerProvider, Provider<MbleDataManager> mbleDataManagerProvider, Provider<MbleCoreLogger> mbleCoreLoggerProvider) {
        this.contextProvider = contextProvider;
        this.vmmsManagerProvider = vmmsManagerProvider;
        this.mbleDataManagerProvider = mbleDataManagerProvider;
        this.mbleCoreLoggerProvider = mbleCoreLoggerProvider;
    }

    @Override // javax.inject.Provider
    public MbleTokenManagerImpl get() {
        return newInstance(this.contextProvider.get(), this.vmmsManagerProvider.get(), this.mbleDataManagerProvider.get(), this.mbleCoreLoggerProvider.get());
    }

    public static MbleTokenManagerImpl_Factory create(Provider<Context> contextProvider, Provider<VmmsManager> vmmsManagerProvider, Provider<MbleDataManager> mbleDataManagerProvider, Provider<MbleCoreLogger> mbleCoreLoggerProvider) {
        return new MbleTokenManagerImpl_Factory(contextProvider, vmmsManagerProvider, mbleDataManagerProvider, mbleCoreLoggerProvider);
    }

    public static MbleTokenManagerImpl newInstance(Context context, VmmsManager vmmsManager, MbleDataManager mbleDataManager, MbleCoreLogger mbleCoreLogger) {
        return new MbleTokenManagerImpl(context, vmmsManager, mbleDataManager, mbleCoreLogger);
    }
}
