package com.disney.wdpro.ma.detail.ui.detail.nonstandard.navigation;

import android.content.Context;
import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MARedeemScreenNavigatorImpl_Factory implements e<MARedeemScreenNavigatorImpl> {
    private final j<Context> contextProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private MARedeemScreenNavigatorImpl_Factory(j<Context> jVar, j<ScreenNavigationHelper> jVar2) {
        this.contextProvider = jVar;
        this.screenNavigationHelperProvider = jVar2;
    }

    public static MARedeemScreenNavigatorImpl_Factory create(j<Context> jVar, j<ScreenNavigationHelper> jVar2) {
        return new MARedeemScreenNavigatorImpl_Factory(jVar, jVar2);
    }

    public static MARedeemScreenNavigatorImpl newInstance(Context context, ScreenNavigationHelper screenNavigationHelper) {
        return new MARedeemScreenNavigatorImpl(context, screenNavigationHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MARedeemScreenNavigatorImpl m121get() {
        return newInstance((Context) this.contextProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
    }
}
