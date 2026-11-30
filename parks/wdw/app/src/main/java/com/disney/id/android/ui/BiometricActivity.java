package com.disney.id.android.ui;

import android.os.Bundle;
import androidx.core.view.f1;
import androidx.fragment.app.r;
import androidx.lifecycle.t1;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.biometrics.BiometricAuthCallback;
import com.disney.id.android.core.biometrics.BiometricPromptUtils;
import com.disney.id.android.ui.viewmodel.BiometricViewModel;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/id/android/ui/BiometricActivity;", "Landroidx/fragment/app/r;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", C4Constants.LogDomain.DEFAULT, "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/id/android/ui/viewmodel/BiometricViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/id/android/ui/viewmodel/BiometricViewModel;", "viewModel", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nBiometricActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BiometricActivity.kt\ncom/disney/id/android/ui/BiometricActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,48:1\n70#2,11:49\n*S KotlinDebug\n*F\n+ 1 BiometricActivity.kt\ncom/disney/id/android/ui/BiometricActivity\n*L\n22#1:49,11\n*E\n"})
public final class BiometricActivity extends r implements TraceFieldInterface {

    @NotNull
    public static final String EXTRA_LANGUAGE = "language";

    @NotNull
    public static final String EXTRA_LOGIN_ID = "login_id";
    public Trace _nr_trace;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;
    public static final int $stable = 8;

    public BiometricActivity() {
        final Function0 function0 = null;
        this.viewModel = new t1(Reflection.getOrCreateKotlinClass(BiometricViewModel.class), new Function0<w1>() { // from class: com.disney.id.android.ui.BiometricActivity$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m117invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.disney.id.android.ui.c
            public final Object invoke() {
                return BiometricActivity.viewModel_delegate$lambda$0();
            }
        }, new Function0<z5.a>() { // from class: com.disney.id.android.ui.BiometricActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final z5.a invoke() {
                z5.a aVar;
                Function0 function1 = function0;
                return (function1 == null || (aVar = (z5.a) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : aVar;
            }
        });
    }

    private final BiometricViewModel getViewModel() {
        return (BiometricViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onCreate$lambda$1(BiometricActivity biometricActivity) {
        biometricActivity.getViewModel().onAuthenticationSuccess();
        biometricActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onCreate$lambda$2(BiometricActivity biometricActivity, int i) {
        biometricActivity.getViewModel().onAuthenticationFailure(i);
        biometricActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c viewModel_delegate$lambda$0() {
        return new BiometricViewModel.Factory();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("BiometricActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "BiometricActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "BiometricActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        f1.a(getWindow());
        s.f fVar = new s.f(this, androidx.core.content.a.getMainExecutor(this), BiometricAuthCallback.INSTANCE.forActivity(new Function0() { // from class: com.disney.id.android.ui.a
            public final Object invoke() {
                return BiometricActivity.onCreate$lambda$1(this.a);
            }
        }, new Function1() { // from class: com.disney.id.android.ui.b
            public final Object invoke(Object obj) {
                return BiometricActivity.onCreate$lambda$2(this.a, ((Integer) obj).intValue());
            }
        }));
        BiometricPromptUtils biometricPromptUtils = BiometricPromptUtils.INSTANCE;
        String stringExtra = getIntent().getStringExtra(EXTRA_LOGIN_ID);
        String stringExtra2 = getIntent().getStringExtra(EXTRA_LANGUAGE);
        if (stringExtra2 == null) {
            stringExtra2 = "en";
        }
        fVar.a(biometricPromptUtils.createPromptInfo(this, stringExtra, stringExtra2));
        TraceMachine.exitMethod();
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }
}
