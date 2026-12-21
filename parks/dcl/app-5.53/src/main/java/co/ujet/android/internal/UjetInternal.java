package co.ujet.android.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import co.ujet.android.CoBrowseAlertProvider;
import co.ujet.android.R;
import co.ujet.android.UjetCustomData;
import co.ujet.android.UjetErrorCallback;
import co.ujet.android.UjetErrorListener;
import co.ujet.android.UjetEventListener;
import co.ujet.android.UjetEventType;
import co.ujet.android.UjetOption;
import co.ujet.android.UjetRequestListener;
import co.ujet.android.UjetResponseCallback;
import co.ujet.android.UjetStartOptions;
import co.ujet.android.UjetStatus;
import co.ujet.android.UjetWebFormListener;
import co.ujet.android.activity.UjetActivity;
import co.ujet.android.api.ApiManager;
import co.ujet.android.app.call.inappivr.incall.UjetInAppIvrActivity;
import co.ujet.android.app.call.incall.UjetCallActivity;
import co.ujet.android.app.chat.UjetChatActivity;
import co.ujet.android.common.UjetException;
import co.ujet.android.common.util.ServiceUtil;
import co.ujet.android.common.util.SessionManagerUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.UjetContext;
import co.ujet.android.data.repository.UploadRepository;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.logger.LoggerPrinter;
import co.ujet.android.managers.PushManager;
import co.ujet.android.modulemanager.ConfigurationParameters;
import co.ujet.android.modulemanager.ModuleManager;
import co.ujet.android.modulemanager.entrypoints.cobrowse.Cobrowse;
import co.ujet.android.push.PushEventProviderImpl;
import co.ujet.android.service.UjetCallService;
import co.ujet.android.service.UjetChatService;
import co.ujet.android.service.UjetCommunicationService;
import co.ujet.android.service.UjetInAppIvrCallService;
import co.ujet.android.service.common.MediaUploader;
import co.ujet.android.smartaction.factory.SmartActionsFactory;
import co.ujet.android.smartaction.helper.SmartActionResultsDelegate;
import co.ujet.android.smartaction.manager.SmartActionManager;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010;\u001a\u00020\u001b2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020>0=H\u0007J\b\u0010?\u001a\u00020@H\u0002J\b\u0010A\u001a\u00020BH\u0002J\b\u0010C\u001a\u00020BH\u0007J\u0010\u0010D\u001a\u00020B2\u0006\u0010E\u001a\u00020FH\u0002J\u0012\u0010G\u001a\u00020B2\b\u0010H\u001a\u0004\u0018\u00010IH\u0007J\u0010\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020MH\u0007J\b\u0010N\u001a\u00020OH\u0007J\b\u0010P\u001a\u00020\u001bH\u0007J\u0018\u0010Q\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020@2\u0006\u0010E\u001a\u00020FH\u0007J\u0010\u0010S\u001a\u00020B2\u0006\u0010R\u001a\u00020@H\u0002J1\u0010T\u001a\u00020\u001b2\"\u0010U\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070V\"\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\u0010WJ\b\u0010X\u001a\u00020\u001bH\u0007J\b\u0010Y\u001a\u00020\u001bH\u0007J\b\u0010Z\u001a\u00020\u001bH\u0002J\u0010\u0010[\u001a\u00020B2\u0006\u0010\f\u001a\u00020\u000bH\u0007J\u0010\u0010\\\u001a\u00020B2\u0006\u0010E\u001a\u00020FH\u0007J\u0010\u0010]\u001a\u00020B2\u0006\u0010'\u001a\u00020&H\u0007J\u0010\u0010^\u001a\u00020B2\u0006\u0010,\u001a\u00020+H\u0007J\u0010\u0010_\u001a\u00020B2\u0006\u00101\u001a\u000200H\u0007J\u0010\u0010`\u001a\u00020B2\u0006\u00107\u001a\u000206H\u0007J\u0010\u0010a\u001a\u00020B2\u0006\u0010b\u001a\u00020cH\u0007J6\u0010a\u001a\u00020B2\b\u0010d\u001a\u0004\u0018\u00010>2\b\u0010e\u001a\u0004\u0018\u00010f2\b\u0010g\u001a\u0004\u0018\u00010>2\u0006\u0010h\u001a\u00020\u001b2\u0006\u0010i\u001a\u00020\u001bH\u0007J\b\u0010j\u001a\u00020BH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u0005\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u0006j\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007`\tX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u000fR(\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0002\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\"8FX\u0087\u0004¢\u0006\f\u0012\u0004\b#\u0010\u0002\u001a\u0004\b$\u0010%R*\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\n\u001a\u0004\u0018\u00010&8G@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b(\u0010\u0002\u001a\u0004\b)\u0010*R*\u0010,\u001a\u0004\u0018\u00010+2\b\u0010\n\u001a\u0004\u0018\u00010+8G@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010\u0002\u001a\u0004\b.\u0010/R$\u00101\u001a\u0004\u0018\u0001002\b\u0010\n\u001a\u0004\u0018\u0001008G@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u000e\u00104\u001a\u000205X\u0082.¢\u0006\u0002\n\u0000R*\u00107\u001a\u0004\u0018\u0001062\b\u0010\n\u001a\u0004\u0018\u0001068\u0006@BX\u0087\u000e¢\u0006\u000e\n\u0000\u0012\u0004\b8\u0010\u0002\u001a\u0004\b9\u0010:¨\u0006k"}, d2 = {"Lco/ujet/android/internal/UjetInternal;", "", "()V", "activityLifecycleCallbacks", "Landroid/app/Application$ActivityLifecycleCallbacks;", "activityList", "Ljava/util/ArrayList;", "Ljava/lang/Class;", "Landroid/app/Activity;", "Lkotlin/collections/ArrayList;", "<set-?>", "Lco/ujet/android/CoBrowseAlertProvider;", "cobrowseAlertProvider", "getCobrowseAlertProvider$annotations", "getCobrowseAlertProvider", "()Lco/ujet/android/CoBrowseAlertProvider;", "service", "Lco/ujet/android/service/UjetCommunicationService;", "communicationService", "getCommunicationService", "()Lco/ujet/android/service/UjetCommunicationService;", "setCommunicationService", "(Lco/ujet/android/service/UjetCommunicationService;)V", "communicationServiceReference", "Ljava/lang/ref/WeakReference;", "currentUjetActivityReference", "isInitialized", "", "lastActivity", "getLastActivity$annotations", "getLastActivity", "()Landroid/app/Activity;", "lastActivityReference", AssuranceConstants.QuickConnect.DEVICE_API_PATH_STATUS, "Lco/ujet/android/UjetStatus;", "getStatus$annotations", "getStatus", "()Lco/ujet/android/UjetStatus;", "Lco/ujet/android/UjetErrorCallback;", "ujetErrorCallback", "getUjetErrorCallback$annotations", "getUjetErrorCallback", "()Lco/ujet/android/UjetErrorCallback;", "Lco/ujet/android/UjetErrorListener;", "ujetErrorListener", "getUjetErrorListener$annotations", "getUjetErrorListener", "()Lco/ujet/android/UjetErrorListener;", "Lco/ujet/android/UjetEventListener;", "ujetEventListener", "getUjetEventListener", "()Lco/ujet/android/UjetEventListener;", "ujetRequestListener", "Lco/ujet/android/internal/UjetRequestListenerWrapper;", "Lco/ujet/android/UjetWebFormListener;", "ujetWebFormListener", "getUjetWebFormListener$annotations", "getUjetWebFormListener", "()Lco/ujet/android/UjetWebFormListener;", "canHandlePush", "pushEventData", "", "", "checkInitialized", "Landroid/app/Application;", "clearUjetScope", "", "clearUserData", "configureCoBrowse", "ujetOption", "Lco/ujet/android/UjetOption;", "disconnect", "ujetResponseCallback", "Lco/ujet/android/UjetResponseCallback;", "getCurrentUploadRepository", "Lco/ujet/android/data/repository/UploadRepository;", "context", "Landroid/content/Context;", "getUjetRequestListener", "Lco/ujet/android/UjetRequestListener;", "hideSDK", "init", "application", "initializeAllManagers", "isAnyActivityRunning", "classes", "", "([Ljava/lang/Class;)Z", "isAnyCommunicationActivityRunning", "isAnyUjetActivityRunning", "isUjetInitialized", "setCoBrowseAlertProvider", "setOptions", "setUjetErrorCallback", "setUjetErrorListener", "setUjetEventListener", "setUjetWebFormListener", "start", "ujetStartOptions", "Lco/ujet/android/UjetStartOptions;", "directAccessKey", "unsignedData", "Lco/ujet/android/UjetCustomData;", "ivrPhoneNumber", "ivrMode", "skipSplash", "startUjetActivity", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UjetInternal {
    private static CoBrowseAlertProvider cobrowseAlertProvider;
    private static WeakReference<UjetCommunicationService> communicationServiceReference;
    private static WeakReference<Activity> currentUjetActivityReference;
    private static boolean isInitialized;
    private static WeakReference<Activity> lastActivityReference;
    private static UjetErrorCallback ujetErrorCallback;
    private static UjetErrorListener ujetErrorListener;
    private static UjetEventListener ujetEventListener;
    private static UjetRequestListenerWrapper ujetRequestListener;
    private static UjetWebFormListener ujetWebFormListener;
    public static final UjetInternal INSTANCE = new UjetInternal();
    private static final ArrayList<Class<? extends Activity>> activityList = new ArrayList<>();
    private static final Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new Application.ActivityLifecycleCallbacks() { // from class: co.ujet.android.internal.UjetInternal$activityLifecycleCallbacks$1
        public int a;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Package r6 = activity.getClass().getPackage();
            if (r6 == null) {
                return;
            }
            String name = r6.getName();
            Intrinsics.checkNotNullExpressionValue(name, "activityPackage.name");
            if (StringsKt.startsWith$default(name, "co.ujet.android.", false, 2, (Object) null)) {
                this.a++;
                Injection.c().c = true;
            }
            UjetInternal.activityList.add(activity.getClass());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            UjetEventListener ujetEventListener2;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Package r0 = activity.getClass().getPackage();
            if (r0 == null) {
                return;
            }
            String name = r0.getName();
            if (name == null || !StringsKt.startsWith$default(name, "co.ujet.android.", false, 2, (Object) null)) {
                WeakReference weakReference = UjetInternal.lastActivityReference;
                if (weakReference != null) {
                    weakReference.clear();
                }
                UjetInternal.lastActivityReference = null;
            } else {
                int i = this.a - 1;
                this.a = i;
                if (i == 0) {
                    UjetEventNotificationManager ujetEventNotificationManagerC = Injection.c();
                    if (ujetEventNotificationManagerC.c && !ujetEventNotificationManagerC.a && (ujetEventListener2 = UjetInternal.INSTANCE.getUjetEventListener()) != null) {
                        UjetEventType ujetEventType = UjetEventType.SdkTerminated;
                        HashMap<String, Object> map = new HashMap<>();
                        map.put("event_name", ujetEventType.getValue());
                        ujetEventListener2.onEvent(ujetEventType, map);
                        Unit unit = Unit.INSTANCE;
                    }
                    ujetEventNotificationManagerC.c = false;
                }
                WeakReference weakReference2 = UjetInternal.currentUjetActivityReference;
                if (Intrinsics.areEqual(weakReference2 != null ? (Activity) weakReference2.get() : null, activity)) {
                    UjetInternal.currentUjetActivityReference = null;
                }
            }
            UjetInternal.activityList.remove(activity.getClass());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Package r4 = activity.getClass().getPackage();
            if (r4 == null) {
                return;
            }
            String name = r4.getName();
            if (name == null || StringsKt.startsWith$default(name, "co.ujet.android.", false, 2, (Object) null)) {
                UjetInternal ujetInternal = UjetInternal.INSTANCE;
                UjetInternal.currentUjetActivityReference = new WeakReference(activity);
            } else {
                UjetInternal ujetInternal2 = UjetInternal.INSTANCE;
                UjetInternal.lastActivityReference = new WeakReference(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bundle, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }
    };

    private UjetInternal() {
    }

    @JvmStatic
    public static final synchronized boolean canHandlePush(Map<String, String> pushEventData) {
        boolean z;
        try {
            Intrinsics.checkNotNullParameter(pushEventData, "pushEventData");
            z = false;
            if (INSTANCE.isUjetInitialized()) {
                Intrinsics.checkNotNullParameter(pushEventData, "pushEventData");
                String str = pushEventData.get("ujet_noti_type");
                if (str == null) {
                    str = pushEventData.get("noti_type");
                }
                if (str != null && str.length() != 0 && (StringsKt.startsWith$default(str, "call_", false, 2, (Object) null) || Intrinsics.areEqual(str, "connect_call") || Intrinsics.areEqual(str, "participant_left") || StringsKt.startsWith$default(str, "chat_", false, 2, (Object) null) || Intrinsics.areEqual(str, "custom") || StringsKt.startsWith$default(str, "request_", false, 2, (Object) null) || Intrinsics.areEqual(str, "transferred") || Intrinsics.areEqual(str, "barge") || Intrinsics.areEqual(str, "test") || Intrinsics.areEqual(str, "cobrowse"))) {
                    PushEventProviderImpl.a.a(pushEventData);
                    z = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    private final synchronized Application checkInitialized() {
        Application application;
        try {
            if (!isInitialized) {
                throw new UjetException("UJET has not been initialized. Make sure to initialize UJET SDK in Application.onCreate");
            }
            UjetRequestListenerWrapper ujetRequestListenerWrapper = ujetRequestListener;
            if (ujetRequestListenerWrapper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ujetRequestListener");
                ujetRequestListenerWrapper = null;
            }
            application = (Application) ujetRequestListenerWrapper.a.get();
            if (application == null) {
                throw new UjetException("UJET has not been initialized. Make sure to initialize UJET SDK in Application.onCreate");
            }
        } catch (Throwable th) {
            throw th;
        }
        return application;
    }

    private final void clearUjetScope() {
        CoroutineScopeKt.cancel$default(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())), (CancellationException) null, 1, (Object) null);
    }

    @JvmStatic
    public static final void clearUserData() {
        UjetInternal ujetInternal = INSTANCE;
        SessionManagerUtil.a(ujetInternal.checkInitialized().getApplicationContext());
        ujetInternal.clearUjetScope();
    }

    private final void configureCoBrowse(UjetOption ujetOption) {
        HashMap map = new HashMap();
        String cobrowseLicenseKey = ujetOption.getCobrowseLicenseKey();
        if (cobrowseLicenseKey != null && cobrowseLicenseKey.length() != 0) {
            map.put(ConfigurationParameters.COBROWSE_API_KEY.name(), ujetOption.getCobrowseLicenseKey());
        }
        String cobrowseURL = ujetOption.getCobrowseURL();
        if (cobrowseURL != null && cobrowseURL.length() != 0) {
            map.put(ConfigurationParameters.COBROWSE_CUSTOM_URL.name(), ujetOption.getCobrowseURL());
        }
        ModuleManager.INSTANCE.configure(map);
        if (ujetOption.getCobrowseLicenseKey() != null && !Cobrowse.INSTANCE.isEnabled()) {
            throw new IllegalArgumentException("Cobrowse.io license key was set but the Cobrowse feature could not be loaded. Make sure the 'co.ujet.android:ujet-cobrowse-android' dependency is included");
        }
        if (ujetOption.getCobrowseLicenseKey() == null && Cobrowse.INSTANCE.isEnabled()) {
            Logger.f("Cobrowse library is present but license key not set. Did you forget to call UjetOption.Builder.setCobrowseLicenseKey(..)?", new Object[0]);
        }
    }

    @JvmStatic
    public static final void disconnect(UjetResponseCallback ujetResponseCallback) {
        Context applicationContext = INSTANCE.checkInitialized().getApplicationContext();
        Logger.e("End communication request received", new Object[0]);
        SessionManagerUtil.a = ujetResponseCallback;
        if (getStatus() != UjetStatus.None) {
            Intrinsics.checkNotNullParameter(applicationContext, "context");
            LocalBroadcastManager.getInstance(applicationContext).sendBroadcast(new Intent("co.ujet.broadcast.end_communication"));
        }
    }

    public static final CoBrowseAlertProvider getCobrowseAlertProvider() {
        return cobrowseAlertProvider;
    }

    @JvmStatic
    public static /* synthetic */ void getCobrowseAlertProvider$annotations() {
    }

    @JvmStatic
    public static final UploadRepository getCurrentUploadRepository(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        UjetCommunicationService communicationService = INSTANCE.getCommunicationService();
        if (communicationService != null) {
            UploadRepository uploadRepository = communicationService.d;
            if (uploadRepository == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
                uploadRepository = null;
            }
            if (uploadRepository != null) {
                return uploadRepository;
            }
        }
        return Injection.p(context);
    }

    public static final Activity getLastActivity() {
        WeakReference<Activity> weakReference = lastActivityReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @JvmStatic
    public static /* synthetic */ void getLastActivity$annotations() {
    }

    public static final synchronized UjetStatus getStatus() {
        UjetStatus ujetStatus;
        try {
            Application applicationCheckInitialized = INSTANCE.checkInitialized();
            if (ServiceUtil.a(applicationCheckInitialized, UjetChatService.class)) {
                ujetStatus = UjetStatus.InChat;
            } else if (ServiceUtil.a(applicationCheckInitialized, UjetCallService.class)) {
                ujetStatus = UjetStatus.InVoiceCall;
            } else {
                ujetStatus = ServiceUtil.a(applicationCheckInitialized, UjetInAppIvrCallService.class) ? UjetStatus.InPstnCall : UjetStatus.None;
            }
        } catch (Throwable th) {
            throw th;
        }
        return ujetStatus;
    }

    @JvmStatic
    public static /* synthetic */ void getStatus$annotations() {
    }

    @Deprecated(message = "")
    public static final UjetErrorCallback getUjetErrorCallback() {
        return ujetErrorCallback;
    }

    @JvmStatic
    public static /* synthetic */ void getUjetErrorCallback$annotations() {
    }

    public static final UjetErrorListener getUjetErrorListener() {
        return ujetErrorListener;
    }

    @JvmStatic
    public static /* synthetic */ void getUjetErrorListener$annotations() {
    }

    @JvmStatic
    public static final UjetRequestListener getUjetRequestListener() {
        UjetRequestListenerWrapper ujetRequestListenerWrapper = ujetRequestListener;
        if (ujetRequestListenerWrapper != null) {
            return ujetRequestListenerWrapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ujetRequestListener");
        return null;
    }

    public static final UjetWebFormListener getUjetWebFormListener() {
        return ujetWebFormListener;
    }

    @JvmStatic
    public static /* synthetic */ void getUjetWebFormListener$annotations() {
    }

    @JvmStatic
    public static final boolean hideSDK() {
        Activity activity;
        if (!(INSTANCE.checkInitialized() instanceof UjetRequestListener)) {
            throw new UjetException("Please implement UjetRequestListener in your Application class");
        }
        if (!isAnyUjetActivityRunning()) {
            return false;
        }
        WeakReference<Activity> weakReference = currentUjetActivityReference;
        if (weakReference == null || (activity = weakReference.get()) == null) {
            return true;
        }
        activity.finish();
        return true;
    }

    @JvmStatic
    public static final synchronized boolean init(Application application, UjetOption ujetOption) {
        try {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(ujetOption, "ujetOption");
            if (!(application instanceof UjetRequestListener)) {
                throw new UjetException("Please implement UjetRequestListener in your Application class");
            }
            UjetInternal ujetInternal = INSTANCE;
            ujetInternal.configureCoBrowse(ujetOption);
            ujetRequestListener = new UjetRequestListenerWrapper(application);
            Configuration configurationA = Configuration.Companion.a(application, ujetOption);
            int i = configurationA.e;
            LoggerPrinter loggerPrinter = new LoggerPrinter();
            Logger.b = loggerPrinter;
            Logger.a = i;
            loggerPrinter.a();
            application.getApplicationContext().getSharedPreferences("co.ujet.android.outgoing_call", 0).edit().clear().apply();
            activityList.clear();
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2 = activityLifecycleCallbacks;
            application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks2);
            application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks2);
            Logger.d("Succeed to initialize UJET", new Object[0]);
            if (configurationA.j) {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                if (defaultUncaughtExceptionHandler instanceof UjetUncaughtExceptionHandler) {
                    Logger.a("UncaughtExceptionHandler is already installed");
                } else {
                    Thread.setDefaultUncaughtExceptionHandler(new UjetUncaughtExceptionHandler(application, defaultUncaughtExceptionHandler));
                }
            }
            ujetInternal.initializeAllManagers(application);
            isInitialized = true;
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    private final void initializeAllManagers(Application application) {
        clearUjetScope();
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "application.applicationContext");
        PushManager.a(applicationContext);
        SmartActionsFactory smartActionsFactory = SmartActionsFactory.a;
        Lazy lazy = SmartActionManager.a;
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(smartActionsFactory, "smartActionsFactory");
        SmartActionManager.j = Injection.p(application);
        Intrinsics.checkNotNullParameter(application, "context");
        LocalRepository localRepository = LocalRepository.getInstance(application, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        SmartActionManager.b = localRepository;
        SmartActionManager.c = Injection.a(application);
        SmartActionManager.d = application.getApplicationContext().getSharedPreferences("co.ujet.android.preferences.chat", 0);
        SmartActionManager.i = smartActionsFactory;
        File file = new File(application.getCacheDir(), "smartActionsCache");
        Intrinsics.checkNotNullParameter(file, "<set-?>");
        SmartActionManager.q = file;
        UploadRepository uploadRepository = null;
        if (!file.exists()) {
            File file2 = SmartActionManager.q;
            if (file2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cacheDirectory");
                file2 = null;
            }
            file2.mkdir();
        }
        LocalRepository localRepository2 = SmartActionManager.b;
        if (localRepository2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("localRepository");
            localRepository2 = null;
        }
        ApiManager apiManager = SmartActionManager.c;
        if (apiManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("apiManager");
            apiManager = null;
        }
        UploadRepository uploadRepository2 = SmartActionManager.j;
        if (uploadRepository2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uploadRepository");
        } else {
            uploadRepository = uploadRepository2;
        }
        Intrinsics.checkNotNullParameter(localRepository2, "localRepository");
        Intrinsics.checkNotNullParameter(apiManager, "apiManager");
        Intrinsics.checkNotNullParameter(uploadRepository, "uploadRepository");
        SmartActionResultsDelegate.a = localRepository2;
        SmartActionResultsDelegate.b = apiManager;
        SmartActionResultsDelegate.c = new MediaUploader(apiManager, uploadRepository);
    }

    @JvmStatic
    public static final boolean isAnyCommunicationActivityRunning() {
        return INSTANCE.isAnyActivityRunning(UjetChatActivity.class, UjetCallActivity.class, UjetInAppIvrActivity.class);
    }

    @JvmStatic
    public static final boolean isAnyUjetActivityRunning() {
        return INSTANCE.isAnyActivityRunning(UjetChatActivity.class, UjetCallActivity.class, UjetInAppIvrActivity.class, UjetActivity.class);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    private final synchronized boolean isUjetInitialized() {
        boolean z;
        try {
            if (isInitialized) {
                UjetRequestListenerWrapper ujetRequestListenerWrapper = ujetRequestListener;
                if (ujetRequestListenerWrapper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ujetRequestListener");
                    ujetRequestListenerWrapper = null;
                }
                if (((Application) ujetRequestListenerWrapper.a.get()) != null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    @JvmStatic
    public static final void setCoBrowseAlertProvider(CoBrowseAlertProvider cobrowseAlertProvider2) {
        Intrinsics.checkNotNullParameter(cobrowseAlertProvider2, "cobrowseAlertProvider");
        cobrowseAlertProvider = cobrowseAlertProvider2;
    }

    @JvmStatic
    public static final synchronized void setOptions(UjetOption ujetOption) {
        try {
            Intrinsics.checkNotNullParameter(ujetOption, "ujetOption");
            UjetInternal ujetInternal = INSTANCE;
            Application applicationCheckInitialized = ujetInternal.checkInitialized();
            ujetInternal.configureCoBrowse(ujetOption);
            Configuration configurationA = Configuration.Companion.a(applicationCheckInitialized, ujetOption);
            int i = configurationA.e;
            LoggerPrinter loggerPrinter = new LoggerPrinter();
            Logger.b = loggerPrinter;
            Logger.a = i;
            loggerPrinter.a();
            if (configurationA.j) {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                if (defaultUncaughtExceptionHandler instanceof UjetUncaughtExceptionHandler) {
                    Logger.a("UncaughtExceptionHandler is already installed");
                } else {
                    Thread.setDefaultUncaughtExceptionHandler(new UjetUncaughtExceptionHandler(applicationCheckInitialized, defaultUncaughtExceptionHandler));
                }
            } else {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler2 = Thread.getDefaultUncaughtExceptionHandler();
                if (defaultUncaughtExceptionHandler2 instanceof UjetUncaughtExceptionHandler) {
                    Logger.a("Uninstalling UjetUncaughtExceptionHandler");
                    Thread.setDefaultUncaughtExceptionHandler(((UjetUncaughtExceptionHandler) defaultUncaughtExceptionHandler2).b);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Deprecated(message = "")
    @JvmStatic
    public static final void setUjetErrorCallback(UjetErrorCallback ujetErrorCallback2) {
        Intrinsics.checkNotNullParameter(ujetErrorCallback2, "ujetErrorCallback");
        ujetErrorCallback = ujetErrorCallback2;
    }

    @JvmStatic
    public static final void setUjetErrorListener(UjetErrorListener ujetErrorListener2) {
        Intrinsics.checkNotNullParameter(ujetErrorListener2, "ujetErrorListener");
        ujetErrorListener = ujetErrorListener2;
    }

    @JvmStatic
    public static final void setUjetEventListener(UjetEventListener ujetEventListener2) {
        Intrinsics.checkNotNullParameter(ujetEventListener2, "ujetEventListener");
        ujetEventListener = ujetEventListener2;
    }

    @JvmStatic
    public static final void setUjetWebFormListener(UjetWebFormListener ujetWebFormListener2) {
        Intrinsics.checkNotNullParameter(ujetWebFormListener2, "ujetWebFormListener");
        ujetWebFormListener = ujetWebFormListener2;
    }

    @JvmStatic
    public static final synchronized void start(UjetStartOptions ujetStartOptions) {
        Intrinsics.checkNotNullParameter(ujetStartOptions, "ujetStartOptions");
        Application applicationCheckInitialized = INSTANCE.checkInitialized();
        if (!(applicationCheckInitialized instanceof UjetRequestListener)) {
            Toast.makeText(applicationCheckInitialized, R.string.ujet_error_ujet_sign_payload_listener_not_implemented_android, 1).show();
            return;
        }
        Context applicationContext = applicationCheckInitialized.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "application.applicationContext");
        UjetContext ujetContextM = Injection.m(applicationContext);
        ujetContextM.getClass();
        ujetContextM.c = ujetStartOptions.getMenuKey();
        ujetContextM.b = ujetStartOptions.getIvrPhoneNumber();
        ujetContextM.d = ujetStartOptions.getTicketId();
        ujetContextM.e = ujetStartOptions.getUnsignedCustomData();
        ujetContextM.a(ujetStartOptions.getIsSkipSplash());
        ujetContextM.f = ujetStartOptions.getPreferredChannel();
        int i = UjetActivity.p;
        UjetActivity.Companion.a(applicationCheckInitialized, ujetStartOptions.getIsIvrMode());
    }

    @JvmStatic
    public static final synchronized void startUjetActivity() {
        Application applicationCheckInitialized = INSTANCE.checkInitialized();
        int i = UjetActivity.p;
        UjetActivity.Companion.a((Context) applicationCheckInitialized, false);
    }

    public final UjetCommunicationService getCommunicationService() {
        WeakReference<UjetCommunicationService> weakReference = communicationServiceReference;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final UjetEventListener getUjetEventListener() {
        return ujetEventListener;
    }

    @SafeVarargs
    public final boolean isAnyActivityRunning(Class<? extends Activity>... classes) {
        Intrinsics.checkNotNullParameter(classes, "classes");
        for (Class<? extends Activity> cls : classes) {
            if (activityList.contains(cls)) {
                return true;
            }
        }
        return false;
    }

    public final void setCommunicationService(UjetCommunicationService ujetCommunicationService) {
        communicationServiceReference = ujetCommunicationService == null ? null : new WeakReference<>(ujetCommunicationService);
    }

    @JvmStatic
    public static final synchronized void start(String directAccessKey, UjetCustomData unsignedData, String ivrPhoneNumber, boolean ivrMode, boolean skipSplash) {
        Application applicationCheckInitialized = INSTANCE.checkInitialized();
        if (!(applicationCheckInitialized instanceof UjetRequestListener)) {
            Toast.makeText(applicationCheckInitialized, R.string.ujet_error_ujet_sign_payload_listener_not_implemented_android, 1).show();
            return;
        }
        Context applicationContext = applicationCheckInitialized.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "application.applicationContext");
        UjetContext ujetContextM = Injection.m(applicationContext);
        ujetContextM.b = ivrPhoneNumber;
        ujetContextM.c = directAccessKey;
        ujetContextM.e = unsignedData;
        ujetContextM.a(skipSplash);
        int i = UjetActivity.p;
        UjetActivity.Companion.a(applicationCheckInitialized, ivrMode);
    }
}
