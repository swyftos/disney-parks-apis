package com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel;

import android.app.Application;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider;
import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.commerce.hkdlcommercelib.domain.CollectableUseCase;
import com.disney.commerce.hkdlcommercelib.domain.ResourceStateUseCase;
import com.disney.commerce.hkdlcommercelib.domain.TranslationUseCase;
import com.disney.commerce.hkdlcommercelib.domain.entity.Collectable;
import com.disney.commerce.hkdlcommercelib.domain.entity.CollectableConfig;
import com.disney.commerce.hkdlcommercelib.domain.entity.CollectableSection;
import com.disney.commerce.hkdlcommercelib.view.collectable.state.CollectableRewardDetailState;
import com.disney.commerce.hkdlcommercelib.view.collectable.state.CollectableRewardInfoItemState;
import com.disney.commerce.hkdlcommercelib.view.collectable.state.CollectableRewardInfoState;
import com.disney.commerce.hkdlcommercelib.view.collectable.state.CollectableRewardState;
import com.disney.hkdlcore.di.managers.CommonResourceStatus;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.i;
import ln0.j;
import ln0.k;
import ln0.s0;
import t5.c;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ$\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010\u001e¨\u0006$"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/collectable/viewmodel/CollectableRewardViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/commerce/hkdlcommercelib/domain/ResourceStateUseCase;", "resourceStateUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "translationUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;", "collectableUseCase", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/domain/ResourceStateUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;)V", C4Constants.LogDomain.DEFAULT, "collectableId", "createdDatetime", C4Constants.LogDomain.DEFAULT, "handleCollectable", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "datetime", "formatDatetime", "(Ljava/lang/String;)Ljava/lang/String;", "setCollectable", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/commerce/hkdlcommercelib/domain/ResourceStateUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "Lcom/disney/commerce/hkdlcommercelib/domain/CollectableUseCase;", "Lln0/d0;", "Lcom/disney/commerce/hkdlcommercelib/view/collectable/state/CollectableRewardState;", "_collectableRewardState", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "collectableRewardState", "Lkotlinx/coroutines/flow/StateFlow;", "getCollectableRewardState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/hkdlcore/di/managers/CommonResourceStatus;", "_isResourceUpdatedFlow", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCollectableRewardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectableRewardViewModel.kt\ncom/disney/commerce/hkdlcommercelib/view/collectable/viewmodel/CollectableRewardViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,180:1\n1563#2:181\n1634#2,3:182\n1#3:185\n32#4:186\n69#4,2:187\n*S KotlinDebug\n*F\n+ 1 CollectableRewardViewModel.kt\ncom/disney/commerce/hkdlcommercelib/view/collectable/viewmodel/CollectableRewardViewModel\n*L\n118#1:181\n118#1:182,3\n37#1:186\n38#1:187,2\n*E\n"})
public final class CollectableRewardViewModel extends r1 {
    private static final u1.c Factory;
    private final d0<CollectableRewardState> _collectableRewardState;
    private StateFlow<? extends CommonResourceStatus> _isResourceUpdatedFlow;
    private final StateFlow<CollectableRewardState> collectableRewardState;
    private final CollectableUseCase collectableUseCase;
    private final ResourceStateUseCase resourceStateUseCase;
    private final TranslationUseCase translationUseCase;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.CollectableRewardViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.CollectableRewardViewModel$1", f = "CollectableRewardViewModel.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CollectableRewardViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            CollectableRewardViewModel collectableRewardViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CollectableRewardViewModel collectableRewardViewModel2 = CollectableRewardViewModel.this;
                i<CommonResourceStatus> iVarIsResourceUpdated = collectableRewardViewModel2.resourceStateUseCase.isResourceUpdated();
                p0 p0VarA = s1.a(CollectableRewardViewModel.this);
                this.L$0 = collectableRewardViewModel2;
                this.label = 1;
                Object objB0 = k.b0(iVarIsResourceUpdated, p0VarA, this);
                if (objB0 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objB0;
                collectableRewardViewModel = collectableRewardViewModel2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                collectableRewardViewModel = (CollectableRewardViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            collectableRewardViewModel._isResourceUpdatedFlow = (StateFlow) obj;
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/view/collectable/viewmodel/CollectableRewardViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "getFactory", "()Landroidx/lifecycle/u1$c;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c getFactory() {
            return CollectableRewardViewModel.Factory;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.CollectableRewardViewModel$handleCollectable$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.CollectableRewardViewModel", f = "CollectableRewardViewModel.kt", i = {0, 0}, l = {116}, m = "handleCollectable", n = {"collectableId", "createdDatetime"}, s = {"L$0", "L$1"}, v = 1)
    static final class C03081 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03081(Continuation<? super C03081> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CollectableRewardViewModel.this.handleCollectable(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.CollectableRewardViewModel$setCollectable$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.CollectableRewardViewModel$setCollectable$1", f = "CollectableRewardViewModel.kt", i = {0, 0, 0, 1, 1, 1}, l = {80, 90}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-CollectableRewardViewModel$setCollectable$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-CollectableRewardViewModel$setCollectable$1$1"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nCollectableRewardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectableRewardViewModel.kt\ncom/disney/commerce/hkdlcommercelib/view/collectable/viewmodel/CollectableRewardViewModel$setCollectable$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,180:1\n17#2:181\n19#2:185\n46#3:182\n51#3:184\n105#4:183\n*S KotlinDebug\n*F\n+ 1 CollectableRewardViewModel.kt\ncom/disney/commerce/hkdlcommercelib/view/collectable/viewmodel/CollectableRewardViewModel$setCollectable$1\n*L\n88#1:181\n88#1:185\n88#1:182\n88#1:184\n88#1:183\n*E\n"})
    static final class C03091 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $collectableId;
        final /* synthetic */ String $createdDatetime;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.CollectableRewardViewModel$setCollectable$1$WhenMappings */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CommonResourceStatus.values().length];
                try {
                    iArr[CommonResourceStatus.success.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03091(String str, String str2, Continuation<? super C03091> continuation) {
            super(2, continuation);
            this.$collectableId = str;
            this.$createdDatetime = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03091 c03091 = CollectableRewardViewModel.this.new C03091(this.$collectableId, this.$createdDatetime, continuation);
            c03091.L$0 = obj;
            return c03091;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0090, code lost:
        
            if (r4.collect(r6, r10) == r1) goto L27;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Throwable th;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    final CollectableRewardViewModel collectableRewardViewModel = CollectableRewardViewModel.this;
                    final String str = this.$collectableId;
                    final String str2 = this.$createdDatetime;
                    Result.Companion companion = Result.Companion;
                    StateFlow stateFlow = collectableRewardViewModel._isResourceUpdatedFlow;
                    final i iVar = null;
                    if (stateFlow == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("_isResourceUpdatedFlow");
                        stateFlow = null;
                    }
                    if (WhenMappings.$EnumSwitchMapping$0[((CommonResourceStatus) stateFlow.getValue()).ordinal()] == 1) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.I$0 = 0;
                        this.label = 1;
                        if (collectableRewardViewModel.handleCollectable(str, str2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        i iVar2 = collectableRewardViewModel._isResourceUpdatedFlow;
                        if (iVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("_isResourceUpdatedFlow");
                        } else {
                            iVar = iVar2;
                        }
                        i iVarD0 = k.d0(new i<CommonResourceStatus>() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.CollectableRewardViewModel$setCollectable$1$invokeSuspend$lambda$0$$inlined$filter$1

                            /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.CollectableRewardViewModel$setCollectable$1$invokeSuspend$lambda$0$$inlined$filter$1$2, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 CollectableRewardViewModel.kt\ncom/disney/commerce/hkdlcommercelib/view/collectable/viewmodel/CollectableRewardViewModel$setCollectable$1\n*L\n1#1,49:1\n18#2:50\n19#2:52\n88#3:51\n*E\n"})
                            public static final class AnonymousClass2<T> implements j {
                                final /* synthetic */ j $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.CollectableRewardViewModel$setCollectable$1$invokeSuspend$lambda$0$$inlined$filter$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                                @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.CollectableRewardViewModel$setCollectable$1$invokeSuspend$lambda$0$$inlined$filter$1$2", f = "CollectableRewardViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    int I$0;
                                    Object L$0;
                                    Object L$1;
                                    Object L$2;
                                    Object L$3;
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    public final Object invokeSuspend(Object obj) {
                                        this.result = obj;
                                        this.label |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(j jVar) {
                                    this.$this_unsafeFlow = jVar;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                                public final Object emit(Object obj, Continuation continuation) {
                                    AnonymousClass1 anonymousClass1;
                                    if (continuation instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) continuation;
                                        int i = anonymousClass1.label;
                                        if ((i & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.label = i - Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1(continuation);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1(continuation);
                                    }
                                    Object obj2 = anonymousClass1.result;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i2 = anonymousClass1.label;
                                    if (i2 == 0) {
                                        ResultKt.throwOnFailure(obj2);
                                        j jVar = this.$this_unsafeFlow;
                                        if (((CommonResourceStatus) obj) == CommonResourceStatus.success) {
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                                            anonymousClass1.I$0 = 0;
                                            anonymousClass1.label = 1;
                                            if (jVar.emit(obj, anonymousClass1) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                        }
                                    } else {
                                        if (i2 != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj2);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }

                            public Object collect(j jVar, Continuation continuation) {
                                Object objCollect = iVar.collect(new AnonymousClass2(jVar), continuation);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        }, 1);
                        j jVar = new j() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.CollectableRewardViewModel$setCollectable$1$1$2
                            public /* bridge */ /* synthetic */ Object emit(Object obj3, Continuation continuation) {
                                return emit((CommonResourceStatus) obj3, (Continuation<? super Unit>) continuation);
                            }

                            public final Object emit(CommonResourceStatus commonResourceStatus, Continuation<? super Unit> continuation) {
                                Object objHandleCollectable = collectableRewardViewModel.handleCollectable(str, str2, continuation);
                                return objHandleCollectable == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleCollectable : Unit.INSTANCE;
                            }
                        };
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.I$0 = 0;
                        this.label = 2;
                    }
                    th = Result.exceptionOrNull-impl(obj2);
                    if (th != null) {
                        th.getLocalizedMessage();
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            th = Result.exceptionOrNull-impl(obj2);
            if (th != null) {
                th.getLocalizedMessage();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        c cVar = new c();
        cVar.a(Reflection.getOrCreateKotlinClass(CollectableRewardViewModel.class), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.view.collectable.viewmodel.a
            public final Object invoke(Object obj) {
                return CollectableRewardViewModel.Factory$lambda$0$0((t5.a) obj);
            }
        });
        Factory = cVar.b();
    }

    public CollectableRewardViewModel(ResourceStateUseCase resourceStateUseCase, TranslationUseCase translationUseCase, CollectableUseCase collectableUseCase) {
        Intrinsics.checkNotNullParameter(resourceStateUseCase, "resourceStateUseCase");
        Intrinsics.checkNotNullParameter(translationUseCase, "translationUseCase");
        Intrinsics.checkNotNullParameter(collectableUseCase, "collectableUseCase");
        this.resourceStateUseCase = resourceStateUseCase;
        this.translationUseCase = translationUseCase;
        this.collectableUseCase = collectableUseCase;
        d0<CollectableRewardState> d0VarA = s0.a((Object) null);
        this._collectableRewardState = d0VarA;
        this.collectableRewardState = k.c(d0VarA);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CollectableRewardViewModel Factory$lambda$0$0(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        Object objA = aVar.a(u1.a.e);
        Intrinsics.checkNotNull(objA, "null cannot be cast to non-null type android.app.Application");
        Object applicationContext = ((Application) objA).getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider");
        HKDLCommerceResourceManager commerceResourceManager = ((HKDLCommerceComponentProvider) applicationContext).getHKDLCommerceComponent().getCommerceResourceManager();
        return new CollectableRewardViewModel(commerceResourceManager.getResourceStateUseCase(), commerceResourceManager.getTranslationUseCase(), commerceResourceManager.getCollectableUseCase());
    }

    private final String formatDatetime(String datetime) {
        String str;
        Object obj;
        Date date;
        String str2 = null;
        try {
            Result.Companion companion = Result.Companion;
            if (datetime == null || (date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSX", Locale.getDefault()).parse(datetime)) == null) {
                str = null;
            } else {
                str2 = new SimpleDateFormat("yyyy/M/d", Locale.getDefault()).format(date);
                str = str2;
                str2 = Unit.INSTANCE;
            }
            try {
                obj = Result.constructor-impl(str2);
            } catch (Throwable th) {
                String str3 = str;
                th = th;
                str2 = str3;
                Result.Companion companion2 = Result.Companion;
                Object obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                str = str2;
                obj = obj2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Throwable th3 = Result.exceptionOrNull-impl(obj);
        if (th3 != null) {
            th3.getLocalizedMessage();
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object handleCollectable(String str, String str2, Continuation<? super Unit> continuation) {
        C03081 c03081;
        String strLocalize;
        Object next;
        String str3;
        if (continuation instanceof C03081) {
            c03081 = (C03081) continuation;
            int i = c03081.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03081.label = i - Integer.MIN_VALUE;
            } else {
                c03081 = new C03081(continuation);
            }
        } else {
            c03081 = new C03081(continuation);
        }
        Object collectableConfig = c03081.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03081.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(collectableConfig);
            CollectableUseCase collectableUseCase = this.collectableUseCase;
            c03081.L$0 = str;
            c03081.L$1 = str2;
            c03081.label = 1;
            collectableConfig = collectableUseCase.getCollectableConfig(c03081);
            if (collectableConfig == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c03081.L$1;
            str = (String) c03081.L$0;
            ResultKt.throwOnFailure(collectableConfig);
        }
        List<CollectableSection> sections = ((CollectableConfig) collectableConfig).getSections();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(sections, 10));
        Iterator<T> it = sections.iterator();
        while (it.hasNext()) {
            arrayList.add(((CollectableSection) it.next()).getCollectables());
        }
        Iterator it2 = CollectionsKt.flatten(arrayList).iterator();
        do {
            strLocalize = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((Collectable) next).getCollectableId(), str));
        Collectable collectable = (Collectable) next;
        if (collectable != null) {
            String strLocalize2 = this.translationUseCase.localize("collectible_detail.label.collected_on.text");
            String datetime = formatDatetime(str2);
            String title = collectable.getTitle();
            String strLocalize3 = title != null ? this.translationUseCase.localize(title) : null;
            d0<CollectableRewardState> d0Var = this._collectableRewardState;
            String imageUrl = collectable.getImageUrl();
            if (datetime != null) {
                str3 = strLocalize2 + " " + datetime;
            } else {
                str3 = null;
            }
            CollectableRewardDetailState collectableRewardDetailState = new CollectableRewardDetailState(imageUrl, strLocalize3, str3, str2 != null);
            String strLocalize4 = this.translationUseCase.localize("collectible_detail.label.how_to_collect.text");
            String howToCollect = collectable.getHowToCollect();
            if (howToCollect != null && !StringsKt.isBlank(howToCollect)) {
                strLocalize = this.translationUseCase.localize(collectable.getHowToCollect());
            }
            d0Var.setValue(new CollectableRewardState(collectableRewardDetailState, new CollectableRewardInfoState(CollectionsKt.listOf(new CollectableRewardInfoItemState(strLocalize4, strLocalize, Boxing.boxInt(R.drawable.learn_more))))));
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object handleCollectable$default(CollectableRewardViewModel collectableRewardViewModel, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return collectableRewardViewModel.handleCollectable(str, str2, continuation);
    }

    public static /* synthetic */ void setCollectable$default(CollectableRewardViewModel collectableRewardViewModel, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        collectableRewardViewModel.setCollectable(str, str2);
    }

    public final StateFlow<CollectableRewardState> getCollectableRewardState() {
        return this.collectableRewardState;
    }

    public final void setCollectable(String collectableId, String createdDatetime) {
        Intrinsics.checkNotNullParameter(collectableId, "collectableId");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C03091(collectableId, createdDatetime, null), 3, (Object) null);
    }
}
