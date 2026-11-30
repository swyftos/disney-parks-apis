package com.disney.wdpro.facilityui.fragments.detail.config;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 implements jm0.e<com.disney.wdpro.facilityui.business.u> {
    private final m module;
    private final jm0.j<List<gp.b0>> propertiesProvider;

    private k0(m mVar, jm0.j<List<gp.b0>> jVar) {
        this.module = mVar;
        this.propertiesProvider = jVar;
    }

    public static k0 a(m mVar, jm0.j<List<gp.b0>> jVar) {
        return new k0(mVar, jVar);
    }

    public static com.disney.wdpro.facilityui.business.u c(m mVar, List<gp.b0> list) {
        return (com.disney.wdpro.facilityui.business.u) jm0.i.e(mVar.x(list));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.facilityui.business.u get() {
        return c(this.module, (List) this.propertiesProvider.get());
    }
}
