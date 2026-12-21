package com.go.disney.disneycruise.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTEventListener;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReason;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OneTrustHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u0083\u00012\u00020\u0001:\u0004\u0084\u0001\u0083\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ!\u0010#\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0013H\u0002¢\u0006\u0004\b,\u0010\u0015J#\u0010.\u001a\u00020\u00132\b\u0010-\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0013H\u0002¢\u0006\u0004\b0\u0010\u0015J\u001f\u00105\u001a\u0002032\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J!\u00107\u001a\u00020\u00132\b\u0010-\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b7\u00108J\u0019\u0010:\u001a\u00020\u00132\b\u00109\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b?\u0010\u0012J\u0017\u0010B\u001a\u00020\u00132\b\u0010A\u001a\u0004\u0018\u00010@¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020!¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020!¢\u0006\u0004\bF\u0010EJ/\u0010G\u001a\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00102\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\b\b\u0002\u0010\"\u001a\u00020!H\u0007¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\u00132\b\u0010I\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\bJ\u0010;J\r\u0010K\u001a\u00020\u0013¢\u0006\u0004\bK\u0010\u0015J\u0015\u0010N\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bN\u0010OJ\u000f\u0010Q\u001a\u00020\u0013H\u0001¢\u0006\u0004\bP\u0010\u0015J#\u0010S\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020\u0013¢\u0006\u0004\bU\u0010\u0015J\r\u0010V\u001a\u00020!¢\u0006\u0004\bV\u0010EJ\u0017\u0010X\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0010H\u0001¢\u0006\u0004\bW\u0010;J\u000f\u0010Z\u001a\u00020\u0013H\u0001¢\u0006\u0004\bY\u0010\u0015J\r\u0010[\u001a\u00020!¢\u0006\u0004\b[\u0010EJ\u000f\u0010\\\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\\\u0010\u0012J\u0015\u0010^\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\u0010¢\u0006\u0004\b^\u0010;J\u0017\u0010`\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0010H\u0001¢\u0006\u0004\b_\u0010;J\u0019\u0010d\u001a\u0004\u0018\u00010\u00102\u0006\u0010a\u001a\u00020\u0010H\u0001¢\u0006\u0004\bb\u0010cJ\r\u0010e\u001a\u00020\u0013¢\u0006\u0004\be\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010gR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010hR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010iR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010jR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010kR\u0016\u0010m\u001a\u00020l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010oR\u0016\u0010p\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010s\u001a\u00020r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR*\u0010v\u001a\u00020!2\u0006\u0010u\u001a\u00020!8\u0000@BX\u0081\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u0012\u0004\by\u0010\u0015\u001a\u0004\bx\u0010ER*\u0010z\u001a\u00020!2\u0006\u0010u\u001a\u00020!8\u0000@BX\u0081\u000e¢\u0006\u0012\n\u0004\bz\u0010w\u0012\u0004\b|\u0010\u0015\u001a\u0004\b{\u0010ER\u001e\u0010~\u001a\n\u0012\u0004\u0012\u00020L\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0080\u0001\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010wR\u001b\u0010\u0081\u0001\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/go/disney/disneycruise/util/OneTrustHelper;", "", "Landroid/content/Context;", "context", "Lcom/go/disney/disneycruise/util/OneTrustListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "otPublishersHeadlessSDK", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "parkAppConfiguration", "Lcom/go/disney/disneycruise/util/DebugProxyInstaller;", "debugProxyInstaller", "Lcom/go/disney/disneycruise/util/OneTrustProfileSyncDelegateHolder;", "profileSyncDelegateHolder", "<init>", "(Landroid/content/Context;Lcom/go/disney/disneycruise/util/OneTrustListener;Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/util/DebugProxyInstaller;Lcom/go/disney/disneycruise/util/OneTrustProfileSyncDelegateHolder;)V", "", "getDomainId", "()Ljava/lang/String;", "", "setInProgress", "()V", "Lcom/onetrust/otpublishers/headless/Public/Response/OTResponse;", "otSuccessResponse", "", "myInitCounter", "countryCode", "onStartSdkDefaultSuccess", "(Lcom/onetrust/otpublishers/headless/Public/Response/OTResponse;ILjava/lang/String;)V", "otErrorResponse", "onStartSdkDefaultFailure", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTSdkParams;", "otSdkParams", "", "shouldAlwaysSync", "startSdkEWCSVersion", "(Lcom/onetrust/otpublishers/headless/Public/DataModel/OTSdkParams;Z)V", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "getOtConfiguration", "()Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/go/disney/disneycruise/util/ConsentTokenData;", "consentTokenData", "getSdkParamsEWCSVersion", "(Lcom/go/disney/disneycruise/util/ConsentTokenData;)Lcom/onetrust/otpublishers/headless/Public/DataModel/OTSdkParams;", "fetchPreferenceCenterData", "otData", "fetchPreferenceCenterDataEwcs", "(Ljava/lang/String;Z)V", "showDeferredBannerIfPending", "Lorg/json/JSONArray;", "purposes", "Lorg/json/JSONObject;", "pendingChanges", "getSnapshot", "(Lorg/json/JSONArray;Lorg/json/JSONObject;)Lorg/json/JSONObject;", "onSdkReady", "(Ljava/lang/String;Ljava/lang/String;)V", "errorMessage", "onSdkFailed", "(Ljava/lang/String;)V", "Lcom/onetrust/otpublishers/headless/Public/OTEventListener;", "getOTEventListener", "()Lcom/onetrust/otpublishers/headless/Public/OTEventListener;", "getCountryCode", "Ljava/lang/Runnable;", "trigger", "setSdkRecoveryTrigger", "(Ljava/lang/Runnable;)V", "isInitialized", "()Z", "isNotIdle", "startSdkWithCountryCode", "(Ljava/lang/String;Lcom/go/disney/disneycruise/util/ConsentTokenData;Z)V", "region", "startSdkWithRegion", "startSdkWithDefaultRegion", "Landroidx/fragment/app/FragmentActivity;", "activity", "registerEventListener", "(Landroidx/fragment/app/FragmentActivity;)V", "ensureEventListenerRegistered$dcl_commons_release", "ensureEventListenerRegistered", "callerListener", "showBanner", "(Landroidx/fragment/app/FragmentActivity;Lcom/go/disney/disneycruise/util/OneTrustListener;)V", "markReinitInProgress", "resetInitIfInProgress", "startSdkDefaultVersion$dcl_commons_release", "startSdkDefaultVersion", "syncProfileConsent$dcl_commons_release", "syncProfileConsent", "pushConsentToServer", "captureConsentSnapshot", "snapshotJson", "restoreConsentSnapshot", "loadOfflineData$dcl_commons_release", "loadOfflineData", "filePath", "readAsset$dcl_commons_release", "(Ljava/lang/String;)Ljava/lang/String;", "readAsset", "clearData", "Landroid/content/Context;", "Lcom/go/disney/disneycruise/util/OneTrustListener;", "Lcom/onetrust/otpublishers/headless/Public/OTPublishersHeadlessSDK;", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "Lcom/go/disney/disneycruise/util/DebugProxyInstaller;", "Lcom/go/disney/disneycruise/util/OneTrustProfileSyncDelegateHolder;", "Lcom/go/disney/disneycruise/util/OneTrustHelper$InitState;", "initState", "Lcom/go/disney/disneycruise/util/OneTrustHelper$InitState;", "Ljava/lang/String;", "sdkInitializationCounter", "I", "", "inProgressSinceNanos", "J", "value", "offlineDataLoaded", "Z", "getOfflineDataLoaded$dcl_commons_release", "getOfflineDataLoaded$dcl_commons_release$annotations", "preferenceCenterDataReady", "getPreferenceCenterDataReady$dcl_commons_release", "getPreferenceCenterDataReady$dcl_commons_release$annotations", "Ljava/lang/ref/WeakReference;", "pendingBannerActivity", "Ljava/lang/ref/WeakReference;", "eventListenerRegistered", "sdkRecoveryTrigger", "Ljava/lang/Runnable;", "Companion", "InitState", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nOneTrustHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneTrustHelper.kt\ncom/go/disney/disneycruise/util/OneTrustHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,740:1\n1#2:741\n32#3,2:742\n*S KotlinDebug\n*F\n+ 1 OneTrustHelper.kt\ncom/go/disney/disneycruise/util/OneTrustHelper\n*L\n525#1:742,2\n*E\n"})
public final class OneTrustHelper {
    private final Context context;
    private volatile String countryCode;
    private final DebugProxyInstaller debugProxyInstaller;
    private volatile boolean eventListenerRegistered;
    private volatile long inProgressSinceNanos;
    private volatile InitState initState;
    private final OneTrustListener listener;
    private volatile boolean offlineDataLoaded;
    private final OTPublishersHeadlessSDK otPublishersHeadlessSDK;
    private final ParkAppConfiguration parkAppConfiguration;
    private volatile WeakReference<FragmentActivity> pendingBannerActivity;
    private volatile boolean preferenceCenterDataReady;
    private final OneTrustProfileSyncDelegateHolder profileSyncDelegateHolder;
    private volatile int sdkInitializationCounter;
    private volatile Runnable sdkRecoveryTrigger;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: OneTrustHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/util/OneTrustHelper$InitState;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "IN_PROGRESS", "READY", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private enum InitState {
        IDLE,
        IN_PROGRESS,
        READY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    /* JADX INFO: compiled from: OneTrustHelper.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InitState.values().length];
            try {
                iArr[InitState.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InitState.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InitState.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OneTrustHelper(Context context, OneTrustListener oneTrustListener, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, ParkAppConfiguration parkAppConfiguration, DebugProxyInstaller debugProxyInstaller, OneTrustProfileSyncDelegateHolder oneTrustProfileSyncDelegateHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oneTrustListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Intrinsics.checkNotNullParameter(oTPublishersHeadlessSDK, "otPublishersHeadlessSDK");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(debugProxyInstaller, "debugProxyInstaller");
        Intrinsics.checkNotNullParameter(oneTrustProfileSyncDelegateHolder, "profileSyncDelegateHolder");
        this.context = context;
        this.listener = oneTrustListener;
        this.otPublishersHeadlessSDK = oTPublishersHeadlessSDK;
        this.parkAppConfiguration = parkAppConfiguration;
        this.debugProxyInstaller = debugProxyInstaller;
        this.profileSyncDelegateHolder = oneTrustProfileSyncDelegateHolder;
        this.initState = InitState.IDLE;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final void setSdkRecoveryTrigger(Runnable trigger) {
        this.sdkRecoveryTrigger = trigger;
    }

    public final boolean isInitialized() {
        return this.initState == InitState.READY;
    }

    public final boolean isNotIdle() {
        return this.initState != InitState.IDLE;
    }

    private final String getDomainId() {
        return Intrinsics.areEqual("release", this.parkAppConfiguration.getAppBuildInfo()) ? "994f1912-37e0-48e8-8b08-1710fc6f6d7b" : "994f1912-37e0-48e8-8b08-1710fc6f6d7b-test";
    }

    public static /* synthetic */ void startSdkWithCountryCode$default(OneTrustHelper oneTrustHelper, String str, ConsentTokenData consentTokenData, boolean z, int i, Object obj) throws JSONException {
        if ((i & 1) != 0) {
            str = "FR";
        }
        if ((i & 2) != 0) {
            consentTokenData = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        oneTrustHelper.startSdkWithCountryCode(str, consentTokenData, z);
    }

    @JvmOverloads
    public final void startSdkWithCountryCode(String countryCode, ConsentTokenData consentTokenData, boolean shouldAlwaysSync) throws JSONException {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        StringBuilder sb = new StringBuilder();
        sb.append("startSdkWithCountryCode: countryCode:");
        sb.append(countryCode);
        sb.append(" token=");
        sb.append(consentTokenData != null);
        sb.append(" shouldAlwaysSync=");
        sb.append(shouldAlwaysSync);
        LogInstrumentation.i("OneTrustHelper", sb.toString());
        this.debugProxyInstaller.install();
        ensureEventListenerRegistered$dcl_commons_release();
        loadOfflineData$dcl_commons_release(countryCode);
        if (consentTokenData != null) {
            startSdkEWCSVersion(getSdkParamsEWCSVersion(consentTokenData), shouldAlwaysSync);
        } else {
            startSdkDefaultVersion$dcl_commons_release(countryCode);
        }
    }

    public final void startSdkWithRegion(String region) throws JSONException {
        LogInstrumentation.i("OneTrustHelper", "startSdkWithRegion: region=" + region);
        String str = "US";
        if (!StringsKt.equals(region, "US", true)) {
            str = "FR";
        }
        this.debugProxyInstaller.install();
        ensureEventListenerRegistered$dcl_commons_release();
        loadOfflineData$dcl_commons_release(str);
        startSdkDefaultVersion$dcl_commons_release(str);
    }

    public final void startSdkWithDefaultRegion() throws JSONException {
        LogInstrumentation.i("OneTrustHelper", "startSdkWithDefaultRegion: countryCode=FR");
        this.debugProxyInstaller.install();
        loadOfflineData$dcl_commons_release("FR");
        startSdkDefaultVersion$dcl_commons_release("FR");
    }

    public final void registerEventListener(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.eventListenerRegistered) {
            LogInstrumentation.i("OneTrustHelper", "registerEventListener: already registered, skipping");
            return;
        }
        this.otPublishersHeadlessSDK.addEventListener(activity, getOTEventListener());
        this.eventListenerRegistered = true;
        LogInstrumentation.i("OneTrustHelper", "registerEventListener: registered");
    }

    public final void ensureEventListenerRegistered$dcl_commons_release() {
        if (this.eventListenerRegistered) {
            LogInstrumentation.i("OneTrustHelper", "ensureEventListenerRegistered: already registered, skipping");
            return;
        }
        this.otPublishersHeadlessSDK.addEventListener(getOTEventListener());
        this.eventListenerRegistered = true;
        LogInstrumentation.i("OneTrustHelper", "ensureEventListenerRegistered: registered");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void showBanner$default(OneTrustHelper oneTrustHelper, FragmentActivity fragmentActivity, OneTrustListener oneTrustListener, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 2) != 0) {
            oneTrustListener = null;
        }
        oneTrustHelper.showBanner(fragmentActivity, oneTrustListener);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @JvmOverloads
    public final void showBanner(FragmentActivity activity, OneTrustListener callerListener) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        int i = WhenMappings.$EnumSwitchMapping$0[this.initState.ordinal()];
        if (i == 1) {
            if (this.preferenceCenterDataReady || this.offlineDataLoaded) {
                LogInstrumentation.i("OneTrustHelper", "showBanner: SDK ready and PC data loaded, showing banner");
                this.otPublishersHeadlessSDK.showPreferenceCenterUI(activity, getOtConfiguration());
                return;
            } else {
                LogInstrumentation.i("OneTrustHelper", "showBanner: SDK ready but PC data not loaded yet, deferring banner");
                this.pendingBannerActivity = new WeakReference<>(activity);
                return;
            }
        }
        if (i == 2) {
            this.pendingBannerActivity = new WeakReference<>(activity);
            return;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        LogInstrumentation.i("OneTrustHelper", "showBanner: SDK idle, deferring banner and requesting recovery");
        this.pendingBannerActivity = new WeakReference<>(activity);
        Runnable runnable = this.sdkRecoveryTrigger;
        if (runnable != null) {
            runnable.run();
        } else {
            LogInstrumentation.e("OneTrustHelper", "showBanner: SDK not initialized and no recovery trigger set");
            this.pendingBannerActivity = null;
        }
    }

    public final void markReinitInProgress() {
        this.sdkInitializationCounter++;
        setInProgress();
        this.preferenceCenterDataReady = false;
        LogInstrumentation.i("OneTrustHelper", "markReinitInProgress: SDK set to IN_PROGRESS (initCounter=" + this.sdkInitializationCounter + ')');
    }

    public final boolean resetInitIfInProgress() {
        if (this.initState != InitState.IN_PROGRESS) {
            return false;
        }
        LogInstrumentation.i("OneTrustHelper", "resetInitIfInProgress: IN_PROGRESS -> IDLE");
        this.initState = InitState.IDLE;
        return true;
    }

    private final void setInProgress() {
        this.inProgressSinceNanos = System.nanoTime();
        this.initState = InitState.IN_PROGRESS;
    }

    public final void startSdkDefaultVersion$dcl_commons_release(final String countryCode) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        OTSdkParams oTSdkParamsBuild = OTSdkParams.SdkParamsBuilder.newInstance().setOTCountryCode(countryCode).build();
        Intrinsics.checkNotNullExpressionValue(oTSdkParamsBuild, "build(...)");
        this.sdkInitializationCounter++;
        final int i = this.sdkInitializationCounter;
        setInProgress();
        this.preferenceCenterDataReady = false;
        this.otPublishersHeadlessSDK.startSDK("cdn.cookielaw.org", getDomainId(), "en", oTSdkParamsBuild, false, new OTCallback() { // from class: com.go.disney.disneycruise.util.OneTrustHelper$startSdkDefaultVersion$1
            public void onSuccess(OTResponse otSuccessResponse) {
                Intrinsics.checkNotNullParameter(otSuccessResponse, "otSuccessResponse");
                this.this$0.onStartSdkDefaultSuccess(otSuccessResponse, i, countryCode);
            }

            public void onFailure(OTResponse otErrorResponse) {
                Intrinsics.checkNotNullParameter(otErrorResponse, "otErrorResponse");
                this.this$0.onStartSdkDefaultFailure(otErrorResponse, i, countryCode);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStartSdkDefaultSuccess(OTResponse otSuccessResponse, int myInitCounter, String countryCode) {
        if (myInitCounter != this.sdkInitializationCounter) {
            LogInstrumentation.i("OneTrustHelper", "startSdkDefaultVersion success IGNORED (stale initCounter=" + myInitCounter + ", current=" + this.sdkInitializationCounter + ')');
            return;
        }
        LogInstrumentation.i("OneTrustHelper", "startSdkDefaultVersion success");
        onSdkReady(otSuccessResponse.getResponseData(), countryCode);
        fetchPreferenceCenterData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStartSdkDefaultFailure(OTResponse otErrorResponse, int myInitCounter, String countryCode) {
        if (myInitCounter != this.sdkInitializationCounter) {
            LogInstrumentation.i("OneTrustHelper", "startSdkDefaultVersion failure IGNORED (stale initCounter=" + myInitCounter + ", current=" + this.sdkInitializationCounter + ')');
            return;
        }
        LogInstrumentation.e("OneTrustHelper", "startSdkDefaultVersion failure: " + otErrorResponse.getResponseMessage());
        if (this.offlineDataLoaded) {
            LogInstrumentation.i("OneTrustHelper", "startSdkDefaultVersion failure: offline data available, transitioning to READY");
            onSdkReady(null, countryCode);
            showDeferredBannerIfPending();
            return;
        }
        onSdkFailed(otErrorResponse.getResponseMessage());
    }

    private final void startSdkEWCSVersion(OTSdkParams otSdkParams, final boolean shouldAlwaysSync) {
        this.sdkInitializationCounter++;
        final int i = this.sdkInitializationCounter;
        setInProgress();
        this.preferenceCenterDataReady = false;
        this.otPublishersHeadlessSDK.startSDK("cdn.cookielaw.org", getDomainId(), "en", otSdkParams, false, new OTCallback() { // from class: com.go.disney.disneycruise.util.OneTrustHelper.startSdkEWCSVersion.1
            public void onSuccess(OTResponse otSuccessResponse) {
                Intrinsics.checkNotNullParameter(otSuccessResponse, "otSuccessResponse");
                if (i == this.sdkInitializationCounter) {
                    this.fetchPreferenceCenterDataEwcs(otSuccessResponse.getResponseData(), shouldAlwaysSync);
                    return;
                }
                LogInstrumentation.i("OneTrustHelper", "startSdkEWCSVersion success IGNORED (stale initCounter=" + i + ", current=" + this.sdkInitializationCounter + ')');
            }

            public void onFailure(OTResponse otErrorResponse) {
                Intrinsics.checkNotNullParameter(otErrorResponse, "otErrorResponse");
                if (i != this.sdkInitializationCounter) {
                    LogInstrumentation.i("OneTrustHelper", "startSdkEWCSVersion failure IGNORED (stale initCounter=" + i + ", current=" + this.sdkInitializationCounter + ')');
                    return;
                }
                LogInstrumentation.e("OneTrustHelper", "startSdkEWCSVersion failure: " + otErrorResponse.getResponseMessage());
                this.startSdkDefaultVersion$dcl_commons_release("US");
            }
        });
    }

    private final OTConfiguration getOtConfiguration() {
        OTConfiguration.OTConfigurationBuilder oTConfigurationBuilderNewInstance = OTConfiguration.OTConfigurationBuilder.newInstance();
        Intrinsics.checkNotNullExpressionValue(oTConfigurationBuilderNewInstance, "newInstance(...)");
        Drawable drawable = ContextCompat.getDrawable(this.context, R$drawable.one_trust_disney_logo);
        if (drawable != null) {
            oTConfigurationBuilderNewInstance.setPCLogo(drawable);
            oTConfigurationBuilderNewInstance.setBannerLogo(drawable);
        }
        OTConfiguration oTConfigurationBuild = oTConfigurationBuilderNewInstance.build();
        Intrinsics.checkNotNullExpressionValue(oTConfigurationBuild, "build(...)");
        return oTConfigurationBuild;
    }

    private final OTSdkParams getSdkParamsEWCSVersion(ConsentTokenData consentTokenData) {
        OTProfileSyncParams oTProfileSyncParamsBuild = new OTProfileSyncParams.OTProfileSyncParamsBuilder().setSyncProfile("true").setSyncProfileAuth(consentTokenData.getOneTrustToken()).setIdentifier(consentTokenData.getId()).setIdentifierType(consentTokenData.getIdType()).build();
        Intrinsics.checkNotNullExpressionValue(oTProfileSyncParamsBuild, "build(...)");
        OTSdkParams oTSdkParamsBuild = OTSdkParams.SdkParamsBuilder.newInstance().setProfileSyncParams(oTProfileSyncParamsBuild).shouldCreateProfile("true").setOTCountryCode("US").build();
        Intrinsics.checkNotNullExpressionValue(oTSdkParamsBuild, "build(...)");
        return oTSdkParamsBuild;
    }

    private final void fetchPreferenceCenterData() {
        this.otPublishersHeadlessSDK.fetchPreferencesCmpApiData(new OTCallback() { // from class: com.go.disney.disneycruise.util.OneTrustHelper.fetchPreferenceCenterData.1
            public void onSuccess(OTResponse otSuccessResponse) {
                Intrinsics.checkNotNullParameter(otSuccessResponse, "otSuccessResponse");
                LogInstrumentation.i("OneTrustHelper", "fetchPreferenceCenterData success");
                OneTrustHelper.this.preferenceCenterDataReady = true;
                OneTrustHelper.this.showDeferredBannerIfPending();
            }

            public void onFailure(OTResponse otErrorResponse) {
                Intrinsics.checkNotNullParameter(otErrorResponse, "otErrorResponse");
                LogInstrumentation.e("OneTrustHelper", "fetchPreferenceCenterData failure: " + otErrorResponse.getResponseMessage());
                OneTrustHelper.this.showDeferredBannerIfPending();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchPreferenceCenterDataEwcs(final String otData, final boolean shouldAlwaysSync) {
        this.otPublishersHeadlessSDK.fetchPreferencesCmpApiData(new OTCallback() { // from class: com.go.disney.disneycruise.util.OneTrustHelper.fetchPreferenceCenterDataEwcs.1
            public void onSuccess(OTResponse otSuccessResponse) {
                Intrinsics.checkNotNullParameter(otSuccessResponse, "otSuccessResponse");
                LogInstrumentation.i("OneTrustHelper", "fetchPreferenceCenterDataEwcs success");
                boolean zHasPendingConsentSync = OneTrustHelper.this.profileSyncDelegateHolder.getDelegate().hasPendingConsentSync();
                boolean zOnEwcsSdkInitializedWithToken = OneTrustHelper.this.profileSyncDelegateHolder.getDelegate().onEwcsSdkInitializedWithToken();
                OneTrustHelper.this.onSdkReady(otData, "US");
                OneTrustHelper.this.preferenceCenterDataReady = true;
                if (!zOnEwcsSdkInitializedWithToken && (shouldAlwaysSync || zHasPendingConsentSync)) {
                    LogInstrumentation.i("OneTrustHelper", "fetchPreferenceCenterDataEwcs: calling syncProfileConsent (shouldAlwaysSync=" + shouldAlwaysSync + " hadPendingSync=" + zHasPendingConsentSync + ')');
                    OneTrustHelper.this.syncProfileConsent$dcl_commons_release();
                } else {
                    LogInstrumentation.i("OneTrustHelper", "fetchPreferenceCenterDataEwcs: skipping syncProfileConsent (alreadySaved=" + zOnEwcsSdkInitializedWithToken + " shouldAlwaysSync=" + shouldAlwaysSync + " hadPendingSync=" + zHasPendingConsentSync + ')');
                }
                OneTrustHelper.this.showDeferredBannerIfPending();
            }

            public void onFailure(OTResponse otErrorResponse) {
                Intrinsics.checkNotNullParameter(otErrorResponse, "otErrorResponse");
                LogInstrumentation.e("OneTrustHelper", "fetchPreferenceCenterDataEwcs failure: " + otErrorResponse.getResponseMessage());
                boolean zHasPendingConsentSync = OneTrustHelper.this.profileSyncDelegateHolder.getDelegate().hasPendingConsentSync();
                boolean zOnEwcsSdkInitializedWithToken = OneTrustHelper.this.profileSyncDelegateHolder.getDelegate().onEwcsSdkInitializedWithToken();
                OneTrustHelper.this.onSdkReady(otData, "US");
                OneTrustHelper.this.preferenceCenterDataReady = true;
                if (!zOnEwcsSdkInitializedWithToken && (shouldAlwaysSync || zHasPendingConsentSync)) {
                    LogInstrumentation.i("OneTrustHelper", "fetchPreferenceCenterDataEwcs (failure path): calling syncProfileConsent");
                    OneTrustHelper.this.syncProfileConsent$dcl_commons_release();
                }
                OneTrustHelper.this.showDeferredBannerIfPending();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDeferredBannerIfPending() {
        WeakReference<FragmentActivity> weakReference = this.pendingBannerActivity;
        FragmentActivity fragmentActivity = weakReference != null ? weakReference.get() : null;
        if (fragmentActivity != null) {
            this.otPublishersHeadlessSDK.showPreferenceCenterUI(fragmentActivity, getOtConfiguration());
        }
        this.pendingBannerActivity = null;
    }

    public final void syncProfileConsent$dcl_commons_release() {
        try {
            LogInstrumentation.i("OneTrustHelper", "syncProfileConsent: calling saveConsent(SYNC_PROFILE)");
            this.otPublishersHeadlessSDK.saveConsent("SYNC_PROFILE");
        } catch (Exception e) {
            LogInstrumentation.e("OneTrustHelper", "syncProfileConsent: failed: " + e.getMessage());
        }
    }

    public final boolean pushConsentToServer() {
        try {
            LogInstrumentation.i("OneTrustHelper", "pushConsentToServer: calling saveConsent(PC_CONFIRM)");
            this.otPublishersHeadlessSDK.saveConsent("Preference Center - Confirm");
            return true;
        } catch (Exception e) {
            LogInstrumentation.e("OneTrustHelper", "pushConsentToServer: failed: " + e.getMessage());
            return false;
        }
    }

    public final String captureConsentSnapshot() {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        String pendingConsentChanges = this.profileSyncDelegateHolder.getDelegate().getPendingConsentChanges();
        if (pendingConsentChanges != null) {
            try {
                jSONObject = new JSONObject(pendingConsentChanges);
            } catch (Exception e) {
                LogInstrumentation.e("OneTrustHelper", "captureConsentSnapshot: failed to parse pending changes: " + e.getMessage());
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        try {
            JSONObject preferenceCenterData = this.otPublishersHeadlessSDK.getPreferenceCenterData();
            if (preferenceCenterData == null || (jSONObjectOptJSONObject = preferenceCenterData.optJSONObject("pcUIData")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("purposeTree")) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("purposes")) == null) {
                return null;
            }
            JSONObject snapshot = getSnapshot(jSONArrayOptJSONArray, jSONObject);
            String string = snapshot.length() > 0 ? JSONObjectInstrumentation.toString(snapshot) : null;
            this.profileSyncDelegateHolder.getDelegate().clearPendingConsentChanges();
            return string;
        } catch (Exception e2) {
            LogInstrumentation.e("OneTrustHelper", "captureConsentSnapshot: failed: " + e2.getMessage());
            return null;
        }
    }

    private final JSONObject getSnapshot(JSONArray purposes, JSONObject pendingChanges) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int length = purposes.length();
        for (int i = 0; i < length; i++) {
            String strOptString = purposes.getJSONObject(i).optString("groupId");
            Intrinsics.checkNotNull(strOptString);
            if (!StringsKt.isBlank(strOptString)) {
                Integer num = null;
                if (pendingChanges.has(strOptString)) {
                    Integer numValueOf = Integer.valueOf(pendingChanges.optInt(strOptString, -1));
                    if (numValueOf.intValue() != -1) {
                        num = numValueOf;
                    }
                }
                int purposeConsentLocal = this.otPublishersHeadlessSDK.getPurposeConsentLocal(strOptString);
                if (num != null) {
                    purposeConsentLocal = num.intValue();
                }
                if (purposeConsentLocal == 0 || purposeConsentLocal == 1) {
                    jSONObject.put(strOptString, purposeConsentLocal);
                }
            }
        }
        return jSONObject;
    }

    public final void restoreConsentSnapshot(String snapshotJson) {
        Intrinsics.checkNotNullParameter(snapshotJson, "snapshotJson");
        try {
            JSONObject jSONObject = new JSONObject(snapshotJson);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                this.otPublishersHeadlessSDK.updatePurposeConsent(next, jSONObject.getInt(next) == 1, true);
            }
            LogInstrumentation.i("OneTrustHelper", "restoreConsentSnapshot: restored " + jSONObject.length() + " groups");
        } catch (Exception e) {
            LogInstrumentation.e("OneTrustHelper", "restoreConsentSnapshot: failed: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSdkReady(String otData, String countryCode) {
        this.initState = InitState.READY;
        this.countryCode = countryCode;
        this.listener.onMessage(otData);
    }

    private final void onSdkFailed(String errorMessage) {
        this.initState = InitState.IDLE;
        this.pendingBannerActivity = null;
        this.listener.onMessage(errorMessage);
    }

    public final void loadOfflineData$dcl_commons_release(String countryCode) throws JSONException {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        LogInstrumentation.i("OneTrustHelper", "loadOfflineData: loading offline assets for countryCode=" + countryCode + "...");
        if (Intrinsics.areEqual(countryCode, "US")) {
            str = "ot_banner_data.json";
            str2 = "ot_preferences_data.json";
            str3 = "ot_vendors_data.json";
        } else {
            str = "ot_non_us_banner_data.json";
            str2 = "ot_non_us_preferences_data.json";
            str3 = "ot_non_us_vendors_data.json";
        }
        JSONObject jSONObject = new JSONObject();
        String asset$dcl_commons_release = readAsset$dcl_commons_release(str);
        String asset$dcl_commons_release2 = readAsset$dcl_commons_release(str2);
        String asset$dcl_commons_release3 = readAsset$dcl_commons_release(str3);
        if (asset$dcl_commons_release != null) {
            jSONObject.put("bannerData", new JSONObject(asset$dcl_commons_release));
        }
        if (asset$dcl_commons_release2 != null) {
            jSONObject.put("preferenceCenterData", new JSONObject(asset$dcl_commons_release2));
        }
        if (asset$dcl_commons_release3 != null) {
            jSONObject.put("vendorListData", new JSONObject(asset$dcl_commons_release3));
        }
        if (jSONObject.length() > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("loadOfflineData: setting offline data (banner=");
            sb.append(asset$dcl_commons_release != null);
            sb.append(", preferences=");
            sb.append(asset$dcl_commons_release2 != null);
            sb.append(", vendors=");
            sb.append(asset$dcl_commons_release3 != null);
            sb.append(").");
            LogInstrumentation.i("OneTrustHelper", sb.toString());
            this.otPublishersHeadlessSDK.setOTOfflineData(jSONObject);
            this.offlineDataLoaded = true;
            LogInstrumentation.i("OneTrustHelper", "loadOfflineData: offline data set successfully (offlineDataLoaded=true)");
            return;
        }
        LogInstrumentation.i("OneTrustHelper", "loadOfflineData: no offline data available, skipping setOTOfflineData.");
    }

    public final String readAsset$dcl_commons_release(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            InputStream inputStreamOpen = this.context.getAssets().open(filePath);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                return text;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            LogInstrumentation.i("OneTrustHelper", "loadOfflineData: asset not found or unreadable: " + filePath);
            return null;
        }
    }

    public final void clearData() {
        LogInstrumentation.i("OneTrustHelper", "clearData: clearing OT SDK data and resetting state");
        this.otPublishersHeadlessSDK.clearOTSDKData();
        this.initState = InitState.IDLE;
        this.countryCode = null;
        this.pendingBannerActivity = null;
        this.eventListenerRegistered = false;
        this.offlineDataLoaded = false;
        this.preferenceCenterDataReady = false;
        this.profileSyncDelegateHolder.getDelegate().clearPendingConsentChanges();
    }

    private final OTEventListener getOTEventListener() {
        return new OTEventListener() { // from class: com.go.disney.disneycruise.util.OneTrustHelper.getOTEventListener.1
            public void onShowBanner(OTUIDisplayReason otuiDisplayReason) {
                LogInstrumentation.i("OneTrustHelper", "onShowBanner called.");
                StringBuilder sb = new StringBuilder();
                sb.append("Log banner shown reason : ");
                sb.append(otuiDisplayReason != null ? otuiDisplayReason.logReason() : null);
                LogInstrumentation.i("OneTrustHelper", sb.toString());
            }

            public void onHideBanner() {
                LogInstrumentation.i("OneTrustHelper", "onHideBanner called.");
            }

            public void onBannerClickedAcceptAll() {
                LogInstrumentation.i("OneTrustHelper", "onBannerClickedAcceptAll called.");
                OneTrustHelper.this.profileSyncDelegateHolder.getDelegate().onPreferenceCenterConfirmChoices();
            }

            public void onBannerClickedRejectAll() {
                LogInstrumentation.i("OneTrustHelper", "onBannerClickedRejectAll called.");
                OneTrustHelper.this.profileSyncDelegateHolder.getDelegate().onPreferenceCenterConfirmChoices();
            }

            public void onShowPreferenceCenter(OTUIDisplayReason otuiDisplayReason) {
                LogInstrumentation.i("OneTrustHelper", "onShowPreferenceCenter called.");
                StringBuilder sb = new StringBuilder();
                sb.append("Log PC shown reason : ");
                sb.append(otuiDisplayReason != null ? otuiDisplayReason.logReason() : null);
                LogInstrumentation.i("OneTrustHelper", sb.toString());
            }

            public void onHidePreferenceCenter() {
                LogInstrumentation.i("OneTrustHelper", "onHidePreferenceCenter called.");
            }

            public void onPreferenceCenterAcceptAll() {
                LogInstrumentation.i("OneTrustHelper", "onPreferenceCenterAcceptAll called.");
                OneTrustHelper.this.profileSyncDelegateHolder.getDelegate().onPreferenceCenterConfirmChoices();
            }

            public void onPreferenceCenterRejectAll() {
                LogInstrumentation.i("OneTrustHelper", "onPreferenceCenterRejectAll called.");
                OneTrustHelper.this.profileSyncDelegateHolder.getDelegate().onPreferenceCenterConfirmChoices();
            }

            public void onPreferenceCenterConfirmChoices() {
                LogInstrumentation.i("OneTrustHelper", "onPreferenceCenterConfirmChoices called.");
                OneTrustHelper.this.profileSyncDelegateHolder.getDelegate().onPreferenceCenterConfirmChoices();
            }

            public void onShowVendorList() {
                LogInstrumentation.i("OneTrustHelper", "onShowVendorList called.");
            }

            public void onHideVendorList() {
                LogInstrumentation.i("OneTrustHelper", "onHideVendorList called.");
            }

            public void onVendorConfirmChoices() {
                LogInstrumentation.i("OneTrustHelper", "onVendorConfirmChoices called.");
            }

            public void allSDKViewsDismissed(String interactionType) {
                LogInstrumentation.i("OneTrustHelper", "All SDK views dismissed called. Interaction type : " + interactionType);
                if (StringsKt.equals("Banner - Back", interactionType, true)) {
                    LogInstrumentation.i("OneTrustHelper", "Banner back button clicked, inform the user app will close if consent not given.");
                }
            }

            public void onSDKNoAction(String interactionType) {
                LogInstrumentation.i("OneTrustHelper", "On SDK NoAction called. Interaction type : " + interactionType);
            }

            public void onVendorListVendorConsentChanged(String vendorId, int consentStatus) {
                LogInstrumentation.i("OneTrustHelper", "onVendorListVendorConsentChanged called. vendorId=" + vendorId + " consentStatus=" + consentStatus);
            }

            public void onVendorListVendorLegitimateInterestChanged(String vendorId, int legitInterest) {
                LogInstrumentation.i("OneTrustHelper", "onVendorListVendorLegitimateInterestChanged called. vendorId=" + vendorId + " legitInterest=" + legitInterest);
            }

            public void onPreferenceCenterPurposeConsentChanged(String purposeId, int consentStatus) {
                LogInstrumentation.i("OneTrustHelper", "onPreferenceCenterPurposeConsentChanged called. PurposeID=" + purposeId + " consentStatus=" + consentStatus);
                if (purposeId != null) {
                    OneTrustHelper.this.profileSyncDelegateHolder.getDelegate().savePendingConsentChange(purposeId, consentStatus);
                }
            }

            public void onPreferenceCenterPurposeLegitimateInterestChanged(String purposeId, int legitInterest) {
                LogInstrumentation.i("OneTrustHelper", "onPreferenceCenterPurposeLegitimateInterestChanged called. PurposeID=" + purposeId + " legitInterest=" + legitInterest);
            }

            public void onVendorListVendorConsentChanged(String vendorListMode, String vendorId, int consentStatus) {
                Intrinsics.checkNotNullParameter(vendorListMode, "vendorListMode");
                Intrinsics.checkNotNullParameter(vendorId, "vendorId");
                LogInstrumentation.i("OneTrustHelper", "onVendorListVendorConsentChanged called. vendorListMode=" + vendorListMode + " vendorId=" + vendorId + " consentStatus=" + consentStatus);
            }
        };
    }
}
