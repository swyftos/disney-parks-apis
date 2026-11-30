package com.disney.wdpro.facilityui.datasources;

import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class c0 implements tk0.e<b0> {
    private final tk0.j<Map<String, Provider<z>>> genericMapDataSourcesProvider;

    private c0(tk0.j<Map<String, Provider<z>>> jVar) {
        this.genericMapDataSourcesProvider = jVar;
    }

    public static c0 a(tk0.j<Map<String, Provider<z>>> jVar) {
        return new c0(jVar);
    }

    public static b0 c(Map<String, Provider<z>> map) {
        return new b0(map);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        return c((Map) this.genericMapDataSourcesProvider.get());
    }
}
