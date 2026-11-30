package com.disney.wdpro.mmdp.landing;

import android.content.Context;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class LandingNavigatorImpl_Factory implements e<LandingNavigatorImpl> {
    private final j<Context> contextProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private LandingNavigatorImpl_Factory(j<ScreenNavigationHelper> jVar, j<Context> jVar2) {
        this.screenNavigationHelperProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static LandingNavigatorImpl_Factory create(j<ScreenNavigationHelper> jVar, j<Context> jVar2) {
        return new LandingNavigatorImpl_Factory(jVar, jVar2);
    }

    public static LandingNavigatorImpl newInstance(ScreenNavigationHelper screenNavigationHelper, Context context) {
        return new LandingNavigatorImpl(screenNavigationHelper, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LandingNavigatorImpl m186get() {
        return newInstance((ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (Context) this.contextProvider.get());
    }
}
