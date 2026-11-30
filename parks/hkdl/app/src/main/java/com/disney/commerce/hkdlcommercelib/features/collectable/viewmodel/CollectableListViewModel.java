package com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.e0;
import androidx.lifecycle.m0;
import androidx.lifecycle.q1;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponent;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider;
import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.commerce.hkdlcommercelib.domain.CollectableUseCase;
import com.disney.commerce.hkdlcommercelib.features.collectable.model.CollectableListItem;
import com.disney.hkdlcore.di.managers.CommonResourceStatus;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlprofile.model.Collectable;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.k;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\n0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001eR#\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\n0\u001f8\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001eR\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f8\u0006¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b*\u0010#R$\u0010+\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/viewmodel/CollectableListViewModel;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "applicationContext", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;", "collectableUseCase", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;)V", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlprofile/model/Collectable;", "fetchUserCollectables", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/e0;", "viewLifecycleOwner", C4Constants.LogDomain.DEFAULT, "fetchIfReady", "(Landroidx/lifecycle/e0;)V", "context", "fetch", "(Landroid/content/Context;)V", "consumeFailedState", "()V", "Landroid/content/Context;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;", "Lln0/d0;", C4Constants.LogDomain.DEFAULT, "_loading", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "loading", "Lkotlinx/coroutines/flow/StateFlow;", "getLoading", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "_collectableList", "collectableList", "getCollectableList", "_succeed", "succeed", "getSucceed", "pendingModel", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "getPendingModel", "()Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "setPendingModel", "(Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;)V", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCollectableListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectableListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/collectable/viewmodel/CollectableListViewModel\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,103:1\n32#2:104\n69#2,2:105\n*S KotlinDebug\n*F\n+ 1 CollectableListViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/collectable/viewmodel/CollectableListViewModel\n*L\n32#1:104\n33#1:105,2\n*E\n"})
public final class CollectableListViewModel extends r1 {
    private static final u1.c Factory;
    private final d0<List<CollectableListItem>> _collectableList;
    private final d0<Boolean> _loading;
    private final d0<Boolean> _succeed;
    private final Context applicationContext;
    private final StateFlow<List<CollectableListItem>> collectableList;
    private final CollectableUseCase collectableUseCase;
    private final HKDLCommonResourceManager commonResourceManager;
    private final StateFlow<Boolean> loading;
    private CollectableListItem pendingModel;
    private final StateFlow<Boolean> succeed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/viewmodel/CollectableListViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "getFactory", "()Landroidx/lifecycle/u1$c;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c getFactory() {
            return CollectableListViewModel.Factory;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableListViewModel$consumeFailedState$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableListViewModel$consumeFailedState$1", f = "CollectableListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CollectableListViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CollectableListViewModel.this._succeed.setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableListViewModel$fetch$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableListViewModel$fetch$1", f = "CollectableListViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {81, 83}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-CollectableListViewModel$fetch$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "it", "$i$a$-runCatching-CollectableListViewModel$fetch$1$1", "$i$a$-let-CollectableListViewModel$fetch$1$1$1"}, s = {"L$0", "L$3", "I$0", "L$0", "L$1", "L$3", "I$0", "I$1"}, v = 1)
    static final class C02361 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02361(Context context, Continuation<? super C02361> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02361 c02361 = CollectableListViewModel.this.new C02361(this.$context, continuation);
            c02361.L$0 = obj;
            return c02361;
        }

        public final Object invokeSuspend(Object obj) {
            CollectableListViewModel collectableListViewModel;
            Context context;
            d0 d0Var;
            p0 p0Var;
            int i;
            List<CollectableListItem> listMapListWithUserCollectables;
            List<CollectableListItem> list;
            CollectableUseCase collectableUseCase;
            p0 p0Var2 = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CollectableListViewModel.this._loading.setValue(Boxing.boxBoolean(true));
                    collectableListViewModel = CollectableListViewModel.this;
                    context = this.$context;
                    Result.Companion companion = Result.Companion;
                    d0 d0Var2 = collectableListViewModel._collectableList;
                    CollectableUseCase collectableUseCase2 = collectableListViewModel.collectableUseCase;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                    this.L$1 = collectableListViewModel;
                    this.L$2 = context;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(p0Var2);
                    this.L$4 = d0Var2;
                    this.I$0 = 0;
                    this.label = 1;
                    Object collectableList = collectableUseCase2.getCollectableList(context, this);
                    if (collectableList != coroutine_suspended) {
                        d0Var = d0Var2;
                        obj = collectableList;
                        p0Var = p0Var2;
                        i = 0;
                    }
                    return coroutine_suspended;
                }
                if (i2 == 1) {
                    int i3 = this.I$0;
                    d0 d0Var3 = (d0) this.L$4;
                    p0Var = (p0) this.L$3;
                    context = (Context) this.L$2;
                    collectableListViewModel = (CollectableListViewModel) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    i = i3;
                    d0Var = d0Var3;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    collectableUseCase = (CollectableUseCase) this.L$5;
                    list = (List) this.L$4;
                    d0Var = (d0) this.L$2;
                    ResultKt.throwOnFailure(obj);
                }
                listMapListWithUserCollectables = collectableUseCase.mapListWithUserCollectables(list, (List) obj);
                d0Var.setValue(listMapListWithUserCollectables);
                Result.constructor-impl(Unit.INSTANCE);
                CollectableListViewModel.this._loading.setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
                listMapListWithUserCollectables = (List) obj;
                if (HKDLProfileUtils.isLoggedIn(context).booleanValue()) {
                    CollectableUseCase collectableUseCase3 = collectableListViewModel.collectableUseCase;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$2 = d0Var;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(listMapListWithUserCollectables);
                    this.L$4 = listMapListWithUserCollectables;
                    this.L$5 = collectableUseCase3;
                    this.I$0 = i;
                    this.I$1 = 0;
                    this.label = 2;
                    Object objFetchUserCollectables = collectableListViewModel.fetchUserCollectables(this);
                    if (objFetchUserCollectables != coroutine_suspended) {
                        list = listMapListWithUserCollectables;
                        obj = objFetchUserCollectables;
                        collectableUseCase = collectableUseCase3;
                        listMapListWithUserCollectables = collectableUseCase.mapListWithUserCollectables(list, (List) obj);
                    }
                    return coroutine_suspended;
                }
                d0Var.setValue(listMapListWithUserCollectables);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            CollectableListViewModel.this._loading.setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableListViewModel$fetchIfReady$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableListViewModel$fetchIfReady$1", f = "CollectableListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02371 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ e0 $viewLifecycleOwner;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableListViewModel$fetchIfReady$1$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CommonResourceStatus.values().length];
                try {
                    iArr[CommonResourceStatus.loading.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02371(e0 e0Var, Continuation<? super C02371> continuation) {
            super(2, continuation);
            this.$viewLifecycleOwner = e0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(CollectableListViewModel collectableListViewModel, CommonResourceStatus commonResourceStatus) {
            if (commonResourceStatus != CommonResourceStatus.loading) {
                collectableListViewModel.fetch(collectableListViewModel.applicationContext);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CollectableListViewModel.this.new C02371(this.$viewLifecycleOwner, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            m0 m0VarE = q1.e(CollectableListViewModel.this.commonResourceManager.isResourceUpdated());
            CommonResourceStatus commonResourceStatus = (CommonResourceStatus) m0VarE.getValue();
            if ((commonResourceStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[commonResourceStatus.ordinal()]) == 1) {
                CollectableListViewModel.this._loading.setValue(Boxing.boxBoolean(true));
                e0 e0Var = this.$viewLifecycleOwner;
                final CollectableListViewModel collectableListViewModel = CollectableListViewModel.this;
                m0VarE.observe(e0Var, new CollectableListViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.d
                    public final Object invoke(Object obj2) {
                        return CollectableListViewModel.C02371.invokeSuspend$lambda$0(collectableListViewModel, (CommonResourceStatus) obj2);
                    }
                }));
            } else {
                CollectableListViewModel collectableListViewModel2 = CollectableListViewModel.this;
                collectableListViewModel2.fetch(collectableListViewModel2.applicationContext);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableListViewModel$fetchUserCollectables$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableListViewModel", f = "CollectableListViewModel.kt", i = {0, 0}, l = {97}, m = "fetchUserCollectables", n = {"$this$fetchUserCollectables_u24lambda_u240", "$i$a$-runCatching-CollectableListViewModel$fetchUserCollectables$2"}, s = {"L$0", "I$0"}, v = 1)
    static final class C02381 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02381(Continuation<? super C02381> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CollectableListViewModel.this.fetchUserCollectables(this);
        }
    }

    static {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(CollectableListViewModel.class), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.c
            public final Object invoke(Object obj) {
                return CollectableListViewModel.Factory$lambda$0$0((t5.a) obj);
            }
        });
        Factory = cVar.b();
    }

    @Inject
    public CollectableListViewModel(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, CollectableUseCase collectableUseCase) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(collectableUseCase, "collectableUseCase");
        this.applicationContext = context;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.collectableUseCase = collectableUseCase;
        d0<Boolean> d0VarA = s0.a(Boolean.FALSE);
        this._loading = d0VarA;
        this.loading = d0VarA;
        d0<List<CollectableListItem>> d0VarA2 = s0.a(CollectionsKt.emptyList());
        this._collectableList = d0VarA2;
        this.collectableList = k.c(d0VarA2);
        d0<Boolean> d0VarA3 = s0.a(Boolean.TRUE);
        this._succeed = d0VarA3;
        this.succeed = k.c(d0VarA3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final CollectableListViewModel Factory$lambda$0$0(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        Object objA = aVar.a(u1.a.e);
        if (objA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Application application = (Application) objA;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider");
        HKDLCommerceComponent hKDLCommerceComponent = ((HKDLCommerceComponentProvider) application).getHKDLCommerceComponent();
        HKDLCommerceResourceManager commerceResourceManager = hKDLCommerceComponent.getCommerceResourceManager();
        Context applicationContext = application.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return new CollectableListViewModel(applicationContext, hKDLCommerceComponent.getCommonResourceManager(), commerceResourceManager.getCollectableUseCase());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchUserCollectables(Continuation<? super List<Collectable>> continuation) {
        C02381 c02381;
        if (continuation instanceof C02381) {
            c02381 = (C02381) continuation;
            int i = c02381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02381.label = i - Integer.MIN_VALUE;
            } else {
                c02381 = new C02381(continuation);
            }
        } else {
            c02381 = new C02381(continuation);
        }
        Object obj = c02381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02381.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Result.Companion companion = Result.Companion;
            this._succeed.setValue(Boxing.boxBoolean(true));
            CollectableUseCase collectableUseCase = this.collectableUseCase;
            c02381.L$0 = SpillingKt.nullOutSpilledVariable(this);
            c02381.I$0 = 0;
            c02381.label = 1;
            Object objFetchUserCollectables = collectableUseCase.fetchUserCollectables(c02381);
            return objFetchUserCollectables == coroutine_suspended ? coroutine_suspended : objFetchUserCollectables;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            if (Result.exceptionOrNull-impl(Result.constructor-impl(ResultKt.createFailure(th))) != null) {
                this._succeed.setValue(Boxing.boxBoolean(false));
            }
            return CollectionsKt.emptyList();
        }
    }

    public final void consumeFailedState() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void fetch(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        i.d(s1.a(this), g1.b(), (r0) null, new C02361(context, null), 2, (Object) null);
    }

    public final void fetchIfReady(e0 viewLifecycleOwner) {
        Intrinsics.checkNotNullParameter(viewLifecycleOwner, "viewLifecycleOwner");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02371(viewLifecycleOwner, null), 3, (Object) null);
    }

    public final StateFlow<List<CollectableListItem>> getCollectableList() {
        return this.collectableList;
    }

    public final StateFlow<Boolean> getLoading() {
        return this.loading;
    }

    public final CollectableListItem getPendingModel() {
        return this.pendingModel;
    }

    public final StateFlow<Boolean> getSucceed() {
        return this.succeed;
    }

    public final void setPendingModel(CollectableListItem collectableListItem) {
        this.pendingModel = collectableListItem;
    }
}
