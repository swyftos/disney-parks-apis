package com.disney.wdpro.mblecore.data;

import android.content.Context;
import com.disney.wdpro.mblecore.api.VmmsManager;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.data.manager.MbleDataManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleTokenManagerImpl_Factory implements e<MbleTokenManagerImpl> {
    private final j<Context> contextProvider;
    private final j<MbleCoreLogger> mbleCoreLoggerProvider;
    private final j<MbleDataManager> mbleDataManagerProvider;
    private final j<VmmsManager> vmmsManagerProvider;

    private MbleTokenManagerImpl_Factory(j<Context> jVar, j<VmmsManager> jVar2, j<MbleDataManager> jVar3, j<MbleCoreLogger> jVar4) {
        this.contextProvider = jVar;
        this.vmmsManagerProvider = jVar2;
        this.mbleDataManagerProvider = jVar3;
        this.mbleCoreLoggerProvider = jVar4;
    }

    public static MbleTokenManagerImpl_Factory create(j<Context> jVar, j<VmmsManager> jVar2, j<MbleDataManager> jVar3, j<MbleCoreLogger> jVar4) {
        return new MbleTokenManagerImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MbleTokenManagerImpl newInstance(Context context, VmmsManager vmmsManager, MbleDataManager mbleDataManager, MbleCoreLogger mbleCoreLogger) {
        return new MbleTokenManagerImpl(context, vmmsManager, mbleDataManager, mbleCoreLogger);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleTokenManagerImpl m46get() {
        return newInstance((Context) this.contextProvider.get(), (VmmsManager) this.vmmsManagerProvider.get(), (MbleDataManager) this.mbleDataManagerProvider.get(), (MbleCoreLogger) this.mbleCoreLoggerProvider.get());
    }
}
