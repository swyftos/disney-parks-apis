package com.disney.wdpro.dinecheckin.walkup.wait.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.WaitTimeFragmentAdapter;
import java.util.Map;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WaitTimeFragmentModule_ProvideAdapterFactory implements e<WaitTimeFragmentAdapter> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final WaitTimeFragmentModule module;

    private WaitTimeFragmentModule_ProvideAdapterFactory(WaitTimeFragmentModule waitTimeFragmentModule, j<Map<Integer, c<?, ?>>> jVar) {
        this.module = waitTimeFragmentModule;
        this.mapProvider = jVar;
    }

    public static WaitTimeFragmentModule_ProvideAdapterFactory create(WaitTimeFragmentModule waitTimeFragmentModule, j<Map<Integer, c<?, ?>>> jVar) {
        return new WaitTimeFragmentModule_ProvideAdapterFactory(waitTimeFragmentModule, jVar);
    }

    public static WaitTimeFragmentAdapter provideAdapter(WaitTimeFragmentModule waitTimeFragmentModule, Map<Integer, c<?, ?>> map) {
        return (WaitTimeFragmentAdapter) i.e(waitTimeFragmentModule.provideAdapter(map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WaitTimeFragmentAdapter m242get() {
        return provideAdapter(this.module, (Map) this.mapProvider.get());
    }
}
