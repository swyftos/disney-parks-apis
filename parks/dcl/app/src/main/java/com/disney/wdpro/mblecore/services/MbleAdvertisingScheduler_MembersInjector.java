package com.disney.wdpro.mblecore.services;

import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class MbleAdvertisingScheduler_MembersInjector implements MembersInjector<MbleAdvertisingScheduler> {
    public static void injectMbleAdvertisingManager(MbleAdvertisingScheduler instance, MbleAdvertisingManager mbleAdvertisingManager) {
        instance.mbleAdvertisingManager = mbleAdvertisingManager;
    }

    public static void injectMbleCoreLogger(MbleAdvertisingScheduler instance, MbleCoreLogger mbleCoreLogger) {
        instance.mbleCoreLogger = mbleCoreLogger;
    }
}
