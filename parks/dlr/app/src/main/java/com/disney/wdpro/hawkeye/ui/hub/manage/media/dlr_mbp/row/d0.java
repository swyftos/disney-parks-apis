package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class d0 implements tk0.e<c0> {
    private final tk0.j<nv.a> analyticsHelperProvider;
    private final tk0.j<hw.b> mbpNavigatorProvider;
    private final tk0.j<fw.a> softwareUpdateScreenConfigFactoryProvider;

    private d0(tk0.j<fw.a> jVar, tk0.j<hw.b> jVar2, tk0.j<nv.a> jVar3) {
        this.softwareUpdateScreenConfigFactoryProvider = jVar;
        this.mbpNavigatorProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static d0 a(tk0.j<fw.a> jVar, tk0.j<hw.b> jVar2, tk0.j<nv.a> jVar3) {
        return new d0(jVar, jVar2, jVar3);
    }

    public static c0 c(fw.a aVar, hw.b bVar, nv.a aVar2) {
        return new c0(aVar, bVar, aVar2);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 get() {
        return c((fw.a) this.softwareUpdateScreenConfigFactoryProvider.get(), (hw.b) this.mbpNavigatorProvider.get(), (nv.a) this.analyticsHelperProvider.get());
    }
}
