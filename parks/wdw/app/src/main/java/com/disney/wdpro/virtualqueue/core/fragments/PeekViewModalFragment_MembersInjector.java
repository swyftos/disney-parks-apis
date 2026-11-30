package com.disney.wdpro.virtualqueue.core.fragments;

import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;

/* JADX INFO: loaded from: classes30.dex */
public final class PeekViewModalFragment_MembersInjector implements im0.b<PeekViewModalFragment> {
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<VirtualQueueThemer> vqThemerProvider;

    private PeekViewModalFragment_MembersInjector(jm0.j<dagger.android.f<Object>> jVar, jm0.j<VirtualQueueThemer> jVar2) {
        this.androidInjectorProvider = jVar;
        this.vqThemerProvider = jVar2;
    }

    public static im0.b<PeekViewModalFragment> create(jm0.j<dagger.android.f<Object>> jVar, jm0.j<VirtualQueueThemer> jVar2) {
        return new PeekViewModalFragment_MembersInjector(jVar, jVar2);
    }

    public static void injectAndroidInjector(PeekViewModalFragment peekViewModalFragment, dagger.android.f<Object> fVar) {
        peekViewModalFragment.androidInjector = fVar;
    }

    public static void injectVqThemer(PeekViewModalFragment peekViewModalFragment, VirtualQueueThemer virtualQueueThemer) {
        peekViewModalFragment.vqThemer = virtualQueueThemer;
    }

    public void injectMembers(PeekViewModalFragment peekViewModalFragment) {
        injectAndroidInjector(peekViewModalFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectVqThemer(peekViewModalFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
    }
}
