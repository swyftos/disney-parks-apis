package com.adobe.marketing.mobile.services;

import com.adobe.marketing.mobile.services.caching.CacheService;
import com.adobe.marketing.mobile.services.internal.caching.FileCacheService;
import com.adobe.marketing.mobile.services.internal.context.App;
import com.adobe.marketing.mobile.services.ui.AEPUIService;
import com.adobe.marketing.mobile.services.ui.UIService;
import com.adobe.marketing.mobile.services.uri.UriOpening;
import com.adobe.marketing.mobile.services.uri.UriService;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class ServiceProvider {
    private DataQueuing dataQueueService;
    private CacheService defaultCacheService;
    private DataStoring defaultDataStoreService;
    private DeviceInfoService defaultDeviceInfoService;
    private Logging defaultLoggingService;
    private NetworkService defaultNetworkService;
    private UIService defaultUIService;
    private UriOpening defaultUriService;
    private AppContextService overrideAppContextService;
    private DeviceInforming overrideDeviceInfoService;
    private Logging overrideLoggingService;
    private Networking overrideNetworkService;

    private static class ServiceProviderSingleton {
        private static final ServiceProvider INSTANCE = new ServiceProvider();

        private ServiceProviderSingleton() {
        }
    }

    public static ServiceProvider getInstance() {
        return ServiceProviderSingleton.INSTANCE;
    }

    private ServiceProvider() {
        this.defaultNetworkService = new NetworkService();
        this.defaultDeviceInfoService = new DeviceInfoService();
        this.dataQueueService = new DataQueueService();
        this.defaultDataStoreService = new LocalDataStoreService();
        this.defaultUIService = new AEPUIService();
        this.defaultLoggingService = new AndroidLoggingService();
        this.defaultCacheService = new FileCacheService();
        this.defaultUriService = new UriService();
    }

    public Logging getLoggingService() {
        Logging logging = this.overrideLoggingService;
        return logging != null ? logging : this.defaultLoggingService;
    }

    public void setLoggingService(Logging logging) {
        this.overrideLoggingService = logging;
    }

    public DataStoring getDataStoreService() {
        return this.defaultDataStoreService;
    }

    public DeviceInforming getDeviceInfoService() {
        DeviceInforming deviceInforming = this.overrideDeviceInfoService;
        return deviceInforming != null ? deviceInforming : this.defaultDeviceInfoService;
    }

    void setDeviceInfoService(DeviceInforming deviceInforming) {
        this.overrideDeviceInfoService = deviceInforming;
    }

    public Networking getNetworkService() {
        Networking networking = this.overrideNetworkService;
        return networking != null ? networking : this.defaultNetworkService;
    }

    public void setNetworkService(Networking networking) {
        this.overrideNetworkService = networking;
    }

    public DataQueuing getDataQueueService() {
        return this.dataQueueService;
    }

    public UIService getUIService() {
        return this.defaultUIService;
    }

    public CacheService getCacheService() {
        return this.defaultCacheService;
    }

    public AppContextService getAppContextService() {
        AppContextService appContextService = this.overrideAppContextService;
        return appContextService != null ? appContextService : App.INSTANCE;
    }

    public UriOpening getUriService() {
        return this.defaultUriService;
    }

    void setAppContextService(AppContextService appContextService) {
        this.overrideAppContextService = appContextService;
    }

    void resetServices() {
        this.defaultDeviceInfoService = new DeviceInfoService();
        this.defaultNetworkService = new NetworkService();
        this.dataQueueService = new DataQueueService();
        this.defaultDataStoreService = new LocalDataStoreService();
        this.defaultLoggingService = new AndroidLoggingService();
        this.defaultUIService = new AEPUIService();
        this.defaultCacheService = new FileCacheService();
        this.defaultUriService = new UriService();
        this.overrideDeviceInfoService = null;
        this.overrideNetworkService = null;
        this.overrideAppContextService = null;
    }
}
