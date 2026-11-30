package com.disney.wdpro.opp.dine.data.services.di;

import android.content.Context;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class MobileOrderServiceModule_ProvideCurrentAppVersionFactory implements e<String> {
    private final j<Context> contextProvider;
    private final MobileOrderServiceModule module;

    private MobileOrderServiceModule_ProvideCurrentAppVersionFactory(MobileOrderServiceModule mobileOrderServiceModule, j<Context> jVar) {
        this.module = mobileOrderServiceModule;
        this.contextProvider = jVar;
    }

    public static MobileOrderServiceModule_ProvideCurrentAppVersionFactory create(MobileOrderServiceModule mobileOrderServiceModule, j<Context> jVar) {
        return new MobileOrderServiceModule_ProvideCurrentAppVersionFactory(mobileOrderServiceModule, jVar);
    }

    public static String provideCurrentAppVersion(MobileOrderServiceModule mobileOrderServiceModule, Context context) {
        return (String) i.e(mobileOrderServiceModule.provideCurrentAppVersion(context));
    }

    public String get() {
        return provideCurrentAppVersion(this.module, (Context) this.contextProvider.get());
    }
}
