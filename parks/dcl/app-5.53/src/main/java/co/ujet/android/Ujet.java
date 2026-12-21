package co.ujet.android;

import android.app.Application;
import co.ujet.android.internal.UjetInternal;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class Ujet {
    public static boolean canHandlePush(Map<String, String> map) {
        return UjetInternal.canHandlePush(map);
    }

    public static void clearUserData() {
        UjetInternal.clearUserData();
    }

    public static void disconnect(UjetResponseCallback ujetResponseCallback) {
        UjetInternal.disconnect(ujetResponseCallback);
    }

    public static UjetStatus getStatus() {
        return UjetInternal.getStatus();
    }

    public static Boolean hideSDK() {
        return Boolean.valueOf(UjetInternal.hideSDK());
    }

    public static boolean init(Application application) {
        return UjetInternal.init(application, new UjetOption.Builder().build());
    }

    public static void setCoBrowseAlertProvider(CoBrowseAlertProvider coBrowseAlertProvider) {
        UjetInternal.setCoBrowseAlertProvider(coBrowseAlertProvider);
    }

    public static void setOptions(UjetOption ujetOption) {
        UjetInternal.setOptions(ujetOption);
    }

    @Deprecated
    public static void setUjetErrorCallback(UjetErrorCallback ujetErrorCallback) {
        UjetInternal.setUjetErrorCallback(ujetErrorCallback);
    }

    public static void setUjetErrorListener(UjetErrorListener ujetErrorListener) {
        UjetInternal.setUjetErrorListener(ujetErrorListener);
    }

    public static void setUjetEventNotificationListener(UjetEventListener ujetEventListener) {
        UjetInternal.setUjetEventListener(ujetEventListener);
    }

    public static void setUjetWebFormListener(UjetWebFormListener ujetWebFormListener) {
        UjetInternal.setUjetWebFormListener(ujetWebFormListener);
    }

    @Deprecated
    public static void start() {
        UjetInternal.start(null, null, null, false, false);
    }

    @Deprecated
    public static void startIvr() {
        UjetInternal.start(null, null, null, true, false);
    }

    @Deprecated
    public static void startWithCustomData(UjetCustomData ujetCustomData) {
        UjetInternal.start(null, ujetCustomData, null, false, false);
    }

    @Deprecated
    public static void startWithMenuKey(String str) {
        UjetInternal.start(str, null, null, false, false);
    }

    @Deprecated
    public static void startWithMenuKeyAndCustomData(String str, UjetCustomData ujetCustomData) {
        UjetInternal.start(str, ujetCustomData, null, false, false);
    }

    @Deprecated
    public static void startWithoutSplash() {
        UjetInternal.start(null, null, null, false, true);
    }

    public static boolean init(Application application, UjetOption ujetOption) {
        return UjetInternal.init(application, ujetOption);
    }

    public static void start(UjetStartOptions ujetStartOptions) {
        UjetInternal.start(ujetStartOptions);
    }

    @Deprecated
    public static void startIvr(String str) {
        UjetInternal.start(null, null, str, true, false);
    }

    @Deprecated
    public static void startWithCustomData(String str, UjetCustomData ujetCustomData) {
        UjetInternal.start(null, ujetCustomData, null, false, false);
    }

    @Deprecated
    public static void start(String str) {
        UjetInternal.start(null, null, null, false, false);
    }

    @Deprecated
    public static void startWithCustomData(String str, String str2, UjetCustomData ujetCustomData) {
        UjetInternal.start(str2, ujetCustomData, null, false, false);
    }

    @Deprecated
    public static void start(String str, String str2) {
        UjetInternal.start(str2, null, null, false, false);
    }
}
