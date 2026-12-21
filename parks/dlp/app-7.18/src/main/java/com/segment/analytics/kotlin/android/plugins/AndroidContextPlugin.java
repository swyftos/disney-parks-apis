package com.segment.analytics.kotlin.android.plugins;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.util.DisplayMetrics;
import com.segment.analytics.kotlin.core.Analytics;
import com.segment.analytics.kotlin.core.BaseEvent;
import com.segment.analytics.kotlin.core.EventsKt;
import com.segment.analytics.kotlin.core.Settings;
import com.segment.analytics.kotlin.core.Storage;
import com.segment.analytics.kotlin.core.platform.Plugin;
import com.segment.analytics.kotlin.core.utilities.JsonUtils;
import com.tagcommander.lib.p000serverside.schemas.TCEventPropertiesNames;
import com.urbanairship.AirshipConfigOptions;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0003J\u0010\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001d\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001cH\u0000¢\u0006\u0002\b J\u0010\u0010!\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\"\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/segment/analytics/kotlin/android/plugins/AndroidContextPlugin;", "Lcom/segment/analytics/kotlin/core/platform/Plugin;", "()V", AirshipConfigOptions.FEATURE_ANALYTICS, "Lcom/segment/analytics/kotlin/core/Analytics;", "getAnalytics", "()Lcom/segment/analytics/kotlin/core/Analytics;", "setAnalytics", "(Lcom/segment/analytics/kotlin/core/Analytics;)V", "app", "Lkotlinx/serialization/json/JsonObject;", TCEventPropertiesNames.TCE_CONTEXT, "Landroid/content/Context;", "device", "os", "screen", "storage", "Lcom/segment/analytics/kotlin/core/Storage;", "type", "Lcom/segment/analytics/kotlin/core/platform/Plugin$Type;", "getType", "()Lcom/segment/analytics/kotlin/core/platform/Plugin$Type;", "applyContextData", "", "event", "Lcom/segment/analytics/kotlin/core/BaseEvent;", "execute", "getDeviceId", "", "collectDeviceId", "", "fallbackDeviceId", "getDeviceId$android_release", "loadDeviceId", "setup", "Companion", "android_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidContextPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidContextPlugin.kt\ncom/segment/analytics/kotlin/android/plugins/AndroidContextPlugin\n+ 2 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 3 AndroidContextPlugin.kt\ncom/segment/analytics/kotlin/android/plugins/AndroidContextPluginKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,312:1\n28#2,4:313\n28#2,4:317\n28#2,4:321\n28#2,4:325\n28#2,3:329\n28#2,3:332\n31#2:338\n31#2:339\n270#3:335\n13579#4,2:336\n*S KotlinDebug\n*F\n+ 1 AndroidContextPlugin.kt\ncom/segment/analytics/kotlin/android/plugins/AndroidContextPlugin\n*L\n92#1:313,4\n97#1:317,4\n108#1:321,4\n130#1:325,4\n188#1:329,3\n207#1:332,3\n207#1:338\n188#1:339\n210#1:335\n215#1:336,2\n*E\n"})
public final class AndroidContextPlugin implements Plugin {

    @NotNull
    public static final String APP_BUILD_KEY = "build";

    @NotNull
    public static final String APP_KEY = "app";

    @NotNull
    public static final String APP_NAMESPACE_KEY = "namespace";

    @NotNull
    public static final String APP_NAME_KEY = "name";

    @NotNull
    public static final String APP_VERSION_KEY = "version";

    @NotNull
    public static final String DEVICE_ID_KEY = "id";

    @NotNull
    public static final String DEVICE_KEY = "device";

    @NotNull
    public static final String DEVICE_MANUFACTURER_KEY = "manufacturer";

    @NotNull
    public static final String DEVICE_MODEL_KEY = "model";

    @NotNull
    public static final String DEVICE_NAME_KEY = "name";

    @NotNull
    public static final String DEVICE_TYPE_KEY = "type";

    @NotNull
    public static final String LOCALE_KEY = "locale";

    @NotNull
    public static final String NETWORK_BLUETOOTH_KEY = "bluetooth";

