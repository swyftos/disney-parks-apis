package com.disney.wdpro.mblecore.services;

import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManager;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleAdvertiserService_MembersInjector implements sk0.b<MbleAdvertiserService> {
    private final j<MbleAdvertisingManager> mbleAdvertisingManagerProvider;
    private final j<MbleCoreLogger> mbleCoreLoggerProvider;
    private final j<MbleCoreToggles> mbleCoreTogglesProvider;

    private MbleAdvertiserService_MembersInjector(j<MbleAdvertisingManager> jVar, j<MbleCoreLogger> jVar2, j<MbleCoreToggles> jVar3) {
        this.mbleAdvertisingManagerProvider = jVar;
        this.mbleCoreLoggerProvider = jVar2;
        this.mbleCoreTogglesProvider = jVar3;
    }

    public static sk0.b<MbleAdvertiserService> create(j<MbleAdvertisingManager> jVar, j<MbleCoreLogger> jVar2, j<MbleCoreToggles> jVar3) {
        return new MbleAdvertiserService_MembersInjector(jVar, jVar2, jVar3);
    }

    public static void injectMbleAdvertisingManager(MbleAdvertiserService mbleAdvertiserService, MbleAdvertisingManager mbleAdvertisingManager) {
        mbleAdvertiserService.mbleAdvertisingManager = mbleAdvertisingManager;
    }

    public static void injectMbleCoreLogger(MbleAdvertiserService mbleAdvertiserService, MbleCoreLogger mbleCoreLogger) {
        mbleAdvertiserService.mbleCoreLogger = mbleCoreLogger;
    }

    public static void injectMbleCoreToggles(MbleAdvertiserService mbleAdvertiserService, MbleCoreToggles mbleCoreToggles) {
        mbleAdvertiserService.mbleCoreToggles = mbleCoreToggles;
    }

    public void injectMembers(MbleAdvertiserService mbleAdvertiserService) {
        injectMbleAdvertisingManager(mbleAdvertiserService, (MbleAdvertisingManager) this.mbleAdvertisingManagerProvider.get());
        injectMbleCoreLogger(mbleAdvertiserService, (MbleCoreLogger) this.mbleCoreLoggerProvider.get());
        injectMbleCoreToggles(mbleAdvertiserService, (MbleCoreToggles) this.mbleCoreTogglesProvider.get());
    }
}
