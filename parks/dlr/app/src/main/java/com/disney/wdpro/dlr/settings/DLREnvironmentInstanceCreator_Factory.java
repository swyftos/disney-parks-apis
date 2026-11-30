package com.disney.wdpro.dlr.settings;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DLREnvironmentInstanceCreator_Factory implements tk0.e<DLREnvironmentInstanceCreator> {
    private final tk0.j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;

    private DLREnvironmentInstanceCreator_Factory(tk0.j<com.disney.wdpro.commons.i18n.a> jVar) {
        this.disneyLocaleProvider = jVar;
    }

    public static DLREnvironmentInstanceCreator_Factory create(tk0.j<com.disney.wdpro.commons.i18n.a> jVar) {
        return new DLREnvironmentInstanceCreator_Factory(jVar);
    }

    public static DLREnvironmentInstanceCreator newInstance(com.disney.wdpro.commons.i18n.a aVar) {
        return new DLREnvironmentInstanceCreator(aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DLREnvironmentInstanceCreator m261get() {
        return newInstance((com.disney.wdpro.commons.i18n.a) this.disneyLocaleProvider.get());
    }
}
