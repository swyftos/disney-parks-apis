package com.disney.wdpro.dlr.di;

import com.disney.wdpro.eservices_ui.key.domain.ResortItemsChangeHandler;
import com.disney.wdpro.itinerary_cache.domain.notification.ItineraryCacheChangesNotifier;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class j8 implements tk0.e<ItineraryCacheChangesNotifier> {
    private final h8 module;
    private final tk0.j<ResortItemsChangeHandler> resortItemsChangeHandlerProvider;

    private j8(h8 h8Var, tk0.j<ResortItemsChangeHandler> jVar) {
        this.module = h8Var;
        this.resortItemsChangeHandlerProvider = jVar;
    }

    public static j8 a(h8 h8Var, tk0.j<ResortItemsChangeHandler> jVar) {
        return new j8(h8Var, jVar);
    }

    public static ItineraryCacheChangesNotifier c(h8 h8Var, ResortItemsChangeHandler resortItemsChangeHandler) {
        return (ItineraryCacheChangesNotifier) tk0.i.e(h8Var.b(resortItemsChangeHandler));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ItineraryCacheChangesNotifier get() {
        return c(this.module, (ResortItemsChangeHandler) this.resortItemsChangeHandlerProvider.get());
    }
}
