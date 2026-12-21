package com.disney.wdpro.mblecore.services;

import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MbleAdvertiserService_MembersInjector implements MembersInjector<MbleAdvertiserService> {
    public static void injectMbleAdvertisingManager(MbleAdvertiserService instance, MbleAdvertisingManager mbleAdvertisingManager) {
        instance.mbleAdvertisingManager = mbleAdvertisingManager;
    }

    public static void injectMbleCoreLogger(MbleAdvertiserService instance, MbleCoreLogger mbleCoreLogger) {
        instance.mbleCoreLogger = mbleCoreLogger;
    }

    public static void injectMbleCoreToggles(MbleAdvertiserService instance, MbleCoreToggles mbleCoreToggles) {
        instance.mbleCoreToggles = mbleCoreToggles;
    }
}
