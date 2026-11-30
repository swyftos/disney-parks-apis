package com.disney.hkdlar.activities;

import android.app.AlertDialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.location.Location;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.core.view.k1;
import androidx.fragment.app.m0;
import androidx.lifecycle.c0;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlar.HKDLARComponent;
import com.disney.hkdlar.HKDLARComponentProvider;
import com.disney.hkdlar.R;
import com.disney.hkdlar.di.interfaces.HKDLAREnvironment;
import com.disney.hkdlar.unity.HKDLARUnityUtils;
import com.disney.hkdlar.unity.interfaces.HKDLARHttpAPI;
import com.disney.hkdlar.unity.interfaces.HKDLARUnityEventListener;
import com.disney.hkdlar.unity.interfaces.OnCreateUnityViewCallback;
import com.disney.hkdlar.utils.HKDLARAnalyticsUtils;
import com.disney.hkdlar.utils.HKDLARUtils;
import com.disney.hkdlar.utils.translations.HKDLARTranslationManager;
import com.disney.hkdlcore.data.model.CollectibleConfigs;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.di.managers.HKDLCoreManager;
import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import com.disney.hkdlcore.models.bases.APIResponse;
import com.disney.hkdlcore.models.bases.APIResponseKt;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.HKDLProfileServiceProvider;
import com.disney.hkdlprofile.LightBoxNavigationEntry;
import com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface;
import com.disney.hkdlprofile.lightbox.LightBoxCallbacks;
import com.disney.hkdlprofile.login.views.SignInActivity;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.monitor.l;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.unity3d.player.IUnityPlayerLifecycleEvents;
import com.unity3d.player.UnityPlayer;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u0002:\u0002\u0082\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u0019\u0010!\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\u001dJ\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u0004J\u0019\u0010&\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010$H\u0014¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\fH\u0014¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\fH\u0014¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\fH\u0014¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\fH\u0014¢\u0006\u0004\b+\u0010\u0004J\u0017\u0010-\u001a\u00020\f2\u0006\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b-\u0010.J/\u00104\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u00052\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u001a2\u0006\u00103\u001a\u00020\u001aH\u0016¢\u0006\u0004\b4\u00105R\"\u00107\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010>\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010i\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010jR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010p\u001a\u00020o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010s\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010y\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010|\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u001d\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0~8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0083\u0001"}, d2 = {"Lcom/disney/hkdlar/activities/HKDLARUnityActivity;", "Lcom/disney/wdpro/commons/d;", "Lcom/disney/hkdlar/unity/interfaces/HKDLARUnityEventListener;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "errorMessage", "Lkotlin/Pair;", "parseErrorResponse", "(Ljava/lang/String;)Lkotlin/Pair;", "Lcom/google/gson/JsonObject;", "jsonObject", C4Constants.LogDomain.DEFAULT, "handleAPICall", "(Lcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveTranslations", "getLocale", "()Ljava/lang/String;", "getCollectibleIDMappings", "getUserFeatureFlags", "getLocation", "addUnityFragment", "showUnityFragment", "startUnity", "showPopUpFragment", "getMapPermission", C4Constants.LogDomain.DEFAULT, "isGranted", "setMapPermission", "(Z)V", "sendIsLoggedIn", "handleUnauthorizedCall", "isSignOutNeeded", "doLogin", "doLogout", "loadCollectibleConfig", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onStart", "onDestroy", "message", "onMessage", "(Lcom/google/gson/JsonObject;)V", "name", C4Constants.LogDomain.DEFAULT, "buildIndex", "isLoaded", "isValid", "onSceneLoaded", "(Ljava/lang/String;IZZ)V", "Lqm/j;", "analyticsHelper", "Lqm/j;", "getAnalyticsHelper", "()Lqm/j;", "setAnalyticsHelper", "(Lqm/j;)V", "Lcom/disney/hkdlar/di/interfaces/HKDLAREnvironment;", "environment", "Lcom/disney/hkdlar/di/interfaces/HKDLAREnvironment;", "getEnvironment", "()Lcom/disney/hkdlar/di/interfaces/HKDLAREnvironment;", "setEnvironment", "(Lcom/disney/hkdlar/di/interfaces/HKDLAREnvironment;)V", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/l;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/l;)V", "Lcom/disney/hkdlar/unity/interfaces/HKDLARHttpAPI;", "hkdlarHttpAPI", "Lcom/disney/hkdlar/unity/interfaces/HKDLARHttpAPI;", "getHkdlarHttpAPI", "()Lcom/disney/hkdlar/unity/interfaces/HKDLARHttpAPI;", "setHkdlarHttpAPI", "(Lcom/disney/hkdlar/unity/interfaces/HKDLARHttpAPI;)V", "Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;", "retrofitManager", "Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;", "getRetrofitManager", "()Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;", "setRetrofitManager", "(Lcom/disney/hkdlcore/di/managers/HKDLRetrofitManager;)V", "Lo80/b;", "mapFeatureToggle", "Lo80/b;", "getMapFeatureToggle", "()Lo80/b;", "setMapFeatureToggle", "(Lo80/b;)V", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "hkdlProfileConfiguration", "Lcom/disney/hkdlprofile/HKDLProfileConfiguration;", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "Lcom/google/android/gms/common/GoogleApiAvailability;", "googleApiAvailability", "Lcom/google/android/gms/common/GoogleApiAvailability;", "apiBaseURL", "Ljava/lang/String;", "cdnBaseURL", "Lcom/disney/hkdlar/activities/HKDLARUnityFragment;", "unityFragment", "Lcom/disney/hkdlar/activities/HKDLARUnityFragment;", "Lcom/disney/hkdlar/activities/HKDLARLoadingFragment;", "loadingFragment", "Lcom/disney/hkdlar/activities/HKDLARLoadingFragment;", "Lcom/disney/hkdlar/activities/HKDLARLoginPopUpFragment;", "popUpFragment", "Lcom/disney/hkdlar/activities/HKDLARLoginPopUpFragment;", "Lcom/unity3d/player/UnityPlayer;", "mUnityPlayer", "Lcom/unity3d/player/UnityPlayer;", "Lcom/disney/hkdlcore/di/managers/HKDLCoreManager;", "coreManager", "Lcom/disney/hkdlcore/di/managers/HKDLCoreManager;", "Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;", "hkdlProfileServicesProvider", "Lcom/disney/hkdlprofile/HKDLProfileServiceProvider;", "Lg/b;", "Landroid/content/Intent;", "signInActivityLauncher", "Lg/b;", "Companion", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nHKDLARUnityActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLARUnityActivity.kt\ncom/disney/hkdlar/activities/HKDLARUnityActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,804:1\n161#2,8:805\n161#2,8:813\n*S KotlinDebug\n*F\n+ 1 HKDLARUnityActivity.kt\ncom/disney/hkdlar/activities/HKDLARUnityActivity\n*L\n187#1:805,8\n204#1:813,8\n*E\n"})
public final class HKDLARUnityActivity extends com.disney.wdpro.commons.d implements HKDLARUnityEventListener {
    private static final String CPU_ARCH;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static String EntryPt = null;
    private static String Name = null;
    private static String POI = null;
    public static final String TAG = "HKDLARUnityActivity";
    private static String arWorld;

