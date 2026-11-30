package com.disney.wdpro.dine.mvvm.modify.confirm.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dine.mvvm.modify.confirm.adapter.ModifyConfirmAdapter;
import java.util.Map;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class ModifyConfirmModule_ProvideDineConfirmAdapterFactory implements e<ModifyConfirmAdapter> {
    private final j<Map<Integer, c<?, ?>>> mapProvider;
    private final ModifyConfirmModule module;

    private ModifyConfirmModule_ProvideDineConfirmAdapterFactory(ModifyConfirmModule modifyConfirmModule, j<Map<Integer, c<?, ?>>> jVar) {
        this.module = modifyConfirmModule;
        this.mapProvider = jVar;
    }

    public static ModifyConfirmModule_ProvideDineConfirmAdapterFactory create(ModifyConfirmModule modifyConfirmModule, j<Map<Integer, c<?, ?>>> jVar) {
        return new ModifyConfirmModule_ProvideDineConfirmAdapterFactory(modifyConfirmModule, jVar);
    }

    public static ModifyConfirmAdapter provideDineConfirmAdapter(ModifyConfirmModule modifyConfirmModule, Map<Integer, c<?, ?>> map) {
        return (ModifyConfirmAdapter) i.e(modifyConfirmModule.provideDineConfirmAdapter(map));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyConfirmAdapter m376get() {
        return provideDineConfirmAdapter(this.module, (Map) this.mapProvider.get());
    }
}
