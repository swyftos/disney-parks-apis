package com.disney.wdpro.park.deeplink;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Build;
import com.disney.wdpro.park.a7;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.lang.ref.WeakReference;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r*\u0001\u0013\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001;B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0014\u001a\u00020\u00132\u0014\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001c\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010 \u001a\u00020\u001f*\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u0004\u0018\u00010\u001a*\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0010H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00102\u000e\b\u0002\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100&H\u0002¢\u0006\u0004\b(\u0010)J!\u0010-\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b/\u0010.J3\u00105\u001a\u00020\u00102\f\u00101\u001a\b\u0012\u0004\u0012\u00020+002\u0006\u00103\u001a\u0002022\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00100&H\u0002¢\u0006\u0004\b5\u00106J!\u00107\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b7\u0010.J^\u0010;\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+2#\u0010\u0011\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b8\u0012\b\b9\u0012\u0004\b\b(:\u0012\u0004\u0012\u00020\u00100\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00100&H\u0016¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010?R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010@R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010AR\u0016\u0010B\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/disney/wdpro/park/deeplink/f;", "Lcom/disney/wdpro/park/deeplink/v;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/park/adobe/s;", "mobileAdobeIdentity", "Lcom/disney/wdpro/park/settings/u;", "parkLibSecretConfig", "Lcom/disney/wdpro/park/util/t;", "performanceTrackingUtil", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/park/adobe/s;Lcom/disney/wdpro/park/settings/u;Lcom/disney/wdpro/park/util/t;Landroid/content/Context;)V", "Lkotlin/Function1;", "Landroid/net/Uri;", "", "onComplete", "onGetWebOnlyUri", "com/disney/wdpro/park/deeplink/f$b", "n", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/disney/wdpro/park/deeplink/f$b;", "Lorg/json/JSONObject;", "referringParams", "Lhl0/g;", "error", "", "eventName", "p", "(Lorg/json/JSONObject;Lhl0/g;Ljava/lang/String;)V", "key", "", "q", "(Lorg/json/JSONObject;Ljava/lang/String;)Z", "o", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;", "i", "()V", "Lkotlin/Function0;", "func", "j", "(Lkotlin/jvm/functions/Function0;)V", "defaultDeepLink", "Landroid/app/Activity;", "activity", "t", "(Landroid/net/Uri;Landroid/app/Activity;)Z", "s", "Ljava/lang/ref/WeakReference;", "currentActivity", "Lhl0/c$d;", "listener", "onFinished", "r", "(Ljava/lang/ref/WeakReference;Lhl0/c$d;Lkotlin/jvm/functions/Function0;)V", "b", "Lkotlin/ParameterName;", "name", "deepLink", "a", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/park/adobe/s;", "Lcom/disney/wdpro/park/settings/u;", "Lcom/disney/wdpro/park/util/t;", "Landroid/content/Context;", "branchSessionInitialized", "Z", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBranchIoDeepLinkProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BranchIoDeepLinkProcessor.kt\ncom/disney/wdpro/park/deeplink/BranchIoDeepLinkProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
public final class f implements v {

    @NotNull
    private static final String ADOBE_ID_KEY = "$marketing_cloud_visitor_id";

    @NotNull
    private static final String ANDROID_DEEPLINK_PATH_KEY = "$android_deeplink_path";

    @NotNull
    private static final String BRANCH_DEEPLINK_PATH_KEY = "$deeplink_path";

    @NotNull
    private static final String BRANCH_REFERRING_LINK_KEY = "~referring_link";

    @NotNull
    private static final String CANONICAL_URL_KEY = "$canonical_url";

    @NotNull
    private static final String CUSTOM_EVENT_NAME_1 = "branchServiceError";

    @NotNull
    private static final String CUSTOM_EVENT_NAME_2 = "noParamsError";

    @NotNull
    private static final String CUSTOM_EVENT_NAME_3 = "noDeeplinkInResponseError";

    @NotNull
    private static final String CUSTOM_EVENT_TYPE = "BranchDeeplinkError";

    @NotNull
    private static final String FALLBACK_URL_KEY = "$fallback_url";

    @NotNull
    private static final String IS_FIRST_LAUNCH_KEY = "is_first_launch";

    @NotNull
    private static final String KEY_BATTERY_LEVEL = "batteryLevel";

