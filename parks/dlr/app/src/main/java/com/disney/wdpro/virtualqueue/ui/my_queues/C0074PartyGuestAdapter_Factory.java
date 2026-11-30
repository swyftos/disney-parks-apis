package com.disney.wdpro.virtualqueue.ui.my_queues;

import android.content.Context;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.LinkedGuestUtils;
import com.disney.wdpro.virtualqueue.ui.common.VQPageType;

/* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.ui.my_queues.PartyGuestAdapter_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class C0074PartyGuestAdapter_Factory implements tk0.e<PartyGuestAdapter> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final tk0.j<n> parkAppConfigurationProvider;
    private final tk0.j<VQPageType> vqPageTypeProvider;
    private final tk0.j<VirtualQueueThemer> vqThemerProvider;

    private C0074PartyGuestAdapter_Factory(tk0.j<Context> jVar, tk0.j<VirtualQueueThemer> jVar2, tk0.j<VQPageType> jVar3, tk0.j<n> jVar4, tk0.j<LinkedGuestUtils> jVar5) {
        this.contextProvider = jVar;
        this.vqThemerProvider = jVar2;
        this.vqPageTypeProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.linkedGuestUtilsProvider = jVar5;
    }

    public static C0074PartyGuestAdapter_Factory create(tk0.j<Context> jVar, tk0.j<VirtualQueueThemer> jVar2, tk0.j<VQPageType> jVar3, tk0.j<n> jVar4, tk0.j<LinkedGuestUtils> jVar5) {
        return new C0074PartyGuestAdapter_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static PartyGuestAdapter newInstance(Context context, VirtualQueueThemer virtualQueueThemer, VQPageType vQPageType, n nVar, LinkedGuestUtils linkedGuestUtils) {
        return new PartyGuestAdapter(context, virtualQueueThemer, vQPageType, nVar, linkedGuestUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PartyGuestAdapter m258get() {
        return newInstance((Context) this.contextProvider.get(), (VirtualQueueThemer) this.vqThemerProvider.get(), (VQPageType) this.vqPageTypeProvider.get(), (n) this.parkAppConfigurationProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
