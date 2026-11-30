package com.disney.wdpro.tangram.core.service.imp;

import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.TabBean;
import com.disney.wdpro.tangram.config.repository.TangramDataRepository;
import com.disney.wdpro.tangram.config.storage.TabEntity;
import com.disney.wdpro.tangram.core.service.DataStatus;
import com.disney.wdpro.tangram.core.service.TabDataManager;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0012H\u0016J\u000e\u0010\u001b\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0012H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/tangram/core/service/imp/DefaultTabManager;", "Lcom/disney/wdpro/tangram/core/service/TabDataManager;", "<init>", "()V", "_dataStatus", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/disney/wdpro/tangram/core/service/DataStatus;", "dataStatus", "Lkotlinx/coroutines/flow/StateFlow;", "getDataStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "workerDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getWorkerDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setWorkerDispatcher", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "tabBean", "Lcom/disney/wdpro/tangram/config/model/TabBean;", "ignoreUpdate", "Ljava/util/concurrent/atomic/AtomicBoolean;", "addDBObserver", "Lkotlinx/coroutines/Job;", "fillTabBean", "", "addNewData", "newData", "loadFromCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTab", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DefaultTabManager implements TabDataManager {
    public static final DefaultTabManager INSTANCE;
    private static final MutableStateFlow _dataStatus;
    private static final StateFlow dataStatus;
    private static AtomicBoolean ignoreUpdate;
    private static TabBean tabBean;
    private static CoroutineDispatcher workerDispatcher;

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultTabManager$addDBObserver$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultTabManager$addDBObserver$1", f = "DefaultTabManager.kt", l = {30, 34}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
        
            if (r5 == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) throws java.lang.Throwable {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3d
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1b:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L2d
            L1f:
                kotlin.ResultKt.throwOnFailure(r5)
                com.disney.wdpro.tangram.config.repository.TangramDataRepository r5 = com.disney.wdpro.tangram.config.repository.TangramDataRepository.INSTANCE
                r4.label = r3
                java.lang.Object r5 = r5.getTabs(r4)
                if (r5 != r0) goto L2d
                goto L3c
            L2d:
                kotlinx.coroutines.flow.Flow r5 = (kotlinx.coroutines.flow.Flow) r5
                com.disney.wdpro.tangram.core.service.imp.DefaultTabManager$addDBObserver$1$invokeSuspend$$inlined$filter$1 r1 = new com.disney.wdpro.tangram.core.service.imp.DefaultTabManager$addDBObserver$1$invokeSuspend$$inlined$filter$1
                r1.<init>()
                r4.label = r2
                java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.first(r1, r4)
                if (r5 != r0) goto L3d
            L3c:
                return r0
            L3d:
                java.util.List r5 = (java.util.List) r5
                java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r5)
                com.disney.wdpro.tangram.config.storage.TabEntity r4 = (com.disney.wdpro.tangram.config.storage.TabEntity) r4
                if (r4 == 0) goto L56
                com.disney.wdpro.tangram.config.model.TabBean r4 = r4.getTabBean()
                if (r4 != 0) goto L4e
                goto L56
            L4e:
                com.disney.wdpro.tangram.core.service.imp.DefaultTabManager r5 = com.disney.wdpro.tangram.core.service.imp.DefaultTabManager.INSTANCE
                com.disney.wdpro.tangram.core.service.imp.DefaultTabManager.access$fillTabBean(r5, r4)
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            L56:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.tangram.core.service.imp.DefaultTabManager.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultTabManager$addNewData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultTabManager$addNewData$1", f = "DefaultTabManager.kt", l = {49}, m = "invokeSuspend")
    static final class C04581 extends SuspendLambda implements Function2 {
        final /* synthetic */ TabBean $newData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04581(TabBean tabBean, Continuation continuation) {
            super(2, continuation);
            this.$newData = tabBean;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04581(this.$newData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TangramDataRepository tangramDataRepository = TangramDataRepository.INSTANCE;
                TabBean tabBean = this.$newData;
                this.label = 1;
                if (tangramDataRepository.insertOrUpdateTab(tabBean, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultTabManager$loadFromCache$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultTabManager$loadFromCache$2", f = "DefaultTabManager.kt", l = {56, 57}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineScope coroutineScope;
            Object tabs;
            CoroutineScope coroutineScope2;
            TabEntity tabEntity;
            TabBean tabBean;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                DefaultTabManager._dataStatus.setValue(DataStatus.UPDATING);
                TangramDataRepository tangramDataRepository = TangramDataRepository.INSTANCE;
                this.L$0 = coroutineScope;
                this.label = 1;
                tabs = tangramDataRepository.getTabs(this);
                if (tabs != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                tabs = obj;
                coroutineScope = coroutineScope3;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope2 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            tabEntity = (TabEntity) CollectionsKt.firstOrNull((List) obj);
            if (tabEntity != null || (tabBean = tabEntity.getTabBean()) == null) {
                return Unit.INSTANCE;
            }
            CoroutineScopeKt.ensureActive(coroutineScope2);
            DefaultTabManager.INSTANCE.fillTabBean(tabBean);
            return Unit.INSTANCE;
            this.L$0 = coroutineScope;
            this.label = 2;
            Object objFirst = FlowKt.first((Flow) tabs, this);
            if (objFirst != coroutine_suspended) {
                CoroutineScope coroutineScope4 = coroutineScope;
                obj = objFirst;
                coroutineScope2 = coroutineScope4;
                tabEntity = (TabEntity) CollectionsKt.firstOrNull((List) obj);
                if (tabEntity != null) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    static {
        DefaultTabManager defaultTabManager = new DefaultTabManager();
        INSTANCE = defaultTabManager;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(DataStatus.INITIAL);
        _dataStatus = MutableStateFlow;
        dataStatus = MutableStateFlow;
        workerDispatcher = Dispatchers.getDefault();
        ignoreUpdate = new AtomicBoolean(false);
        defaultTabManager.addDBObserver();
    }

    private DefaultTabManager() {
    }

    private final Job addDBObserver() {
        return BuildersKt__Builders_commonKt.launch$default(INSTANCE.getWorkerScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fillTabBean(TabBean tabBean2) {
        _dataStatus.setValue(DataStatus.READY);
        tabBean = tabBean2;
    }

    @Override // com.disney.wdpro.tangram.core.service.TabDataManager
    public void addNewData(TabBean newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        _dataStatus.setValue(DataStatus.UPDATING);
        fillTabBean(newData);
        ignoreUpdate.set(true);
        BuildersKt__Builders_commonKt.launch$default(getWorkerScope(), null, null, new C04581(newData, null), 3, null);
    }

    @Override // com.disney.wdpro.tangram.core.service.BaseDataManager
    public StateFlow getDataStatus() {
        return dataStatus;
    }

    @Override // com.disney.wdpro.tangram.core.service.TabDataManager
    public TabBean getTab() {
        TabBean tabBean2;
        if (tabBean == null) {
            return new TabBean(null, null, null, null, 15, null);
        }
        Gson gson = TangramUtils.gson;
        TabBean tabBean3 = tabBean;
        if (tabBean3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabBean");
            tabBean3 = null;
        }
        List list = (List) gson.fromJson(gson.toJson(tabBean3.getSegmentsList()), new TypeToken<List<? extends SegmentBean>>() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultTabManager$getTab$segmentsList$1
        }.getType());
        TabBean tabBean4 = tabBean;
        if (tabBean4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabBean");
            tabBean2 = null;
        } else {
            tabBean2 = tabBean4;
        }
        return TabBean.copy$default(tabBean2, null, null, null, list, 7, null);
    }

    @Override // com.disney.wdpro.tangram.core.service.BaseDataManager
    public CoroutineDispatcher getWorkerDispatcher() {
        return workerDispatcher;
    }

    @Override // com.disney.wdpro.tangram.core.service.BaseDataManager
    public CoroutineScope getWorkerScope() {
        return TabDataManager.DefaultImpls.getWorkerScope(this);
    }

    @Override // com.disney.wdpro.tangram.core.service.TabDataManager
    public Object loadFromCache(Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(getWorkerDispatcher(), new AnonymousClass2(null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.tangram.core.service.BaseDataManager
    public synchronized void setWorkerDispatcher(CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "<set-?>");
        workerDispatcher = coroutineDispatcher;
    }
}
