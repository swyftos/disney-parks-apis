package com.disney.adobe_sdk.flutter_adobe_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import com.adobe.marketing.mobile.Assurance;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AdobeLifecycleCallbacks.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u0018\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\rH\u0016J\u001a\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/disney/adobe_sdk/flutter_adobe_sdk/AdobeLifecycleCallbacks;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "<init>", "()V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "Lcom/disney/adobe_sdk/flutter_adobe_sdk/AdobeSdkPluginStatus;", "getStatus", "()Lcom/disney/adobe_sdk/flutter_adobe_sdk/AdobeSdkPluginStatus;", "setStatus", "(Lcom/disney/adobe_sdk/flutter_adobe_sdk/AdobeSdkPluginStatus;)V", "onActivityResumed", "", "activity", "Landroid/app/Activity;", "onActivityPaused", "onActivityStarted", "onActivityDestroyed", "p0", "onActivitySaveInstanceState", "p1", "Landroid/os/Bundle;", "onActivityStopped", "onActivityCreated", "handleTracking", "intent", "Landroid/content/Intent;", "checkLocationPermissions", "", "flutter_adobe_sdk_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AdobeLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private AdobeSdkPluginStatus status = AdobeSdkPluginStatus.NOT_INITIALIZED;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity p0, Bundle p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity p0, Bundle p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public final AdobeSdkPluginStatus getStatus() {
        return this.status;
    }

    public final void setStatus(AdobeSdkPluginStatus adobeSdkPluginStatus) {
        Intrinsics.checkNotNullParameter(adobeSdkPluginStatus, "<set-?>");
        this.status = adobeSdkPluginStatus;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Application application = activity.getApplication();
        if (application != null) {
            this.status = AdobeSdkPluginStatus.INITIALIZED;
            MobileCore.setApplication(application);
        }
        MobileCore.lifecycleStart(null);
        Intent intent = activity.getIntent();
        if (intent != null) {
            String dataString = intent.getDataString();
            if (dataString == null) {
                dataString = "";
            }
            if (Uri.parse(dataString).getQueryParameter(AssuranceConstants.DeeplinkURLKeys.START_URL_QUERY_KEY_SESSION_ID) != null) {
                String dataString2 = intent.getDataString();
                Assurance.startSession(dataString2 != null ? dataString2 : "");
                intent.setData(null);
                Intrinsics.checkNotNull(intent.setAction(null));
                return;
            }
            handleTracking(intent);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.status = AdobeSdkPluginStatus.PAUSED;
        MobileCore.lifecyclePause();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.status = AdobeSdkPluginStatus.NOT_INITIALIZED;
    }

    private final void handleTracking(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            Serializable serializable = extras.getSerializable("NOTIFICATION_USER_INFO");
            Map map = serializable instanceof Map ? (Map) serializable : null;
            Object obj = map != null ? map.get("deliveryId") : null;
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = map != null ? map.get("broadlogId") : null;
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("deliveryId", str);
            linkedHashMap.put("broadlogId", str2);
            linkedHashMap.put("action", AdobeNotificationTrackingHelper.ACTION_CLICKED);
            MobileCore.collectMessageInfo(linkedHashMap);
            linkedHashMap.put("action", AdobeNotificationTrackingHelper.ACTION_OPENED);
            MobileCore.collectMessageInfo(linkedHashMap);
        }
    }

    private final boolean checkLocationPermissions(Activity activity) {
        if (activity == null) {
            return false;
        }
        Activity activity2 = activity;
        return (ActivityCompat.checkSelfPermission(activity2, "android.permission.ACCESS_COARSE_LOCATION") == 0) || (ActivityCompat.checkSelfPermission(activity2, "android.permission.ACCESS_FINE_LOCATION") == 0) || (ActivityCompat.checkSelfPermission(activity2, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0);
    }
}
