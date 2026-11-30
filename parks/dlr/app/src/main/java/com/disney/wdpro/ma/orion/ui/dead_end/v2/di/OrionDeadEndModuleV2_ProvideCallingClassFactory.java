package com.disney.wdpro.ma.orion.ui.dead_end.v2.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeadEndModuleV2_ProvideCallingClassFactory implements e<String> {
    private final OrionDeadEndModuleV2 module;

    private OrionDeadEndModuleV2_ProvideCallingClassFactory(OrionDeadEndModuleV2 orionDeadEndModuleV2) {
        this.module = orionDeadEndModuleV2;
    }

    public static OrionDeadEndModuleV2_ProvideCallingClassFactory create(OrionDeadEndModuleV2 orionDeadEndModuleV2) {
        return new OrionDeadEndModuleV2_ProvideCallingClassFactory(orionDeadEndModuleV2);
    }

    public static String provideCallingClass(OrionDeadEndModuleV2 orionDeadEndModuleV2) {
        return (String) i.e(orionDeadEndModuleV2.provideCallingClass());
    }

    public String get() {
        return provideCallingClass(this.module);
    }
}
