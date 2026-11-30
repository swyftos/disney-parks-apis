package com.disney.wdpro.guestphotolib.di;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.guestphotolib.manager.GuestPhotoManager;
import com.disney.wdpro.guestphotolib.manager.GuestPhotoManagerImpl;
import com.disney.wdpro.guestphotolib.manager.GuestPhotoNetworkReachabilityManager;
import com.disney.wdpro.guestphotolib.services.GuestPhotoApiClient;
import com.disney.wdpro.guestphotolib.services.GuestPhotoApiClientImpl;
import com.disney.wdpro.guestphotolib.utils.GuestPhotoAnalyticsHelper;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.squareup.otto.Bus;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class GuestPhotoUIModule {
    @Singleton
    GuestPhotoAnalyticsHelper provideGuestPhotoAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        return new GuestPhotoAnalyticsHelper(analyticsHelper);
    }

    @Singleton
    GuestPhotoApiClient provideGuestPhotoApiClient(ProxyFactory proxyFactory, GuestPhotoApiClientImpl guestPhotoApiClientImpl) {
        return (GuestPhotoApiClient) proxyFactory.createProxy(guestPhotoApiClientImpl);
    }

    @Singleton
    GuestPhotoManager provideGuestPhotoManager(ProxyFactory proxyFactory, GuestPhotoManagerImpl guestPhotoManagerImpl) {
        return (GuestPhotoManager) proxyFactory.createProxy(guestPhotoManagerImpl);
    }

    @Singleton
    GuestPhotoNetworkReachabilityManager providesGuestPhotoNetworkReachabilityManager(Bus bus, ReachabilityMonitor reachabilityMonitor) {
        return new GuestPhotoNetworkReachabilityManager(bus, reachabilityMonitor);
    }
}
