package com.disney.wdpro.base_sales_ui_lib.product.manager;

import android.content.Context;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
public final class TicketSalesConfigManagerImpl_Factory implements e<TicketSalesConfigManagerImpl> {
    private final j<Context> contextProvider;
    private final j<ResidentOfferManager> residentOfferManagerProvider;

    private TicketSalesConfigManagerImpl_Factory(j<Context> jVar, j<ResidentOfferManager> jVar2) {
        this.contextProvider = jVar;
        this.residentOfferManagerProvider = jVar2;
    }

    public static TicketSalesConfigManagerImpl_Factory create(j<Context> jVar, j<ResidentOfferManager> jVar2) {
        return new TicketSalesConfigManagerImpl_Factory(jVar, jVar2);
    }

    public static TicketSalesConfigManagerImpl newInstance(Context context, ResidentOfferManager residentOfferManager) {
        return new TicketSalesConfigManagerImpl(context, residentOfferManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesConfigManagerImpl m22get() {
        return newInstance((Context) this.contextProvider.get(), (ResidentOfferManager) this.residentOfferManagerProvider.get());
    }
}
