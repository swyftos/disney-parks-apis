package com.disney.wdpro.dine.mvvm.conflict.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.conflict.adapter.ConflictResolutionAdapter;
import java.util.Map;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ConflictResolutionModule_ProvideDineConfirmAdapterFactory implements e<ConflictResolutionAdapter> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final ConflictResolutionModule module;

    private ConflictResolutionModule_ProvideDineConfirmAdapterFactory(ConflictResolutionModule conflictResolutionModule, j<Map<Integer, c<?, ?>>> jVar) {
        this.module = conflictResolutionModule;
        this.mapProvider = jVar;
    }

    public static ConflictResolutionModule_ProvideDineConfirmAdapterFactory create(ConflictResolutionModule conflictResolutionModule, j<Map<Integer, c<?, ?>>> jVar) {
        return new ConflictResolutionModule_ProvideDineConfirmAdapterFactory(conflictResolutionModule, jVar);
    }

    public static ConflictResolutionAdapter provideDineConfirmAdapter(ConflictResolutionModule conflictResolutionModule, Map<Integer, c<?, ?>> map) {
        return (ConflictResolutionAdapter) i.e(conflictResolutionModule.provideDineConfirmAdapter(map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ConflictResolutionAdapter m347get() {
        return provideDineConfirmAdapter(this.module, (Map) this.mapProvider.get());
    }
}
