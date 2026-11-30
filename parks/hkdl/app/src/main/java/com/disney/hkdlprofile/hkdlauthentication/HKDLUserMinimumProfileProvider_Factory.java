package com.disney.hkdlprofile.hkdlauthentication;

import com.disney.wdpro.httpclient.authentication.DisneyAccountManager;
import com.disney.wdpro.httpclient.l;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLUserMinimumProfileProvider_Factory implements e<HKDLUserMinimumProfileProvider> {
    private final j<DisneyAccountManager> accountManagerProvider;
    private final j<so.a> disneyLocaleProvider;
    private final j<l> httpApiClientProvider;

    private HKDLUserMinimumProfileProvider_Factory(j<l> jVar, j<so.a> jVar2, j<DisneyAccountManager> jVar3) {
        this.httpApiClientProvider = jVar;
        this.disneyLocaleProvider = jVar2;
        this.accountManagerProvider = jVar3;
    }

    public static HKDLUserMinimumProfileProvider_Factory create(j<l> jVar, j<so.a> jVar2, j<DisneyAccountManager> jVar3) {
        return new HKDLUserMinimumProfileProvider_Factory(jVar, jVar2, jVar3);
    }

    public static HKDLUserMinimumProfileProvider newInstance(l lVar, so.a aVar, DisneyAccountManager disneyAccountManager) {
        return new HKDLUserMinimumProfileProvider(lVar, aVar, disneyAccountManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLUserMinimumProfileProvider m43get() {
        return newInstance((l) this.httpApiClientProvider.get(), (so.a) this.disneyLocaleProvider.get(), (DisneyAccountManager) this.accountManagerProvider.get());
    }
}
