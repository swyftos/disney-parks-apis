package com.disney.wdpro.virtualqueue.core.fragments;

import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class PeekViewModalFragment_MembersInjector implements sk0.b<PeekViewModalFragment> {
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<VirtualQueueThemer> vqThemerProvider;

    private PeekViewModalFragment_MembersInjector(tk0.j<dagger.android.f<Object>> jVar, tk0.j<VirtualQueueThemer> jVar2) {
        this.androidInjectorProvider = jVar;
        this.vqThemerProvider = jVar2;
    }

    public static sk0.b<PeekViewModalFragment> create(tk0.j<dagger.android.f<Object>> jVar, tk0.j<VirtualQueueThemer> jVar2) {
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
