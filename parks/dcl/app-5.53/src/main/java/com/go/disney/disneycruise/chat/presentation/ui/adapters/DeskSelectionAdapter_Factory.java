package com.go.disney.disneycruise.chat.presentation.ui.adapters;

import android.content.Context;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DeskSelectionAdapter_Factory implements Factory<DeskSelectionAdapter> {
    private final Provider<Context> contextProvider;
    private final Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider;

    private DeskSelectionAdapter_Factory(Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider, Provider<Context> contextProvider) {
        this.mapProvider = mapProvider;
        this.contextProvider = contextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeskSelectionAdapter m799get() {
        return newInstance((Map) this.mapProvider.get(), (Context) this.contextProvider.get());
    }

    public static DeskSelectionAdapter_Factory create(Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider, Provider<Context> contextProvider) {
        return new DeskSelectionAdapter_Factory(mapProvider, contextProvider);
    }

    public static DeskSelectionAdapter newInstance(Map<Integer, DelegateAdapter<?, ?>> map, Context context) {
        return new DeskSelectionAdapter(map, context);
    }
}
