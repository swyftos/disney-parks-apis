package co.ujet.android.clean.presentation;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import co.ujet.android.clean.domain.language.LanguageChooser;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.commons.util.ResizeTextAccessibilityUtil;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.libs.logger.LoggerPrinter;
import co.ujet.android.libs.logger.UjetLogger;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.ui.style.UjetStyle;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/clean/presentation/UjetBaseActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@Instrumented
@SourceDebugExtension({"SMAP\nUjetBaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UjetBaseActivity.kt\nco/ujet/android/clean/presentation/UjetBaseActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,271:1\n1#2:272\n*E\n"})
public abstract class UjetBaseActivity extends AppCompatActivity implements TraceFieldInterface {
    public static final /* synthetic */ int f = 0;
    public Trace _nr_trace;
    public Locale a;
    public boolean b;
    public boolean c = true;
    public final UjetBaseActivity$autoRotationObserver$1 d;
    public final UjetBaseActivity$broadcastReceiver$1 e;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/clean/presentation/UjetBaseActivity$Companion;", "", "", "WINDOW_INSET_TYPE_STATUS_BAR", "I", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    static {
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [co.ujet.android.clean.presentation.UjetBaseActivity$broadcastReceiver$1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [co.ujet.android.clean.presentation.UjetBaseActivity$autoRotationObserver$1] */
    public UjetBaseActivity() {
        final Handler handler = new Handler(Looper.getMainLooper());
        this.d = new ContentObserver(handler) { // from class: co.ujet.android.clean.presentation.UjetBaseActivity$autoRotationObserver$1
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                TraceFieldInterface traceFieldInterface = this.a;
                int i = UjetBaseActivity.f;
                int i2 = 1;
                if (Settings.System.getInt(traceFieldInterface.getContentResolver(), "accelerometer_rotation", 0) == 1 && !Configuration.Companion.a().B) {
                    i2 = 4;
                }
                traceFieldInterface.setRequestedOrientation(i2);
            }
        };
        this.e = new BroadcastReceiver() { // from class: co.ujet.android.clean.presentation.UjetBaseActivity$broadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual("co.ujet.broadcast.close_sdk", intent.getAction())) {
                    this.a.finish();
                }
            }
        };
    }

    public static final WindowInsets a(View view, View view2, WindowInsets windowInsets) {
        WindowInsetsController windowInsetsController;
        Intrinsics.checkNotNullParameter(view, "$decorView");
        Intrinsics.checkNotNullParameter(view2, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        if (windowInsets.isVisible(1) && (windowInsetsController = view.getWindowInsetsController()) != null) {
            windowInsetsController.hide(WindowInsets.Type.statusBars());
        }
        return view.onApplyWindowInsets(windowInsets);
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public final void attachBaseContext(Context context) {
        Context context2;
        Intrinsics.checkNotNullParameter(context, "context");
        ResizeTextAccessibilityUtil resizeTextAccessibilityUtil = ResizeTextAccessibilityUtil.INSTANCE;
        if (resizeTextAccessibilityUtil.isResizeAccessibilityConfigUpdated(context)) {
            resizeTextAccessibilityUtil.setFontSizeAdjustedAfterExceeding(false);
            resizeTextAccessibilityUtil.setFontSizeAdjustedAfterShrunken(false);
            android.content.res.Configuration configuration = context.getResources().getConfiguration();
            if (!resizeTextAccessibilityUtil.isFontSizeExceededLimit(context) || configuration == null) {
                context2 = context;
                context = context2;
            } else {
                float maxFontSize = resizeTextAccessibilityUtil.getMaxFontSize(context);
                configuration.fontScale = maxFontSize;
                context2 = context;
                ResizeTextAccessibilityUtil.saveResizeAccessibilityConfig$default(resizeTextAccessibilityUtil, context2, maxFontSize, resizeTextAccessibilityUtil.getDisplayDensityScaleFactor(context), false, 8, null);
                resizeTextAccessibilityUtil.setFontSizeAdjustedAfterExceeding(true);
                context = context2.createConfigurationContext(configuration);
                Intrinsics.checkNotNullExpressionValue(context, "context.createConfigurat…Context(resConfiguration)");
            }
            if (resizeTextAccessibilityUtil.isFontSizeShrunkenBelowLimit(context2) && configuration != null) {
                configuration.fontScale = 1.0f;
                ResizeTextAccessibilityUtil.saveResizeAccessibilityConfig$default(resizeTextAccessibilityUtil, context2, 1.0f, resizeTextAccessibilityUtil.getDisplayDensityScaleFactor(context2), false, 8, null);
                resizeTextAccessibilityUtil.setFontSizeAdjustedAfterShrunken(true);
                context = context2.createConfigurationContext(configuration);
                Intrinsics.checkNotNullExpressionValue(context, "context.createConfigurat…Context(resConfiguration)");
            }
            if (!resizeTextAccessibilityUtil.isFontSizeAdjustedAfterExceeding() && !resizeTextAccessibilityUtil.isFontSizeAdjustedAfterShrunken()) {
                if (configuration == null) {
                    return;
                } else {
                    resizeTextAccessibilityUtil.saveResizeAccessibilityConfig(context2, configuration.fontScale, resizeTextAccessibilityUtil.getDisplayDensityScaleFactor(context2), false);
                }
            }
        }
        super.attachBaseContext(context);
    }

    public abstract void g2();

    /* JADX WARN: Multi-variable type inference failed */
    public final void h2() {
        if (Configuration.Companion.a().x) {
            final View decorView = getWindow().getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
            WindowInsetsController windowInsetsController = decorView.getWindowInsetsController();
            if (windowInsetsController != null) {
                windowInsetsController.hide(WindowInsets.Type.statusBars());
            }
            decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: co.ujet.android.clean.presentation.UjetBaseActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    return UjetBaseActivity.a(decorView, view, windowInsets);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final UjetStyle i2() {
        Intrinsics.checkNotNullParameter(this, "context");
        return UjetStyle.INSTANCE.getInstance(this, (co.ujet.android.modulemanager.entrypoints.configuration.Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(co.ujet.android.modulemanager.entrypoints.configuration.Configuration.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j2() {
        Injection.i(this).a(new LanguageChooser.Callback() { // from class: co.ujet.android.clean.presentation.UjetBaseActivity$$ExternalSyntheticLambda0
            @Override // co.ujet.android.clean.domain.language.LanguageChooser.Callback
            public final void a(String str) {
                UjetBaseActivity.a(this.f$0, str);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("UjetBaseActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "UjetBaseActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "UjetBaseActivity#onCreate", (ArrayList) null);
        }
        Locale localeA = LocaleUtil.a(this);
        Intrinsics.checkNotNullExpressionValue(localeA, "getCurrentLocale(this)");
        this.a = localeA;
        j2();
        setFinishOnTouchOutside(false);
        Object[] objArr = {getClass().getSimpleName()};
        int i = Logger.a;
        Intrinsics.checkNotNullParameter(objArr, "args");
        LoggerPrinter loggerPrinter = Logger.b;
        int i2 = 1;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 1);
        loggerPrinter.getClass();
        Intrinsics.checkNotNullParameter(objArrCopyOf, "args");
        LocalBroadcastManager.getInstance(this).registerReceiver(this.e, new IntentFilter("co.ujet.broadcast.close_sdk"));
        getContentResolver().registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), true, this.d);
        g2();
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        h2();
        if (this.c) {
            if (Settings.System.getInt(getContentResolver(), "accelerometer_rotation", 0) == 1 && !Configuration.Companion.a().B) {
                i2 = 4;
            }
            setRequestedOrientation(i2);
            this.c = false;
        }
        TraceMachine.exitMethod();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDestroy() {
        Logger.a("onDestroy %s", getClass().getSimpleName());
        LocalBroadcastManager.getInstance(this).unregisterReceiver(this.e);
        getContentResolver().unregisterContentObserver(this.d);
        super.onDestroy();
    }

    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
        j2();
        Logger.a("onNewIntent %s", getClass().getSimpleName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPause() {
        Locale locale = this.a;
        if (locale == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originLocale");
            locale = null;
        }
        LocaleUtil.a((Context) this, locale);
        Logger.a("onPause %s", getClass().getSimpleName());
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
        this.b = true;
    }

    public void onResume() {
        j2();
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        this.b = false;
        Logger.a("onResume %s", getClass().getSimpleName());
    }

    public final void onStart() {
        ApplicationStateMonitor.getInstance().activityStarted();
        super.onStart();
        Logger.a("onStart %s", getClass().getSimpleName());
    }

    public final void onStop() {
        ApplicationStateMonitor.getInstance().activityStopped();
        UjetLogger ujetLogger = Logger.c;
        if (ujetLogger != null) {
            ujetLogger.a();
        }
        Logger.a("onStop %s", getClass().getSimpleName());
        super.onStop();
    }

    public final void onWindowFocusChanged(boolean z) {
        if (z || this.b) {
            return;
        }
        h2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean t(String str) {
        return (isFinishing() || isDestroyed() || str == null || !LocaleUtil.a((Context) this, str)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(UjetBaseActivity ujetBaseActivity, String str) {
        Intrinsics.checkNotNullParameter(ujetBaseActivity, "this$0");
        if (ujetBaseActivity.isFinishing() || ujetBaseActivity.isDestroyed()) {
            return;
        }
        ujetBaseActivity.t(str);
    }
}