    @NotNull
    private static final String KEY_BATTERY_STATUS = "batteryState";

    @NotNull
    private static final String KEY_CEL_SPEED = "avgCellKbps";

    @NotNull
    private static final String KEY_DEEPLINK = "deeplink";

    @NotNull
    private static final String KEY_ERROR_MESSAGE = "errorMessage";

    @NotNull
    private static final String KEY_LOW_POWER = "lowPowerModeEnabled";

    @NotNull
    private static final String KEY_NETWORK = "networkType";

    @NotNull
    private static final String KEY_OS = "osVersion";

    @NotNull
    private static final String KEY_PARAMS = "params";

    @NotNull
    private static final String KEY_WIFI_SPEED = "avgWifiKbps";

    @NotNull
    private static final String WEB_ONLY_KEY = "web_only";
    private boolean branchSessionInitialized;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.park.adobe.s mobileAdobeIdentity;

    @NotNull
    private final com.disney.wdpro.park.settings.u parkLibSecretConfig;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.t performanceTrackingUtil;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/park/deeplink/f$b", "Lhl0/c$d;", "Lorg/json/JSONObject;", "referringParams", "Lhl0/g;", "error", "", "a", "(Lorg/json/JSONObject;Lhl0/g;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Instrumented
    public static final class b implements hl0.c.d {
        final /* synthetic */ Function1<Uri, Unit> $onComplete;
        final /* synthetic */ Function1<Uri, Unit> $onGetWebOnlyUri;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Uri, Unit> function1, Function1<? super Uri, Unit> function2) {
            this.$onComplete = function1;
            this.$onGetWebOnlyUri = function2;
        }

        public void a(JSONObject referringParams, hl0.g error) {
            Uri uri;
            Uri.Builder builderBuildUpon;
            Objects.toString(referringParams);
            Uri uriBuild = null;
            if (error != null) {
                f.this.p(referringParams, error, f.CUSTOM_EVENT_NAME_1);
                this.$onComplete.invoke((Object) null);
                return;
            }
            if (referringParams != null) {
                String string = JSONObjectInstrumentation.toString(referringParams);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (!StringsKt.isBlank(string)) {
                    if (referringParams.has(f.WEB_ONLY_KEY) && referringParams.getBoolean(f.WEB_ONLY_KEY)) {
                        String strO = f.this.o(referringParams, f.CANONICAL_URL_KEY);
                        if (strO != null && strO.length() != 0) {
                            Function1<Uri, Unit> function1 = this.$onGetWebOnlyUri;
                            Uri uri2 = Uri.parse(strO);
                            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                            function1.invoke(uri2);
                            return;
                        }
                        String strO2 = f.this.o(referringParams, f.FALLBACK_URL_KEY);
                        if (strO2 != null && strO2.length() != 0) {
                            Function1<Uri, Unit> function2 = this.$onGetWebOnlyUri;
                            Uri uri3 = Uri.parse(strO2);
                            Intrinsics.checkNotNullExpressionValue(uri3, "parse(...)");
                            function2.invoke(uri3);
                            return;
                        }
                    } else if (!f.this.q(referringParams, f.BRANCH_REFERRING_LINK_KEY) || (!f.this.q(referringParams, f.BRANCH_DEEPLINK_PATH_KEY) && !f.this.q(referringParams, f.ANDROID_DEEPLINK_PATH_KEY))) {
                        f.this.p(referringParams, null, f.CUSTOM_EVENT_NAME_3);
                        this.$onComplete.invoke((Object) null);
                        return;
                    }
                    if (f.this.q(referringParams, f.BRANCH_DEEPLINK_PATH_KEY)) {
                        uri = Uri.parse(referringParams.getString(f.BRANCH_DEEPLINK_PATH_KEY));
                    } else {
                        uri = f.this.q(referringParams, f.ANDROID_DEEPLINK_PATH_KEY) ? Uri.parse(referringParams.getString(f.ANDROID_DEEPLINK_PATH_KEY)) : null;
                    }
                    Uri uri4 = Uri.parse(referringParams.getString(f.BRANCH_REFERRING_LINK_KEY));
                    if (uri != null && (builderBuildUpon = uri.buildUpon()) != null) {
                        Intrinsics.checkNotNull(uri4);
                        Uri.Builder builderA = com.disney.wdpro.dash.couchbase.z.a(builderBuildUpon, uri4);
                        if (builderA != null) {
                            uriBuild = builderA.build();
                        }
                    }
                    Objects.toString(uriBuild);
                    this.$onComplete.invoke(uriBuild);
                    return;
                }
            }
            f.this.p(null, null, f.CUSTOM_EVENT_NAME_2);
            this.$onComplete.invoke((Object) null);
        }
    }

