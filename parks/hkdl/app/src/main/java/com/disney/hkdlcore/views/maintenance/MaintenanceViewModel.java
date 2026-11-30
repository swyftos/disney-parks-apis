package com.disney.hkdlcore.views.maintenance;

import android.app.Application;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.di.HKDLCoreComponent;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.extensions.MapXKt;
import com.disney.hkdlcore.views.maintenance.entity.MaintenanceState;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.k;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0017R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\u00188\u0006¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b)\u0010\u001cR\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0017R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00188\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b+\u0010\u001c¨\u0006-"}, d2 = {"Lcom/disney/hkdlcore/views/maintenance/MaintenanceViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "maintenanceUseCase", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "localizations", "<init>", "(Lcom/disney/hkdlcore/domain/MaintenanceUseCase;Ljava/util/Map;)V", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceDomain", C4Constants.LogDomain.DEFAULT, "setDomain", "(Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;)V", "title", "setTitle", "(Ljava/lang/String;)V", "close", "()V", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "Ljava/util/Map;", "Lln0/d0;", "_domain", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "domain", "Lkotlinx/coroutines/flow/StateFlow;", "getDomain", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkn0/g;", C4Constants.LogDomain.DEFAULT, "_dismissWithResult", "Lkn0/g;", "Lln0/i;", "dismissWithResult", "Lln0/i;", "getDismissWithResult", "()Lln0/i;", "Lcom/disney/hkdlcore/views/maintenance/entity/MaintenanceState;", "_state", "state", "getState", "_title", "getTitle", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMaintenanceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaintenanceViewModel.kt\ncom/disney/hkdlcore/views/maintenance/MaintenanceViewModel\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,104:1\n32#2:105\n69#2,2:106\n*S KotlinDebug\n*F\n+ 1 MaintenanceViewModel.kt\ncom/disney/hkdlcore/views/maintenance/MaintenanceViewModel\n*L\n30#1:105\n31#1:106,2\n*E\n"})
public final class MaintenanceViewModel extends r1 {
    private static final u1.c Factory;
    private final kn0.g<Integer> _dismissWithResult;
    private final d0<MaintenanceDomain> _domain;
    private final d0<MaintenanceState> _state;
    private final d0<String> _title;
    private final ln0.i<Integer> dismissWithResult;
    private final StateFlow<MaintenanceDomain> domain;
    private final Map<String, String> localizations;
    private final MaintenanceUseCase maintenanceUseCase;
    private final StateFlow<MaintenanceState> state;
    private final StateFlow<String> title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$1", f = "MaintenanceViewModel.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", C4Constants.LogDomain.DEFAULT, "domain", "maintenance"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$1$1", f = "MaintenanceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00901 extends SuspendLambda implements Function3<MaintenanceDomain, Boolean, Continuation<? super Pair<? extends MaintenanceDomain, ? extends Boolean>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;

            C00901(Continuation<? super C00901> continuation) {
                super(3, continuation);
            }

