package com.venuenext.vnlocationservice;

import android.app.Activity;
import android.app.Application;
import com.venuenext.vncoredata.BaseModule;
import com.venuenext.vncoredata.CoreDataModule;
import com.venuenext.vnlocationservice.stadium.Stadium;
import com.venuenext.vnlocationservice.venues.Venues;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class LocationServiceModule extends BaseModule {
    protected static LocationServiceModule g_Instance;

    public LocationServiceModule(Application application) {
        super("locationservice", application);
    }

    public static void clearInstance() {
        g_Instance = null;
    }

    public static LocationServiceModule getInstance() {
        return g_Instance;
    }

    public static LocationServiceModule initInstance(Application application) {
        try {
            String str = CoreDataModule.getInstance().getCoreDataService().locationServiceModuleClassName;
            if (str == null) {
                LocationServiceModule locationServiceModule = new LocationServiceModule(application);
                g_Instance = locationServiceModule;
                return locationServiceModule;
            }
            LocationServiceModule locationServiceModule2 = (LocationServiceModule) Class.forName(str).getConstructor(Application.class).newInstance(application);
            g_Instance = locationServiceModule2;
            return locationServiceModule2;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.venuenext.vncoredata.BaseModule
    public Object notifyModuleForEvent(String str, Object obj) {
        if (str == null) {
            return null;
        }
        if (str.equals("send_analytics")) {
            if (Analytics.getInstance() != null && Analytics.getInstance().getStatus() == 3) {
                Map map = (Map) obj;
                Analytics.getInstance().send((String) map.get("category"), (String) map.get("action"), map.containsKey("properties") ? (Map) map.get("properties") : null);
            }
        } else if (str.equals("set_analytics_client_code")) {
            Analytics.getInstance().setClient(((Integer) obj).intValue());
        }
        return null;
    }

    @Override // com.venuenext.vncoredata.BaseModule
    public void notifyModuleForEventAsync(String str, Object obj, BaseModule.CallbackImpl callbackImpl) {
    }

    @Override // com.venuenext.vncoredata.BaseModule
    public void onCreate(Activity activity) {
        Analytics.getInstance().onCreate(activity);
    }

    @Override // com.venuenext.vncoredata.BaseModule
    public void onDestroy(Activity activity) {
        Stadium.getInstance().onDestroy(activity);
        CoreLocationManager.getInstance().onDestroy(activity);
        Venues.getInstance().onDestroy(activity);
        Analytics.getInstance().onDestroy(activity);
        IPAddresses.getInstance().onDestroy(activity);
    }

    @Override // com.venuenext.vncoredata.BaseModule
    public void onLowMemory(Activity activity) {
        Stadium.getInstance().onLowMemory(activity);
        CoreLocationManager.getInstance().onLowMemory(activity);
        Venues.getInstance().onLowMemory(activity);
        Analytics.getInstance().onLowMemory(activity);
        IPAddresses.getInstance().onLowMemory(activity);
    }

    @Override // com.venuenext.vncoredata.BaseModule
    public void onPause(Activity activity) {
        Stadium.getInstance().onPause(activity);
        CoreLocationManager.getInstance().onPause(activity);
        Venues.getInstance().onPause(activity);
        Analytics.getInstance().onPause(activity);
        IPAddresses.getInstance().onPause(activity);
    }

    @Override // com.venuenext.vncoredata.BaseModule
    public void onResume(Activity activity) {
        Stadium.getInstance().onResume(activity);
        CoreLocationManager.getInstance().onResume(activity);
        Venues.getInstance().onResume(activity);
        Analytics.getInstance().onResume(activity);
        IPAddresses.getInstance().onResume(activity);
    }

    @Override // com.venuenext.vncoredata.BaseModule
    public void onStart(Activity activity) {
        Stadium.getInstance().onStart(activity);
        CoreLocationManager.getInstance().onStart(activity);
        Venues.getInstance().onStart(activity);
        Analytics.getInstance().onStart(activity);
        IPAddresses.getInstance().onStart(activity);
    }

    @Override // com.venuenext.vncoredata.BaseModule
    public void onStop(Activity activity) {
        Stadium.getInstance().onStop(activity);
        CoreLocationManager.getInstance().onStop(activity);
        Venues.getInstance().onStop(activity);
        Analytics.getInstance().onStop(activity);
        IPAddresses.getInstance().onStop(activity);
    }

    public void preActivate() {
    }
}
