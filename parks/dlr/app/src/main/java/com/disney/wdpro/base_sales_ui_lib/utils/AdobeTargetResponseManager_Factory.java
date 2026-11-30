package com.disney.wdpro.base_sales_ui_lib.utils;

import android.content.Context;
import com.disney.wdpro.analytics.a;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class AdobeTargetResponseManager_Factory implements e<AdobeTargetResponseManager> {
    private final j<a> abTestingHelperProvider;
    private final j<Context> contextProvider;

    private AdobeTargetResponseManager_Factory(j<a> jVar, j<Context> jVar2) {
        this.abTestingHelperProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static AdobeTargetResponseManager_Factory create(j<a> jVar, j<Context> jVar2) {
        return new AdobeTargetResponseManager_Factory(jVar, jVar2);
    }

    public static AdobeTargetResponseManager newInstance(a aVar, Context context) {
        return new AdobeTargetResponseManager(aVar, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AdobeTargetResponseManager m253get() {
        return newInstance((a) this.abTestingHelperProvider.get(), (Context) this.contextProvider.get());
    }
}
