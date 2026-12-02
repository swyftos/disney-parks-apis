package com.disney.wdpro.mblecore.data;

import android.content.Context;
import com.disney.wdpro.mblecore.api.VmmsManager;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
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

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleTokenManagerImpl m9797get() {
        return newInstance((Context) this.contextProvider.get(), (VmmsManager) this.vmmsManagerProvider.get(), (MbleDataManager) this.mbleDataManagerProvider.get(), (MbleCoreLogger) this.mbleCoreLoggerProvider.get());
    }

    public static MbleTokenManagerImpl_Factory create(Provider<Context> contextProvider, Provider<VmmsManager> vmmsManagerProvider, Provider<MbleDataManager> mbleDataManagerProvider, Provider<MbleCoreLogger> mbleCoreLoggerProvider) {
        return new MbleTokenManagerImpl_Factory(contextProvider, vmmsManagerProvider, mbleDataManagerProvider, mbleCoreLoggerProvider);
    }

    public static MbleTokenManagerImpl newInstance(Context context, VmmsManager vmmsManager, MbleDataManager mbleDataManager, MbleCoreLogger mbleCoreLogger) {
        return new MbleTokenManagerImpl(context, vmmsManager, mbleDataManager, mbleCoreLogger);
    }
}
