package com.disney.wdpro.commons.config;

import android.content.Context;
import com.disney.wdpro.commons.utils.y;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class CacheTTlConfigUtil_Factory implements tk0.e<CacheTTlConfigUtil> {
    private final tk0.j<Context> appContextProvider;
    private final tk0.j<y> sharedPreferenceUtilityWrapperProvider;

    private CacheTTlConfigUtil_Factory(tk0.j<Context> jVar, tk0.j<y> jVar2) {
        this.appContextProvider = jVar;
        this.sharedPreferenceUtilityWrapperProvider = jVar2;
    }

    public static CacheTTlConfigUtil_Factory create(tk0.j<Context> jVar, tk0.j<y> jVar2) {
        return new CacheTTlConfigUtil_Factory(jVar, jVar2);
    }

    public static CacheTTlConfigUtil newInstance(Context context, y yVar) {
        return new CacheTTlConfigUtil(context, yVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CacheTTlConfigUtil m59get() {
        return newInstance((Context) this.appContextProvider.get(), (y) this.sharedPreferenceUtilityWrapperProvider.get());
    }
}
