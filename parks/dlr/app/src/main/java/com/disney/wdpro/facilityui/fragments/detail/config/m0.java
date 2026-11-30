package com.disney.wdpro.facilityui.fragments.detail.config;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class m0 implements tk0.e<com.disney.wdpro.facilityui.business.u> {
    private final o module;
    private final tk0.j<List<ro.a0>> propertiesProvider;

    private m0(o oVar, tk0.j<List<ro.a0>> jVar) {
        this.module = oVar;
        this.propertiesProvider = jVar;
    }

    public static m0 a(o oVar, tk0.j<List<ro.a0>> jVar) {
        return new m0(oVar, jVar);
    }

    public static com.disney.wdpro.facilityui.business.u c(o oVar, List<ro.a0> list) {
        return (com.disney.wdpro.facilityui.business.u) tk0.i.e(oVar.x(list));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.business.u get() {
        return c(this.module, (List) this.propertiesProvider.get());
    }
}