    @NotNull
    public static final String NETWORK_CELLULAR_KEY = "cellular";

    @NotNull
    public static final String NETWORK_KEY = "network";

    @NotNull
    public static final String NETWORK_WIFI_KEY = "wifi";

    @NotNull
    public static final String OS_KEY = "os";

    @NotNull
    public static final String OS_NAME_KEY = "name";

    @NotNull
    public static final String OS_VERSION_KEY = "version";

    @NotNull
    public static final String SCREEN_DENSITY_KEY = "density";

    @NotNull
    public static final String SCREEN_HEIGHT_KEY = "height";

    @NotNull
    public static final String SCREEN_KEY = "screen";

    @NotNull
    public static final String SCREEN_WIDTH_KEY = "width";

    @NotNull
    public static final String TIMEZONE_KEY = "timezone";

    @NotNull
    public static final String USER_AGENT_KEY = "userAgent";
    public Analytics analytics;
    private JsonObject app;
    private Context context;
    private JsonObject device;
    private JsonObject os;
    private JsonObject screen;
    private Storage storage;
    private final Plugin.Type type = Plugin.Type.Before;

    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3  */
    private final void applyContextData(BaseEvent event) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonUtils.putAll(jsonObjectBuilder, event.getContext());
        JsonElement jsonElement = this.app;
        Context context = null;
        if (jsonElement == null) {
            Intrinsics.throwUninitializedPropertyAccessException("app");
            jsonElement = null;
        }
        jsonObjectBuilder.put("app", jsonElement);
        JsonElement jsonElement2 = this.device;
        if (jsonElement2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("device");
            jsonElement2 = null;
        }
        jsonObjectBuilder.put("device", jsonElement2);
        JsonElement jsonElement3 = this.os;
        if (jsonElement3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("os");
            jsonElement3 = null;
        }
        jsonObjectBuilder.put("os", jsonElement3);
        JsonElement jsonElement4 = this.screen;
        if (jsonElement4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screen");
            jsonElement4 = null;
        }
        jsonObjectBuilder.put("screen", jsonElement4);
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        Context context2 = this.context;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TCEventPropertiesNames.TCE_CONTEXT);
            context2 = null;
        }
        if (AndroidContextPluginKt.hasPermission(context2, "android.permission.ACCESS_NETWORK_STATE")) {
            Context context3 = this.context;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(TCEventPropertiesNames.TCE_CONTEXT);
            } else {
                context = context3;
            }
            Object systemService = context.getSystemService("connectivity");
            if (systemService != null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                Network[] allNetworks = connectivityManager.getAllNetworks();
                Intrinsics.checkNotNullExpressionValue(allNetworks, "connectivityManager.allNetworks");
                boolean z = false;
                boolean z2 = false;
                boolean z3 = false;
                for (Network network : allNetworks) {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
                    if (z) {
                        z = true;
                    } else if (networkCapabilities != null ? networkCapabilities.hasTransport(1) : false) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z3) {
                        z3 = true;
                    } else if (networkCapabilities != null ? networkCapabilities.hasTransport(0) : false) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z2) {
                        z2 = true;
                    } else if (networkCapabilities != null ? networkCapabilities.hasTransport(2) : false) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                JsonElementBuildersKt.put(jsonObjectBuilder2, NETWORK_WIFI_KEY, Boolean.valueOf(z));
                JsonElementBuildersKt.put(jsonObjectBuilder2, NETWORK_BLUETOOTH_KEY, Boolean.valueOf(z2));
                JsonElementBuildersKt.put(jsonObjectBuilder2, NETWORK_CELLULAR_KEY, Boolean.valueOf(z3));
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
            }
        }
        jsonObjectBuilder.put("network", jsonObjectBuilder2.build());
        JsonElementBuildersKt.put(jsonObjectBuilder, LOCALE_KEY, Locale.getDefault().getLanguage() + '-' + Locale.getDefault().getCountry());
        JsonUtils.putUndefinedIfNull(jsonObjectBuilder, USER_AGENT_KEY, System.getProperty("http.agent"));
        JsonUtils.putUndefinedIfNull(jsonObjectBuilder, "timezone", TimeZone.getDefault().getID());
        event.setContext(jsonObjectBuilder.build());
    }

    @Override // com.segment.analytics.kotlin.core.platform.Plugin
    public void update(@NotNull Settings settings, @NotNull Plugin.UpdateType updateType) {
        Plugin.DefaultImpls.update(this, settings, updateType);
    }

    @Override // com.segment.analytics.kotlin.core.platform.Plugin
    @NotNull
    public Plugin.Type getType() {
        return this.type;
    }

    @Override // com.segment.analytics.kotlin.core.platform.Plugin
    @NotNull
    public Analytics getAnalytics() {
        Analytics analytics = this.analytics;
        if (analytics != null) {
            return analytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException(AirshipConfigOptions.FEATURE_ANALYTICS);
        return null;
    }

    @Override // com.segment.analytics.kotlin.core.platform.Plugin
    public void setAnalytics(@NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "<set-?>");
        this.analytics = analytics;
    }

    @Override // com.segment.analytics.kotlin.core.platform.Plugin
    public void setup(@NotNull Analytics analytics) {
        JsonObject emptyJsonObject;
        Intrinsics.checkNotNullParameter(analytics, AirshipConfigOptions.FEATURE_ANALYTICS);
        Plugin.DefaultImpls.setup(this, analytics);
        Object application = analytics.getConfiguration().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type android.content.Context");
        this.context = (Context) application;
        this.storage = analytics.getStorage();
        boolean collectDeviceId = analytics.getConfiguration().getCollectDeviceId();
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder, "name", "Android");
        JsonElementBuildersKt.put(jsonObjectBuilder, "version", Build.VERSION.RELEASE);
        this.os = jsonObjectBuilder.build();
        JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
        Context context = this.context;
        Storage storage = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TCEventPropertiesNames.TCE_CONTEXT);
            context = null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        JsonElementBuildersKt.put(jsonObjectBuilder2, "density", Float.valueOf(displayMetrics.density));
        JsonElementBuildersKt.put(jsonObjectBuilder2, "height", Integer.valueOf(displayMetrics.heightPixels));
        JsonElementBuildersKt.put(jsonObjectBuilder2, "width", Integer.valueOf(displayMetrics.widthPixels));
        this.screen = jsonObjectBuilder2.build();
        try {
            Context context2 = this.context;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(TCEventPropertiesNames.TCE_CONTEXT);
                context2 = null;
            }
            PackageManager packageManager = context2.getPackageManager();
            Context context3 = this.context;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(TCEventPropertiesNames.TCE_CONTEXT);
                context3 = null;
            }
            PackageInfo packageInfo = packageManager.getPackageInfo(context3.getPackageName(), 0);
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            JsonUtils.putUndefinedIfNull(jsonObjectBuilder3, "name", packageInfo.applicationInfo.loadLabel(packageManager));
            JsonUtils.putUndefinedIfNull(jsonObjectBuilder3, "version", packageInfo.versionName);
            JsonUtils.putUndefinedIfNull(jsonObjectBuilder3, "namespace", packageInfo.packageName);
            JsonElementBuildersKt.put(jsonObjectBuilder3, "build", String.valueOf(packageInfo.getLongVersionCode()));
            emptyJsonObject = jsonObjectBuilder3.build();
        } catch (PackageManager.NameNotFoundException unused) {
            emptyJsonObject = EventsKt.getEmptyJsonObject();
        }
        this.app = emptyJsonObject;
        Storage storage2 = this.storage;
        if (storage2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storage");
        } else {
            storage = storage2;
        }
        String str = storage.read(Storage.Constants.DeviceId);
        if (str == null) {
            str = "";
        }
        JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
        JsonElementBuildersKt.put(jsonObjectBuilder4, "id", str);
        JsonElementBuildersKt.put(jsonObjectBuilder4, "manufacturer", Build.MANUFACTURER);
        JsonElementBuildersKt.put(jsonObjectBuilder4, "model", Build.MODEL);
        JsonElementBuildersKt.put(jsonObjectBuilder4, "name", Build.DEVICE);
        JsonElementBuildersKt.put(jsonObjectBuilder4, "type", "android");
        this.device = jsonObjectBuilder4.build();
        if (str.length() == 0) {
            loadDeviceId(collectDeviceId);
        }
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.android.plugins.AndroidContextPlugin$loadDeviceId$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $collectDeviceId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$collectDeviceId = z;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return AndroidContextPlugin.this.new AnonymousClass1(this.$collectDeviceId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            final Ref.ObjectRef objectRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                objectRef = new Ref.ObjectRef();
                objectRef.element = string;
                C00231 c00231 = new C00231(objectRef, BuildersKt.async$default(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)), (CoroutineContext) null, (CoroutineStart) null, new AndroidContextPlugin$loadDeviceId$1$task$1(AndroidContextPlugin.this, this.$collectDeviceId, string, null), 3, (Object) null), null);
                this.L$0 = objectRef;
                this.label = 1;
                if (TimeoutKt.withTimeoutOrNull(2000L, c00231, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            AndroidContextPlugin androidContextPlugin = AndroidContextPlugin.this;
            JsonObject jsonObject = androidContextPlugin.device;
            if (jsonObject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("device");
                jsonObject = null;
            }
            androidContextPlugin.device = JsonUtils.updateJsonObject(jsonObject, new Function1() { // from class: com.segment.analytics.kotlin.android.plugins.AndroidContextPlugin.loadDeviceId.1.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((Map) obj2);
                    return Unit.INSTANCE;
                }

                public final void invoke(Map map) {
                    Intrinsics.checkNotNullParameter(map, "it");
                    JsonUtils.set((Map<String, JsonElement>) map, "id", (String) objectRef.element);
                }
            });
            Storage storage = AndroidContextPlugin.this.storage;
            if (storage == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storage");
                storage = null;
            }
            Storage.Constants constants = Storage.Constants.DeviceId;
            String str = (String) objectRef.element;
            this.L$0 = null;
            this.label = 2;
            if (storage.write(constants, str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.segment.analytics.kotlin.android.plugins.AndroidContextPlugin$loadDeviceId$1$1, reason: invalid class name and collision with other inner class name */
        static final class C00231 extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref.ObjectRef $deviceId;
            final /* synthetic */ Deferred $task;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00231(Ref.ObjectRef objectRef, Deferred deferred, Continuation continuation) {
                super(2, continuation);
                this.$deviceId = objectRef;
                this.$task = deferred;
            }

            public final Continuation create(Object obj, Continuation continuation) {
                return new C00231(this.$deviceId, this.$task, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Ref.ObjectRef objectRef;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Ref.ObjectRef objectRef2 = this.$deviceId;
                    Deferred deferred = this.$task;
                    this.L$0 = objectRef2;
                    this.label = 1;
                    Object objAwait = deferred.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objAwait;
                    objectRef = objectRef2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                objectRef.element = obj;
                return Unit.INSTANCE;
            }
        }
    }

    private final void loadDeviceId(boolean collectDeviceId) {
        BuildersKt.launch$default(getAnalytics().getAnalyticsScope(), getAnalytics().getAnalyticsDispatcher(), (CoroutineStart) null, new AnonymousClass1(collectDeviceId, null), 2, (Object) null);
    }

    @NotNull
    public final String getDeviceId$android_release(boolean collectDeviceId, @NotNull String fallbackDeviceId) throws Throwable {
        Intrinsics.checkNotNullParameter(fallbackDeviceId, "fallbackDeviceId");
        if (!collectDeviceId) {
            Storage storage = this.storage;
            if (storage == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storage");
                storage = null;
            }
            String str = storage.read(Storage.Constants.AnonymousId);
            return str == null ? fallbackDeviceId : str;
        }
        String uniqueID = AndroidContextPluginKt.getUniqueID();
        return (uniqueID == null || uniqueID.length() == 0) ? fallbackDeviceId : uniqueID;
    }

    @Override // com.segment.analytics.kotlin.core.platform.Plugin
    @NotNull
    public BaseEvent execute(@NotNull BaseEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        applyContextData(event);
        return event;
    }
}
