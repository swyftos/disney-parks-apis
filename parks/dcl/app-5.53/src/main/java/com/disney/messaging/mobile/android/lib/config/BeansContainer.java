package com.disney.messaging.mobile.android.lib.config;

import com.disney.messaging.mobile.android.lib.manager.AutoGuestIdProvider;
import com.disney.messaging.mobile.android.lib.manager.GuestManager;
import com.disney.messaging.mobile.android.lib.manager.InboxManager;
import com.disney.messaging.mobile.android.lib.manager.ListManager;
import com.disney.messaging.mobile.android.lib.manager.UmGuestManager;
import com.disney.messaging.mobile.android.lib.manager.UmInboxManager;
import com.disney.messaging.mobile.android.lib.manager.UmListManager;
import com.disney.messaging.mobile.android.lib.service.DeviceService;
import com.disney.messaging.mobile.android.lib.service.GuestService;
import com.disney.messaging.mobile.android.lib.service.GuestSessionService;
import com.disney.messaging.mobile.android.lib.service.InboxService;
import com.disney.messaging.mobile.android.lib.service.ListService;
import com.disney.messaging.mobile.android.lib.service.ProfileService;
import com.disney.messaging.mobile.android.lib.service.TaskExecutor;
import com.disney.messaging.mobile.android.lib.service.TaskPreExecutor;
import com.disney.messaging.mobile.android.lib.service.VersionService;
import com.disney.messaging.mobile.android.lib.util.DefaultProfileSelector;
import com.disney.messaging.mobile.android.lib.webService.WebServiceFactory;
import com.disney.messaging.mobile.android.lib.webService.authz.AuthZTokenProvider;
import com.disney.messaging.mobile.android.lib.webService.authz.AuthZWebServiceFactory;
import com.disney.messaging.mobile.android.lib.webService.authz.CurrentTokenHolder;
import com.disney.messaging.mobile.android.lib.webService.session.SessionHolder;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class BeansContainer {
    private static BeansContainer instance;
    private HashMap<Class, Object> beans;

    public BeansContainer(HashMap<Class, Object> map) {
        this.beans = map;
    }

    public static BeansContainer getInstance() {
        if (instance == null) {
            instance = new BeansContainer(new HashMap());
        }
        return instance;
    }

    public AuthZTokenProvider getTokenProvider() {
        if (!this.beans.containsKey(AuthZTokenProvider.class)) {
            this.beans.put(AuthZTokenProvider.class, new AuthZTokenProvider(getAuthZWebServiceFactory(), getCurrentTokenHolder()));
        }
        return (AuthZTokenProvider) this.beans.get(AuthZTokenProvider.class);
    }

    private CurrentTokenHolder getCurrentTokenHolder() {
        if (!this.beans.containsKey(CurrentTokenHolder.class)) {
            this.beans.put(CurrentTokenHolder.class, new CurrentTokenHolder());
        }
        return (CurrentTokenHolder) this.beans.get(CurrentTokenHolder.class);
    }

    private AuthZWebServiceFactory getAuthZWebServiceFactory() {
        if (!this.beans.containsKey(AuthZWebServiceFactory.class)) {
            this.beans.put(AuthZWebServiceFactory.class, new AuthZWebServiceFactory(getSettingsProvider()));
        }
        return (AuthZWebServiceFactory) this.beans.get(AuthZWebServiceFactory.class);
    }

    public GuestService getGuestService() {
        if (!this.beans.containsKey(GuestService.class)) {
            this.beans.put(GuestService.class, new GuestService(getWebServiceFactory(), getProfileService(), getDeviceIdProvider(), getDeviceService(), getSettingsProvider(), getSessionHolder()));
        }
        return (GuestService) this.beans.get(GuestService.class);
    }

    public ListService getListService() {
        if (!this.beans.containsKey(ListService.class)) {
            this.beans.put(ListService.class, new ListService(getWebServiceFactory(), getSettingsProvider()));
        }
        return (ListService) this.beans.get(ListService.class);
    }

    public DeviceService getDeviceService() {
        if (!this.beans.containsKey(DeviceService.class)) {
            this.beans.put(DeviceService.class, new DeviceService(getContextProvider(), getVersionService()));
        }
        return (DeviceService) this.beans.get(DeviceService.class);
    }

    public VersionService getVersionService() {
        if (!this.beans.containsKey(VersionService.class)) {
            this.beans.put(VersionService.class, new VersionService(getContextProvider()));
        }
        return (VersionService) this.beans.get(VersionService.class);
    }

    public InboxService getInboxService() {
        if (!this.beans.containsKey(InboxService.class)) {
            this.beans.put(InboxService.class, new InboxService(getWebServiceFactory(), getSessionHolder(), getSettingsProvider()));
        }
        return (InboxService) this.beans.get(InboxService.class);
    }

    public GuestSessionService getSessionService() {
        if (!this.beans.containsKey(GuestSessionService.class)) {
            this.beans.put(GuestSessionService.class, new GuestSessionService(getGuestService(), getAutoGuestIdProvider(), getSessionHolder()));
        }
        return (GuestSessionService) this.beans.get(GuestSessionService.class);
    }

    public SessionHolder getSessionHolder() {
        if (!this.beans.containsKey(SessionHolder.class)) {
            this.beans.put(SessionHolder.class, new SessionHolder());
        }
        return (SessionHolder) this.beans.get(SessionHolder.class);
    }

    public ProfileService getProfileService() {
        if (!this.beans.containsKey(ProfileService.class)) {
            this.beans.put(ProfileService.class, new ProfileService(getWebServiceFactory(), getSessionHolder()));
        }
        return (ProfileService) this.beans.get(ProfileService.class);
    }

    public DeviceIdProvider getDeviceIdProvider() {
        if (!this.beans.containsKey(DeviceIdProvider.class)) {
            this.beans.put(DeviceIdProvider.class, new DeviceIdProvider(getContextProvider().getApplicationContext()));
        }
        return (DeviceIdProvider) this.beans.get(DeviceIdProvider.class);
    }

    protected ContextProvider getContextProvider() {
        if (!this.beans.containsKey(ContextProvider.class)) {
            this.beans.put(ContextProvider.class, new ContextProvider());
        }
        return (ContextProvider) this.beans.get(ContextProvider.class);
    }

    private WebServiceFactory getWebServiceFactory() {
        if (!this.beans.containsKey(WebServiceFactory.class)) {
            this.beans.put(WebServiceFactory.class, new WebServiceFactory(getSettingsProvider()));
        }
        return (WebServiceFactory) this.beans.get(WebServiceFactory.class);
    }

    public SettingsProvider getSettingsProvider() {
        if (!this.beans.containsKey(SettingsProvider.class)) {
            this.beans.put(SettingsProvider.class, new SettingsProvider());
        }
        return (SettingsProvider) this.beans.get(SettingsProvider.class);
    }

    public UmGuestManager getUmGuestManager() {
        if (!this.beans.containsKey(UmGuestManager.class)) {
            this.beans.put(UmGuestManager.class, new GuestManager(getTaskPreExecutor(), getGuestService(), getSessionService(), getDefaultProfileSelector()));
        }
        return (UmGuestManager) this.beans.get(UmGuestManager.class);
    }

    private TaskPreExecutor getTaskPreExecutor() {
        if (!this.beans.containsKey(TaskPreExecutor.class)) {
            this.beans.put(TaskPreExecutor.class, new TaskPreExecutor(getTaskExecutor(), getSessionService()));
        }
        return (TaskPreExecutor) this.beans.get(TaskPreExecutor.class);
    }

    public UmListManager getUmListManager() {
        if (!this.beans.containsKey(UmListManager.class)) {
            this.beans.put(UmListManager.class, new ListManager(getTaskPreExecutor(), getListService()));
        }
        return (UmListManager) this.beans.get(UmListManager.class);
    }

    public UmInboxManager getUmInboxManager() {
        if (!this.beans.containsKey(UmInboxManager.class)) {
            this.beans.put(UmInboxManager.class, new InboxManager(getTaskPreExecutor(), getInboxService()));
        }
        return (UmInboxManager) this.beans.get(UmInboxManager.class);
    }

    public TaskExecutor getTaskExecutor() {
        if (!this.beans.containsKey(TaskExecutor.class)) {
            this.beans.put(TaskExecutor.class, new TaskExecutor());
        }
        return (TaskExecutor) this.beans.get(TaskExecutor.class);
    }

    private AutoGuestIdProvider getAutoGuestIdProvider() {
        if (!this.beans.containsKey(AutoGuestIdProvider.class)) {
            this.beans.put(AutoGuestIdProvider.class, new AutoGuestIdProvider(getContextProvider()));
        }
        return (AutoGuestIdProvider) this.beans.get(AutoGuestIdProvider.class);
    }

    public DefaultProfileSelector getDefaultProfileSelector() {
        if (!this.beans.containsKey(DefaultProfileSelector.class)) {
            this.beans.put(DefaultProfileSelector.class, new DefaultProfileSelector(getSettingsProvider()));
        }
        return (DefaultProfileSelector) this.beans.get(DefaultProfileSelector.class);
    }
}
