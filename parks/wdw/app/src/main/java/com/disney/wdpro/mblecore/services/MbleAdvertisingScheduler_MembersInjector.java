package com.disney.wdpro.mblecore.services;

import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManager;
import jm0.j;

/* JADX INFO: loaded from: classes20.dex */
public final class MbleAdvertisingScheduler_MembersInjector implements im0.b<MbleAdvertisingScheduler> {
    private final j<MbleAdvertisingManager> mbleAdvertisingManagerProvider;
    private final j<MbleCoreLogger> mbleCoreLoggerProvider;

    private MbleAdvertisingScheduler_MembersInjector(j<MbleAdvertisingManager> jVar, j<MbleCoreLogger> jVar2) {
        this.mbleAdvertisingManagerProvider = jVar;
        this.mbleCoreLoggerProvider = jVar2;
    }

    public static im0.b<MbleAdvertisingScheduler> create(j<MbleAdvertisingManager> jVar, j<MbleCoreLogger> jVar2) {
        return new MbleAdvertisingScheduler_MembersInjector(jVar, jVar2);
    }

    public static void injectMbleAdvertisingManager(MbleAdvertisingScheduler mbleAdvertisingScheduler, MbleAdvertisingManager mbleAdvertisingManager) {
        mbleAdvertisingScheduler.mbleAdvertisingManager = mbleAdvertisingManager;
    }

    public static void injectMbleCoreLogger(MbleAdvertisingScheduler mbleAdvertisingScheduler, MbleCoreLogger mbleCoreLogger) {
        mbleAdvertisingScheduler.mbleCoreLogger = mbleCoreLogger;
    }

    public void injectMembers(MbleAdvertisingScheduler mbleAdvertisingScheduler) {
        injectMbleAdvertisingManager(mbleAdvertisingScheduler, (MbleAdvertisingManager) this.mbleAdvertisingManagerProvider.get());
        injectMbleCoreLogger(mbleAdvertisingScheduler, (MbleCoreLogger) this.mbleCoreLoggerProvider.get());
    }
}
