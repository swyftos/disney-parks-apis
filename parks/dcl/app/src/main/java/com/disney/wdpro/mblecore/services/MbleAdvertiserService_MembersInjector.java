package com.disney.wdpro.mblecore.services;

import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import com.disney.wdpro.mblecore.manager.MbleAdvertisingManager;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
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
