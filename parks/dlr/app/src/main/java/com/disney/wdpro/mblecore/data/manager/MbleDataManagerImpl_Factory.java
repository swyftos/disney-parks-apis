package com.disney.wdpro.mblecore.data.manager;

import android.content.Context;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleDataManagerImpl_Factory implements e<MbleDataManagerImpl> {
    private final j<Context> contextProvider;
    private final j<MbleCoreLogger> mbleCoreLoggerProvider;
    private final j<MbleCoreToggles> mbleCoreTogglesProvider;

    private MbleDataManagerImpl_Factory(j<Context> jVar, j<MbleCoreToggles> jVar2, j<MbleCoreLogger> jVar3) {
        this.contextProvider = jVar;
        this.mbleCoreTogglesProvider = jVar2;
        this.mbleCoreLoggerProvider = jVar3;
    }

    public static MbleDataManagerImpl_Factory create(j<Context> jVar, j<MbleCoreToggles> jVar2, j<MbleCoreLogger> jVar3) {
        return new MbleDataManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MbleDataManagerImpl newInstance(Context context, MbleCoreToggles mbleCoreToggles, MbleCoreLogger mbleCoreLogger) {
        return new MbleDataManagerImpl(context, mbleCoreToggles, mbleCoreLogger);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleDataManagerImpl m47get() {
        return newInstance((Context) this.contextProvider.get(), (MbleCoreToggles) this.mbleCoreTogglesProvider.get(), (MbleCoreLogger) this.mbleCoreLoggerProvider.get());
    }
}
