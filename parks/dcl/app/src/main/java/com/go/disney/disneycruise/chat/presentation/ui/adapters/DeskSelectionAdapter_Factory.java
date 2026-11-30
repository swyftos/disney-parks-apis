package com.go.disney.disneycruise.chat.presentation.ui.adapters;

import android.content.Context;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class DeskSelectionAdapter_Factory implements Factory<DeskSelectionAdapter> {
    private final Provider<Context> contextProvider;
    private final Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider;

    private DeskSelectionAdapter_Factory(Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider, Provider<Context> contextProvider) {
        this.mapProvider = mapProvider;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public DeskSelectionAdapter get() {
        return newInstance(this.mapProvider.get(), this.contextProvider.get());
    }

    public static DeskSelectionAdapter_Factory create(Provider<Map<Integer, DelegateAdapter<?, ?>>> mapProvider, Provider<Context> contextProvider) {
        return new DeskSelectionAdapter_Factory(mapProvider, contextProvider);
    }

    public static DeskSelectionAdapter newInstance(Map<Integer, DelegateAdapter<?, ?>> map, Context context) {
        return new DeskSelectionAdapter(map, context);
    }
}
