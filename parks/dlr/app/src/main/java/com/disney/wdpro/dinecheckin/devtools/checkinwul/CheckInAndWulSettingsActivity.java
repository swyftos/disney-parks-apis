package com.disney.wdpro.dinecheckin.devtools.checkinwul;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.lifecycle.t1;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import c1.s6;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.devtools.checkinwul.di.CheckInWulSettingsActivityModuleKt;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.v4;
import n1.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR(\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b\n\u0010\u000b\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\"²\u0006\u0014\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001f8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsActivity;", "Landroidx/appcompat/app/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "getViewModelFactory$annotations", "Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsStore;", "store", "Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsStore;", "getStore", "()Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsStore;", "setStore", "(Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsStore;)V", "Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInWulSettingsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInWulSettingsViewModel;", "viewModel", "Companion", "", "Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/WulPresetRestaurant;", "toolboxPresets", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nCheckInAndWulSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInAndWulSettingsActivity.kt\ncom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,95:1\n70#2,11:96\n1282#3,6:107\n1282#3,6:113\n1282#3,6:119\n85#4:125\n*S KotlinDebug\n*F\n+ 1 CheckInAndWulSettingsActivity.kt\ncom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsActivity\n*L\n43#1:96,11\n56#1:107,6\n64#1:113,6\n65#1:119,6\n55#1:125\n*E\n"})
public final class CheckInAndWulSettingsActivity extends androidx.appcompat.app.d implements TraceFieldInterface {

    @NotNull
    public static final String EXTRA_DESTINATION_CODE = "extra_destination_code";
    public Trace _nr_trace;

