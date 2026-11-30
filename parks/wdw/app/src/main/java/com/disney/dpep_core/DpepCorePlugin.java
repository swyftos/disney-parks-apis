package com.disney.dpep_core;

import android.app.Application;
import android.content.Context;
import android.location.Location;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_core.di.ClientIdProvider;
import com.disney.dpep_core.di.DpepCoreSubComponent;
import com.disney.dpep_core.di.DpepCoreSubComponentProvider;
import com.disney.dpep_core.di.DynamicBrandProvider;
import com.disney.dpep_core.ffi.DpepCoreFFI;
import com.disney.dpep_core.location.DpepCoreLocationRepository;
import com.disney.dpep_core.location.LocationExtensionsKt;
import com.disney.dpep_core.location.LocationStreamHandler;
import com.disney.dpep_core.utils.AppInstanceIdProvider;
import com.disney.dpep_core.utils.CoreUtils;
import com.disney.id.android.core.deviceregistration.Defaults;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.ui.BiometricActivity;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commons.b;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.settings.f;
import com.disney.wdpro.commons.utils.e;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\tR\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u00109\u001a\u0002068\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u00108¨\u0006:"}, d2 = {"Lcom/disney/dpep_core/DpepCorePlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", C4Constants.LogDomain.DEFAULT, "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "Lio/flutter/plugin/common/MethodCall;", "call", "Lio/flutter/plugin/common/MethodChannel$Result;", UXProxyConstants.Telemetry.RESULT_KEY, "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "binding", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodChannel;", "channel", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/EventChannel;", "locationEventChannel", "Lio/flutter/plugin/common/EventChannel;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/content/Context;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/commons/settings/f;", "secretConfig", "Lcom/disney/wdpro/commons/settings/f;", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/dpep_core/utils/AppInstanceIdProvider;", "appInstanceIdProvider", "Lcom/disney/dpep_core/utils/AppInstanceIdProvider;", "Lcom/disney/wdpro/commons/i18n/a;", "disneyLocale", "Lcom/disney/wdpro/commons/i18n/a;", "Lcom/disney/dpep_core/location/DpepCoreLocationRepository;", "locationRepository", "Lcom/disney/dpep_core/location/DpepCoreLocationRepository;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/commons/utils/e;", "commonLocationUtils", "Lcom/disney/wdpro/commons/utils/e;", C4Constants.LogDomain.DEFAULT, "DEVICE_OS", "Ljava/lang/String;", "LOCATION_UPDATES_TAG", "dpep_core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DpepCorePlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {

    @NotNull
    private final String DEVICE_OS = Defaults.PLATFORM;

    @NotNull
    private final String LOCATION_UPDATES_TAG = "dpep_core_flutter_location_updates";
    private AppInstanceIdProvider appInstanceIdProvider;
    private MethodChannel channel;
    private e commonLocationUtils;
    private Context context;
    private a disneyLocale;
    private EventChannel locationEventChannel;
    private l locationMonitor;
    private DpepCoreLocationRepository locationRepository;
    private n parkAppConfiguration;
    private RemoteConfiguration remoteConfiguration;
    private p0 scope;
    private f secretConfig;

    /* JADX INFO: renamed from: com.disney.dpep_core.DpepCorePlugin$onMethodCall$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.dpep_core.DpepCorePlugin$onMethodCall$1", f = "DpepCorePlugin.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MethodChannel.Result $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MethodChannel.Result result, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = result;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DpepCorePlugin.this.new AnonymousClass1(this.$result, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoreUtils coreUtils = CoreUtils.INSTANCE;
            f fVar = DpepCorePlugin.this.secretConfig;
            if (fVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("secretConfig");
                fVar = null;
            }
            this.$result.success(MapsKt.mapOf(new Pair[]{TuplesKt.to("name", coreUtils.retrieveEnvironmentName(fVar.getSelectedEnvironment())), TuplesKt.to("couchbaseEnvironment", "none")}));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.dpep_core.DpepCorePlugin$onMethodCall$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.dpep_core.DpepCorePlugin$onMethodCall$2", f = "DpepCorePlugin.kt", i = {}, l = {142}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MethodChannel.Result $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(MethodChannel.Result result, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$result = result;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DpepCorePlugin.this.new AnonymousClass2(this.$result, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DpepCoreLocationRepository dpepCoreLocationRepository = DpepCorePlugin.this.locationRepository;
                if (dpepCoreLocationRepository == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationRepository");
                    dpepCoreLocationRepository = null;
                }
                this.label = 1;
                obj = dpepCoreLocationRepository.countryCodeForCurrentLocation(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$result.success((String) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.dpep_core.DpepCorePlugin$onMethodCall$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.dpep_core.DpepCorePlugin$onMethodCall$3", f = "DpepCorePlugin.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MethodChannel.Result $result;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(MethodChannel.Result result, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$result = result;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DpepCorePlugin.this.new AnonymousClass3(this.$result, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DpepCoreLocationRepository dpepCoreLocationRepository = DpepCorePlugin.this.locationRepository;
                if (dpepCoreLocationRepository == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("locationRepository");
                    dpepCoreLocationRepository = null;
                }
                this.label = 1;
                obj = dpepCoreLocationRepository.enteredRegions(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$result.success(CollectionsKt.toList((Iterable) obj));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        System.loadLibrary("dpep_core_ffi");
        this.channel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "dpep_core");
        this.locationEventChannel = new EventChannel(flutterPluginBinding.getBinaryMessenger(), "dpep_core/location_updates");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
        MethodChannel methodChannel = this.channel;
        n nVar = null;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(this);
        this.scope = q0.a(i2.b((f2) null, 1, (Object) null).plus(g1.c()));
        try {
            b applicationContext2 = flutterPluginBinding.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type android.app.Application");
            com.disney.wdpro.commons.a aVarR = ((Application) applicationContext2).r();
            this.secretConfig = aVarR.b();
            this.parkAppConfiguration = aVarR.d();
            this.locationMonitor = aVarR.getLocationMonitor();
            this.commonLocationUtils = aVarR.c();
            Context applicationContext3 = flutterPluginBinding.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext3, "null cannot be cast to non-null type android.app.Application");
            DpepCoreSubComponent dpepCoreSubComponent = ((DpepCoreSubComponentProvider) ((Application) applicationContext3)).getDpepCoreSubComponent();
            this.locationRepository = dpepCoreSubComponent.getLocationRepository();
            this.remoteConfiguration = dpepCoreSubComponent.getRemoteConfiguration();
            Context context = this.context;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
                context = null;
            }
            n nVar2 = this.parkAppConfiguration;
            if (nVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
                nVar2 = null;
            }
            this.appInstanceIdProvider = new AppInstanceIdProvider(context, nVar2.c().name());
            this.disneyLocale = aVarR.a();
        } catch (Exception e) {
            ExceptionsKt.stackTraceToString(e);
        }
        EventChannel eventChannel = this.locationEventChannel;
        if (eventChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationEventChannel");
            eventChannel = null;
        }
        l lVar = this.locationMonitor;
        if (lVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
            lVar = null;
        }
        eventChannel.setStreamHandler(new LocationStreamHandler(lVar, this.LOCATION_UPDATES_TAG));
        try {
            DpepCoreFFI dpepCoreFFI = DpepCoreFFI.INSTANCE;
            RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
            if (remoteConfiguration == null) {
                Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
                remoteConfiguration = null;
            }
            n nVar3 = this.parkAppConfiguration;
            if (nVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
            } else {
                nVar = nVar3;
            }
            dpepCoreFFI.initialize(remoteConfiguration, nVar);
        } catch (Exception e2) {
            ExceptionsKt.stackTraceToString(e2);
        }
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        EventChannel eventChannel = this.locationEventChannel;
        if (eventChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationEventChannel");
            eventChannel = null;
        }
        eventChannel.setStreamHandler((EventChannel.StreamHandler) null);
        l lVar = this.locationMonitor;
        if (lVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
            lVar = null;
        }
        lVar.e(this.LOCATION_UPDATES_TAG);
        p0 p0Var = this.scope;
        if (p0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scope");
            p0Var = null;
        }
        q0.f(p0Var, (CancellationException) null, 1, (Object) null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        p0 p0Var;
        p0 p0Var2;
        p0 p0Var3;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        String str = call.method;
        if (str != null) {
            int iHashCode = str.hashCode();
            RemoteConfiguration remoteConfiguration = C4Constants.LogDomain.DEFAULT;
            RemoteConfiguration oAuthClientId = null;
            switch (iHashCode) {
                case -1836812771:
                    if (str.equals("oAuthClientId")) {
                        Context context = this.context;
                        if (context == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
                            context = null;
                        }
                        Object applicationContext = context.getApplicationContext();
                        ClientIdProvider clientIdProvider = applicationContext instanceof ClientIdProvider ? (ClientIdProvider) applicationContext : null;
                        oAuthClientId = clientIdProvider != null ? clientIdProvider.getOAuthClientId() : null;
                        if (oAuthClientId != null) {
                            remoteConfiguration = oAuthClientId;
                        }
                        result.success(remoteConfiguration);
                        return;
                    }
                    break;
                case -1650002546:
                    if (str.equals("parkVersion")) {
                        RemoteConfiguration remoteConfiguration2 = this.parkAppConfiguration;
                        if (remoteConfiguration2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
                        } else {
                            oAuthClientId = remoteConfiguration2;
                        }
                        String strF = oAuthClientId.f();
                        Intrinsics.checkNotNullExpressionValue(strF, "getAppVersionName(...)");
                        result.success(strF);
                        return;
                    }
                    break;
                case -1613589672:
                    if (str.equals(BiometricActivity.EXTRA_LANGUAGE)) {
                        a aVar = this.disneyLocale;
                        if (aVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disneyLocale");
                            aVar = null;
                        }
                        String strA = aVar.a();
                        RemoteConfiguration remoteConfiguration3 = this.disneyLocale;
                        if (remoteConfiguration3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disneyLocale");
                        } else {
                            oAuthClientId = remoteConfiguration3;
                        }
                        String lowerCase = (strA + "-" + oAuthClientId.c()).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        result.success(lowerCase);
                        return;
                    }
                    break;
                case -1050079643:
                    if (str.equals("parkContext")) {
                        RemoteConfiguration remoteConfiguration4 = this.parkAppConfiguration;
                        if (remoteConfiguration4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
                        } else {
                            oAuthClientId = remoteConfiguration4;
                        }
                        result.success(oAuthClientId.c().name());
                        return;
                    }
                    break;
                case -982364088:
                    if (str.equals("countryCodeForCurrentLocation")) {
                        p0 p0Var4 = this.scope;
                        if (p0Var4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scope");
                            p0Var = null;
                        } else {
                            p0Var = p0Var4;
                        }
                        i.d(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass2(result, null), 3, (Object) null);
                        return;
                    }
                    break;
                case -934795532:
                    if (str.equals("region")) {
                        a aVar2 = this.disneyLocale;
                        if (aVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disneyLocale");
                            aVar2 = null;
                        }
                        String strA2 = aVar2.a();
                        RemoteConfiguration remoteConfiguration5 = this.disneyLocale;
                        if (remoteConfiguration5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("disneyLocale");
                        } else {
                            oAuthClientId = remoteConfiguration5;
                        }
                        result.success(strA2 + "_" + oAuthClientId.c());
                        return;
                    }
                    break;
                case -603780584:
                    if (str.equals("getCurrentLocation")) {
                        Boolean bool = (Boolean) call.argument("highAccuracy");
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                        l lVar = this.locationMonitor;
                        if (lVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
                            lVar = null;
                        }
                        lVar.b(!zBooleanValue);
                        l lVar2 = this.locationMonitor;
                        if (lVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
                            lVar2 = null;
                        }
                        Location locationC = lVar2.c(true);
                        result.success(locationC != null ? LocationExtensionsKt.toMap(locationC) : null);
                        return;
                    }
                    break;
                case -336200101:
                    if (str.equals("lightboxClientId")) {
                        Context context2 = this.context;
                        if (context2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
                            context2 = null;
                        }
                        Object applicationContext2 = context2.getApplicationContext();
                        ClientIdProvider clientIdProvider2 = applicationContext2 instanceof ClientIdProvider ? (ClientIdProvider) applicationContext2 : null;
                        oAuthClientId = clientIdProvider2 != null ? clientIdProvider2.getLightboxClientId() : null;
                        if (oAuthClientId != null) {
                            remoteConfiguration = oAuthClientId;
                        }
                        result.success(remoteConfiguration);
                        return;
                    }
                    break;
                case -85904877:
                    if (str.equals("environment")) {
                        p0 p0Var5 = this.scope;
                        if (p0Var5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scope");
                            p0Var2 = null;
                        } else {
                            p0Var2 = p0Var5;
                        }
                        i.d(p0Var2, (CoroutineContext) null, (r0) null, new AnonymousClass1(result, null), 3, (Object) null);
                        return;
                    }
                    break;
                case -3531668:
                    if (str.equals("getLastKnownLocation")) {
                        Boolean bool2 = (Boolean) call.argument("refresh");
                        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                        l lVar3 = this.locationMonitor;
                        if (lVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
                            lVar3 = null;
                        }
                        Location locationC2 = lVar3.c(zBooleanValue2);
                        result.success(locationC2 != null ? LocationExtensionsKt.toMap(locationC2) : null);
                        return;
                    }
                    break;
                case 93028124:
                    if (str.equals("appId")) {
                        RemoteConfiguration remoteConfiguration6 = this.appInstanceIdProvider;
                        if (remoteConfiguration6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("appInstanceIdProvider");
                        } else {
                            oAuthClientId = remoteConfiguration6;
                        }
                        result.success(oAuthClientId.getAppId());
                        return;
                    }
                    break;
                case 93997959:
                    if (str.equals("brand")) {
                        Context context3 = this.context;
                        if (context3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException(OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
                            context3 = null;
                        }
                        Object applicationContext3 = context3.getApplicationContext();
                        DynamicBrandProvider dynamicBrandProvider = applicationContext3 instanceof DynamicBrandProvider ? (DynamicBrandProvider) applicationContext3 : null;
                        String currentBrand = dynamicBrandProvider != null ? dynamicBrandProvider.getCurrentBrand() : null;
                        if (currentBrand != null) {
                            result.success(currentBrand);
                            return;
                        }
                        RemoteConfiguration remoteConfiguration7 = this.parkAppConfiguration;
                        if (remoteConfiguration7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
                        } else {
                            oAuthClientId = remoteConfiguration7;
                        }
                        String lowerCase2 = oAuthClientId.c().toString().toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        result.success(lowerCase2);
                        return;
                    }
                    break;
                case 356040619:
                    if (str.equals("isLocationServiceEnabled")) {
                        RemoteConfiguration remoteConfiguration8 = this.locationMonitor;
                        if (remoteConfiguration8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
                        } else {
                            oAuthClientId = remoteConfiguration8;
                        }
                        result.success(Boolean.valueOf(oAuthClientId.c(true) != null));
                        return;
                    }
                    break;
                case 761637971:
                    if (str.equals("requestLocationPermission")) {
                        result.success((Object) null);
                        return;
                    }
                    break;
                case 797365787:
                    if (str.equals("configurationValue")) {
                        String str2 = (String) call.argument("key");
                        if (str2 == null) {
                            result.success((Object) null);
                            return;
                        }
                        RemoteConfiguration remoteConfiguration9 = this.remoteConfiguration;
                        if (remoteConfiguration9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
                        } else {
                            oAuthClientId = remoteConfiguration9;
                        }
                        result.success(oAuthClientId.getAsType(str2, Object.class));
                        return;
                    }
                    break;
                case 1032605385:
                    if (str.equals("isUserOnProperty")) {
                        e eVar = this.commonLocationUtils;
                        if (eVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("commonLocationUtils");
                            eVar = null;
                        }
                        result.success(Boolean.valueOf(e.b(eVar, false, true, 1, (Object) null)));
                        return;
                    }
                    break;
                case 1109191354:
                    if (str.equals("deviceOS")) {
                        result.success(this.DEVICE_OS);
                        return;
                    }
                    break;
                case 1394986632:
                    if (str.equals("enteredRegions")) {
                        p0 p0Var6 = this.scope;
                        if (p0Var6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scope");
                            p0Var3 = null;
                        } else {
                            p0Var3 = p0Var6;
                        }
                        i.d(p0Var3, (CoroutineContext) null, (r0) null, new AnonymousClass3(result, null), 3, (Object) null);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }
}
