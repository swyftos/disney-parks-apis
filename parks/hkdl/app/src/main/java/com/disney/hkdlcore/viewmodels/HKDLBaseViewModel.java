package com.disney.hkdlcore.viewmodels;

import android.app.Application;
import androidx.lifecycle.e0;
import androidx.lifecycle.g0;
import androidx.lifecycle.s0;
import androidx.lifecycle.s1;
import androidx.lifecycle.u;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.extensions.LiveDataKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\r\u001a\u00028\u0001*\u00028\u0000H¦@¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00028\u0002*\u00028\u00022\u0006\u0010\u000f\u001a\u00028\u0001H&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0004¢\u0006\u0004\b\u0012\u0010\fJM\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00028\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n\u0018\u00010\u00162\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\n0\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\fJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\fJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00028\u0001H\u0004¢\u0006\u0004\b\u001e\u0010\u001fJD\u0010&\u001a\u00020\n\"\u0004\b\u0003\u0010 2\u0019\b\u0002\u0010\"\u001a\u0013\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0016¢\u0006\u0002\b!2\u0006\u0010#\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00030$¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020(2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\r\u0010-\u001a\u00020,¢\u0006\u0004\b-\u0010.R(\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R)\u0010A\u001a\u0010\u0012\f\u0012\n =*\u0004\u0018\u00018\u00028\u00020<8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b>\u00108\u001a\u0004\b?\u0010@R!\u0010G\u001a\b\u0012\u0004\u0012\u00020C0B8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bD\u00108\u001a\u0004\bE\u0010FR!\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00170<8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bH\u00108\u001a\u0004\bI\u0010@R)\u0010N\u001a\u0010\u0012\f\u0012\n =*\u0004\u0018\u00010K0K0<8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bL\u00108\u001a\u0004\bM\u0010@R\u0014\u0010R\u001a\u00020O8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0014\u0010V\u001a\u00020S8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010Y\u001a\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0011\u0010[\u001a\u00028\u00028F¢\u0006\u0006\u001a\u0004\bZ\u0010XR\u0017\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00170\\8F¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00140\\8F¢\u0006\u0006\u001a\u0004\b`\u0010^¨\u0006a"}, d2 = {"Lcom/disney/hkdlcore/viewmodels/HKDLBaseViewModel;", "Input", "Output", "ViewModel", "Landroidx/lifecycle/a;", "Landroidx/lifecycle/e0;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", C4Constants.LogDomain.DEFAULT, "onCleared", "()V", "reduce", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "output", "consume", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "clearAllJobs", "input", C4Constants.LogDomain.DEFAULT, "captureLoading", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "onError", "onSuccess", "dispatch", "(Ljava/lang/Object;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "addTaskCount", "reduceTaskCount", "update", "(Ljava/lang/Object;)V", "T", "Lkotlin/ExtensionFunctionType;", "only", "by", "Landroidx/lifecycle/s0;", "observer", "observe", "(Lkotlin/jvm/functions/Function1;Landroidx/lifecycle/e0;Landroidx/lifecycle/s0;)V", C4Constants.LogDomain.DEFAULT, "key", "localize", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "getAnalyticsTracker", "()Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "fragment", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "getFragment", "()Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "setFragment", "(Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;)V", "Landroidx/lifecycle/g0;", "lifecycleRegistry$delegate", "Lkotlin/Lazy;", "getLifecycleRegistry", "()Landroidx/lifecycle/g0;", "lifecycleRegistry", "Landroidx/lifecycle/r0;", "kotlin.jvm.PlatformType", "viewModel$delegate", "getViewModel", "()Landroidx/lifecycle/r0;", "viewModel", C4Constants.LogDomain.DEFAULT, "Lkotlinx/coroutines/f2;", "jobs$delegate", "getJobs", "()Ljava/util/List;", "jobs", "_error$delegate", "get_error", "_error", C4Constants.LogDomain.DEFAULT, "_tasks$delegate", "get_tasks", "_tasks", "Lpo/a;", "getCommonsComponent", "()Lpo/a;", "commonsComponent", "Landroidx/lifecycle/u;", "getLifecycle", "()Landroidx/lifecycle/u;", "lifecycle", "getDefaultViewModel", "()Ljava/lang/Object;", "defaultViewModel", "getCurrent", "current", "Landroidx/lifecycle/m0;", "getError", "()Landroidx/lifecycle/m0;", "error", "isProcessing", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nHKDLBaseViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLBaseViewModel.kt\ncom/disney/hkdlcore/viewmodels/HKDLBaseViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,164:1\n1869#2,2:165\n47#3,4:167\n*S KotlinDebug\n*F\n+ 1 HKDLBaseViewModel.kt\ncom/disney/hkdlcore/viewmodels/HKDLBaseViewModel\n*L\n68#1:165,2\n83#1:167,4\n*E\n"})
public abstract class HKDLBaseViewModel<Input, Output, ViewModel> extends androidx.lifecycle.a implements e0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: _error$delegate, reason: from kotlin metadata */
    private final Lazy _error;

    /* JADX INFO: renamed from: _tasks$delegate, reason: from kotlin metadata */
    private final Lazy _tasks;
    private HKDLBaseFragment<?> fragment;

    /* JADX INFO: renamed from: jobs$delegate, reason: from kotlin metadata */
    private final Lazy jobs;

    /* JADX INFO: renamed from: lifecycleRegistry$delegate, reason: from kotlin metadata */
    private final Lazy lifecycleRegistry;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: com.disney.hkdlcore.viewmodels.HKDLBaseViewModel$dispatch$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.viewmodels.HKDLBaseViewModel$dispatch$2", f = "HKDLBaseViewModel.kt", i = {0, 0}, l = {96}, m = "invokeSuspend", n = {"$this$launch", "job"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $captureLoading;
        final /* synthetic */ Input $input;
        final /* synthetic */ Function1<Output, Unit> $onSuccess;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ HKDLBaseViewModel<Input, Output, ViewModel> this$0;

        /* JADX INFO: renamed from: com.disney.hkdlcore.viewmodels.HKDLBaseViewModel$dispatch$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"Output", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlcore.viewmodels.HKDLBaseViewModel$dispatch$2$1", f = "HKDLBaseViewModel.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Output>, Object> {
            final /* synthetic */ Input $input;
            int label;
            final /* synthetic */ HKDLBaseViewModel<Input, Output, ViewModel> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(HKDLBaseViewModel<Input, Output, ViewModel> hKDLBaseViewModel, Input input, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = hKDLBaseViewModel;
                this.$input = input;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$input, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                HKDLBaseViewModel<Input, Output, ViewModel> hKDLBaseViewModel = this.this$0;
                Input input = this.$input;
                this.label = 1;
                Object objReduce = hKDLBaseViewModel.reduce(input, this);
                return objReduce == coroutine_suspended ? coroutine_suspended : objReduce;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Output> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(HKDLBaseViewModel<Input, Output, ViewModel> hKDLBaseViewModel, Function1<? super Output, Unit> function1, boolean z, Input input, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = hKDLBaseViewModel;
            this.$onSuccess = function1;
            this.$captureLoading = z;
            this.$input = input;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$onSuccess, this.$captureLoading, this.$input, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00a5  */
        /* JADX WARN: Code duplicated, block: B:33:? A[SYNTHETIC] */
        public final Object invokeSuspend(Object obj) throws Throwable {
            f2 f2Var;
            Throwable th;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f2 f2VarB = null;
                try {
                    f2VarB = kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (r0) null, new AnonymousClass1(this.this$0, this.$input, null), 3, (Object) null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = f2VarB;
                    this.label = 1;
                    Object objAwait = f2VarB.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    f2Var = f2VarB;
                    obj = objAwait;
                } catch (Throwable th2) {
                    th = th2;
                    f2Var = f2VarB;
                    th = th;
                    TypeIntrinsics.asMutableCollection(this.this$0.getJobs()).remove(f2Var);
                    if (this.$captureLoading) {
                        throw th;
                    }
                    androidx.lifecycle.r0<Integer> r0Var = this.this$0.get_tasks();
                    Object value = this.this$0.get_tasks().getValue();
                    Intrinsics.checkNotNull(value);
                    r0Var.setValue(Boxing.boxInt(((Number) value).intValue() - 1));
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f2Var = (f2) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    TypeIntrinsics.asMutableCollection(this.this$0.getJobs()).remove(f2Var);
                    if (this.$captureLoading) {
                        throw th;
                    }
                    androidx.lifecycle.r0<Integer> r0Var2 = this.this$0.get_tasks();
                    Object value2 = this.this$0.get_tasks().getValue();
                    Intrinsics.checkNotNull(value2);
                    r0Var2.setValue(Boxing.boxInt(((Number) value2).intValue() - 1));
                    throw th;
                }
            }
            this.this$0.update((Output) obj);
            this.$onSuccess.invoke(obj);
            TypeIntrinsics.asMutableCollection(this.this$0.getJobs()).remove(f2Var);
            if (this.$captureLoading) {
                androidx.lifecycle.r0<Integer> r0Var3 = this.this$0.get_tasks();
                Object value3 = this.this$0.get_tasks().getValue();
                Intrinsics.checkNotNull(value3);
                r0Var3.setValue(Boxing.boxInt(((Number) value3).intValue() - 1));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKDLBaseViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.lifecycleRegistry = LazyKt.lazy(new Function0() { // from class: com.disney.hkdlcore.viewmodels.e
            public final Object invoke() {
                return HKDLBaseViewModel.lifecycleRegistry_delegate$lambda$0(this.a);
            }
        });
        getLifecycleRegistry().i(u.a.ON_RESUME);
        this.viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.hkdlcore.viewmodels.f
            public final Object invoke() {
                return HKDLBaseViewModel.viewModel_delegate$lambda$0(this.a);
            }
        });
        this.jobs = LazyKt.lazy(new Function0() { // from class: com.disney.hkdlcore.viewmodels.g
            public final Object invoke() {
                return HKDLBaseViewModel.jobs_delegate$lambda$0();
            }
        });
        this._error = LazyKt.lazy(new Function0() { // from class: com.disney.hkdlcore.viewmodels.h
            public final Object invoke() {
                return HKDLBaseViewModel._error_delegate$lambda$0();
            }
        });
        this._tasks = LazyKt.lazy(new Function0() { // from class: com.disney.hkdlcore.viewmodels.i
            public final Object invoke() {
                return HKDLBaseViewModel._tasks_delegate$lambda$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.r0 _error_delegate$lambda$0() {
        return new androidx.lifecycle.r0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _get_isProcessing_$lambda$0(Integer num) {
        return num.intValue() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.r0 _tasks_delegate$lambda$0() {
        return new androidx.lifecycle.r0(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void dispatch$default(HKDLBaseViewModel hKDLBaseViewModel, Object obj, boolean z, Function1 function1, Function1 function2, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatch");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        if ((i & 8) != 0) {
            function2 = new Function1() { // from class: com.disney.hkdlcore.viewmodels.b
                public final Object invoke(Object obj3) {
                    return HKDLBaseViewModel.dispatch$lambda$0(obj3);
                }
            };
        }
        hKDLBaseViewModel.dispatch(obj, z, function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dispatch$lambda$0(Object obj) {
        return Unit.INSTANCE;
    }

    private final po.a getCommonsComponent() {
        po.b application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commons.di.CommonsComponentProvider");
        po.a aVarS = application.s();
        Intrinsics.checkNotNullExpressionValue(aVarS, "getCommonsComponent(...)");
        return aVarS;
    }

    private final g0 getLifecycleRegistry() {
        return (g0) this.lifecycleRegistry.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List jobs_delegate$lambda$0() {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g0 lifecycleRegistry_delegate$lambda$0(HKDLBaseViewModel hKDLBaseViewModel) {
        return new g0(hKDLBaseViewModel);
    }

    public static /* synthetic */ void observe$default(HKDLBaseViewModel hKDLBaseViewModel, Function1 function1, e0 e0Var, s0 s0Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: observe");
        }
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: com.disney.hkdlcore.viewmodels.d
                public final Object invoke(Object obj2) {
                    return HKDLBaseViewModel.observe$lambda$0(obj2);
                }
            };
        }
        hKDLBaseViewModel.observe(function1, e0Var, s0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object observe$lambda$0(Object obj) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.r0 viewModel_delegate$lambda$0(HKDLBaseViewModel hKDLBaseViewModel) {
        return new androidx.lifecycle.r0(hKDLBaseViewModel.getDefaultViewModel());
    }

    public final void addTaskCount() {
        androidx.lifecycle.r0<Integer> r0Var = get_tasks();
        Object value = get_tasks().getValue();
        Intrinsics.checkNotNull(value);
        r0Var.setValue(Integer.valueOf(((Number) value).intValue() + 1));
    }

    protected final void clearAllJobs() {
        Iterator<T> it = getJobs().iterator();
        while (it.hasNext()) {
            f2.a.b((f2) it.next(), (CancellationException) null, 1, (Object) null);
        }
        getJobs().clear();
    }

    public abstract ViewModel consume(ViewModel viewmodel, Output output);

    public final void dispatch(Input input, boolean captureLoading, Function1<? super Throwable, Unit> onError, Function1<? super Output, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (captureLoading) {
            androidx.lifecycle.r0<Integer> r0Var = get_tasks();
            Object value = get_tasks().getValue();
            Intrinsics.checkNotNull(value);
            r0Var.setValue(Integer.valueOf(((Number) value).intValue() + 1));
        }
        kotlinx.coroutines.i.d(s1.a(this), new HKDLBaseViewModel$dispatch$$inlined$CoroutineExceptionHandler$1(m0.w0, onError, this), (r0) null, new AnonymousClass2(this, onSuccess, captureLoading, input, null), 2, (Object) null);
    }

    public final AnalyticsTracker getAnalyticsTracker() {
        return new AnalyticsTracker(getCommonsComponent().c());
    }

    public final ViewModel getCurrent() {
        ViewModel viewmodel = (ViewModel) getViewModel().getValue();
        Intrinsics.checkNotNull(viewmodel);
        return viewmodel;
    }

    protected abstract ViewModel getDefaultViewModel();

    public final androidx.lifecycle.m0<Throwable> getError() {
        return get_error();
    }

    public final HKDLBaseFragment<?> getFragment() {
        return this.fragment;
    }

    protected final List<f2> getJobs() {
        return (List) this.jobs.getValue();
    }

    public u getLifecycle() {
        return getLifecycleRegistry();
    }

    protected final androidx.lifecycle.r0<ViewModel> getViewModel() {
        return (androidx.lifecycle.r0) this.viewModel.getValue();
    }

    protected final androidx.lifecycle.r0<Throwable> get_error() {
        return (androidx.lifecycle.r0) this._error.getValue();
    }

    protected final androidx.lifecycle.r0<Integer> get_tasks() {
        return (androidx.lifecycle.r0) this._tasks.getValue();
    }

    public final androidx.lifecycle.m0<Boolean> isProcessing() {
        return LiveDataKt.distinctUntilChanged(to.k.b(get_tasks(), new Function1() { // from class: com.disney.hkdlcore.viewmodels.a
            public final Object invoke(Object obj) {
                return Boolean.valueOf(HKDLBaseViewModel._get_isProcessing_$lambda$0((Integer) obj));
            }
        }));
    }

    public final String localize(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ViewKt.localize(getApplication(), key);
    }

    public final <T> void observe(final Function1<? super ViewModel, ? extends T> only, e0 by, s0<T> observer) {
        Intrinsics.checkNotNullParameter(only, "only");
        Intrinsics.checkNotNullParameter(by, "by");
        Intrinsics.checkNotNullParameter(observer, "observer");
        LiveDataKt.distinctUntilChanged(to.k.b(getViewModel(), new Function1() { // from class: com.disney.hkdlcore.viewmodels.c
            public final Object invoke(Object obj) {
                return only.invoke(obj);
            }
        })).observe(by, observer);
    }

    protected void onCleared() {
        getLifecycleRegistry().i(u.a.ON_DESTROY);
        super/*androidx.lifecycle.r1*/.onCleared();
    }

    public abstract Object reduce(Input input, Continuation<? super Output> continuation);

    public final void reduceTaskCount() {
        androidx.lifecycle.r0<Integer> r0Var = get_tasks();
        Object value = get_tasks().getValue();
        Intrinsics.checkNotNull(value);
        r0Var.setValue(Integer.valueOf(((Number) value).intValue() - 1));
    }

    public final void setFragment(HKDLBaseFragment<?> hKDLBaseFragment) {
        this.fragment = hKDLBaseFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void update(Output output) {
        androidx.lifecycle.r0 viewModel = getViewModel();
        Object value = getViewModel().getValue();
        Intrinsics.checkNotNull(value);
        viewModel.postValue(consume(value, output));
    }
}
