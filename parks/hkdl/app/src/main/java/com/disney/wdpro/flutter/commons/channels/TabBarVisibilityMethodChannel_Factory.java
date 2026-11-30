package com.disney.wdpro.flutter.commons.channels;

import com.disney.wdpro.flutter.commons.services.TabBarVisibilityService;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class TabBarVisibilityMethodChannel_Factory implements e<TabBarVisibilityMethodChannel> {
    private final j<TabBarVisibilityService> tabBarVisibilityServiceProvider;

    private TabBarVisibilityMethodChannel_Factory(j<TabBarVisibilityService> jVar) {
        this.tabBarVisibilityServiceProvider = jVar;
    }

    public static TabBarVisibilityMethodChannel_Factory create(j<TabBarVisibilityService> jVar) {
        return new TabBarVisibilityMethodChannel_Factory(jVar);
    }

    public static TabBarVisibilityMethodChannel newInstance(TabBarVisibilityService tabBarVisibilityService) {
        return new TabBarVisibilityMethodChannel(tabBarVisibilityService);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TabBarVisibilityMethodChannel m255get() {
        return newInstance((TabBarVisibilityService) this.tabBarVisibilityServiceProvider.get());
    }
}
