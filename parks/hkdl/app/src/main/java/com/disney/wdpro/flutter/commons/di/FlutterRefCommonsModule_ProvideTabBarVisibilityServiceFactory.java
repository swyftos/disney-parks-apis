package com.disney.wdpro.flutter.commons.di;

import android.content.Context;
import com.disney.wdpro.flutter.commons.services.TabBarVisibilityService;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class FlutterRefCommonsModule_ProvideTabBarVisibilityServiceFactory implements e<TabBarVisibilityService> {
    private final j<Context> contextProvider;

    private FlutterRefCommonsModule_ProvideTabBarVisibilityServiceFactory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static FlutterRefCommonsModule_ProvideTabBarVisibilityServiceFactory create(j<Context> jVar) {
        return new FlutterRefCommonsModule_ProvideTabBarVisibilityServiceFactory(jVar);
    }

    public static TabBarVisibilityService provideTabBarVisibilityService(Context context) {
        return (TabBarVisibilityService) i.e(FlutterRefCommonsModule.provideTabBarVisibilityService(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TabBarVisibilityService m258get() {
        return provideTabBarVisibilityService((Context) this.contextProvider.get());
    }
}
