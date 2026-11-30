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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020 0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\"R\u001f\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0#8\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\"R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020 0#8\u0006¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'R$\u0010.\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u0010\u0012¨\u00064"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/viewmodel/CollectableDetailViewModel;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "applicationContext", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;", "collectableUseCase", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;)V", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlprofile/model/Collectable;", "fetchUserCollectables", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "item", C4Constants.LogDomain.DEFAULT, "setCollectableListItem", "(Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;)V", "Landroidx/lifecycle/e0;", "viewLifecycleOwner", "fetchIfReady", "(Landroidx/lifecycle/e0;)V", "context", "fetch", "(Landroid/content/Context;)V", "consumeFailedState", "()V", "Landroid/content/Context;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;", "Lln0/d0;", C4Constants.LogDomain.DEFAULT, "_loading", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "loading", "Lkotlinx/coroutines/flow/StateFlow;", "getLoading", "()Lkotlinx/coroutines/flow/StateFlow;", "_collectableListItem", "collectableListItem", "getCollectableListItem", "_succeed", "succeed", "getSucceed", "pendingModel", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "getPendingModel", "()Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "setPendingModel", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCollectableDetailViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectableDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/collectable/viewmodel/CollectableDetailViewModel\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,109:1\n32#2:110\n69#2,2:111\n*S KotlinDebug\n*F\n+ 1 CollectableDetailViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/collectable/viewmodel/CollectableDetailViewModel\n*L\n32#1:110\n33#1:111,2\n*E\n"})
public final class CollectableDetailViewModel extends r1 {
    private static final u1.c Factory;
    private final d0<CollectableListItem> _collectableListItem;
    private final d0<Boolean> _loading;
    private final d0<Boolean> _succeed;
    private final Context applicationContext;
    private final StateFlow<CollectableListItem> collectableListItem;
    private final CollectableUseCase collectableUseCase;
    private final HKDLCommonResourceManager commonResourceManager;
    private final StateFlow<Boolean> loading;
    private CollectableListItem pendingModel;
    private final StateFlow<Boolean> succeed;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/viewmodel/CollectableDetailViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "getFactory", "()Landroidx/lifecycle/u1$c;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c getFactory() {
            return CollectableDetailViewModel.Factory;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableDetailViewModel$consumeFailedState$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableDetailViewModel$consumeFailedState$1", f = "CollectableDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CollectableDetailViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CollectableDetailViewModel.this._succeed.setValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableDetailViewModel$fetch$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableDetailViewModel$fetch$1", f = "CollectableDetailViewModel.kt", i = {0, 0, 0}, l = {89}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-CollectableDetailViewModel$fetch$1$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class C02321 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        C02321(Continuation<? super C02321> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C02321 c02321 = CollectableDetailViewModel.this.new C02321(continuation);
            c02321.L$0 = obj;
            return c02321;
        }

        public final Object invokeSuspend(Object obj) {
            d0 d0Var;
            CollectableUseCase collectableUseCase;
            List<CollectableListItem> list;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CollectableDetailViewModel.this._loading.setValue(Boxing.boxBoolean(true));
                    CollectableDetailViewModel collectableDetailViewModel = CollectableDetailViewModel.this;
                    Result.Companion companion = Result.Companion;
                    d0 d0Var2 = collectableDetailViewModel._collectableListItem;
                    CollectableUseCase collectableUseCase2 = collectableDetailViewModel.collectableUseCase;
                    List<CollectableListItem> listListOfNotNull = CollectionsKt.listOfNotNull(collectableDetailViewModel._collectableListItem.getValue());
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$2 = listListOfNotNull;
                    this.L$3 = collectableUseCase2;
                    this.L$4 = d0Var2;
                    this.I$0 = 0;
                    this.label = 1;
                    obj = collectableDetailViewModel.fetchUserCollectables(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    d0Var = d0Var2;
                    collectableUseCase = collectableUseCase2;
                    list = listListOfNotNull;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d0Var = (d0) this.L$4;
                    collectableUseCase = (CollectableUseCase) this.L$3;
                    list = (List) this.L$2;
                    ResultKt.throwOnFailure(obj);
                }
                d0Var.setValue(CollectionsKt.firstOrNull(collectableUseCase.mapListWithUserCollectables(list, (List) obj)));
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            CollectableDetailViewModel.this._loading.setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableDetailViewModel$fetchIfReady$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableDetailViewModel$fetchIfReady$1", f = "CollectableDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02331 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ e0 $viewLifecycleOwner;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableDetailViewModel$fetchIfReady$1$WhenMappings */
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
        C02331(e0 e0Var, Continuation<? super C02331> continuation) {
            super(2, continuation);
            this.$viewLifecycleOwner = e0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(CollectableDetailViewModel collectableDetailViewModel, CommonResourceStatus commonResourceStatus) {
            if (commonResourceStatus != CommonResourceStatus.loading) {
                collectableDetailViewModel.fetch(collectableDetailViewModel.applicationContext);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CollectableDetailViewModel.this.new C02331(this.$viewLifecycleOwner, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            m0 m0VarE = q1.e(CollectableDetailViewModel.this.commonResourceManager.isResourceUpdated());
            CommonResourceStatus commonResourceStatus = (CommonResourceStatus) m0VarE.getValue();
            if ((commonResourceStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[commonResourceStatus.ordinal()]) == 1) {
                CollectableDetailViewModel.this._loading.setValue(Boxing.boxBoolean(true));
                e0 e0Var = this.$viewLifecycleOwner;
                final CollectableDetailViewModel collectableDetailViewModel = CollectableDetailViewModel.this;
                m0VarE.observe(e0Var, new CollectableDetailViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.b
                    public final Object invoke(Object obj2) {
                        return CollectableDetailViewModel.C02331.invokeSuspend$lambda$0(collectableDetailViewModel, (CommonResourceStatus) obj2);
                    }
                }));
            } else {
                CollectableDetailViewModel collectableDetailViewModel2 = CollectableDetailViewModel.this;
                collectableDetailViewModel2.fetch(collectableDetailViewModel2.applicationContext);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableDetailViewModel$fetchUserCollectables$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableDetailViewModel", f = "CollectableDetailViewModel.kt", i = {0, 0}, l = {103}, m = "fetchUserCollectables", n = {"$this$fetchUserCollectables_u24lambda_u240", "$i$a$-runCatching-CollectableDetailViewModel$fetchUserCollectables$2"}, s = {"L$0", "I$0"}, v = 1)
    static final class C02341 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C02341(Continuation<? super C02341> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CollectableDetailViewModel.this.fetchUserCollectables(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableDetailViewModel$setCollectableListItem$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.CollectableDetailViewModel$setCollectableListItem$1", f = "CollectableDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C02351 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ CollectableListItem $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02351(CollectableListItem collectableListItem, Continuation<? super C02351> continuation) {
            super(2, continuation);
            this.$item = collectableListItem;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CollectableDetailViewModel.this.new C02351(this.$item, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CollectableDetailViewModel.this._collectableListItem.setValue(this.$item);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(CollectableDetailViewModel.class), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.collectable.viewmodel.a
            public final Object invoke(Object obj) {
                return CollectableDetailViewModel.Factory$lambda$0$0((t5.a) obj);
            }
        });
        Factory = cVar.b();
    }

    @Inject
    public CollectableDetailViewModel(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, CollectableUseCase collectableUseCase) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(collectableUseCase, "collectableUseCase");
        this.applicationContext = context;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.collectableUseCase = collectableUseCase;
        d0<Boolean> d0VarA = s0.a(Boolean.FALSE);
        this._loading = d0VarA;
        this.loading = d0VarA;
        d0<CollectableListItem> d0VarA2 = s0.a((Object) null);
        this._collectableListItem = d0VarA2;
        this.collectableListItem = k.c(d0VarA2);
        d0<Boolean> d0VarA3 = s0.a(Boolean.TRUE);
        this._succeed = d0VarA3;
        this.succeed = k.c(d0VarA3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final CollectableDetailViewModel Factory$lambda$0$0(t5.a aVar) {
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
        return new CollectableDetailViewModel(applicationContext, hKDLCommerceComponent.getCommonResourceManager(), commerceResourceManager.getCollectableUseCase());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchUserCollectables(Continuation<? super List<Collectable>> continuation) {
        C02341 c02341;
        if (continuation instanceof C02341) {
            c02341 = (C02341) continuation;
            int i = c02341.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02341.label = i - Integer.MIN_VALUE;
            } else {
                c02341 = new C02341(continuation);
            }
        } else {
            c02341 = new C02341(continuation);
        }
        Object obj = c02341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02341.label;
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
            c02341.L$0 = SpillingKt.nullOutSpilledVariable(this);
            c02341.I$0 = 0;
            c02341.label = 1;
            Object objFetchUserCollectables = collectableUseCase.fetchUserCollectables(c02341);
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
        if (HKDLProfileUtils.isLoggedIn(context).booleanValue()) {
            i.d(s1.a(this), g1.b(), (r0) null, new C02321(null), 2, (Object) null);
        }
    }

    public final void fetchIfReady(e0 viewLifecycleOwner) {
        Intrinsics.checkNotNullParameter(viewLifecycleOwner, "viewLifecycleOwner");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02331(viewLifecycleOwner, null), 3, (Object) null);
    }

    public final StateFlow<CollectableListItem> getCollectableListItem() {
        return this.collectableListItem;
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

    public final void setCollectableListItem(CollectableListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C02351(item, null), 3, (Object) null);
    }

    public final void setPendingModel(CollectableListItem collectableListItem) {
        this.pendingModel = collectableListItem;
    }
}
