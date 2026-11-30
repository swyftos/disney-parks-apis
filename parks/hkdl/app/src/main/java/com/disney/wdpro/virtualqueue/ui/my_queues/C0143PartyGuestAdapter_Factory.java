package com.disney.wdpro.virtualqueue.ui.my_queues;

import android.content.Context;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.VQPageType;

/* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.ui.my_queues.PartyGuestAdapter_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class C0143PartyGuestAdapter_Factory implements dl0.e<PartyGuestAdapter> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final dl0.j<n> parkAppConfigurationProvider;
    private final dl0.j<VQPageType> vqPageTypeProvider;
    private final dl0.j<VirtualQueueThemer> vqThemerProvider;

    private C0143PartyGuestAdapter_Factory(dl0.j<Context> jVar, dl0.j<VirtualQueueThemer> jVar2, dl0.j<VQPageType> jVar3, dl0.j<n> jVar4, dl0.j<LinkedGuestUtils> jVar5) {
        this.contextProvider = jVar;
        this.vqThemerProvider = jVar2;
        this.vqPageTypeProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.linkedGuestUtilsProvider = jVar5;
    }

    public static C0143PartyGuestAdapter_Factory create(dl0.j<Context> jVar, dl0.j<VirtualQueueThemer> jVar2, dl0.j<VQPageType> jVar3, dl0.j<n> jVar4, dl0.j<LinkedGuestUtils> jVar5) {
        return new C0143PartyGuestAdapter_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static PartyGuestAdapter newInstance(Context context, VirtualQueueThemer virtualQueueThemer, VQPageType vQPageType, n nVar, LinkedGuestUtils linkedGuestUtils) {
        return new PartyGuestAdapter(context, virtualQueueThemer, vQPageType, nVar, linkedGuestUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyGuestAdapter m272get() {
        return newInstance((Context) this.contextProvider.get(), (VirtualQueueThemer) this.vqThemerProvider.get(), (VQPageType) this.vqPageTypeProvider.get(), (n) this.parkAppConfigurationProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
