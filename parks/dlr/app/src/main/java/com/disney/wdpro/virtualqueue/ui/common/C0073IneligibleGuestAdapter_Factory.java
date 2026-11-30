package com.disney.wdpro.virtualqueue.ui.common;

import android.content.Context;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;

/* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.ui.common.IneligibleGuestAdapter_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class C0073IneligibleGuestAdapter_Factory implements tk0.e<IneligibleGuestAdapter> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<LinkedGuestUtils> linkedGuestUtilsProvider;
    private final tk0.j<VirtualQueueThemer> vqThemerProvider;

    private C0073IneligibleGuestAdapter_Factory(tk0.j<Context> jVar, tk0.j<VirtualQueueThemer> jVar2, tk0.j<LinkedGuestUtils> jVar3) {
        this.contextProvider = jVar;
        this.vqThemerProvider = jVar2;
        this.linkedGuestUtilsProvider = jVar3;
    }

    public static C0073IneligibleGuestAdapter_Factory create(tk0.j<Context> jVar, tk0.j<VirtualQueueThemer> jVar2, tk0.j<LinkedGuestUtils> jVar3) {
        return new C0073IneligibleGuestAdapter_Factory(jVar, jVar2, jVar3);
    }

    public static IneligibleGuestAdapter newInstance(Context context, VirtualQueueThemer virtualQueueThemer, LinkedGuestUtils linkedGuestUtils) {
        return new IneligibleGuestAdapter(context, virtualQueueThemer, linkedGuestUtils);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public IneligibleGuestAdapter m230get() {
        return newInstance((Context) this.contextProvider.get(), (VirtualQueueThemer) this.vqThemerProvider.get(), (LinkedGuestUtils) this.linkedGuestUtilsProvider.get());
    }
}
