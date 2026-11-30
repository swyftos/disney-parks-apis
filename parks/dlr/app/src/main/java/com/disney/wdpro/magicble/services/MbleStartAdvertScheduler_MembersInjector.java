package com.disney.wdpro.magicble.services;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import com.disney.wdpro.magicble.manager.MbleLocalStorageManager;
import com.disney.wdpro.mblecore.manager.MbleCoreManager;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleStartAdvertScheduler_MembersInjector implements b<MbleStartAdvertScheduler> {
    private final j<MbleConfigProvider> configProvider;
    private final j<Context> contextProvider;
    private final j<MbleCoreManager> mbleCoreManagerProvider;
    private final j<MbleLocalStorageManager> mbleLocalStorageManagerProvider;
    private final j<x> timeProvider;

    private MbleStartAdvertScheduler_MembersInjector(j<MbleCoreManager> jVar, j<MbleConfigProvider> jVar2, j<MbleLocalStorageManager> jVar3, j<Context> jVar4, j<x> jVar5) {
        this.mbleCoreManagerProvider = jVar;
        this.configProvider = jVar2;
        this.mbleLocalStorageManagerProvider = jVar3;
        this.contextProvider = jVar4;
        this.timeProvider = jVar5;
    }

    public static b<MbleStartAdvertScheduler> create(j<MbleCoreManager> jVar, j<MbleConfigProvider> jVar2, j<MbleLocalStorageManager> jVar3, j<Context> jVar4, j<x> jVar5) {
        return new MbleStartAdvertScheduler_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static void injectConfigProvider(MbleStartAdvertScheduler mbleStartAdvertScheduler, MbleConfigProvider mbleConfigProvider) {
        mbleStartAdvertScheduler.configProvider = mbleConfigProvider;
    }

    public static void injectContext(MbleStartAdvertScheduler mbleStartAdvertScheduler, Context context) {
        mbleStartAdvertScheduler.context = context;
    }

    public static void injectMbleCoreManager(MbleStartAdvertScheduler mbleStartAdvertScheduler, MbleCoreManager mbleCoreManager) {
        mbleStartAdvertScheduler.mbleCoreManager = mbleCoreManager;
    }

    public static void injectMbleLocalStorageManager(MbleStartAdvertScheduler mbleStartAdvertScheduler, MbleLocalStorageManager mbleLocalStorageManager) {
        mbleStartAdvertScheduler.mbleLocalStorageManager = mbleLocalStorageManager;
    }

    public static void injectTime(MbleStartAdvertScheduler mbleStartAdvertScheduler, x xVar) {
        mbleStartAdvertScheduler.time = xVar;
    }

    public void injectMembers(MbleStartAdvertScheduler mbleStartAdvertScheduler) {
        injectMbleCoreManager(mbleStartAdvertScheduler, (MbleCoreManager) this.mbleCoreManagerProvider.get());
        injectConfigProvider(mbleStartAdvertScheduler, (MbleConfigProvider) this.configProvider.get());
        injectMbleLocalStorageManager(mbleStartAdvertScheduler, (MbleLocalStorageManager) this.mbleLocalStorageManagerProvider.get());
        injectContext(mbleStartAdvertScheduler, (Context) this.contextProvider.get());
        injectTime(mbleStartAdvertScheduler, (x) this.timeProvider.get());
    }
}
