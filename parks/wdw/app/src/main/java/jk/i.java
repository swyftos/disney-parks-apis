package jk;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lk.ScanFailure;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0004*\u0002[^\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J!\u0010\u0016\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0006J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020 H\u0016¢\u0006\u0004\b)\u0010#J)\u0010/\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\f2\u0006\u0010(\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\fH\u0016¢\u0006\u0004\b4\u0010\u0006J\u0017\u00105\u001a\u00020\f2\u0006\u0010(\u001a\u000201H\u0016¢\u0006\u0004\b5\u00103J\u000f\u00106\u001a\u00020\fH\u0016¢\u0006\u0004\b6\u0010\u0006R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010=R\u0016\u0010C\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010BR\u001c\u0010G\u001a\b\u0012\u0004\u0012\u00020E0D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\b\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010U\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010TR\u0018\u0010W\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010VR\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010YR\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\\R\u0014\u0010`\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010_¨\u0006a"}, d2 = {"Ljk/i;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/plugin/common/PluginRegistry$ActivityResultListener;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "Ljk/e;", "e", "()Ljk/e;", "Llk/a;", "failure", C4Constants.LogDomain.DEFAULT, "i", "(Llk/a;)V", "Lio/flutter/plugin/common/MethodChannel$Result;", UXProxyConstants.Telemetry.RESULT_KEY, "q", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "o", C4Constants.LogDomain.DEFAULT, "arguments", "p", "(Ljava/lang/Object;Lio/flutter/plugin/common/MethodChannel$Result;)V", "m", "j", "n", C4Constants.LogDomain.DEFAULT, "l", "()Z", "k", "d", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "Lio/flutter/plugin/common/MethodCall;", "call", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "binding", "onDetachedFromEngine", C4Constants.LogDomain.DEFAULT, "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)Z", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "onDetachedFromActivityForConfigChanges", "onReattachedToActivityForConfigChanges", "onDetachedFromActivity", "Lio/flutter/plugin/common/MethodChannel;", "a", "Lio/flutter/plugin/common/MethodChannel;", "channel", "Lio/flutter/plugin/common/EventChannel;", "b", "Lio/flutter/plugin/common/EventChannel;", "eventChannel", "c", "failureEventChannel", "Lio/flutter/plugin/common/BinaryMessenger;", "Lio/flutter/plugin/common/BinaryMessenger;", "binaryMessenger", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "Ljava/lang/ref/WeakReference;", "weakContext", "Landroid/app/Activity;", "f", "Landroid/app/Activity;", "activity", "Landroid/bluetooth/BluetoothManager;", "g", "Landroid/bluetooth/BluetoothManager;", "bluetoothManager", "Landroid/bluetooth/BluetoothAdapter;", "h", "Landroid/bluetooth/BluetoothAdapter;", "bluetoothAdapter", "Ljk/e;", "chassisBleManager", "Lio/flutter/plugin/common/MethodChannel$Result;", "pendingResult", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "shouldRestartScan", "jk/i$b", "Ljk/i$b;", "scanResultsStreamHandler", "jk/i$a", "Ljk/i$a;", "scanFailuresStreamHandler", "chassis_permissions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nChassisBlePlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChassisBlePlugin.kt\ncom/disney/chassis_permissions/ChassisBlePlugin\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,276:1\n1#2:277\n*E\n"})
public final class i implements FlutterPlugin, MethodChannel.MethodCallHandler, PluginRegistry.ActivityResultListener, ActivityAware {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private MethodChannel channel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private EventChannel eventChannel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private EventChannel failureEventChannel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private BinaryMessenger binaryMessenger;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private WeakReference<Context> weakContext;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private Activity activity;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private BluetoothManager bluetoothManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private BluetoothAdapter bluetoothAdapter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private e chassisBleManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    private MethodChannel.Result pendingResult;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final AtomicBoolean shouldRestartScan = new AtomicBoolean(false);

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final b scanResultsStreamHandler = new b();

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final a scanFailuresStreamHandler = new a();

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jk/i$a", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", C4Constants.LogDomain.DEFAULT, "arguments", "Lio/flutter/plugin/common/EventChannel$EventSink;", "events", C4Constants.LogDomain.DEFAULT, "onListen", "(Ljava/lang/Object;Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onCancel", "(Ljava/lang/Object;)V", "chassis_permissions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class a implements EventChannel.StreamHandler {
        a() {
        }

        public void onCancel(Object arguments) {
            jk.a.a.d(null);
        }