            public final Object invoke(MaintenanceDomain maintenanceDomain, boolean z, Continuation<? super Pair<? extends MaintenanceDomain, Boolean>> continuation) {
                C00901 c00901 = new C00901(continuation);
                c00901.L$0 = maintenanceDomain;
                c00901.Z$0 = z;
                return c00901.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                MaintenanceDomain maintenanceDomain = (MaintenanceDomain) this.L$0;
                boolean z = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new Pair(maintenanceDomain, Boxing.boxBoolean(z));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((MaintenanceDomain) obj, ((Boolean) obj2).booleanValue(), (Continuation<? super Pair<? extends MaintenanceDomain, Boolean>>) obj3);
            }
        }

        /* JADX INFO: renamed from: com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "<destruct>", "Lkotlin/Pair;", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$1$2", f = "MaintenanceViewModel.kt", i = {0, 0, 0}, l = {71}, m = "invokeSuspend", n = {"<destruct>", "domain", "maintenance"}, s = {"L$0", "L$1", "Z$0"}, v = 1)
        static final class AnonymousClass2 extends SuspendLambda implements Function2<Pair<? extends MaintenanceDomain, ? extends Boolean>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            Object L$1;
            boolean Z$0;
            int label;
            final /* synthetic */ MaintenanceViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(MaintenanceViewModel maintenanceViewModel, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = maintenanceViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MaintenanceDomain maintenanceDomain = (MaintenanceDomain) pair.component1();
                    boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                    if (maintenanceDomain == MaintenanceDomain.COMMERCE && !zBooleanValue) {
                        kn0.g gVar = this.this$0._dismissWithResult;
                        Integer numBoxInt = Boxing.boxInt(0);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(maintenanceDomain);
                        this.Z$0 = zBooleanValue;
                        this.label = 1;
                        if (gVar.o(numBoxInt, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(Pair<? extends MaintenanceDomain, Boolean> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MaintenanceViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i iVarK = k.K(MaintenanceViewModel.this.getDomain(), MaintenanceViewModel.this.maintenanceUseCase.isCommerceMaintenance(), new C00901(null));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(MaintenanceViewModel.this, null);
                this.label = 1;
                if (k.l(iVarK, anonymousClass2, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$2", f = "MaintenanceViewModel.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", C4Constants.LogDomain.DEFAULT, "domain", "maintenance"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$2$1", f = "MaintenanceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function3<MaintenanceDomain, Boolean, Continuation<? super Pair<? extends MaintenanceDomain, ? extends Boolean>>, Object> {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
            }

            public final Object invoke(MaintenanceDomain maintenanceDomain, boolean z, Continuation<? super Pair<? extends MaintenanceDomain, Boolean>> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = maintenanceDomain;
                anonymousClass1.Z$0 = z;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                MaintenanceDomain maintenanceDomain = (MaintenanceDomain) this.L$0;
                boolean z = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new Pair(maintenanceDomain, Boxing.boxBoolean(z));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((MaintenanceDomain) obj, ((Boolean) obj2).booleanValue(), (Continuation<? super Pair<? extends MaintenanceDomain, Boolean>>) obj3);
            }
        }

        /* JADX INFO: renamed from: com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "<destruct>", "Lkotlin/Pair;", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$2$2", f = "MaintenanceViewModel.kt", i = {0, 0, 0}, l = {81}, m = "invokeSuspend", n = {"<destruct>", "domain", "maintenance"}, s = {"L$0", "L$1", "Z$0"}, v = 1)
        static final class C00912 extends SuspendLambda implements Function2<Pair<? extends MaintenanceDomain, ? extends Boolean>, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            Object L$1;
            boolean Z$0;
            int label;
            final /* synthetic */ MaintenanceViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00912(MaintenanceViewModel maintenanceViewModel, Continuation<? super C00912> continuation) {
                super(2, continuation);
                this.this$0 = maintenanceViewModel;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00912 c00912 = new C00912(this.this$0, continuation);
                c00912.L$0 = obj;
                return c00912;
            }

            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MaintenanceDomain maintenanceDomain = (MaintenanceDomain) pair.component1();
                    boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                    if (maintenanceDomain == MaintenanceDomain.FULFILLMENT && !zBooleanValue) {
                        kn0.g gVar = this.this$0._dismissWithResult;
                        Integer numBoxInt = Boxing.boxInt(0);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(pair);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(maintenanceDomain);
                        this.Z$0 = zBooleanValue;
                        this.label = 1;
                        if (gVar.o(numBoxInt, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(Pair<? extends MaintenanceDomain, Boolean> pair, Continuation<? super Unit> continuation) {
                return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MaintenanceViewModel.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i iVarK = k.K(MaintenanceViewModel.this.getDomain(), MaintenanceViewModel.this.maintenanceUseCase.isFulfillmentMaintenance(), new AnonymousClass1(null));
                C00912 c00912 = new C00912(MaintenanceViewModel.this, null);
                this.label = 1;
                if (k.l(iVarK, c00912, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/hkdlcore/views/maintenance/MaintenanceViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "getFactory", "()Landroidx/lifecycle/u1$c;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c getFactory() {
            return MaintenanceViewModel.Factory;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$close$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$close$1", f = "MaintenanceViewModel.kt", i = {}, l = {C4Constants.HttpError.SWITCH_PROTOCOL}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C03331 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C03331(Continuation<? super C03331> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MaintenanceViewModel.this.new C03331(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kn0.g gVar = MaintenanceViewModel.this._dismissWithResult;
                Integer numBoxInt = Boxing.boxInt(-1);
                this.label = 1;
                if (gVar.o(numBoxInt, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$setDomain$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$setDomain$1", f = "MaintenanceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C03341 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MaintenanceDomain $maintenanceDomain;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03341(MaintenanceDomain maintenanceDomain, Continuation<? super C03341> continuation) {
            super(2, continuation);
            this.$maintenanceDomain = maintenanceDomain;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MaintenanceViewModel.this.new C03341(this.$maintenanceDomain, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MaintenanceViewModel.this._domain.setValue(this.$maintenanceDomain);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$setTitle$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.views.maintenance.MaintenanceViewModel$setTitle$1", f = "MaintenanceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C03351 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $title;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03351(String str, Continuation<? super C03351> continuation) {
            super(2, continuation);
            this.$title = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MaintenanceViewModel.this.new C03351(this.$title, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MaintenanceViewModel.this._title.setValue(this.$title);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(MaintenanceViewModel.class), new Function1() { // from class: com.disney.hkdlcore.views.maintenance.j
            public final Object invoke(Object obj) {
                return MaintenanceViewModel.Factory$lambda$0$0((t5.a) obj);
            }
        });
        Factory = cVar.b();
    }

    @Inject
    public MaintenanceViewModel(MaintenanceUseCase maintenanceUseCase, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(maintenanceUseCase, "maintenanceUseCase");
        Intrinsics.checkNotNullParameter(map, "localizations");
        this.maintenanceUseCase = maintenanceUseCase;
        this.localizations = map;
        d0<MaintenanceDomain> d0VarA = s0.a((Object) null);
        this._domain = d0VarA;
        this.domain = k.c(d0VarA);
        kn0.g<Integer> gVarB = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._dismissWithResult = gVarB;
        this.dismissWithResult = k.W(gVarB);
        d0<MaintenanceState> d0VarA2 = s0.a(new MaintenanceState(MapXKt.getNonNullKeyValue(map, "page.title.maintenance.text"), MapXKt.getNonNullKeyValue(map, "page.paragraph.maintenance.text"), Integer.valueOf(R.drawable.maintenance)));
        this._state = d0VarA2;
        this.state = k.c(d0VarA2);
        d0<String> d0VarA3 = s0.a((Object) null);
        this._title = d0VarA3;
        this.title = k.c(d0VarA3);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass2(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MaintenanceViewModel Factory$lambda$0$0(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        Object objA = aVar.a(u1.a.e);
        if (objA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Object applicationContext = ((Application) objA).getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        HKDLCoreComponent hKDLCoreComponent = ((HKDLCoreComponentProvider) applicationContext).getHKDLCoreComponent();
        return new MaintenanceViewModel(hKDLCoreComponent.manager().getMaintenanceUseCase(), MapsKt.toMap(hKDLCoreComponent.config().getLocalizations()));
    }

    public final void close() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C03331(null), 3, (Object) null);
    }

    public final ln0.i<Integer> getDismissWithResult() {
        return this.dismissWithResult;
    }

    public final StateFlow<MaintenanceDomain> getDomain() {
        return this.domain;
    }

    public final StateFlow<MaintenanceState> getState() {
        return this.state;
    }

    public final StateFlow<String> getTitle() {
        return this.title;
    }

    public final void setDomain(MaintenanceDomain maintenanceDomain) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C03341(maintenanceDomain, null), 3, (Object) null);
    }

    public final void setTitle(String title) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C03351(title, null), 3, (Object) null);
    }
}
