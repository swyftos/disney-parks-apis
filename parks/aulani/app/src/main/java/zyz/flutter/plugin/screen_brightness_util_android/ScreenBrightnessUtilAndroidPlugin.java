package zyz.flutter.plugin.screen_brightness_util_android;

import android.app.Activity;
import android.content.Context;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import androidx.databinding.Observable;
import androidx.databinding.ObservableFloat;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenBrightnessUtilAndroidPlugin.kt */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 12\u00020\u00012\u00020\u00022\u00020\u0003:\u00011B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0019\u001a\u00020\u001a2\b\b\u0001\u0010\u001b\u001a\u00020\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u001a2\b\b\u0001\u0010\u001e\u001a\u00020\u001cH\u0016J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u001aH\u0016J\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020 H\u0016J\b\u0010#\u001a\u00020\u001aH\u0016J\u001c\u0010$\u001a\u00020\u001a2\b\b\u0001\u0010%\u001a\u00020&2\b\b\u0001\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u001aH\u0002J\b\u0010*\u001a\u00020\u000fH\u0002J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u000fH\u0002J\u0010\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u000200H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017¨\u00062"}, d2 = {"Lzyz/flutter/plugin/screen_brightness_util_android/ScreenBrightnessUtilAndroidPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "dTag", "", "channel", "Lio/flutter/plugin/common/MethodChannel;", "applicationContext", "Landroid/content/Context;", "activity", "Landroid/app/Activity;", "defScreenBrightness", "", "getDefScreenBrightness", "()F", "defScreenBrightness$delegate", "Lkotlin/Lazy;", "appBrightnessObservable", "Landroidx/databinding/ObservableFloat;", "getAppBrightnessObservable", "()Landroidx/databinding/ObservableFloat;", "appBrightnessObservable$delegate", "onAttachedToEngine", "", "flutterPluginBinding", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "onDetachedFromEngine", "binding", "onAttachedToActivity", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "onDetachedFromActivityForConfigChanges", "onReattachedToActivityForConfigChanges", "onDetachedFromActivity", "onMethodCall", "call", "Lio/flutter/plugin/common/MethodCall;", "result", "Lio/flutter/plugin/common/MethodChannel$Result;", "init", "getBrightness", "setBrightness", "", "percent", "printLog", "info", "", "Companion", "screen_brightness_util_android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScreenBrightnessUtilAndroidPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {
    private static final float MAXIMUM_BRIGHTNESS_VALUE = 255.0f;
    private Activity activity;

    /* JADX INFO: renamed from: appBrightnessObservable$delegate, reason: from kotlin metadata */
    private final Lazy appBrightnessObservable;
    private Context applicationContext;
    private MethodChannel channel;
    private final String dTag;

    /* JADX INFO: renamed from: defScreenBrightness$delegate, reason: from kotlin metadata */
    private final Lazy defScreenBrightness;

    public void onDetachedFromActivity() {
    }

    public void onDetachedFromActivityForConfigChanges() {
    }

    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
    }

    public ScreenBrightnessUtilAndroidPlugin() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.dTag = simpleName;
        this.defScreenBrightness = LazyKt.lazy(new Function0() { // from class: zyz.flutter.plugin.screen_brightness_util_android.ScreenBrightnessUtilAndroidPlugin$$ExternalSyntheticLambda0
            public final Object invoke() {
                return Float.valueOf(this.f$0.getBrightness());
            }
        });
        this.appBrightnessObservable = LazyKt.lazy(new Function0() { // from class: zyz.flutter.plugin.screen_brightness_util_android.ScreenBrightnessUtilAndroidPlugin$$ExternalSyntheticLambda1
            public final Object invoke() {
                return ScreenBrightnessUtilAndroidPlugin.appBrightnessObservable_delegate$lambda$2(this.f$0);
            }
        });
    }

    private final float getDefScreenBrightness() {
        return ((Number) this.defScreenBrightness.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ObservableFloat getAppBrightnessObservable() {
        return (ObservableFloat) this.appBrightnessObservable.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableFloat appBrightnessObservable_delegate$lambda$2(final ScreenBrightnessUtilAndroidPlugin screenBrightnessUtilAndroidPlugin) {
        ObservableFloat observableFloat = new ObservableFloat(screenBrightnessUtilAndroidPlugin.getBrightness());
        observableFloat.addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() { // from class: zyz.flutter.plugin.screen_brightness_util_android.ScreenBrightnessUtilAndroidPlugin$appBrightnessObservable$2$1$1
            public void onPropertyChanged(Observable sender, int propertyId) {
                float f = this.this$0.getAppBrightnessObservable().get();
                MethodChannel methodChannel = this.this$0.channel;
                if (methodChannel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("channel");
                    methodChannel = null;
                }
                methodChannel.invokeMethod("appBrightness#onChange", Float.valueOf(f));
            }
        });
        return observableFloat;
    }

    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.applicationContext = applicationContext;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "screen_brightness_util");
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
    }

    public void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Activity activity = binding.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        this.activity = activity;
        init();
    }

    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = call.method;
        Object obj = call.arguments;
        if (Intrinsics.areEqual(str, "brightness#get")) {
            result.success(Float.valueOf(getBrightness()));
        } else if (!Intrinsics.areEqual(str, "brightness#set")) {
            result.notImplemented();
        } else {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Double");
            result.success(Boolean.valueOf(setBrightness((float) ((Double) obj).doubleValue())));
        }
    }

    private final void init() {
        getDefScreenBrightness();
        getAppBrightnessObservable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getBrightness() {
        Activity activity = this.activity;
        Context context = null;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity = null;
        }
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        float f = window.getAttributes().screenBrightness;
        if (f >= 0.0f) {
            return f;
        }
        Context context2 = this.applicationContext;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
        } else {
            context = context2;
        }
        return Settings.System.getInt(context.getContentResolver(), "screen_brightness") / MAXIMUM_BRIGHTNESS_VALUE;
    }

    private final boolean setBrightness(float percent) {
        Activity activity = this.activity;
        if (activity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            activity = null;
        }
        Window window = activity.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = percent;
        window.setAttributes(attributes);
        getAppBrightnessObservable().set(percent);
        return true;
    }

    private final void printLog(Object info) {
        MethodChannel methodChannel = this.channel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("channel");
            methodChannel = null;
        }
        methodChannel.invokeMethod("print#log", this.dTag + ", " + info);
    }
}