        public void onListen(Object arguments, EventChannel.EventSink events) {
            jk.a.a.d(events);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jk/i$b", "Lio/flutter/plugin/common/EventChannel$StreamHandler;", C4Constants.LogDomain.DEFAULT, "arguments", "Lio/flutter/plugin/common/EventChannel$EventSink;", "events", C4Constants.LogDomain.DEFAULT, "onListen", "(Ljava/lang/Object;Lio/flutter/plugin/common/EventChannel$EventSink;)V", "onCancel", "(Ljava/lang/Object;)V", "chassis_permissions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b implements EventChannel.StreamHandler {
        b() {
        }

        public void onCancel(Object arguments) {
            jk.a.a.c(null);
        }

        public void onListen(Object arguments, EventChannel.EventSink events) {
            jk.a.a.c(events);
        }
    }

    private final boolean d() {
        return l() && k();
    }

    private final e e() {
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bluetoothAdapter");
            bluetoothAdapter = null;
        }
        return new e(bluetoothAdapter, new Function0() { // from class: jk.f
            public final Object invoke() {
                return Boolean.valueOf(i.f(this.a));
            }
        }, new Function0() { // from class: jk.g
            public final Object invoke() {
                return Boolean.valueOf(i.g(this.a));
            }
        }, new Function1() { // from class: jk.h
            public final Object invoke(Object obj) {
                return i.h(this.a, (ScanFailure) obj);
            }
        }, 0L, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(i iVar) {
        return iVar.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(i iVar) {
        return iVar.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(i iVar, ScanFailure scanFailure) {
        Intrinsics.checkNotNullParameter(scanFailure, "failure");
        iVar.i(scanFailure);
        return Unit.INSTANCE;
    }

    private final void i(ScanFailure failure) {
        EventChannel.EventSink eventSinkB = jk.a.a.b();
        if (eventSinkB != null) {
            eventSinkB.success(failure.a());
        }
    }

    private final void j() {
        Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
        Activity activity = this.activity;
        if (activity != null) {
            ActivityCompat.startActivityForResult(activity, intent, 21221, (Bundle) null);
        }
    }

    private final boolean k() {
        Activity activity = this.activity;
        if (activity == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return androidx.core.content.a.checkSelfPermission(activity, "android.permission.BLUETOOTH_CONNECT") == 0;
        }
        return androidx.core.content.a.checkSelfPermission(activity, "android.permission.BLUETOOTH") == 0;
    }

    private final boolean l() {
        Activity activity = this.activity;
        if (activity == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return androidx.core.content.a.checkSelfPermission(activity, "android.permission.BLUETOOTH_SCAN") == 0;
        }
        return androidx.core.content.a.checkSelfPermission(activity, "android.permission.BLUETOOTH") == 0 && androidx.core.content.a.checkSelfPermission(activity, "android.permission.BLUETOOTH_ADMIN") == 0;
    }

    private final void m(MethodChannel.Result result) {
        LogInstrumentation.d("ChassisBlePlugin", "onEnableBluetooth");
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bluetoothAdapter");
            bluetoothAdapter = null;
        }
        if (bluetoothAdapter.isEnabled() || !d()) {
            result.success(Boolean.FALSE);
        } else {
            j();
            this.pendingResult = result;
        }
    }

    private final void n(MethodChannel.Result result) {
        Context applicationContext;
        WeakReference<Context> weakReference = this.weakContext;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weakContext");
            weakReference = null;
        }
        Context context = weakReference.get();
        if (context == null || (applicationContext = context.getApplicationContext()) == null) {
            return;
        }
        boolean zHasSystemFeature = applicationContext.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
        LogInstrumentation.d("ChassisBlePlugin", "onIsBluetoothLEAvailable: " + zHasSystemFeature);
        result.success(Boolean.valueOf(zHasSystemFeature));
    }

    private final void o(MethodChannel.Result result) {
        LogInstrumentation.d("ChassisBlePlugin", "onIsEnabled");
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bluetoothAdapter");
            bluetoothAdapter = null;
        }
        result.success(Boolean.valueOf(bluetoothAdapter.isEnabled()));
    }

    private final void p(Object arguments, MethodChannel.Result result) {
        LogInstrumentation.d("ChassisBlePlugin", "onScanLeDevice");
        try {
            Intrinsics.checkNotNull(arguments, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Any>");
            Object obj = ((HashMap) arguments).get("android_scan_mode");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj).intValue();
            ScanSettings.Builder builder = new ScanSettings.Builder();
            builder.setScanMode(iIntValue);
            ScanSettings scanSettingsBuild = builder.build();
            e eVar = this.chassisBleManager;
            if (eVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("chassisBleManager");
                eVar = null;
            }
            result.success(Boolean.valueOf(e.v(eVar, null, scanSettingsBuild, 1, null)));
        } catch (Error e) {
            LogInstrumentation.d("ChassisBlePlugin", "onScanLeDevice error: " + e);
            result.success(Boolean.FALSE);
        }
    }

    private final void q(MethodChannel.Result result) {
        LogInstrumentation.d("ChassisBlePlugin", "onStopScan");
        e eVar = this.chassisBleManager;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chassisBleManager");
            eVar = null;
        }
        eVar.z();
        result.success(Boolean.TRUE);
    }