    @Inject
    public f(@NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.park.adobe.s sVar, @NotNull com.disney.wdpro.park.settings.u uVar, @NotNull com.disney.wdpro.dash.couchbase.t tVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(sVar, "mobileAdobeIdentity");
        Intrinsics.checkNotNullParameter(uVar, "parkLibSecretConfig");
        Intrinsics.checkNotNullParameter(tVar, "performanceTrackingUtil");
        Intrinsics.checkNotNullParameter(context, "context");
        this.crashHelper = oVar;
        this.mobileAdobeIdentity = sVar;
        this.parkLibSecretConfig = uVar;
        this.performanceTrackingUtil = tVar;
        this.context = context;
    }

    private final void i() {
        hl0.c.y(true);
        k(this, null, 1, null);
    }

    private final void j(final Function0<Unit> func) {
        this.mobileAdobeIdentity.c(new Function1() { // from class: com.disney.wdpro.park.deeplink.e
            public final Object invoke(Object obj) {
                return f.m(func, (String) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void k(f fVar, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.park.deeplink.c
                public final Object invoke() {
                    return f.l();
                }
            };
        }
        fVar.j(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function0 function0, String str) {
        if (str != null) {
            hl0.c.P().E0(ADOBE_ID_KEY, str);
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    private final b n(Function1<? super Uri, Unit> onComplete, Function1<? super Uri, Unit> onGetWebOnlyUri) {
        return new b(onComplete, onGetWebOnlyUri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String o(JSONObject jSONObject, String str) {
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(JSONObject referringParams, hl0.g error, String eventName) {
        String strO = referringParams != null ? o(referringParams, BRANCH_DEEPLINK_PATH_KEY) : null;
        if (strO == null) {
            strO = referringParams != null ? o(referringParams, ANDROID_DEEPLINK_PATH_KEY) : null;
        }
        int iHashCode = eventName.hashCode();
        String str = "";
        if (iHashCode != -1699671135) {
            if (iHashCode != -1680073963) {
                if (iHashCode == -1137734053 && eventName.equals(CUSTOM_EVENT_NAME_3)) {
                    str = "No usable deeplink found in branch parameters dictionary";
                }
            } else if (eventName.equals(CUSTOM_EVENT_NAME_1)) {
                String strA = error != null ? error.a() : null;
                if (strA != null) {
                    str = strA;
                }
            }
        } else if (eventName.equals(CUSTOM_EVENT_NAME_2)) {
            str = "There are no parameters in the branch response";
        }
        Objects.toString(referringParams);
        if (error != null) {
            this.crashHelper.recordHandledException(new IllegalStateException(str));
        }
        Pair pair = new Pair(KEY_ERROR_MESSAGE, str);
        if (strO == null) {
            strO = "None, see params";
        }
        Pair pair2 = new Pair(KEY_DEEPLINK, strO);
        Pair pair3 = new Pair(KEY_PARAMS, String.valueOf(referringParams));
        Pair pair4 = new Pair(KEY_OS, Integer.valueOf(Build.VERSION.SDK_INT));
        com.disney.wdpro.dash.couchbase.t tVar = this.performanceTrackingUtil;
        Context context = this.context;
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        Pair pair5 = new Pair(KEY_NETWORK, tVar.l(context, (ConnectivityManager) systemService));
        Object lastKnownBatteryLevelPercentage = this.performanceTrackingUtil.getLastKnownBatteryLevelPercentage();
        if (lastKnownBatteryLevelPercentage == null) {
            lastKnownBatteryLevelPercentage = "Unknown";
        }
        Pair pair6 = new Pair(KEY_BATTERY_LEVEL, lastKnownBatteryLevelPercentage);
        Pair pair7 = new Pair(KEY_LOW_POWER, Boolean.valueOf(this.performanceTrackingUtil.k(this.context)));
        String lastKnownBatteryStatus = this.performanceTrackingUtil.getLastKnownBatteryStatus();
        this.crashHelper.recordCustomEvent(CUSTOM_EVENT_TYPE, eventName, MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair(KEY_BATTERY_STATUS, lastKnownBatteryStatus != null ? lastKnownBatteryStatus : "Unknown"), new Pair(KEY_WIFI_SPEED, this.performanceTrackingUtil.n().get(KEY_WIFI_SPEED)), new Pair(KEY_CEL_SPEED, this.performanceTrackingUtil.n().get(KEY_CEL_SPEED))}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q(JSONObject jSONObject, String str) {
        return jSONObject.has(str) && com.disney.wdpro.dash.couchbase.z.c(jSONObject.getString(str));
    }

    private final void r(WeakReference<Activity> currentActivity, hl0.c.d listener, Function0<Unit> onFinished) {
        Activity activity = currentActivity.get();
        if (activity != null) {
            hl0.c.P().s0();
            Intent intent = activity.getIntent();
            if (intent != null) {
                intent.putExtra(hl0.s.BranchLinkUsed.getKey(), false);
            }
            hl0.c.f fVarD = hl0.c.t0(activity).d(listener);
            Intent intent2 = activity.getIntent();
            fVarD.e(intent2 != null ? intent2.getData() : null).b();
            onFinished.invoke();
        }
    }

    private final boolean s(Uri defaultDeepLink, Activity activity) {
        return com.disney.wdpro.commons.utils.x.c(activity, IS_FIRST_LAUNCH_KEY, true) && defaultDeepLink == null;
    }

    private final boolean t(Uri defaultDeepLink, Activity activity) {
        boolean zS = s(defaultDeepLink, activity);
        String string = activity.getString(a7.deeplink_branch_host);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = activity.getString(a7.deeplink_branch_host_test);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = activity.getString(a7.qr_deeplink_branch_host);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = activity.getString(a7.qr_deeplink_branch_host_test);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        if (zS) {
            return true;
        }
        if (Intrinsics.areEqual(defaultDeepLink != null ? defaultDeepLink.getHost() : null, string)) {
            return true;
        }
        if (this.parkLibSecretConfig.getBranchIoTestEnabled()) {
            if (Intrinsics.areEqual(defaultDeepLink != null ? defaultDeepLink.getHost() : null, string2)) {
                return true;
            }
        }
        if (Intrinsics.areEqual(defaultDeepLink != null ? defaultDeepLink.getHost() : null, string3)) {
            return true;
        }
        if (this.parkLibSecretConfig.getBranchIoTestEnabled()) {
            return Intrinsics.areEqual(defaultDeepLink != null ? defaultDeepLink.getHost() : null, string4);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(boolean z, f fVar, WeakReference weakReference, Function1 function1, Function1 function2, Function0 function0, Uri uri) {
        Activity activity;
        if (z) {
            fVar.r(weakReference, fVar.n(function1, function2), function0);
        } else {
            if (!fVar.branchSessionInitialized && (activity = (Activity) weakReference.get()) != null) {
                hl0.c.t0(activity).b();
            }
            function1.invoke(uri);
        }
        fVar.branchSessionInitialized = true;
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.park.deeplink.v
    public void a(@NotNull Activity activity, @NotNull final Function1<? super Uri, Unit> onComplete, @NotNull final Function1<? super Uri, Unit> onGetWebOnlyUri, @NotNull final Function0<Unit> onFinished) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onGetWebOnlyUri, "onGetWebOnlyUri");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        final Uri data = activity.getIntent().getData();
        Objects.toString(data);
        final boolean zT = t(data, activity);
        com.disney.wdpro.commons.utils.x.n(activity, IS_FIRST_LAUNCH_KEY, false);
        if (this.branchSessionInitialized && !zT) {
            onComplete.invoke(data);
        } else {
            final WeakReference weakReference = new WeakReference(activity);
            j(new Function0() { // from class: com.disney.wdpro.park.deeplink.d
                public final Object invoke() {
                    return f.u(zT, this, weakReference, onComplete, onGetWebOnlyUri, onFinished, data);
                }
            });
        }
    }

    @Override // com.disney.wdpro.park.deeplink.v
    public boolean b(@Nullable Uri defaultDeepLink, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        i();
        return t(defaultDeepLink, activity);
    }
}