    @Inject
    public CheckInAndWulSettingsStore store;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007J\u001c\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsActivity$Companion;", "", "<init>", "()V", "EXTRA_DESTINATION_CODE", "", "newNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "destinationCode", "newIntent", "Landroid/content/Intent;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCheckInAndWulSettingsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInAndWulSettingsActivity.kt\ncom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInAndWulSettingsActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1#2:96\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Intent newIntent(Context context, String destinationCode) {
            Intent intent = new Intent(context, (Class<?>) CheckInAndWulSettingsActivity.class);
            if (destinationCode != null) {
                intent.putExtra(CheckInAndWulSettingsActivity.EXTRA_DESTINATION_CODE, destinationCode);
            }
            return intent;
        }

        static /* synthetic */ Intent newIntent$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            return companion.newIntent(context, str);
        }

        public static /* synthetic */ IntentNavigationEntry newNavigationEntry$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            return companion.newNavigationEntry(context, str);
        }

        @JvmStatic
        @NotNull
        public final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @Nullable String destinationCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(newIntent(context, destinationCode)).withAnimations(new com.disney.wdpro.support.anim.d()).withLoginCheck().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
    }

    public CheckInAndWulSettingsActivity() {
        final Function0 function0 = null;
        this.viewModel = new t1(Reflection.getOrCreateKotlinClass(CheckInWulSettingsViewModel.class), new Function0<w1>() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity$special$$inlined$viewModels$default$2
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m87invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.a
            public final Object invoke() {
                return this.a.getViewModelFactory();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity$special$$inlined$viewModels$default$3
            public final z5.a invoke() {
                z5.a aVar;
                Function0 function1 = function0;
                return (function1 == null || (aVar = (z5.a) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : aVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CheckInWulSettingsViewModel getViewModel() {
        return (CheckInWulSettingsViewModel) this.viewModel.getValue();
    }

    @Named(CheckInWulSettingsActivityModuleKt.CHECK_IN_WUL_SETTINGS_VIEW_MODEL_FACTORY)
    public static /* synthetic */ void getViewModelFactory$annotations() {
    }

    @JvmStatic
    @NotNull
    public static final IntentNavigationEntry newNavigationEntry(@NotNull Context context, @Nullable String str) {
        return INSTANCE.newNavigationEntry(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(final CheckInAndWulSettingsActivity checkInAndWulSettingsActivity, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1407021333, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity.onCreate.<anonymous> (CheckInAndWulSettingsActivity.kt:53)");
            }
            p80.a.a((Context) null, false, false, (s6) null, v1.v.e(-377216382, true, new Function2() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.b
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAndWulSettingsActivity.onCreate$lambda$0$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 24576, 15);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0(final CheckInAndWulSettingsActivity checkInAndWulSettingsActivity, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-377216382, i, -1, "com.disney.wdpro.dinecheckin.devtools.checkinwul.CheckInAndWulSettingsActivity.onCreate.<anonymous>.<anonymous> (CheckInAndWulSettingsActivity.kt:54)");
            }
            v4 v4VarC = w1.c.c(checkInAndWulSettingsActivity.getViewModel().getToolboxPresets(), (Object) null, mVar, 48);
            Unit unit = Unit.INSTANCE;
            boolean zP = mVar.P(checkInAndWulSettingsActivity);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new CheckInAndWulSettingsActivity$onCreate$1$1$1$1(checkInAndWulSettingsActivity, null);
                mVar.G(objN);
            }
            z0.g(unit, (Function2) objN, mVar, 6);
            List<WulPresetRestaurant> listOnCreate$lambda$0$0$0 = onCreate$lambda$0$0$0(v4VarC);
            String anchor = checkInAndWulSettingsActivity.getStore().readAnchor();
            String str = anchor == null ? "" : anchor;
            String offsetMeters = checkInAndWulSettingsActivity.getStore().readOffsetMeters();
            String str2 = offsetMeters == null ? "" : offsetMeters;
            String bearingDegrees = checkInAndWulSettingsActivity.getStore().readBearingDegrees();
            String str3 = bearingDegrees == null ? "" : bearingDegrees;
            boolean zP2 = mVar.P(checkInAndWulSettingsActivity);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.c
                    public final Object invoke() {
                        return CheckInAndWulSettingsActivity.onCreate$lambda$0$0$2$0(this.a);
                    }
                };
                mVar.G(objN2);
            }
            Function0 function0 = (Function0) objN2;
            boolean zP3 = mVar.P(checkInAndWulSettingsActivity);
            Object objN3 = mVar.N();
            if (zP3 || objN3 == n1.m.a.a()) {
                objN3 = new Function3() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.d
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CheckInAndWulSettingsActivity.onCreate$lambda$0$0$3$0(this.a, (String) obj, (String) obj2, (String) obj3);
                    }
                };
                mVar.G(objN3);
            }
            CheckInWulSettingsScreenKt.CheckInWulSettingsScreen(listOnCreate$lambda$0$0$0, str, str2, str3, function0, (Function3) objN3, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final List<WulPresetRestaurant> onCreate$lambda$0$0$0(v4<? extends List<WulPresetRestaurant>> v4Var) {
        return (List) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onCreate$lambda$0$0$2$0(CheckInAndWulSettingsActivity checkInAndWulSettingsActivity) {
        checkInAndWulSettingsActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit onCreate$lambda$0$0$3$0(CheckInAndWulSettingsActivity checkInAndWulSettingsActivity, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "anchor");
        Intrinsics.checkNotNullParameter(str2, "offsetMeters");
        Intrinsics.checkNotNullParameter(str3, "bearingDegrees");
        checkInAndWulSettingsActivity.getStore().write(str, str2, str3);
        Toast.makeText((Context) checkInAndWulSettingsActivity, R.string.dine_check_in_wul_settings_saved, 0).show();
        checkInAndWulSettingsActivity.finish();
        return Unit.INSTANCE;
    }

    @NotNull
    public final CheckInAndWulSettingsStore getStore() {
        CheckInAndWulSettingsStore checkInAndWulSettingsStore = this.store;
        if (checkInAndWulSettingsStore != null) {
            return checkInAndWulSettingsStore;
        }
        Intrinsics.throwUninitializedPropertyAccessException("store");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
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
            dagger.android.a.a(this);
            super/*androidx.fragment.app.r*/.onCreate(savedInstanceState);
            d.n.b(this, (n1.y) null, v1.v.c(-1407021333, true, new Function2() { // from class: com.disney.wdpro.dinecheckin.devtools.checkinwul.e
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInAndWulSettingsActivity.onCreate$lambda$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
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

    public final void setStore(@NotNull CheckInAndWulSettingsStore checkInAndWulSettingsStore) {
        Intrinsics.checkNotNullParameter(checkInAndWulSettingsStore, "<set-?>");
        this.store = checkInAndWulSettingsStore;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
