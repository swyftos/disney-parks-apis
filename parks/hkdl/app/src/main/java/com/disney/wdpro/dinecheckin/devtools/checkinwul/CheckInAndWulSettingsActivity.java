package com.disney.wdpro.dinecheckin.devtools.checkinwul;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.s;
import androidx.compose.runtime.Composer;
import androidx.lifecycle.t1;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import b1.w3;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import d.n;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import k1.n3;
import k1.q0;
import k1.t;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import s1.v;
import t5.a;
import zp.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR(\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006#²\u0006\u0014\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsActivity;", "Landroidx/appcompat/app/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "Z1", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "getViewModelFactory$annotations", "Lzp/e;", "viewModel$delegate", "Lkotlin/Lazy;", "Y1", "()Lzp/e;", "viewModel", "Lzp/d;", "store", "Lzp/d;", "W1", "()Lzp/d;", "setStore", "(Lzp/d;)V", "Companion", "a", "", "", "toolboxPresets", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nCheckInAndWulSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInAndWulSettingsActivity.kt\ncom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,95:1\n70#2,11:96\n1282#3,6:107\n1282#3,6:113\n1282#3,6:119\n85#4:125\n*S KotlinDebug\n*F\n+ 1 CheckInAndWulSettingsActivity.kt\ncom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsActivity\n*L\n43#1:96,11\n56#1:107,6\n64#1:113,6\n65#1:119,6\n55#1:125\n*E\n"})
public final class CheckInAndWulSettingsActivity extends androidx.appcompat.app.d implements TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = new t1(Reflection.getOrCreateKotlinClass(e.class), new c(this), new Function0() { // from class: zp.a
        public final Object invoke() {
            return CheckInAndWulSettingsActivity.j2(this.a);
        }
    }, new d(null, this));

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "", "destinationCode", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "b", "(Landroid/content/Context;Ljava/lang/String;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "EXTRA_DESTINATION_CODE", "Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCheckInAndWulSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInAndWulSettingsActivity.kt\ncom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1#2:96\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Intent a(Context context, String destinationCode) {
            Intent intent = new Intent(context, (Class<?>) CheckInAndWulSettingsActivity.class);
            if (destinationCode != null) {
                intent.putExtra("extra_destination_code", destinationCode);
            }
            return intent;
        }

        @JvmStatic
        public final IntentNavigationEntry b(Context context, String destinationCode) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            IntentNavigationEntry intentNavigationEntryBuild = new IntentNavigationEntry.b(a(context, destinationCode)).withAnimations(new p70.d()).withLoginCheck().build();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryBuild, "build(...)");
            return intentNavigationEntryBuild;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity$onCreate$1$1$1$1", f = "CheckInAndWulSettingsActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckInAndWulSettingsActivity.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CheckInAndWulSettingsActivity.this.Y1().F();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$3\n*L\n1#1,83:1\n*E\n"})
    public static final class c implements Function0<w1> {
        final /* synthetic */ s $this_viewModels;

        public c(s sVar) {
            this.$this_viewModels = sVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final w1 invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nActivityViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt$viewModels$4\n*L\n1#1,83:1\n*E\n"})
    public static final class d implements Function0<a> {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ s $this_viewModels;

        public d(Function0 function0, s sVar) {
            this.$extrasProducer = function0;
            this.$this_viewModels = sVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            a aVar;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (aVar = (a) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final e Y1() {
        return (e) this.viewModel.getValue();
    }

    @JvmStatic
    public static final IntentNavigationEntry c2(Context context, String str) {
        return INSTANCE.b(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f2(final CheckInAndWulSettingsActivity checkInAndWulSettingsActivity, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1407021333, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity.onCreate.<anonymous> (CheckInAndWulSettingsActivity.kt:53)");
            }
            h90.a.a((Context) null, false, false, (w3) null, v.e(-377216382, true, new Function2() { // from class: zp.c
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAndWulSettingsActivity.g2(this.a, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 24576, 15);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g2(CheckInAndWulSettingsActivity checkInAndWulSettingsActivity, Composer composer, int i) {
        if (!composer.g((i & 3) != 2, i & 1)) {
            composer.r();
            return Unit.INSTANCE;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-377216382, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity.onCreate.<anonymous>.<anonymous> (CheckInAndWulSettingsActivity.kt:54)");
        }
        n3 n3VarC = t1.c.c(checkInAndWulSettingsActivity.Y1().E(), (Object) null, composer, 48);
        Unit unit = Unit.INSTANCE;
        boolean zR = composer.R(checkInAndWulSettingsActivity);
        Object objO = composer.O();
        if (zR || objO == Composer.a.a()) {
            objO = checkInAndWulSettingsActivity.new b(null);
            composer.I(objO);
        }
        q0.g(unit, (Function2) objO, composer, 6);
        i2(n3VarC);
        checkInAndWulSettingsActivity.W1();
        throw null;
    }

    private static final List<Object> i2(n3<? extends List<Object>> n3Var) {
        return (List) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c j2(CheckInAndWulSettingsActivity checkInAndWulSettingsActivity) {
        return checkInAndWulSettingsActivity.Z1();
    }

    public final zp.d W1() {
        Intrinsics.throwUninitializedPropertyAccessException("store");
        return null;
    }

    public final u1.c Z1() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("CheckInAndWulSettingsActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "CheckInAndWulSettingsActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "CheckInAndWulSettingsActivity#onCreate", (ArrayList) null);
        }
        if ((getApplicationInfo().flags & 2) == 0) {
            super/*androidx.fragment.app.r*/.onCreate(savedInstanceState);
            finish();
            TraceMachine.exitMethod();
        } else {
            cl0.a.a(this);
            super/*androidx.fragment.app.r*/.onCreate(savedInstanceState);
            n.b(this, (t) null, v.c(-1407021333, true, new Function2() { // from class: zp.b
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAndWulSettingsActivity.f2(this.a, (Composer) obj, ((Integer) obj2).intValue());
                }
            }), 1, (Object) null);
            TraceMachine.exitMethod();
        }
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
