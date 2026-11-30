package com.disney.wdpro.dine.mvvm.modify.search.di;

import com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyContextResources;
import com.disney.wdpro.dine.mvvm.modify.search.resources.ModifyResources;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyReservationModule_ProvidesModifyResourcesFactory implements e<ModifyResources> {
    private final j<ModifyContextResources> implProvider;
    private final ModifyReservationModule module;

    private ModifyReservationModule_ProvidesModifyResourcesFactory(ModifyReservationModule modifyReservationModule, j<ModifyContextResources> jVar) {
        this.module = modifyReservationModule;
        this.implProvider = jVar;
    }

    public static ModifyReservationModule_ProvidesModifyResourcesFactory create(ModifyReservationModule modifyReservationModule, j<ModifyContextResources> jVar) {
        return new ModifyReservationModule_ProvidesModifyResourcesFactory(modifyReservationModule, jVar);
    }

    public static ModifyResources providesModifyResources(ModifyReservationModule modifyReservationModule, ModifyContextResources modifyContextResources) {
        return (ModifyResources) i.e(modifyReservationModule.providesModifyResources(modifyContextResources));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ModifyResources m371get() {
        return providesModifyResources(this.module, (ModifyContextResources) this.implProvider.get());
    }
}
