package ec;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.WindowManager;
import apptentive.com.android.feedback.Apptentive;
import fc.b;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.EventChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\nJ\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\nJ\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\nJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u000eJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\nJ\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010 J\u0017\u0010%\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\b2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u000eJ\u000f\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b2\u0010\u0005J\u0017\u00103\u001a\u00020\b2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b3\u00100J\u000f\u00104\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u0010\u0005J\u0017\u00105\u001a\u00020\b2\u0006\u0010.\u001a\u00020)H\u0016¢\u0006\u0004\b5\u0010,R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010BR\u0018\u0010K\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010FR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010MR+\u0010T\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bP\u0010R\"\u0004\bS\u0010\u0012R+\u0010W\u001a\u00020\u000f2\u0006\u0010O\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010Q\u001a\u0004\bU\u0010R\"\u0004\bV\u0010\u0012R\u0018\u0010Y\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010XR\u0016\u0010[\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010ZR\u0016\u0010\\\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010Z¨\u0006]"}, d2 = {"Lec/a;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "<init>", "()V", "Lio/flutter/plugin/common/MethodChannel$Result;", "result", "", "p", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lio/flutter/plugin/common/MethodCall;", "call", "x", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "", "brightness", "y", "(F)V", "o", "v", "t", "m", "q", "s", "w", "r", "u", "n", "Landroid/content/Context;", "context", "l", "(Landroid/content/Context;)F", "", "B", "(Landroid/content/Context;F)Z", "j", "C", "(F)Z", "h", "(Landroid/content/Context;)Z", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;", "binding", "onAttachedToActivity", "(Lio/flutter/embedding/engine/plugins/activity/ActivityPluginBinding;)V", "onMethodCall", "onDetachedFromActivityForConfigChanges", "onReattachedToActivityForConfigChanges", "onDetachedFromActivity", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodChannel;", "a", "Lio/flutter/plugin/common/MethodChannel;", "methodChannel", "b", "Landroid/content/Context;", "Landroid/app/Activity;", "c", "Landroid/app/Activity;", "activity", "Lio/flutter/plugin/common/EventChannel;", "d", "Lio/flutter/plugin/common/EventChannel;", "systemScreenBrightnessChangedEventChannel", "Lfc/b;", "e", "Lfc/b;", "systemScreenBrightnessChangedStreamHandler", "f", "applicationScreenBrightnessChangedEventChannel", "g", "applicationScreenBrightnessChangedStreamHandler", "Landroid/database/ContentObserver;", "Landroid/database/ContentObserver;", "contextObserver", "<set-?>", "i", "Lkotlin/properties/ReadWriteProperty;", "()F", "z", "maximumScreenBrightness", "k", "A", "systemScreenBrightness", "Ljava/lang/Float;", "applicationScreenBrightness", "Z", "isAutoReset", "isAnimate", "screen_brightness_android_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nScreenBrightnessAndroidPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenBrightnessAndroidPlugin.kt\ncom/aaassseee/screen_brightness_android/ScreenBrightnessAndroidPlugin\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,390:1\n29#2:391\n*S KotlinDebug\n*F\n+ 1 ScreenBrightnessAndroidPlugin.kt\ncom/aaassseee/screen_brightness_android/ScreenBrightnessAndroidPlugin\n*L\n339#1:391\n*E\n"})
public final class a implements FlutterPlugin, MethodChannel.MethodCallHandler, ActivityAware {
    static final /* synthetic */ KProperty<Object>[] n = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(a.class, "maximumScreenBrightness", "getMaximumScreenBrightness()F", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(a.class, "systemScreenBrightness", "getSystemScreenBrightness()F", 0))};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private MethodChannel methodChannel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    private Activity activity;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private EventChannel systemScreenBrightnessChangedEventChannel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private b systemScreenBrightnessChangedStreamHandler;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private EventChannel applicationScreenBrightnessChangedEventChannel;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private b applicationScreenBrightnessChangedStreamHandler;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final ContentObserver contextObserver = new C0037a(new Handler(Looper.getMainLooper()));

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty maximumScreenBrightness;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty systemScreenBrightness;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private Float applicationScreenBrightness;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean isAutoReset;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean isAnimate;

    /* JADX INFO: renamed from: ec.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"ec/a$a", "Landroid/database/ContentObserver;", "", "selfChange", "", "onChange", "(Z)V", "screen_brightness_android_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
    public static final class C0037a extends ContentObserver {
        C0037a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            b bVar;
            EventChannel.EventSink eventSink;
            EventChannel.EventSink eventSink2;
            super.onChange(selfChange);
            Context context = a.this.context;
            if (context != null) {
                a aVar = a.this;
                try {
                    aVar.A(aVar.l(context));
                    b bVar2 = aVar.systemScreenBrightnessChangedStreamHandler;
                    if (bVar2 != null && (eventSink2 = bVar2.getEventSink()) != null) {
                        eventSink2.success(Float.valueOf(aVar.k()));
                    }
                    if (aVar.applicationScreenBrightness != null || (bVar = aVar.applicationScreenBrightnessChangedStreamHandler) == null || (eventSink = bVar.getEventSink()) == null) {
                        return;
                    }
                    eventSink.success(Float.valueOf(aVar.k()));
                } catch (Settings.SettingNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public a() {
        Delegates delegates = Delegates.INSTANCE;
        this.maximumScreenBrightness = delegates.notNull();
        this.systemScreenBrightness = delegates.notNull();
        this.isAutoReset = true;
        this.isAnimate = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(float f) {
        this.systemScreenBrightness.setValue(this, n[1], Float.valueOf(f));
    }

    private final boolean B(Context context, float brightness) {
        if (h(context)) {
            return Settings.System.putInt(context.getContentResolver(), "screen_brightness", (int) (i() * brightness));
        }
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS", Uri.parse("package:" + context.getPackageName()));
        intent.addFlags(268435456);
        context.startActivity(intent);
        return false;
    }

    private final boolean C(float brightness) {
        try {
            Activity activity = this.activity;
            Intrinsics.checkNotNull(activity);
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.screenBrightness = brightness;
            Activity activity2 = this.activity;
            Intrinsics.checkNotNull(activity2);
            activity2.getWindow().setAttributes(attributes);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean h(Context context) {
        return Settings.System.canWrite(context);
    }

    private final float i() {
        return ((Number) this.maximumScreenBrightness.getValue(this, n[0])).floatValue();
    }

    private final float j(Context context) {
        try {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager == null) {
                throw new ClassNotFoundException();
            }
            Field[] declaredFields = powerManager.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                if (field.getName().equals("BRIGHTNESS_ON")) {
                    field.setAccessible(true);
                    Object obj = field.get(powerManager);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    return ((Integer) obj).intValue();
                }
            }
            return 255.0f;
        } catch (Exception unused) {
            return 255.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float k() {
        return ((Number) this.systemScreenBrightness.getValue(this, n[1])).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float l(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "screen_brightness") / i();
    }

    private final void m(float brightness) {
        b bVar = this.applicationScreenBrightnessChangedStreamHandler;
        if (bVar != null) {
            bVar.b(brightness);
        }
    }

    private final void n(MethodChannel.Result result) {
        Context context = this.context;
        if (context == null) {
            result.error("-10", "Unexpected error on activity binding", (Object) null);
        } else {
            result.success(Boolean.valueOf(h(context)));
        }
    }

    private final void o(MethodChannel.Result result) {
        Activity activity = this.activity;
        if (activity == null) {
            result.error("-10", "Unexpected error on activity binding", (Object) null);
            return;
        }
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
        float f = attributes.screenBrightness;
        Float fValueOf = Float.valueOf(f);
        if (Math.signum(f) != -1.0f) {
            result.success(fValueOf);
            return;
        }
        try {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            result.success(Float.valueOf(l(applicationContext)));
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            result.error("-11", "Could not found application screen brightness", (Object) null);
        }
    }

    private final void p(MethodChannel.Result result) {
        result.success(Float.valueOf(k()));
    }

    private final void q(MethodChannel.Result result) {
        result.success(Boolean.valueOf(this.applicationScreenBrightness != null));
    }

    private final void r(MethodChannel.Result result) {
        result.success(Boolean.valueOf(this.isAnimate));
    }

    private final void s(MethodChannel.Result result) {
        result.success(Boolean.valueOf(this.isAutoReset));
    }

    private final void t(MethodChannel.Result result) {
        if (this.context == null) {
            result.error("-10", "Unexpected error on activity binding", (Object) null);
        } else {
            if (!C(-1.0f)) {
                result.error("-1", "Unable to reset screen brightness", (Object) null);
                return;
            }
            this.applicationScreenBrightness = null;
            m(k());
            result.success((Object) null);
        }
    }

    private final void u(MethodCall call, MethodChannel.Result result) {
        Object objArgument = call.argument("isAnimate");
        Boolean bool = objArgument instanceof Boolean ? (Boolean) objArgument : null;
        if (bool == null) {
            result.error("-2", "Unexpected error on null isAnimate", (Object) null);
        } else {
            this.isAnimate = bool.booleanValue();
            result.success((Object) null);
        }
    }

    private final void v(MethodCall call, MethodChannel.Result result) {
        if (this.context == null) {
            result.error("-10", "Unexpected error on activity binding", (Object) null);
            return;
        }
        Object objArgument = call.argument("brightness");
        Double d = objArgument instanceof Double ? (Double) objArgument : null;
        Float fValueOf = d != null ? Float.valueOf((float) d.doubleValue()) : null;
        if (fValueOf == null) {
            result.error("-2", "Unexpected error on null brightness", (Object) null);
        } else {
            if (!C(fValueOf.floatValue())) {
                result.error("-1", "Unable to change application screen brightness", (Object) null);
                return;
            }
            this.applicationScreenBrightness = fValueOf;
            m(fValueOf.floatValue());
            result.success((Object) null);
        }
    }

    private final void w(MethodCall call, MethodChannel.Result result) {
        Object objArgument = call.argument("isAutoReset");
        Boolean bool = objArgument instanceof Boolean ? (Boolean) objArgument : null;
        if (bool == null) {
            result.error("-2", "Unexpected error on null isAutoReset", (Object) null);
        } else {
            this.isAutoReset = bool.booleanValue();
            result.success((Object) null);
        }
    }

    private final void x(MethodCall call, MethodChannel.Result result) {
        Context context = this.context;
        if (context == null) {
            result.error("-10", "Unexpected error on activity binding", (Object) null);
            return;
        }
        Object objArgument = call.argument("brightness");
        Double d = objArgument instanceof Double ? (Double) objArgument : null;
        Float fValueOf = d != null ? Float.valueOf((float) d.doubleValue()) : null;
        if (fValueOf == null) {
            result.error("-2", "Unexpected error on null brightness", (Object) null);
        } else {
            if (!B(context, fValueOf.floatValue())) {
                result.error("-1", "Unable to change system screen brightness", (Object) null);
                return;
            }
            A(fValueOf.floatValue());
            y(fValueOf.floatValue());
            result.success((Object) null);
        }
    }

    private final void y(float brightness) {
        b bVar = this.systemScreenBrightnessChangedStreamHandler;
        if (bVar != null) {
            bVar.b(brightness);
        }
    }

    private final void z(float f) {
        this.maximumScreenBrightness.setValue(this, n[0], Float.valueOf(f));
    }

    public void onAttachedToActivity(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.activity = binding.getActivity();
    }

    public void onAttachedToEngine(@NotNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.checkNotNullParameter(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "github.com/aaassseee/screen_brightness");
        this.methodChannel = methodChannel;
        methodChannel.setMethodCallHandler(this);
        this.systemScreenBrightnessChangedEventChannel = new EventChannel(flutterPluginBinding.getBinaryMessenger(), "github.com/aaassseee/screen_brightness/system_brightness_changed");
        this.applicationScreenBrightnessChangedEventChannel = new EventChannel(flutterPluginBinding.getBinaryMessenger(), "github.com/aaassseee/screen_brightness/application_brightness_changed");
        try {
            Context applicationContext = flutterPluginBinding.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            z(j(applicationContext));
            Context applicationContext2 = flutterPluginBinding.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            A(l(applicationContext2));
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
        }
        this.context = flutterPluginBinding.getApplicationContext();
        flutterPluginBinding.getApplicationContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("screen_brightness"), false, this.contextObserver);
        EventChannel eventChannel = null;
        this.systemScreenBrightnessChangedStreamHandler = new b(null);
        EventChannel eventChannel2 = this.systemScreenBrightnessChangedEventChannel;
        if (eventChannel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("systemScreenBrightnessChangedEventChannel");
            eventChannel2 = null;
        }
        eventChannel2.setStreamHandler(this.systemScreenBrightnessChangedStreamHandler);
        this.applicationScreenBrightnessChangedStreamHandler = new b(null);
        EventChannel eventChannel3 = this.applicationScreenBrightnessChangedEventChannel;
        if (eventChannel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applicationScreenBrightnessChangedEventChannel");
        } else {
            eventChannel = eventChannel3;
        }
        eventChannel.setStreamHandler(this.applicationScreenBrightnessChangedStreamHandler);
    }

    public void onDetachedFromActivity() {
        this.activity = null;
    }

    public void onDetachedFromActivityForConfigChanges() {
        this.activity = null;
    }

    public void onDetachedFromEngine(@NotNull FlutterPlugin.FlutterPluginBinding binding) {
        ContentResolver contentResolver;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Context context = this.context;
        if (context != null && (contentResolver = context.getContentResolver()) != null) {
            contentResolver.unregisterContentObserver(this.contextObserver);
        }
        MethodChannel methodChannel = this.methodChannel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("methodChannel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler((MethodChannel.MethodCallHandler) null);
        EventChannel eventChannel = this.systemScreenBrightnessChangedEventChannel;
        if (eventChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("systemScreenBrightnessChangedEventChannel");
            eventChannel = null;
        }
        eventChannel.setStreamHandler((EventChannel.StreamHandler) null);
        this.systemScreenBrightnessChangedStreamHandler = null;
        EventChannel eventChannel2 = this.applicationScreenBrightnessChangedEventChannel;
        if (eventChannel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applicationScreenBrightnessChangedEventChannel");
            eventChannel2 = null;
        }
        eventChannel2.setStreamHandler((EventChannel.StreamHandler) null);
        this.applicationScreenBrightnessChangedStreamHandler = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void onMethodCall(@NotNull MethodCall call, @NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = call.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -1467693354:
                    if (str.equals("isAutoReset")) {
                        s(result);
                        return;
                    }
                    break;
                case -1436714409:
                    if (str.equals("isAnimate")) {
                        r(result);
                        return;
                    }
                    break;
                case -1106725218:
                    if (str.equals("setAutoReset")) {
                        w(call, result);
                        return;
                    }
                    break;
                case -1065890690:
                    if (str.equals("resetApplicationScreenBrightness")) {
                        t(result);
                        return;
                    }
                    break;
                case -754168297:
                    if (str.equals("getApplicationScreenBrightness")) {
                        o(result);
                        return;
                    }
                    break;
                case -618374773:
                    if (str.equals("setApplicationScreenBrightness")) {
                        v(call, result);
                        return;
                    }
                    break;
                case 232928160:
                    if (str.equals("canChangeSystemBrightness")) {
                        n(result);
                        return;
                    }
                    break;
                case 576725282:
                    if (str.equals("getSystemScreenBrightness")) {
                        p(result);
                        return;
                    }
                    break;
                case 1131488993:
                    if (str.equals("hasApplicationScreenBrightnessChanged")) {
                        q(result);
                        return;
                    }
                    break;
                case 1420016942:
                    if (str.equals("setSystemScreenBrightness")) {
                        x(call, result);
                        return;
                    }
                    break;
                case 2116729887:
                    if (str.equals("setAnimate")) {
                        u(call, result);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }

    public void onReattachedToActivityForConfigChanges(@NotNull ActivityPluginBinding binding) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.activity = binding.getActivity();
    }
}
