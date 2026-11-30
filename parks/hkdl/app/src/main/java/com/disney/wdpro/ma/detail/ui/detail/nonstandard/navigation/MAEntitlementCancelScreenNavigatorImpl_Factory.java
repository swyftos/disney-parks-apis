package com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation;

import android.content.Context;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAEntitlementCancelScreenNavigatorImpl_Factory implements e<MAEntitlementCancelScreenNavigatorImpl> {
    private final j<Context> contextProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private MAEntitlementCancelScreenNavigatorImpl_Factory(j<Context> jVar, j<ScreenNavigationHelper> jVar2) {
        this.contextProvider = jVar;
        this.screenNavigationHelperProvider = jVar2;
    }

    public static MAEntitlementCancelScreenNavigatorImpl_Factory create(j<Context> jVar, j<ScreenNavigationHelper> jVar2) {
        return new MAEntitlementCancelScreenNavigatorImpl_Factory(jVar, jVar2);
    }

    public static MAEntitlementCancelScreenNavigatorImpl newInstance(Context context, ScreenNavigationHelper screenNavigationHelper) {
        return new MAEntitlementCancelScreenNavigatorImpl(context, screenNavigationHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAEntitlementCancelScreenNavigatorImpl m120get() {
        return newInstance((Context) this.contextProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
    }
}
