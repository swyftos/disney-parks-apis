package zk0;

import android.content.Context;
import android.hardware.SensorManager;
import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 (2\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019R\u0016\u0010!\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010 R\u0016\u0010#\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010 R\u0016\u0010%\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010 R\u0016\u0010'\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010 ¨\u0006)"}, d2 = {"Lzk0/b;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "<init>", "()V", "Lio/flutter/plugin/common/BinaryMessenger;", "messenger", Utils.Str.EMPTY_STRING, "c", "(Lio/flutter/plugin/common/BinaryMessenger;)V", "f", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;Lio/flutter/plugin/common/BinaryMessenger;)V", "e", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "binding", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodChannel;", "a", "Lio/flutter/plugin/common/MethodChannel;", "methodChannel", "Lio/flutter/plugin/common/EventChannel;", "Lio/flutter/plugin/common/EventChannel;", "accelerometerChannel", "userAccelChannel", "d", "gyroscopeChannel", "magnetometerChannel", "Lzk0/c;", "Lzk0/c;", "accelerometerStreamHandler", "g", "userAccelStreamHandler", "h", "gyroscopeStreamHandler", "i", "magnetometerStreamHandler", "j", "sensors_plus_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class b implements FlutterPlugin {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private MethodChannel methodChannel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private EventChannel accelerometerChannel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private EventChannel userAccelChannel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private EventChannel gyroscopeChannel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private EventChannel magnetometerChannel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private c accelerometerStreamHandler;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private c userAccelStreamHandler;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private c gyroscopeStreamHandler;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private c magnetometerStreamHandler;

    private final void b(Context context, BinaryMessenger messenger) {
        Object systemService = context.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        SensorManager sensorManager = (SensorManager) systemService;
        this.accelerometerChannel = new EventChannel(messenger, "dev.fluttercommunity.plus/sensors/accelerometer");
        this.accelerometerStreamHandler = new c(sensorManager, 1);
        EventChannel eventChannel = this.accelerometerChannel;
        c cVar = null;
        if (eventChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accelerometerChannel");
            eventChannel = null;
        }
        c cVar2 = this.accelerometerStreamHandler;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accelerometerStreamHandler");
            cVar2 = null;
        }
        eventChannel.setStreamHandler(cVar2);
        this.userAccelChannel = new EventChannel(messenger, "dev.fluttercommunity.plus/sensors/user_accel");
        this.userAccelStreamHandler = new c(sensorManager, 10);
        EventChannel eventChannel2 = this.userAccelChannel;
        if (eventChannel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userAccelChannel");
            eventChannel2 = null;
        }
        c cVar3 = this.userAccelStreamHandler;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userAccelStreamHandler");
            cVar3 = null;
        }
        eventChannel2.setStreamHandler(cVar3);
        this.gyroscopeChannel = new EventChannel(messenger, "dev.fluttercommunity.plus/sensors/gyroscope");
        this.gyroscopeStreamHandler = new c(sensorManager, 4);
        EventChannel eventChannel3 = this.gyroscopeChannel;
        if (eventChannel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gyroscopeChannel");
            eventChannel3 = null;
        }
        c cVar4 = this.gyroscopeStreamHandler;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gyroscopeStreamHandler");
            cVar4 = null;
        }
        eventChannel3.setStreamHandler(cVar4);
        this.magnetometerChannel = new EventChannel(messenger, "dev.fluttercommunity.plus/sensors/magnetometer");
        this.magnetometerStreamHandler = new c(sensorManager, 2);
        EventChannel eventChannel4 = this.magnetometerChannel;
        if (eventChannel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magnetometerChannel");
            eventChannel4 = null;
        }
        c cVar5 = this.magnetometerStreamHandler;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magnetometerStreamHandler");
        } else {
            cVar = cVar5;
        }
        eventChannel4.setStreamHandler(cVar);
    }

    private final void c(BinaryMessenger messenger) {
        MethodChannel methodChannel = new MethodChannel(messenger, "dev.fluttercommunity.plus/sensors/method");
        this.methodChannel = methodChannel;
        methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: zk0.a
            @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
            public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                b.d(this.a, methodCall, result);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    public static final void d(b bVar, MethodCall call, MethodChannel.Result result) {
        c cVar;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = call.method;
        if (str != null) {
            switch (str) {
                case "setAccelerationSamplingPeriod":
                    cVar = bVar.accelerometerStreamHandler;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("accelerometerStreamHandler");
                        cVar = null;
                    }
                    break;
                case "setMagnetometerSamplingPeriod":
                    cVar = bVar.magnetometerStreamHandler;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("magnetometerStreamHandler");
                        cVar = null;
                    }
                    break;
                case "setUserAccelerometerSamplingPeriod":
                    cVar = bVar.userAccelStreamHandler;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("userAccelStreamHandler");
                        cVar = null;
                    }
                    break;
                case "setGyroscopeSamplingPeriod":
                    cVar = bVar.gyroscopeStreamHandler;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("gyroscopeStreamHandler");
                        cVar = null;
                    }
                    break;
                default:
                    cVar = null;
                    break;
            }
        } else {
            cVar = null;
        }
        if (cVar != null) {
            Object obj = call.arguments;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            cVar.c(((Integer) obj).intValue());
        }
        if (cVar != null) {
            result.success(null);
        } else {
            result.notImplemented();
        }
    }

    private final void e() {
        EventChannel eventChannel = this.accelerometerChannel;
        if (eventChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accelerometerChannel");
            eventChannel = null;
        }
        eventChannel.setStreamHandler(null);
        EventChannel eventChannel2 = this.userAccelChannel;
        if (eventChannel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userAccelChannel");
            eventChannel2 = null;
        }
        eventChannel2.setStreamHandler(null);
        EventChannel eventChannel3 = this.gyroscopeChannel;
        if (eventChannel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gyroscopeChannel");
            eventChannel3 = null;
        }
        eventChannel3.setStreamHandler(null);
        EventChannel eventChannel4 = this.magnetometerChannel;
        if (eventChannel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magnetometerChannel");
            eventChannel4 = null;
        }
        eventChannel4.setStreamHandler(null);
        c cVar = this.accelerometerStreamHandler;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accelerometerStreamHandler");
            cVar = null;
        }
        cVar.onCancel(null);
        c cVar2 = this.userAccelStreamHandler;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userAccelStreamHandler");
            cVar2 = null;
        }
        cVar2.onCancel(null);
        c cVar3 = this.gyroscopeStreamHandler;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gyroscopeStreamHandler");
            cVar3 = null;
        }
        cVar3.onCancel(null);
        c cVar4 = this.magnetometerStreamHandler;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("magnetometerStreamHandler");
            cVar4 = null;
        }
        cVar4.onCancel(null);
    }

    private final void f() {
        MethodChannel methodChannel = this.methodChannel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("methodChannel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        BinaryMessenger binaryMessenger = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger, "getBinaryMessenger(...)");
        c(binaryMessenger);
        Context applicationContext = binding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        BinaryMessenger binaryMessenger2 = binding.getBinaryMessenger();
        Intrinsics.checkNotNullExpressionValue(binaryMessenger2, "getBinaryMessenger(...)");
        b(applicationContext, binaryMessenger2);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        f();
        e();
    }
}