    @Inject
    public qm.j analyticsHelper;
    private String apiBaseURL;
    private String cdnBaseURL;
    private HKDLCoreManager coreManager;

    @Inject
    public HKDLAREnvironment environment;
    private final GoogleApiAvailability googleApiAvailability;
    private final Gson gson = new Gson();

    @Inject
    @JvmField
    public HKDLProfileConfiguration hkdlProfileConfiguration;
    private HKDLProfileServiceProvider hkdlProfileServicesProvider;

    @Inject
    public HKDLARHttpAPI hkdlarHttpAPI;
    private HKDLARLoadingFragment loadingFragment;

    @Inject
    public l locationMonitor;
    private UnityPlayer mUnityPlayer;

    @Inject
    public o80.b mapFeatureToggle;
    private HKDLARLoginPopUpFragment popUpFragment;

    @Inject
    public HKDLRetrofitManager retrofitManager;
    private final g.b<Intent> signInActivityLauncher;
    private HKDLARUnityFragment unityFragment;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0002J\u001c\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0005H\u0007J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\u0018\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0005H\u0007J,\u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u00052\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050#H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\rR$\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\rR$\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\r¨\u0006$"}, d2 = {"Lcom/disney/hkdlar/activities/HKDLARUnityActivity$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "TAG", C4Constants.LogDomain.DEFAULT, "CPU_ARCH", "getCPU_ARCH", "()Ljava/lang/String;", "EntryPt", "getEntryPt$annotations", "getEntryPt", "setEntryPt", "(Ljava/lang/String;)V", "POI", "getPOI$annotations", "getPOI", "setPOI", "Name", "getName$annotations", "getName", "setName", "arWorld", "getArWorld$annotations", "getArWorld", "setArWorld", "getIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "createNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "entryPt", "createIntent", "queryParams", C4Constants.LogDomain.DEFAULT, "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getArWorld$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getEntryPt$annotations() {
        }

        private final Intent getIntent(Context context) {
            return new Intent(context, (Class<?>) HKDLARUnityActivity.class);
        }

        @JvmStatic
        public static /* synthetic */ void getName$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getPOI$annotations() {
        }

        @JvmStatic
        public final Intent createIntent(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) HKDLARUnityActivity.class);
        }

        @JvmStatic
        public final NavigationEntry<?> createNavigationEntry(Context context, String entryPt) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(entryPt, "entryPt");
            setEntryPt(entryPt);
            LogInstrumentation.d(HKDLARUnityActivity.TAG, "EntryPt: " + entryPt);
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(getIntent(context)).l(65536).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        public final String getArWorld() {
            return HKDLARUnityActivity.arWorld;
        }

        public final String getCPU_ARCH() {
            return HKDLARUnityActivity.CPU_ARCH;
        }

        public final String getEntryPt() {
            return HKDLARUnityActivity.EntryPt;
        }

        public final String getName() {
            return HKDLARUnityActivity.Name;
        }

        public final String getPOI() {
            return HKDLARUnityActivity.POI;
        }

        public final void setArWorld(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            HKDLARUnityActivity.arWorld = str;
        }

        public final void setEntryPt(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            HKDLARUnityActivity.EntryPt = str;
        }

        public final void setName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            HKDLARUnityActivity.Name = str;
        }

        public final void setPOI(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            HKDLARUnityActivity.POI = str;
        }

        private Companion() {
        }

        @JvmStatic
        public final Intent createIntent(Context context, String entryPt) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(entryPt, "entryPt");
            Intent intent = new Intent(context, (Class<?>) HKDLARUnityActivity.class);
            intent.putExtra("EntryPt", entryPt);
            return intent;
        }

        @JvmStatic
        public final Intent createIntent(Context context, String entryPt, Map<String, String> queryParams) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(entryPt, "entryPt");
            Intrinsics.checkNotNullParameter(queryParams, "queryParams");
            Intent intent = new Intent(context, (Class<?>) HKDLARUnityActivity.class);
            intent.putExtra("EntryPt", entryPt);
            intent.putExtra(CommerceConstants.DEEPLINK_PARAM_POI, queryParams.get(CommerceConstants.DEEPLINK_PARAM_POI));
            intent.putExtra("name", queryParams.get("name"));
            return intent;
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlar.activities.HKDLARUnityActivity$handleAPICall$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlar.activities.HKDLARUnityActivity", f = "HKDLARUnityActivity.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {476, 509}, m = "handleAPICall", n = {"jsonObject", "map", "type", "url", "jsonObject", "map", "type", "url", "params"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HKDLARUnityActivity.this.handleAPICall(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlar.activities.HKDLARUnityActivity$onMessage$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlar.activities.HKDLARUnityActivity$onMessage$1", f = "HKDLARUnityActivity.kt", i = {}, l = {395}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C03151 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ JsonObject $message;
        int label;

        /* JADX INFO: renamed from: com.disney.hkdlar.activities.HKDLARUnityActivity$onMessage$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlar.activities.HKDLARUnityActivity$onMessage$1$1", f = "HKDLARUnityActivity.kt", i = {0}, l = {403}, m = "invokeSuspend", n = {"params"}, s = {"L$0"}, v = 1)
        @Instrumented
        static final class C00881 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ JsonObject $message;
            Object L$0;
            int label;
            final /* synthetic */ HKDLARUnityActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00881(HKDLARUnityActivity hKDLARUnityActivity, JsonObject jsonObject, Continuation<? super C00881> continuation) {
                super(2, continuation);
                this.this$0 = hKDLARUnityActivity;
                this.$message = jsonObject;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00881(this.this$0, this.$message, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Gson gson = this.this$0.gson;
                        String asString = this.$message.get("value").getAsString();
                        JsonObject jsonObject = (JsonObject) (gson == null ? gson.fromJson(asString, JsonObject.class) : GsonInstrumentation.fromJson(gson, asString, JsonObject.class));
                        HKDLARUnityActivity hKDLARUnityActivity = this.this$0;
                        Intrinsics.checkNotNull(jsonObject);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(jsonObject);
                        this.label = 1;
                        if (hKDLARUnityActivity.handleAPICall(jsonObject, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                } catch (Exception e) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("APICall: ");
                    sb.append(e);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03151(JsonObject jsonObject, Continuation<? super C03151> continuation) {
            super(2, continuation);
            this.$message = jsonObject;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HKDLARUnityActivity.this.new C03151(this.$message, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarB = g1.b();
                C00881 c00881 = new C00881(HKDLARUnityActivity.this, this.$message, null);
                this.label = 1;
                if (kotlinx.coroutines.i.g(l0VarB, c00881, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlar.activities.HKDLARUnityActivity$onStart$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlar.activities.HKDLARUnityActivity$onStart$2", f = "HKDLARUnityActivity.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<HKDLARUnityActivity> $activity;
        final /* synthetic */ HKDLCommonResourceManager $commonResourceManager;
        int label;
        final /* synthetic */ HKDLARUnityActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(HKDLCommonResourceManager hKDLCommonResourceManager, HKDLARUnityActivity hKDLARUnityActivity, Ref.ObjectRef<HKDLARUnityActivity> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$commonResourceManager = hKDLCommonResourceManager;
            this.this$0 = hKDLARUnityActivity;
            this.$activity = objectRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(HKDLARUnityActivity hKDLARUnityActivity, Ref.ObjectRef objectRef) {
            kotlinx.coroutines.i.d(c0.a(hKDLARUnityActivity.getLifecycle()), (CoroutineContext) null, (r0) null, new HKDLARUnityActivity$onStart$2$1$1(objectRef, hKDLARUnityActivity, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$commonResourceManager, this.this$0, this.$activity, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HKDLCommonResourceManager hKDLCommonResourceManager = this.$commonResourceManager;
                final HKDLARUnityActivity hKDLARUnityActivity = this.this$0;
                final Ref.ObjectRef<HKDLARUnityActivity> objectRef = this.$activity;
                Function0<Unit> function0 = new Function0() { // from class: com.disney.hkdlar.activities.h
                    public final Object invoke() {
                        return HKDLARUnityActivity.AnonymousClass2.invokeSuspend$lambda$0(hKDLARUnityActivity, objectRef);
                    }
                };
                this.label = 1;
                if (hKDLCommonResourceManager.checkUpdate(function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        String property = System.getProperty("os.arch");
        Intrinsics.checkNotNull(property, "null cannot be cast to non-null type kotlin.String");
        CPU_ARCH = property;
        EntryPt = C4Constants.LogDomain.DEFAULT;
        POI = C4Constants.LogDomain.DEFAULT;
        Name = C4Constants.LogDomain.DEFAULT;
        arWorld = C4Constants.LogDomain.DEFAULT;
    }

    public HKDLARUnityActivity() {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        Intrinsics.checkNotNullExpressionValue(googleApiAvailability, "getInstance(...)");
        this.googleApiAvailability = googleApiAvailability;
        this.apiBaseURL = C4Constants.LogDomain.DEFAULT;
        this.cdnBaseURL = C4Constants.LogDomain.DEFAULT;
        this.loadingFragment = new HKDLARLoadingFragment();
        this.signInActivityLauncher = registerForActivityResult(new h.i(), new g.a() { // from class: com.disney.hkdlar.activities.f
            public final void a(Object obj) {
                HKDLARUnityActivity.signInActivityLauncher$lambda$0(this.a, (ActivityResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addUnityFragment() {
        if (!getSupportFragmentManager().R0() && this.unityFragment == null) {
            this.unityFragment = new HKDLARUnityFragment();
            m0 m0VarR = getSupportFragmentManager().r();
            int i = R.id.fragment_unity_placeholder;
            HKDLARUnityFragment hKDLARUnityFragment = this.unityFragment;
            Intrinsics.checkNotNull(hKDLARUnityFragment);
            m0VarR.w(i, hKDLARUnityFragment, HKDLARUnityFragment.TAG).l();
        }
    }

    @JvmStatic
    public static final Intent createIntent(Context context) {
        return INSTANCE.createIntent(context);
    }

    @JvmStatic
    public static final NavigationEntry<?> createNavigationEntry(Context context, String str) {
        return INSTANCE.createNavigationEntry(context, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void doLogin(boolean isSignOutNeeded) {
        Intent intent = new Intent((Context) this, (Class<?>) SignInActivity.class);
        intent.putExtra("isSignOutNeeded", isSignOutNeeded);
        this.signInActivityLauncher.a(intent);
    }

    static /* synthetic */ void doLogin$default(HKDLARUnityActivity hKDLARUnityActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        hKDLARUnityActivity.doLogin(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void doLogout() {
        HKDLProfileUtils.signOut(this, (HKDLDAPICallInterface) null);
    }

    public static final String getArWorld() {
        return INSTANCE.getArWorld();
    }

    private final void getCollectibleIDMappings() {
        HKDLCoreManager hKDLCoreManager = this.coreManager;
        Intrinsics.checkNotNull(hKDLCoreManager);
        Object arFilterToCollectableIdsMapping = hKDLCoreManager.getCommonResource().getArFilterToCollectableIdsMapping();
        if (arFilterToCollectableIdsMapping instanceof Map) {
            Gson gson = this.gson;
            String json = gson == null ? gson.toJson(arFilterToCollectableIdsMapping) : GsonInstrumentation.toJson(gson, arFilterToCollectableIdsMapping);
            HKDLARUnityUtils.Companion companion = HKDLARUnityUtils.INSTANCE;
            Intrinsics.checkNotNull(json);
            companion.setCollectibleIDMapping(json);
        }
    }

    public static final String getEntryPt() {
        return INSTANCE.getEntryPt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getLocale() {
        String string = Resources.getSystem().getConfiguration().getLocales().get(0).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.contains$default(lowerCase, "zh", false, 2, (Object) null)) {
            return (StringsKt.contains$default(lowerCase, "hant", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "hk", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "tw", false, 2, (Object) null)) ? "zh-hk" : "zh-cn";
        }
        if (StringsKt.contains$default(lowerCase, "ja", false, 2, (Object) null)) {
            return "ja";
        }
        return StringsKt.contains$default(lowerCase, "ko", false, 2, (Object) null) ? "ko" : "en";
    }

    private final void getLocation() {
        try {
            Location locationB = getLocationMonitor().b(true);
            Objects.toString(locationB);
            if (locationB == null) {
                HKDLARUnityUtils.INSTANCE.setLocation();
                return;
            }
            double[] dArrCovertToBaiduCords = HKDLARUtils.INSTANCE.covertToBaiduCords(locationB.getLatitude(), locationB.getLongitude());
            double d = dArrCovertToBaiduCords[0];
            double d2 = dArrCovertToBaiduCords[1];
            HKDLARUnityUtils.INSTANCE.setLocation(dArrCovertToBaiduCords[0], dArrCovertToBaiduCords[1]);
        } catch (Exception e) {
            e.toString();
            HKDLARUnityUtils.INSTANCE.setLocation();
        }
    }

    private final void getMapPermission() {
        HKDLARUnityUtils.INSTANCE.getBaiduMapPermissionResponse(getMapFeatureToggle().a());
    }

    public static final String getName() {
        return INSTANCE.getName();
    }

    public static final String getPOI() {
        return INSTANCE.getPOI();
    }

    private final void getUserFeatureFlags() {
        HKDLARUnityUtils.INSTANCE.setUserFeatureFlags(new LinkedHashMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00d0, code lost:
    
        if (r3 == r4) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x01ac, code lost:
    
        if (r3 == r4) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleAPICall(JsonObject jsonObject, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        String asString;
        Object objSafeAPICall;
        String asString2;
        Object objSafeAPICall2;
        JsonObject jsonObject2 = jsonObject;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Class<?> cls = linkedHashMap.getClass();
            String asString3 = jsonObject2.get("method").getAsString();
            Intrinsics.checkNotNullExpressionValue(asString3, "getAsString(...)");
            String lowerCase = asString3.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, "get")) {
                asString2 = jsonObject2.get("url").getAsString();
                HKDLARUnityActivity$handleAPICall$response$1 hKDLARUnityActivity$handleAPICall$response$1 = new HKDLARUnityActivity$handleAPICall$response$1(this, asString2, null);
                anonymousClass1.L$0 = jsonObject2;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(cls);
                anonymousClass1.L$3 = asString2;
                anonymousClass1.label = 1;
                objSafeAPICall2 = APIResponseKt.safeAPICall(hKDLARUnityActivity$handleAPICall$response$1, anonymousClass1);
            } else if (Intrinsics.areEqual(lowerCase, "post")) {
                asString = jsonObject2.get("url").getAsString();
                JsonElement jsonElement = jsonObject2.get(MethodChannelParams.DATA);
                HKDLARUnityActivity$handleAPICall$response$2 hKDLARUnityActivity$handleAPICall$response$2 = new HKDLARUnityActivity$handleAPICall$response$2(this, jsonElement, asString, null);
                anonymousClass1.L$0 = jsonObject2;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(linkedHashMap);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(cls);
                anonymousClass1.L$3 = asString;
                anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(jsonElement);
                anonymousClass1.label = 2;
                objSafeAPICall = APIResponseKt.safeAPICall(hKDLARUnityActivity$handleAPICall$response$2, anonymousClass1);
            } else {
                Boxing.boxInt(LogInstrumentation.d(TAG, "handleAPICall: " + jsonObject2.get("method").getAsString() + " not handled"));
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            String str = (String) anonymousClass1.L$3;
            JsonObject jsonObject3 = (JsonObject) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            asString2 = str;
            jsonObject2 = jsonObject3;
            objSafeAPICall2 = obj;
            APIResponse aPIResponse = (APIResponse) objSafeAPICall2;
            if (aPIResponse instanceof APIResponse.Success) {
                APIResponse.Success success = (APIResponse.Success) aPIResponse;
                LogInstrumentation.d(TAG, "handleAPICall:-Success: " + success.getData());
                HKDLARUnityUtils.Companion companion = HKDLARUnityUtils.INSTANCE;
                String asString4 = jsonObject2.get("request_id").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString4, "getAsString(...)");
                Intrinsics.checkNotNull(asString2);
                companion.sendAPIResultSuccess(asString4, "get", asString2, success.getData());
            } else {
                if (!(aPIResponse instanceof APIResponse.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                APIResponse.Error error = (APIResponse.Error) aPIResponse;
                LogInstrumentation.d(TAG, "handleAPICall:-Error: " + error.getError());
                Pair<String, String> errorResponse = parseErrorResponse(error.getError().getMessage());
                String str2 = (String) errorResponse.component1();
                String str3 = (String) errorResponse.component2();
                HKDLARUnityUtils.Companion companion2 = HKDLARUnityUtils.INSTANCE;
                String asString5 = jsonObject2.get("request_id").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString5, "getAsString(...)");
                Intrinsics.checkNotNull(asString2);
                String message = error.getError().getMessage();
                companion2.sendAPIResultFailure(asString5, "get", asString2, message == null ? C4Constants.LogDomain.DEFAULT : message, str2, str3);
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = (String) anonymousClass1.L$3;
            JsonObject jsonObject4 = (JsonObject) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            asString = str4;
            jsonObject2 = jsonObject4;
            objSafeAPICall = obj;
            APIResponse aPIResponse2 = (APIResponse) objSafeAPICall;
            if (aPIResponse2 instanceof APIResponse.Success) {
                APIResponse.Success success2 = (APIResponse.Success) aPIResponse2;
                LogInstrumentation.d(TAG, "handleAPICall:-Success: " + success2.getData());
                HKDLARUnityUtils.Companion companion3 = HKDLARUnityUtils.INSTANCE;
                String asString6 = jsonObject2.get("request_id").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString6, "getAsString(...)");
                Intrinsics.checkNotNull(asString);
                companion3.sendAPIResultSuccess(asString6, "get", asString, success2.getData());
            } else {
                if (!(aPIResponse2 instanceof APIResponse.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                APIResponse.Error error2 = (APIResponse.Error) aPIResponse2;
                LogInstrumentation.d(TAG, "handleAPICall:-Error: " + error2.getError());
                Pair<String, String> errorResponse2 = parseErrorResponse(error2.getError().getMessage());
                String str5 = (String) errorResponse2.component1();
                String str6 = (String) errorResponse2.component2();
                HKDLARUnityUtils.Companion companion4 = HKDLARUnityUtils.INSTANCE;
                String asString7 = jsonObject2.get("request_id").getAsString();
                Intrinsics.checkNotNullExpressionValue(asString7, "getAsString(...)");
                Intrinsics.checkNotNull(asString);
                String message2 = error2.getError().getMessage();
                companion4.sendAPIResultFailure(asString7, "post", asString, message2 == null ? C4Constants.LogDomain.DEFAULT : message2, str5, str6);
            }
        }
        return Unit.INSTANCE;
    }

    private final void handleUnauthorizedCall() {
        doLogout();
        doLogin(true);
    }

    private final void loadCollectibleConfig() {
        HKDLCoreManager hKDLCoreManager = this.coreManager;
        Intrinsics.checkNotNull(hKDLCoreManager);
        CollectibleConfigs collectibleConfigs = hKDLCoreManager.getCommonResource().getCollectibleConfigs();
        if (collectibleConfigs == null) {
            LogInstrumentation.e(TAG, "Collectible config is null");
            return;
        }
        Gson gson = this.gson;
        String json = gson == null ? gson.toJson(collectibleConfigs) : GsonInstrumentation.toJson(gson, collectibleConfigs);
        HKDLARUnityUtils.Companion companion = HKDLARUnityUtils.INSTANCE;
        Intrinsics.checkNotNull(json);
        companion.sendCollectibleConfig(json);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1 onPause$lambda$0(View view, k1 k1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(k1Var, "windowInsets");
        i4.e eVarG = k1Var.g(k1.r.i() | k1.r.c() | k1.r.d());
        Intrinsics.checkNotNullExpressionValue(eVarG, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), eVarG.b, view.getPaddingRight(), view.getPaddingBottom());
        return k1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1 onResume$lambda$0(View view, k1 k1Var) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(k1Var, "windowInsets");
        Intrinsics.checkNotNullExpressionValue(k1Var.g(k1.r.i() | k1.r.c() | k1.r.d()), "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        return k1Var;
    }

    private final Pair<String, String> parseErrorResponse(String errorMessage) {
        String asString;
        String asString2;
        if (errorMessage != null) {
            try {
                if (errorMessage.length() != 0) {
                    Gson gson = this.gson;
                    JsonObject jsonObject = (JsonObject) (gson == null ? gson.fromJson(errorMessage, JsonObject.class) : GsonInstrumentation.fromJson(gson, errorMessage, JsonObject.class));
                    JsonElement jsonElement = jsonObject.get("errorCode");
                    if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                        asString = "500";
                    }
                    JsonElement jsonElement2 = jsonObject.get("httpCode");
                    if (jsonElement2 == null || (asString2 = jsonElement2.getAsString()) == null) {
                        asString2 = "500";
                    }
                    return new Pair<>(asString, asString2);
                }
            } catch (Exception e) {
                LogInstrumentation.e(TAG, "Failed to parse error response: " + errorMessage, e);
                return new Pair<>("500", "500");
            }
        }
        return new Pair<>("500", "500");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void retrieveTranslations() {
        HKDLARTranslationManager.INSTANCE.retrieveTranslations(this.apiBaseURL, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void sendIsLoggedIn() {
        Boolean boolIsA2SAccessTokenLoggedIn = HKDLProfileUtils.isA2SAccessTokenLoggedIn(this);
        HKDLARUnityUtils.Companion companion = HKDLARUnityUtils.INSTANCE;
        Intrinsics.checkNotNull(boolIsA2SAccessTokenLoggedIn);
        companion.sendIsLoggedIn(boolIsA2SAccessTokenLoggedIn.booleanValue());
    }

    public static final void setArWorld(String str) {
        INSTANCE.setArWorld(str);
    }

    public static final void setEntryPt(String str) {
        INSTANCE.setEntryPt(str);
    }

    private final void setMapPermission(boolean isGranted) {
        getMapFeatureToggle().b(isGranted);
        HKDLARUnityUtils.INSTANCE.setBaiduMapPermissionResponse(isGranted);
    }

    public static final void setName(String str) {
        INSTANCE.setName(str);
    }

    public static final void setPOI(String str) {
        INSTANCE.setPOI(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPopUpFragment() {
        if (getSupportFragmentManager().R0() || getSupportFragmentManager().Z0() || this.popUpFragment != null) {
            return;
        }
        HKDLARLoginPopUpFragment hKDLARLoginPopUpFragment = new HKDLARLoginPopUpFragment();
        this.popUpFragment = hKDLARLoginPopUpFragment;
        Intrinsics.checkNotNull(hKDLARLoginPopUpFragment);
        hKDLARLoginPopUpFragment.setListener(new HKDLARLoginPopUpFragmentListener() { // from class: com.disney.hkdlar.activities.HKDLARUnityActivity.showPopUpFragment.1
            @Override // com.disney.hkdlar.activities.HKDLARLoginPopUpFragmentListener
            public void cancelClick(HKDLARLoginPopUpFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                LogInstrumentation.d(HKDLARUnityActivity.TAG, "cancelClick");
                HKDLARUnityActivity.this.finish();
            }

            @Override // com.disney.hkdlar.activities.HKDLARLoginPopUpFragmentListener
            public void loginOrSignUpClick(HKDLARLoginPopUpFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                LogInstrumentation.d(HKDLARUnityActivity.TAG, "loginOrSignUpClick");
                com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.d) HKDLARUnityActivity.this).navigator;
                LightBoxNavigationEntry.Builder builderForSignIn = LightBoxNavigationEntry.Companion.getBuilderForSignIn();
                final HKDLARUnityActivity hKDLARUnityActivity = HKDLARUnityActivity.this;
                cVar.o(builderForSignIn.withCallbacks(new LightBoxCallbacks() { // from class: com.disney.hkdlar.activities.HKDLARUnityActivity$showPopUpFragment$1$loginOrSignUpClick$1
                    public boolean onCancel() {
                        LogInstrumentation.d(HKDLARUnityActivity.TAG, "onCancel");
                        return true;
                    }

                    public boolean onError() {
                        LogInstrumentation.d(HKDLARUnityActivity.TAG, "onError");
                        return true;
                    }

                    public boolean onSuccess() {
                        LogInstrumentation.d(HKDLARUnityActivity.TAG, "onSuccess");
                        hKDLARUnityActivity.startUnity();
                        return true;
                    }
                }).build());
            }

            @Override // com.disney.hkdlar.activities.HKDLARLoginPopUpFragmentListener
            public void skipClick(HKDLARLoginPopUpFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                LogInstrumentation.d(HKDLARUnityActivity.TAG, "skipClick");
                HKDLARUnityActivity.this.startUnity();
            }
        });
        HKDLARLoginPopUpFragment hKDLARLoginPopUpFragment2 = this.popUpFragment;
        Intrinsics.checkNotNull(hKDLARLoginPopUpFragment2);
        hKDLARLoginPopUpFragment2.show(getSupportFragmentManager(), HKDLARLoginPopUpFragment.INSTANCE.getTAG());
    }

    private final void showUnityFragment() {
        HKDLARUnityFragment hKDLARUnityFragment;
        if (getSupportFragmentManager().R0() || (hKDLARUnityFragment = this.unityFragment) == null) {
            return;
        }
        Intrinsics.checkNotNull(hKDLARUnityFragment);
        if (!hKDLARUnityFragment.isAdded() || this.loadingFragment.isRemoving()) {
            return;
        }
        m0 m0VarR = getSupportFragmentManager().r();
        HKDLARUnityFragment hKDLARUnityFragment2 = this.unityFragment;
        Intrinsics.checkNotNull(hKDLARUnityFragment2);
        m0VarR.B(hKDLARUnityFragment2).s(this.loadingFragment).l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void signInActivityLauncher$lambda$0(HKDLARUnityActivity hKDLARUnityActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "result");
        int iB = activityResult.b();
        String str = C4Constants.LogDomain.DEFAULT;
        if (iB != -1) {
            hKDLARUnityActivity.doLogout();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("code", 401);
            jsonObject.addProperty(C4Replicator.REPLICATOR_AUTH_TOKEN, C4Constants.LogDomain.DEFAULT);
            Gson gson = hKDLARUnityActivity.gson;
            String json = gson == null ? gson.toJson(jsonObject) : GsonInstrumentation.toJson(gson, jsonObject);
            HKDLARUnityUtils.Companion companion = HKDLARUnityUtils.INSTANCE;
            Intrinsics.checkNotNull(json);
            companion.sendLoginResponse(json);
            return;
        }
        LogInstrumentation.d(TAG, "login RESULT_OK");
        Intent intentA = activityResult.a();
        String stringExtra = intentA != null ? intentA.getStringExtra("PREFERENCE_KEY_PROFILE_A2S_ACCESS_TOKEN") : null;
        HKDLProfileUtils.storeProfileA2SAccessToken(hKDLARUnityActivity, stringExtra);
        LogInstrumentation.d(TAG, "try peek updated token: " + HKDLProfileUtils.getProfileAccessToken(hKDLARUnityActivity));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("code", 200);
        if (stringExtra != null) {
            str = stringExtra;
        }
        jsonObject2.addProperty(C4Replicator.REPLICATOR_AUTH_TOKEN, str);
        Gson gson2 = hKDLARUnityActivity.gson;
        String json2 = gson2 == null ? gson2.toJson(jsonObject2) : GsonInstrumentation.toJson(gson2, jsonObject2);
        HKDLARUnityUtils.Companion companion2 = HKDLARUnityUtils.INSTANCE;
        Intrinsics.checkNotNull(json2);
        companion2.sendLoginResponse(json2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startUnity() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this;
        HKDLARUnityUtils.Companion companion = HKDLARUnityUtils.INSTANCE;
        if (companion.getUnityLoaded()) {
            addUnityFragment();
        } else {
            companion.createUnityPlayer(new IUnityPlayerLifecycleEvents() { // from class: com.disney.hkdlar.activities.HKDLARUnityActivity.startUnity.1
                public void onUnityPlayerQuitted() {
                    LogInstrumentation.d(HKDLARUnityActivity.TAG, "onUnityPlayerQuit");
                }

                public void onUnityPlayerUnloaded() {
                    LogInstrumentation.d(HKDLARUnityActivity.TAG, "onUnityPlayerUnloaded");
                }
            }, new OnCreateUnityViewCallback() { // from class: com.disney.hkdlar.activities.HKDLARUnityActivity.startUnity.2
                @Override // com.disney.hkdlar.unity.interfaces.OnCreateUnityViewCallback
                public void onReady() {
                    HKDLARUnityActivity hKDLARUnityActivity = HKDLARUnityActivity.this;
                    HKDLARUnityUtils.Companion companion2 = HKDLARUnityUtils.INSTANCE;
                    hKDLARUnityActivity.mUnityPlayer = companion2.getUnityPlayer();
                    LogInstrumentation.d(HKDLARUnityActivity.TAG, "onReady");
                    HKDLARUnityActivity.this.addUnityFragment();
                    companion2.resume();
                    companion2.pause();
                    companion2.resume();
                    companion2.setCDNBaseURL(HKDLARUnityActivity.this.cdnBaseURL);
                    companion2.setUnityLanguage(HKDLARUnityActivity.this.getLocale());
                    companion2.setARWorld(HKDLARUnityActivity.INSTANCE.getArWorld());
                    if (HKDLProfileUtils.isLoggedIn((Context) objectRef.element).booleanValue()) {
                        companion2.setLoggedIn();
                    } else {
                        companion2.setGuest();
                    }
                }
            });
        }
    }

    public final qm.j getAnalyticsHelper() {
        qm.j jVar = this.analyticsHelper;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    public final HKDLAREnvironment getEnvironment() {
        HKDLAREnvironment hKDLAREnvironment = this.environment;
        if (hKDLAREnvironment != null) {
            return hKDLAREnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("environment");
        return null;
    }

    public final HKDLARHttpAPI getHkdlarHttpAPI() {
        HKDLARHttpAPI hKDLARHttpAPI = this.hkdlarHttpAPI;
        if (hKDLARHttpAPI != null) {
            return hKDLARHttpAPI;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hkdlarHttpAPI");
        return null;
    }

    public final l getLocationMonitor() {
        l lVar = this.locationMonitor;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
        return null;
    }

    public final o80.b getMapFeatureToggle() {
        o80.b bVar = this.mapFeatureToggle;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapFeatureToggle");
        return null;
    }

    public final HKDLRetrofitManager getRetrofitManager() {
        HKDLRetrofitManager hKDLRetrofitManager = this.retrofitManager;
        if (hKDLRetrofitManager != null) {
            return hKDLRetrofitManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("retrofitManager");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        this.coreManager = ((HKDLCoreComponentProvider) applicationContext).getHKDLCoreComponent().manager();
        String stringExtra = getIntent().getStringExtra("EntryPt");
        String str = C4Constants.LogDomain.DEFAULT;
        if (stringExtra == null) {
            stringExtra = C4Constants.LogDomain.DEFAULT;
        }
        EntryPt = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(CommerceConstants.DEEPLINK_PARAM_POI);
        if (stringExtra2 == null) {
            stringExtra2 = C4Constants.LogDomain.DEFAULT;
        }
        POI = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("name");
        if (stringExtra3 != null) {
            str = stringExtra3;
        }
        Name = str;
        setContentView(R.layout.activity_unity);
        HKDLARUnityUtils.INSTANCE.addUnityEventListener(this);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.hkdlar.HKDLARComponentProvider");
        HKDLARComponent hKDLARComponent = ((HKDLARComponentProvider) application).getHKDLARComponent();
        Intrinsics.checkNotNullExpressionValue(hKDLARComponent, "getHKDLARComponent(...)");
        hKDLARComponent.inject(this);
    }

    protected void onDestroy() {
        HKDLARUnityUtils.INSTANCE.removeUnityEventListener(this);
        this.unityFragment = null;
        super/*androidx.appcompat.app.d*/.onDestroy();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlar.unity.interfaces.HKDLARUnityEventListener
    public void onMessage(JsonObject message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LogInstrumentation.d(TAG, "onMessage: " + message);
        try {
            String asString = message.get("action").getAsString();
            if (asString != null) {
                switch (asString.hashCode()) {
                    case -1446606216:
                        if (asString.equals("LoadCollectibleConfig")) {
                            loadCollectibleConfig();
                            return;
                        }
                        break;
                    case -1379463007:
                        if (asString.equals("GetUserFeatureFlag")) {
                            getUserFeatureFlags();
                            return;
                        }
                        break;
                    case -1358347259:
                        if (asString.equals("GetFilterCollectableIDMappingJSON")) {
                            getCollectibleIDMappings();
                            return;
                        }
                        break;
                    case -1091322787:
                        if (asString.equals("SetBaiduMapPermissionRequest")) {
                            setMapPermission(message.get("value").getAsBoolean());
                            return;
                        }
                        break;
                    case -1074124367:
                        if (asString.equals("IsLoggedIn")) {
                            sendIsLoggedIn();
                            return;
                        }
                        break;
                    case -822826626:
                        if (asString.equals("DoLogin")) {
                            doLogin$default(this, false, 1, null);
                            return;
                        }
                        break;
                    case -587232275:
                        if (asString.equals("AnalyticEvent")) {
                            String asString2 = message.get("value").getAsString();
                            Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
                            LogInstrumentation.d(TAG, "AnalyticEvent: " + StringsKt.replace$default(asString2, '\"', '\"', false, 4, (Object) null));
                            Gson gson = this.gson;
                            String asString3 = message.get("value").getAsString();
                            Intrinsics.checkNotNullExpressionValue(asString3, "getAsString(...)");
                            String strReplace$default = StringsKt.replace$default(asString3, '\"', '\'', false, 4, (Object) null);
                            LinkedHashMap linkedHashMap = (LinkedHashMap) (gson == null ? gson.fromJson(strReplace$default, LinkedHashMap.class) : GsonInstrumentation.fromJson(gson, strReplace$default, LinkedHashMap.class));
                            LogInstrumentation.d(TAG, "AnalyticEvent: " + linkedHashMap);
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            Intrinsics.checkNotNull(linkedHashMap);
                            Object obj = linkedHashMap.get(MethodChannelParams.DATA);
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                            if (((Map) obj).containsKey("category")) {
                                Object obj2 = linkedHashMap.get(MethodChannelParams.DATA);
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                                Object obj3 = ((Map) obj2).get("category");
                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                linkedHashMap2.put("link.category", (String) obj3);
                            }
                            Objects.toString(linkedHashMap.get("trackType"));
                            if (Intrinsics.areEqual(linkedHashMap.get("trackType"), "state")) {
                                HKDLARAnalyticsUtils.Companion companion = HKDLARAnalyticsUtils.INSTANCE;
                                qm.j analyticsHelper = getAnalyticsHelper();
                                Intrinsics.checkNotNull(analyticsHelper);
                                Object obj4 = linkedHashMap.get("name");
                                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                                String simpleName = HKDLARUnityActivity.class.getSimpleName();
                                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                                companion.trackState(analyticsHelper, (String) obj4, simpleName, linkedHashMap2);
                                return;
                            }
                            if (Intrinsics.areEqual(linkedHashMap.get("trackType"), "action")) {
                                HKDLARAnalyticsUtils.Companion companion2 = HKDLARAnalyticsUtils.INSTANCE;
                                qm.j analyticsHelper2 = getAnalyticsHelper();
                                Intrinsics.checkNotNull(analyticsHelper2);
                                Object obj5 = linkedHashMap.get("name");
                                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                                companion2.trackAction(analyticsHelper2, (String) obj5, linkedHashMap2);
                                return;
                            }
                            return;
                        }
                        break;
                    case -81961096:
                        if (asString.equals("APICall")) {
                            kotlinx.coroutines.i.d(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new C03151(message, null), 3, (Object) null);
                            return;
                        }
                        break;
                    case -77504387:
                        if (asString.equals("CloseUnity")) {
                            finish();
                            return;
                        }
                        break;
                    case 262184469:
                        if (asString.equals("DoLogout")) {
                            doLogout();
                            return;
                        }
                        break;
                    case 955627960:
                        if (asString.equals("UnityInitializeFinish")) {
                            return;
                        }
                        break;
                    case 1351845131:
                        if (asString.equals("GetLocation")) {
                            getLocation();
                            return;
                        }
                        break;
                    case 1496317186:
                        if (asString.equals("CloseNativeLoader")) {
                            showUnityFragment();
                            return;
                        }
                        break;
                    case 1965515753:
                        if (asString.equals("GetBaiduMapPermissionRequest")) {
                            getMapPermission();
                            return;
                        }
                        break;
                }
            }
            LogInstrumentation.d(TAG, "onMessage: " + message.get("action").getAsString() + " not handled");
        } catch (Exception e) {
            LogInstrumentation.e(TAG, "onMessage: " + e);
        }
    }

    protected void onPause() {
        super.onPause();
        androidx.core.view.q0.y0(findViewById(android.R.id.content), new androidx.core.view.c0() { // from class: com.disney.hkdlar.activities.e
            public final k1 b(View view, k1 k1Var) {
                return HKDLARUnityActivity.onPause$lambda$0(view, k1Var);
            }
        });
    }

    protected void onResume() {
        super.onResume();
        androidx.core.view.q0.y0(findViewById(android.R.id.content), new androidx.core.view.c0() { // from class: com.disney.hkdlar.activities.d
            public final k1 b(View view, k1 k1Var) {
                return HKDLARUnityActivity.onResume$lambda$0(view, k1Var);
            }
        });
    }

    @Override // com.disney.hkdlar.unity.interfaces.HKDLARUnityEventListener
    public void onSceneLoaded(String name, int buildIndex, boolean isLoaded, boolean isValid) {
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = new StringBuilder();
        sb.append("onSceneLoaded: name ");
        sb.append(name);
        sb.append(", builtIdx ");
        sb.append(buildIndex);
        sb.append(", isLoaded ");
        sb.append(isLoaded);
        sb.append(", isValid ");
        sb.append(isValid);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        super.onStart();
        HKDLProfileConfiguration hKDLProfileConfiguration = this.hkdlProfileConfiguration;
        this.hkdlProfileServicesProvider = hKDLProfileConfiguration != null ? hKDLProfileConfiguration.getHkdllProfileServiceProvider() : null;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this;
        this.apiBaseURL = getEnvironment().getARAPIBaseUrl();
        this.cdnBaseURL = getEnvironment().getARCDNBaseUrl();
        retrieveTranslations();
        String str = CPU_ARCH;
        StringBuilder sb = new StringBuilder();
        sb.append("CPU Arch: ");
        sb.append(str);
        boolean z = true;
        boolean z2 = this.googleApiAvailability.isGooglePlayServicesAvailable(this) != 0;
        try {
            if (getPackageManager().getPackageInfo("com.google.ar.core", 0) != null) {
                z = false;
            }
        } catch (Exception unused) {
            LogInstrumentation.d(TAG, "ARCore not installed");
        }
        if (Intrinsics.areEqual(CPU_ARCH, "aarch64") && !z2 && !z) {
            HKDLARUnityUtils.INSTANCE.setActivity(this);
            HKDLCoreManager hKDLCoreManager = this.coreManager;
            Intrinsics.checkNotNull(hKDLCoreManager);
            kotlinx.coroutines.i.d(c0.a(getLifecycle()), (CoroutineContext) null, (r0) null, new AnonymousClass2(hKDLCoreManager.getCommonResource(), this, objectRef, null), 3, (Object) null);
            return;
        }
        LogInstrumentation.d(TAG, "AR not supported");
        AlertDialog.Builder cancelable = new AlertDialog.Builder(this).setCancelable(false);
        String translation = HKDLARTranslationManager.INSTANCE.getTranslation(getLocale(), "feature_not_supported_android");
        if (translation == null) {
            translation = "Error";
        }
        cancelable.setMessage(translation).setPositiveButton("OK", new DialogInterface.OnClickListener() { // from class: com.disney.hkdlar.activities.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.finish();
            }
        }).show();
    }

    public final void setAnalyticsHelper(qm.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<set-?>");
        this.analyticsHelper = jVar;
    }

    public final void setEnvironment(HKDLAREnvironment hKDLAREnvironment) {
        Intrinsics.checkNotNullParameter(hKDLAREnvironment, "<set-?>");
        this.environment = hKDLAREnvironment;
    }

    public final void setHkdlarHttpAPI(HKDLARHttpAPI hKDLARHttpAPI) {
        Intrinsics.checkNotNullParameter(hKDLARHttpAPI, "<set-?>");
        this.hkdlarHttpAPI = hKDLARHttpAPI;
    }

    public final void setLocationMonitor(l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.locationMonitor = lVar;
    }

    public final void setMapFeatureToggle(o80.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.mapFeatureToggle = bVar;
    }

    public final void setRetrofitManager(HKDLRetrofitManager hKDLRetrofitManager) {
        Intrinsics.checkNotNullParameter(hKDLRetrofitManager, "<set-?>");
        this.retrofitManager = hKDLRetrofitManager;
    }

    @JvmStatic
    public static final Intent createIntent(Context context, String str) {
        return INSTANCE.createIntent(context, str);
    }

    @JvmStatic
    public static final Intent createIntent(Context context, String str, Map<String, String> map) {
        return INSTANCE.createIntent(context, str, map);
    }
}
