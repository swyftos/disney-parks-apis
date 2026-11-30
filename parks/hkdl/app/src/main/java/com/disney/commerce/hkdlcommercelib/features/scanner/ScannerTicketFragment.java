package com.disney.commerce.hkdlcommercelib.features.scanner;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.c0;
import androidx.core.view.k1;
import androidx.core.view.q0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r0;
import androidx.lifecycle.f0;
import androidx.lifecycle.s;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import androidx.navigation.v1;
import androidx.navigation.z;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableViewModel;
import com.disney.hkdlcore.databinding.ScannerCameraBinding;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.ManualInputDisplayModel;
import com.disney.hkdlcore.models.ui.ValidateTextResult;
import com.disney.hkdlcore.viewmodels.ScannerCameraViewModel;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.scanner.ManualInputBottomSheetKt;
import com.disney.hkdlcore.views.scanner.ScannerCameraComposableKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import java.util.List;
import k1.n3;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlinx.coroutines.p0;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020$8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0013R\u0014\u00101\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0013R\u0014\u00103\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0013¨\u00066²\u0006\f\u00105\u001a\u0002048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/scanner/ScannerTicketFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/hkdlcore/databinding/ScannerCameraBinding;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "qrCode", C4Constants.LogDomain.DEFAULT, "scannerRegexValidator", "(Ljava/lang/String;)Ljava/util/List;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", C4Constants.LogDomain.DEFAULT, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "(Lcom/disney/hkdlcore/databinding/ScannerCameraBinding;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/hkdlcore/databinding/ScannerCameraBinding;", "Lcom/disney/commerce/hkdlcommercelib/features/scanner/ScannerTicketFragmentArgs;", "args$delegate", "Landroidx/navigation/z;", "getArgs", "()Lcom/disney/commerce/hkdlcommercelib/features/scanner/ScannerTicketFragmentArgs;", "args", "Lcom/disney/hkdlcore/viewmodels/ScannerCameraViewModel;", "scannerViewModel$delegate", "Lkotlin/Lazy;", "getScannerViewModel", "()Lcom/disney/hkdlcore/viewmodels/ScannerCameraViewModel;", "scannerViewModel", "Lcom/disney/commerce/hkdlcommercelib/features/scanner/ScannerTicketViewModel;", "scannerTicketViewModel$delegate", "getScannerTicketViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/scanner/ScannerTicketViewModel;", "scannerTicketViewModel", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableViewModel;", "linkTableViewModel$delegate", "getLinkTableViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableViewModel;", "linkTableViewModel", "getScannerRegex", "scannerRegex", "getManualInputRegex", "manualInputRegex", "getPoiLocationConfigUrl", "poiLocationConfigUrl", "Lcom/disney/hkdlcore/models/ui/ManualInputDisplayModel;", "manualInputDisplayModel", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nScannerTicketFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScannerTicketFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/scanner/ScannerTicketFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,111:1\n42#2,3:112\n106#3,15:115\n106#3,15:130\n172#3,9:145\n75#4:154\n1282#5,6:155\n1282#5,6:161\n1282#5,6:167\n1282#5,6:174\n85#6:173\n*S KotlinDebug\n*F\n+ 1 ScannerTicketFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/scanner/ScannerTicketFragment\n*L\n29#1:112,3\n41#1:115,15\n49#1:130,15\n55#1:145,9\n74#1:154\n82#1:155,6\n85#1:161,6\n79#1:167,6\n95#1:174,6\n73#1:173\n*E\n"})
public final class ScannerTicketFragment extends HKDLBaseFragment<ScannerCameraBinding> {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    private final z args = new z(Reflection.getOrCreateKotlinClass(ScannerTicketFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$special$$inlined$navArgs$1
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m213invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    /* JADX INFO: renamed from: linkTableViewModel$delegate, reason: from kotlin metadata */
    private final Lazy linkTableViewModel;

    /* JADX INFO: renamed from: scannerTicketViewModel$delegate, reason: from kotlin metadata */
    private final Lazy scannerTicketViewModel;

    /* JADX INFO: renamed from: scannerViewModel$delegate, reason: from kotlin metadata */
    private final Lazy scannerViewModel;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$onViewCreated$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$onViewCreated$1", f = "ScannerTicketFragment.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$onViewCreated$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$onViewCreated$1$1", f = "ScannerTicketFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @Instrumented
        static final class C00781 extends SuspendLambda implements Function2<Unit, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ScannerTicketFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00781(ScannerTicketFragment scannerTicketFragment, Continuation<? super C00781> continuation) {
                super(2, continuation);
                this.this$0 = scannerTicketFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00781(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                v1 v1VarA = androidx.navigation.fragment.c.a(this.this$0);
                if (v1VarA instanceof v1) {
                    NavigationController.popBackStack(v1VarA);
                } else {
                    v1VarA.S();
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
                return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScannerTicketFragment.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i<Unit> routeBack = ScannerTicketFragment.this.getLinkTableViewModel().getRouteBack();
                C00781 c00781 = new C00781(ScannerTicketFragment.this, null);
                this.label = 1;
                if (ln0.k.l(routeBack, c00781, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public ScannerTicketFragment() {
        Function0 function0 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.k
            public final Object invoke() {
                return ScannerTicketFragment.scannerViewModel_delegate$lambda$0(this.a);
            }
        };
        final Function0<Fragment> function1 = new Function0<Fragment>() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$special$$inlined$viewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m214invoke() {
                return this;
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Lazy lazy = LazyKt.lazy(lazyThreadSafetyMode, new Function0<x1>() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$special$$inlined$viewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x1 m216invoke() {
                return (x1) function1.invoke();
            }
        });
        final Function0 function2 = null;
        this.scannerViewModel = r0.b(this, Reflection.getOrCreateKotlinClass(ScannerCameraViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m217invoke() {
                return r0.a(lazy).getViewModelStore();
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$special$$inlined$viewModels$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final t5.a invoke() {
                t5.a aVar;
                Function0 function3 = function2;
                if (function3 != null && (aVar = (t5.a) function3.invoke()) != null) {
                    return aVar;
                }
                s sVarA = r0.a(lazy);
                s sVar = sVarA instanceof s ? sVarA : null;
                return sVar != null ? sVar.getDefaultViewModelCreationExtras() : t5.a.b.c;
            }
        }, function0);
        Function0 function3 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.l
            public final Object invoke() {
                return ScannerTicketFragment.scannerTicketViewModel_delegate$lambda$0(this.a);
            }
        };
        final Function0<Fragment> function4 = new Function0<Fragment>() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Fragment m220invoke() {
                return this;
            }
        };
        final Lazy lazy2 = LazyKt.lazy(lazyThreadSafetyMode, new Function0<x1>() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$special$$inlined$viewModels$default$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final x1 m221invoke() {
                return (x1) function4.invoke();
            }
        });
        this.scannerTicketViewModel = r0.b(this, Reflection.getOrCreateKotlinClass(ScannerTicketViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$special$$inlined$viewModels$default$8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m222invoke() {
                return r0.a(lazy2).getViewModelStore();
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$special$$inlined$viewModels$default$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final t5.a invoke() {
                t5.a aVar;
                Function0 function5 = function2;
                if (function5 != null && (aVar = (t5.a) function5.invoke()) != null) {
                    return aVar;
                }
                s sVarA = r0.a(lazy2);
                s sVar = sVarA instanceof s ? sVarA : null;
                return sVar != null ? sVar.getDefaultViewModelCreationExtras() : t5.a.b.c;
            }
        }, function3);
        this.linkTableViewModel = r0.b(this, Reflection.getOrCreateKotlinClass(LinkTableViewModel.class), new Function0<w1>() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$special$$inlined$activityViewModels$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m210invoke() {
                w1 viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<t5.a>() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public final t5.a invoke() {
                t5.a aVar;
                Function0 function5 = function2;
                if (function5 != null && (aVar = (t5.a) function5.invoke()) != null) {
                    return aVar;
                }
                t5.a defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<u1.c>() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment$special$$inlined$activityViewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final u1.c m212invoke() {
                u1.c defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    private final ScannerTicketFragmentArgs getArgs() {
        return (ScannerTicketFragmentArgs) this.args.getValue();
    }

    private final String getManualInputRegex() {
        String manualInputRegex = getArgs().getManualInputRegex();
        Intrinsics.checkNotNullExpressionValue(manualInputRegex, "getManualInputRegex(...)");
        return manualInputRegex;
    }

    private final String getPoiLocationConfigUrl() {
        String poiLocationConfigUrl = getArgs().getPoiLocationConfigUrl();
        Intrinsics.checkNotNullExpressionValue(poiLocationConfigUrl, "getPoiLocationConfigUrl(...)");
        return poiLocationConfigUrl;
    }

    private final String getScannerRegex() {
        String scannerRegex = getArgs().getScannerRegex();
        Intrinsics.checkNotNullExpressionValue(scannerRegex, "getScannerRegex(...)");
        return scannerRegex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1 onViewCreated$lambda$0(View view, k1 k1Var) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(k1Var, "<unused var>");
        return k1.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(final ScannerTicketFragment scannerTicketFragment, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2099482028, i, -1, "com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment.onViewCreated.<anonymous> (ScannerTicketFragment.kt:72)");
            }
            final n3 n3VarA = d0.a(scannerTicketFragment.getScannerTicketViewModel().getManualInputDisplayModel(), (CoroutineContext) null, composer, 0, 1);
            Context context = (Context) composer.p(AndroidCompositionLocals_androidKt.g());
            String strLocalize = ViewKt.localize(context, "scanner.title.scanner.text");
            ScannerCameraViewModel scannerViewModel = scannerTicketFragment.getScannerViewModel();
            String strLocalize2 = ViewKt.localize(context, "scanner.btn.manual_input.text");
            boolean zR = composer.R(scannerTicketFragment);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.a
                    public final Object invoke() {
                        return ScannerTicketFragment.onViewCreated$lambda$1$1$0(this.a);
                    }
                };
                composer.I(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean zR2 = composer.R(scannerTicketFragment);
            Object objO2 = composer.O();
            if (zR2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.d
                    public final Object invoke(Object obj) {
                        return ScannerTicketFragment.onViewCreated$lambda$1$2$0(this.a, (List) obj);
                    }
                };
                composer.I(objO2);
            }
            Function1 function1 = (Function1) objO2;
            boolean zR3 = composer.R(scannerTicketFragment);
            Object objO3 = composer.O();
            if (zR3 || objO3 == Composer.a.a()) {
                objO3 = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.e
                    public final Object invoke() {
                        return ScannerTicketFragment.onViewCreated$lambda$1$3$0(this.a);
                    }
                };
                composer.I(objO3);
            }
            ScannerCameraComposableKt.ScannerCameraComposable(strLocalize, scannerViewModel, function0, function1, strLocalize2, (Function0) objO3, v.e(-1220400493, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.f
                public final Object invoke(Object obj, Object obj2) {
                    return ScannerTicketFragment.onViewCreated$lambda$1$4(this.a, n3VarA, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, (ScannerCameraViewModel.$stable << 3) | 1572864, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    private static final ManualInputDisplayModel onViewCreated$lambda$1$0(n3<ManualInputDisplayModel> n3Var) {
        return (ManualInputDisplayModel) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1$1$0(ScannerTicketFragment scannerTicketFragment) {
        v1 v1VarA = androidx.navigation.fragment.c.a(scannerTicketFragment);
        if (v1VarA instanceof v1) {
            NavigationController.popBackStack(v1VarA);
        } else {
            v1VarA.S();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1$2$0(ScannerTicketFragment scannerTicketFragment, List list) {
        Intrinsics.checkNotNullParameter(list, "validatedList");
        if (!list.isEmpty()) {
            scannerTicketFragment.getLinkTableViewModel().updateTableNumber((String) CollectionsKt.first(list));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1$3$0(ScannerTicketFragment scannerTicketFragment) {
        scannerTicketFragment.getScannerViewModel().toggleManualInput();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1$4(final ScannerTicketFragment scannerTicketFragment, n3 n3Var, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1220400493, i, -1, "com.disney.commerce.hkdlcommercelib.features.scanner.ScannerTicketFragment.onViewCreated.<anonymous>.<anonymous> (ScannerTicketFragment.kt:91)");
            }
            ScannerCameraViewModel scannerViewModel = scannerTicketFragment.getScannerViewModel();
            ManualInputDisplayModel manualInputDisplayModelOnViewCreated$lambda$1$0 = onViewCreated$lambda$1$0(n3Var);
            boolean zR = composer.R(scannerTicketFragment);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.c
                    public final Object invoke(Object obj) {
                        return ScannerTicketFragment.onViewCreated$lambda$1$4$0$0(this.a, (ValidateTextResult) obj);
                    }
                };
                composer.I(objO);
            }
            ManualInputBottomSheetKt.ManualInputBottomSheet(scannerViewModel, manualInputDisplayModelOnViewCreated$lambda$1$0, null, null, (Function1) objO, composer, ScannerCameraViewModel.$stable | (ManualInputDisplayModel.$stable << 3), 12);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1$4$0$0(ScannerTicketFragment scannerTicketFragment, ValidateTextResult validateTextResult) {
        Intrinsics.checkNotNullParameter(validateTextResult, "validateTextResult");
        if (validateTextResult.isValid()) {
            scannerTicketFragment.getLinkTableViewModel().updateTableNumber(validateTextResult.getValidatedText());
            scannerTicketFragment.getScannerViewModel().toggleManualInput();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MatchGroupCollection scannerRegexValidator$lambda$0(MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "it");
        return matchResult.getGroups();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String scannerRegexValidator$lambda$1(MatchGroup matchGroup) {
        if (matchGroup != null) {
            return matchGroup.getValue();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c scannerTicketViewModel_delegate$lambda$0(ScannerTicketFragment scannerTicketFragment) {
        return ScannerTicketViewModel.INSTANCE.Factory(scannerTicketFragment.getPoiLocationConfigUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c scannerViewModel_delegate$lambda$0(final ScannerTicketFragment scannerTicketFragment) {
        return ScannerCameraViewModel.Companion.Factory$default(ScannerCameraViewModel.INSTANCE, scannerTicketFragment.getScannerRegex(), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.b
            public final Object invoke(Object obj) {
                return ScannerTicketFragment.scannerViewModel_delegate$lambda$0$0(this.a, (String) obj);
            }
        }, scannerTicketFragment.getManualInputRegex(), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List scannerViewModel_delegate$lambda$0$0(ScannerTicketFragment scannerTicketFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return scannerTicketFragment.scannerRegexValidator(str);
    }

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    public final LinkTableViewModel getLinkTableViewModel() {
        return (LinkTableViewModel) this.linkTableViewModel.getValue();
    }

    public final ScannerTicketViewModel getScannerTicketViewModel() {
        return (ScannerTicketViewModel) this.scannerTicketViewModel.getValue();
    }

    public final ScannerCameraViewModel getScannerViewModel() {
        return (ScannerCameraViewModel) this.scannerViewModel.getValue();
    }

    public final List<String> scannerRegexValidator(String qrCode) {
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        return SequencesKt.toList(SequencesKt.map(SequencesKt.flattenSequenceOfIterable(SequencesKt.map(Regex.findAll$default(new Regex(getScannerRegex(), RegexOption.IGNORE_CASE), qrCode, 0, 2, (Object) null), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.g
            public final Object invoke(Object obj) {
                return ScannerTicketFragment.scannerRegexValidator$lambda$0((MatchResult) obj);
            }
        })), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.h
            public final Object invoke(Object obj) {
                return ScannerTicketFragment.scannerRegexValidator$lambda$1((MatchGroup) obj);
            }
        }));
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public ScannerCameraBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        ScannerCameraBinding scannerCameraBindingInflate = ScannerCameraBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(scannerCameraBindingInflate, "inflate(...)");
        return scannerCameraBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(ScannerCameraBinding scannerCameraBinding) {
        Intrinsics.checkNotNullParameter(scannerCameraBinding, "<this>");
        q0.y0(requireView(), new c0() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.i
            public final k1 b(View view, k1 k1Var) {
                return ScannerTicketFragment.onViewCreated$lambda$0(view, k1Var);
            }
        });
        getBinding().composeView.setContent(v.c(-2099482028, true, new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.scanner.j
            public final Object invoke(Object obj, Object obj2) {
                return ScannerTicketFragment.onViewCreated$lambda$1(this.a, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
