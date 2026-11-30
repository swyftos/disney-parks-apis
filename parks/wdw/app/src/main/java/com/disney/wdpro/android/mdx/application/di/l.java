package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.eservices_ui.key.domain.ResortItemsChangeHandler;
import com.disney.wdpro.itinerary_cache.domain.notification.ItineraryCacheChangesNotifier;

/* JADX INFO: loaded from: classes32.dex */
public final class l implements jm0.e<ItineraryCacheChangesNotifier> {
    private final d module;
    private final jm0.j<ResortItemsChangeHandler> resortItemsChangeHandlerProvider;

    private l(d dVar, jm0.j<ResortItemsChangeHandler> jVar) {
        this.module = dVar;
        this.resortItemsChangeHandlerProvider = jVar;
    }

    public static l a(d dVar, jm0.j<ResortItemsChangeHandler> jVar) {
        return new l(dVar, jVar);
    }

    public static ItineraryCacheChangesNotifier c(d dVar, ResortItemsChangeHandler resortItemsChangeHandler) {
        return (ItineraryCacheChangesNotifier) jm0.i.e(dVar.h(resortItemsChangeHandler));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ItineraryCacheChangesNotifier get() {
        return c(this.module, (ResortItemsChangeHandler) this.resortItemsChangeHandlerProvider.get());
    }
}
