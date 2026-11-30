package rk;

import android.app.Application;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commons.settings.f;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u00012\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\rJ%\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\rJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010#¨\u0006%"}, d2 = {"Lrk/a;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/plugin/common/MethodChannel$Result;", UXProxyConstants.Telemetry.RESULT_KEY, C4Constants.LogDomain.DEFAULT, "b", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lio/flutter/plugin/common/MethodCall;", "call", "d", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "c", "e", "Lcom/disney/wdpro/commons/settings/f;", "config", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "a", "(Lcom/disney/wdpro/commons/settings/f;)Ljava/util/Map;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "binding", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onMethodCall", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodChannel;", "Lio/flutter/plugin/common/MethodChannel;", "methodChannel", "Lrk/b;", "Lrk/b;", "settingsBridge", "Lcom/disney/wdpro/commons/settings/f;", "baseSecretConfig", "dpep_secret_settings_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private MethodChannel methodChannel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private b settingsBridge;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private f baseSecretConfig;

    private final Map<String, Object> a(f config) {
        Pair pair = TuplesKt.to("logLevel", Integer.valueOf(config.getLogLevel()));
        Pair pair2 = TuplesKt.to("softLaunchEnabled", Boolean.valueOf(config.getSoftLaunchEnabled()));
        Pair pair3 = TuplesKt.to("displayPropertyBoundsEnabled", Boolean.valueOf(config.getDisplayPropertyBoundsEnabled()));
        Pair pair4 = TuplesKt.to("forceConnectivityInterceptorFailure", Boolean.valueOf(config.getForceConnectivityInterceptorFailure()));
        String localCouchbaseUrl = config.getLocalCouchbaseUrl();
        if (localCouchbaseUrl == null) {
            localCouchbaseUrl = C4Constants.LogDomain.DEFAULT;
        }
        return MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to("localCouchbaseUrl", localCouchbaseUrl), TuplesKt.to("locationMock", config.getLocationMock())});
    }

    private final void b(MethodChannel.Result result) {
        try {
            b bVar = this.settingsBridge;
            if (bVar != null) {
                result.success(bVar.a());
                return;
            }
            f fVar = this.baseSecretConfig;
            if (fVar != null) {
                result.success(a(fVar));
            } else {
                result.error("NO_PROVIDER", "Application does not implement SecretSettingsConfigProvider and AndroidRefCommonsComponentProvider is unavailable", (Object) null);
            }
        } catch (Exception e) {
            e.getMessage();
            result.error("GET_ALL_FAILED", e.getMessage(), ExceptionsKt.stackTraceToString(e));
        }
    }

    private final void c(MethodCall call, MethodChannel.Result result) {
        String str = (String) call.argument("key");
        if (str == null) {
            result.error("INVALID_ARG", "Missing 'key' argument", (Object) null);
            return;
        }
        try {
            b bVar = this.settingsBridge;
            if (bVar != null) {
                Object obj = bVar.a().get(str);
                if (obj instanceof Map) {
                    result.success(obj);
                    return;
                } else {
                    result.success((Object) null);
                    return;
                }
            }
            f fVar = this.baseSecretConfig;
            if (fVar == null) {
                result.error("NO_PROVIDER", "No settings provider available", (Object) null);
                return;
            }
            Object obj2 = a(fVar).get(str);
            if (obj2 instanceof Map) {
                result.success(obj2);
            } else {
                result.success((Object) null);
            }
        } catch (Exception e) {
            e.getMessage();
            result.error("GET_MAP_FAILED", e.getMessage(), ExceptionsKt.stackTraceToString(e));
        }
    }

    private final void d(MethodCall call, MethodChannel.Result result) {
        String str = (String) call.argument("key");
        if (str == null) {
            result.error("INVALID_ARG", "Missing 'key' argument", (Object) null);
            return;
        }
        try {
            b bVar = this.settingsBridge;
            if (bVar != null) {
                result.success(bVar.a().get(str));
                return;
            }
            f fVar = this.baseSecretConfig;
            if (fVar != null) {
                result.success(a(fVar).get(str));
            } else {
                result.error("NO_PROVIDER", "No settings provider available", (Object) null);
            }
        } catch (Exception e) {
            e.getMessage();
            result.error("GET_FAILED", e.getMessage(), ExceptionsKt.stackTraceToString(e));
        }
    }

    private final void e(MethodCall call, MethodChannel.Result result) {
        String str = (String) call.argument("key");
        Object objArgument = call.argument("value");
        if (str == null) {
            result.error("INVALID_ARG", "Missing 'key' argument", (Object) null);
            return;
        }
        try {
            b bVar = this.settingsBridge;
            if (bVar == null) {
                result.error("READ_ONLY", "Base SecretConfig fallback is read-only. Implement SecretSettingsConfigProvider for write support.", (Object) null);
            } else {
                bVar.b(str, objArgument);
                result.success(Boolean.TRUE);
            }
        } catch (Exception e) {
            e.getMessage();
            result.error("SET_FAILED", e.getMessage(), ExceptionsKt.stackTraceToString(e));
        }
    }

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        com.disney.wdpro.commons.b applicationContext = binding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        try {
            this.settingsBridge = ((c) ((Application) applicationContext)).a().b();
        } catch (ClassCastException unused) {
        }
        if (this.settingsBridge == null) {
            try {
                this.baseSecretConfig = ((Application) applicationContext).r().b();
            } catch (Exception e) {
                e.getMessage();
            }
        }
        MethodChannel methodChannel = new MethodChannel(binding.getBinaryMessenger(), "dpep_secret_settings");
        this.methodChannel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        MethodChannel methodChannel = this.methodChannel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("methodChannel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        this.settingsBridge = null;
        this.baseSecretConfig = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        String str = call.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -1249359687:
                    if (str.equals("getInt")) {
                        d(call, result);
                        return;
                    }
                    break;
                case -1249356250:
                    if (str.equals("getMap")) {
                        c(call, result);
                        return;
                    }
                    break;
                case -905809875:
                    if (str.equals("setInt")) {
                        e(call, result);
                        return;
                    }
                    break;
                case -75652256:
                    if (str.equals("getBool")) {
                        d(call, result);
                        return;
                    }
                    break;
                case 589412115:
                    if (str.equals("setString")) {
                        e(call, result);
                        return;
                    }
                    break;
                case 804029191:
                    if (str.equals("getString")) {
                        d(call, result);
                        return;
                    }
                    break;
                case 968208302:
                    if (str.equals("getAllSettings")) {
                        b(result);
                        return;
                    }
                    break;
                case 1984457324:
                    if (str.equals("setBool")) {
                        e(call, result);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }
}
