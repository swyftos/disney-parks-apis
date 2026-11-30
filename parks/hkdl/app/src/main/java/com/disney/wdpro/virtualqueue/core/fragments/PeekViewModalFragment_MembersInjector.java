package com.disney.wdpro.virtualqueue.core.fragments;

import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class PeekViewModalFragment_MembersInjector implements bl0.b<PeekViewModalFragment> {
    private final dl0.j<cl0.f<Object>> androidInjectorProvider;
    private final dl0.j<VirtualQueueThemer> vqThemerProvider;

    private PeekViewModalFragment_MembersInjector(dl0.j<cl0.f<Object>> jVar, dl0.j<VirtualQueueThemer> jVar2) {
        this.androidInjectorProvider = jVar;
        this.vqThemerProvider = jVar2;
    }

    public static bl0.b<PeekViewModalFragment> create(dl0.j<cl0.f<Object>> jVar, dl0.j<VirtualQueueThemer> jVar2) {
        return new PeekViewModalFragment_MembersInjector(jVar, jVar2);
    }

    public static void injectAndroidInjector(PeekViewModalFragment peekViewModalFragment, cl0.f<Object> fVar) {
        peekViewModalFragment.androidInjector = fVar;
    }

    public static void injectVqThemer(PeekViewModalFragment peekViewModalFragment, VirtualQueueThemer virtualQueueThemer) {
        peekViewModalFragment.vqThemer = virtualQueueThemer;
    }

    public void injectMembers(PeekViewModalFragment peekViewModalFragment) {
        injectAndroidInjector(peekViewModalFragment, (cl0.f) this.androidInjectorProvider.get());
        injectVqThemer(peekViewModalFragment, (VirtualQueueThemer) this.vqThemerProvider.get());
    }
}