    public boolean onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        LogInstrumentation.d("ChassisBlePlugin", "onActivityResult");
        if (requestCode != 21221) {
            return false;
        }
        MethodChannel.Result result = this.pendingResult;
        if (result == null) {
            LogInstrumentation.d("ChassisBlePlugin", "onActivityResult: pendingResult is null");
            return false;
        }
        try {
            result.success(resultCode == -1 ? UXProxyConstants.FlowControl.TRUE_VALUE : UXProxyConstants.FlowControl.FALSE_VALUE);
            Unit unit = Unit.INSTANCE;
            return false;
        } catch (IllegalStateException e) {
            LogInstrumentation.d("ChassisBlePlugin", "onActivityResult REQUEST_ENABLE_BLUETOOTH IllegalStateException", e);
            return false;
        } catch (NullPointerException e2) {
            LogInstrumentation.d("ChassisBlePlugin", "onActivityResult REQUEST_ENABLE_BLUETOOTH NullPointerException", e2);
            return false;
        }
    }

    public void onAttachedToActivity(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        LogInstrumentation.d("ChassisBlePlugin", "onAttachedToActivity");
        this.activity = binding.getActivity();
        MethodChannel methodChannel = this.channel;
        e eVar = null;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(this);
        if (this.shouldRestartScan.getAndSet(false)) {
            BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
            if (bluetoothAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bluetoothAdapter");
                bluetoothAdapter = null;
            }
            if (bluetoothAdapter.isEnabled() && d()) {
                e eVar2 = this.chassisBleManager;
                if (eVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("chassisBleManager");
                } else {
                    eVar = eVar2;
                }
                eVar.t();
            }
        }
        binding.addActivityResultListener(this);
    }

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        this.weakContext = new WeakReference<>(applicationContext);
        Intrinsics.checkNotNullExpressionValue(applicationContext, "also(...)");
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        this.channel = new MethodChannel(binaryMessenger, "com.disney.chassis_ble.chassis_ble");
        this.eventChannel = new EventChannel(binaryMessenger, "com.disney.chassis_ble.chassis_ble_events");
        this.failureEventChannel = new EventChannel(binaryMessenger, "com.disney.chassis_ble.chassis_ble_scan_failures");
        Intrinsics.checkNotNull(binaryMessenger);
        this.binaryMessenger = binaryMessenger;
        EventChannel eventChannel = this.eventChannel;
        EventChannel eventChannel2 = null;
        if (eventChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventChannel");
            eventChannel = null;
        }
        eventChannel.setStreamHandler(this.scanResultsStreamHandler);
        EventChannel eventChannel3 = this.failureEventChannel;
        if (eventChannel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failureEventChannel");
        } else {
            eventChannel2 = eventChannel3;
        }
        eventChannel2.setStreamHandler(this.scanFailuresStreamHandler);
        BluetoothManager bluetoothManager = (BluetoothManager) applicationContext.getSystemService(BluetoothManager.class);
        Intrinsics.checkNotNull(bluetoothManager);
        this.bluetoothManager = bluetoothManager;
        BluetoothAdapter adapter = bluetoothManager.getAdapter();
        Intrinsics.checkNotNullExpressionValue(adapter, "getAdapter(...)");
        this.bluetoothAdapter = adapter;
        this.chassisBleManager = e();
    }

    public void onDetachedFromActivity() {
        LogInstrumentation.d("ChassisBlePlugin", "onDetachedFromActivity");
        AtomicBoolean atomicBoolean = this.shouldRestartScan;
        e eVar = this.chassisBleManager;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chassisBleManager");
            eVar = null;
        }
        atomicBoolean.set(eVar.getScanning());
        e eVar2 = this.chassisBleManager;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chassisBleManager");
            eVar2 = null;
        }
        eVar2.z();
        this.activity = null;
    }

    public void onDetachedFromActivityForConfigChanges() {
        LogInstrumentation.d("ChassisBlePlugin", "onDetachedFromActivityForConfigChanges");
        this.activity = null;
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        MethodChannel methodChannel = this.channel;
        WeakReference<Context> weakReference = null;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        EventChannel eventChannel = this.eventChannel;
        if (eventChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eventChannel");
            eventChannel = null;
        }
        eventChannel.setStreamHandler((EventChannel.StreamHandler) null);
        EventChannel eventChannel2 = this.failureEventChannel;
        if (eventChannel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failureEventChannel");
            eventChannel2 = null;
        }
        eventChannel2.setStreamHandler((EventChannel.StreamHandler) null);
        WeakReference<Context> weakReference2 = this.weakContext;
        if (weakReference2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weakContext");
        } else {
            weakReference = weakReference2;
        }
        weakReference.clear();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, UXProxyConstants.Telemetry.RESULT_KEY);
        String str = call.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -1590712788:
                    if (str.equals("isBluetoothLEAvailable")) {
                        n(result);
                        return;
                    }
                    break;
                case -255442837:
                    if (str.equals("enableBluetooth")) {
                        m(result);
                        return;
                    }
                    break;
                case 1714778527:
                    if (str.equals("stopScan")) {
                        q(result);
                        return;
                    }
                    break;
                case 2105594551:
                    if (str.equals("isEnabled")) {
                        o(result);
                        return;
                    }
                    break;
                case 2113451724:
                    if (str.equals("scanLeDevice")) {
                        p(call.arguments, result);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    public void onReattachedToActivityForConfigChanges(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        LogInstrumentation.d("ChassisBlePlugin", "onReattachedToActivityForConfigChanges");
        this.activity = binding.getActivity();
        binding.addActivityResultListener(this);
    }
}
