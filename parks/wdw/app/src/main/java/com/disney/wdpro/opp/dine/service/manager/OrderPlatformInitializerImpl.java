package com.disney.wdpro.opp.dine.service.manager;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import com.disney.wdpro.sticky.StickyEventListener;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes15.dex */
public class OrderPlatformInitializerImpl implements OrderPlatformInitializer, StickyEventListener {
    private final AuthenticationManager authenticationManager;
    private final StickyEventBus bus;
    private OrderPlatformInitializer.InitializationListener initializationListener;
    private final MobileOrderLiveConfigurations mobileOrderLiveConfigurations;
    private OppCrashHelper oppCrashHelper;
    private final OppProfileManager oppProfileManager;
    private final VnManager vnManager;

    @Inject
    public OrderPlatformInitializerImpl(StickyEventBus stickyEventBus, VnManager vnManager, AuthenticationManager authenticationManager, OppProfileManager oppProfileManager, MobileOrderLiveConfigurations mobileOrderLiveConfigurations, OppCrashHelper oppCrashHelper) {
        this.bus = stickyEventBus;
        this.vnManager = vnManager;
        this.authenticationManager = authenticationManager;
        this.mobileOrderLiveConfigurations = mobileOrderLiveConfigurations;
        this.oppCrashHelper = oppCrashHelper;
        this.oppProfileManager = oppProfileManager;
    }

    private void initializeVnSDK(String str) {
        this.vnManager.initPlatform(str, new VnManager.InitializationCallback() { // from class: com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializerImpl.1
            @Override // com.disney.wdpro.opp.dine.service.manager.VnManager.InitializationCallback
            public void onError(int i) {
                if (OrderPlatformInitializerImpl.this.initializationListener != null) {
                    OrderPlatformInitializerImpl.this.oppCrashHelper.recordInitializationErrorEvent(new Throwable("Error trying to initialize SDK - OrderPlatformInitializerImpl#initializeVnSDK()"));
                    OrderPlatformInitializerImpl.this.initializationListener.onPlatformInitializationFailed(i);
                }
            }

            @Override // com.disney.wdpro.opp.dine.service.manager.VnManager.InitializationCallback
            public void onSuccess() {
                if (OrderPlatformInitializerImpl.this.initializationListener != null) {
                    OrderPlatformInitializerImpl.this.initializationListener.onPlatformInitialized();
                }
            }
        });
    }

    private void startSdkInit() {
        if (this.mobileOrderLiveConfigurations.isMobileOrderJwtTokenEnabled()) {
            this.oppProfileManager.fetchJWT(com.disney.wdpro.fnb.commons.util.a.a(this.authenticationManager));
        } else {
            initializeVnSDK(null);
        }
    }

    public String getStickyListenerId() {
        return OrderPlatformInitializerImpl.class.getName();
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer
    public Void initializeSDK(OrderPlatformInitializer.InitializationListener initializationListener) {
        this.initializationListener = initializationListener;
        if (!this.vnManager.isInitialized()) {
            startSdkInit();
            return null;
        }
        OrderPlatformInitializer.InitializationListener initializationListener2 = this.initializationListener;
        if (initializationListener2 == null) {
            return null;
        }
        initializationListener2.onPlatformInitialized();
        return null;
    }

    @Subscribe
    public void onJWTReceived(OppProfileManager.JWTEvent jWTEvent) {
        if (jWTEvent.isSuccess()) {
            initializeVnSDK((String) jWTEvent.getPayload());
        } else if (this.initializationListener != null) {
            this.oppCrashHelper.recordInitializationErrorEvent(jWTEvent.getThrowable());
            this.initializationListener.onPlatformInitializationFailed(6);
        }
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer
    public void preWarm() {
        if (this.vnManager.isInitialized()) {
            return;
        }
        startSdkInit();
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer
    public void registerForBusEvent() {
        this.bus.register(this);
    }

    @Override // com.disney.wdpro.opp.dine.service.manager.OrderPlatformInitializer
    public void unregisterForBusEvent() {
        try {
            this.bus.unregister(this);
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
