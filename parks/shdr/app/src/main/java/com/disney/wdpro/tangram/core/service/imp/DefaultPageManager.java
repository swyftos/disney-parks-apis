package com.disney.wdpro.tangram.core.service.imp;

import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.BaseDataKt;
import com.disney.wdpro.tangram.config.model.PageBean;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.TrackingData;
import com.disney.wdpro.tangram.config.repository.TangramDataRepository;
import com.disney.wdpro.tangram.core.service.DataStatus;
import com.disney.wdpro.tangram.core.service.PageDataManager;
import com.disney.wdpro.tangram.util.TangramEngineHelperKt;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0016\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cH\u0016J\u000e\u0010\u001d\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u0004\u0018\u00010\u00142\b\u0010 \u001a\u0004\u0018\u00010\u0013H\u0016J\u0014\u0010!\u001a\u0004\u0018\u00010\u00142\b\u0010\"\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010#\u001a\u00020\u001a2\b\u0010$\u001a\u0004\u0018\u00010%H\u0002J\u0018\u0010&\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%H\u0002J\"\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140*2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cH\u0002J\u0016\u0010+\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/wdpro/tangram/core/service/imp/DefaultPageManager;", "Lcom/disney/wdpro/tangram/core/service/PageDataManager;", "<init>", "()V", "_dataStatus", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/disney/wdpro/tangram/core/service/DataStatus;", "dataStatus", "Lkotlinx/coroutines/flow/StateFlow;", "getDataStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "workerDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getWorkerDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setWorkerDispatcher", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "pageMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/disney/wdpro/tangram/config/model/PageBean;", "ignoreUpdate", "Ljava/util/concurrent/atomic/AtomicBoolean;", "addDBObserver", "Lkotlinx/coroutines/Job;", "addNewData", "", "newData", "", "loadFromCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPageBean", "category", MyPlanTrackingConstants.TEMPLATE_LIST_FILTER_CAT_NAME, "pageBean", "filterItems", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "setParentProperties", "parent", "child", "toPageMap", "", "initData", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DefaultPageManager implements PageDataManager {
    public static final DefaultPageManager INSTANCE;
    private static final MutableStateFlow _dataStatus;
    private static final StateFlow dataStatus;
    private static AtomicBoolean ignoreUpdate;
    private static final ConcurrentHashMap<String, PageBean> pageMap;
    private static CoroutineDispatcher workerDispatcher;

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$addDBObserver$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$addDBObserver$1", f = "DefaultPageManager.kt", l = {45}, m = "invokeSuspend")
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Flow pageBeansFlow = TangramDataRepository.INSTANCE.getPageBeansFlow();
                Flow flow = new Flow() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$addDBObserver$1$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$addDBObserver$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$addDBObserver$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                        @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$addDBObserver$1$invokeSuspend$$inlined$filter$1$2", f = "DefaultPageManager.kt", l = {50}, m = "emit")
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj, Continuation continuation) throws Throwable {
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
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                if (!DefaultPageManager.ignoreUpdate.getAndSet(false)) {
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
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

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector flowCollector, Continuation continuation) {
                        Object objCollect = pageBeansFlow.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                FlowCollector flowCollector = new FlowCollector() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager.addDBObserver.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(List<PageBean> list, Continuation continuation) {
                        DefaultPageManager.INSTANCE.initData(list);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$addNewData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$addNewData$1", f = "DefaultPageManager.kt", l = {60}, m = "invokeSuspend")
    static final class C04551 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $sourceData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04551(String str, Continuation continuation) {
            super(2, continuation);
            this.$sourceData = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04551(this.$sourceData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<PageBean> list = (List) TangramUtils.gson.fromJson(this.$sourceData, new TypeToken<List<? extends PageBean>>() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$addNewData$1$sourcePageList$1
                }.getType());
                TangramDataRepository tangramDataRepository = TangramDataRepository.INSTANCE;
                this.label = 1;
                if (tangramDataRepository.insertRemotePageList(list, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$loadFromCache$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$loadFromCache$2", f = "DefaultPageManager.kt", l = {67}, m = "invokeSuspend")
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
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                DefaultPageManager._dataStatus.setValue(DataStatus.UPDATING);
                TangramDataRepository tangramDataRepository = TangramDataRepository.INSTANCE;
                this.L$0 = coroutineScope2;
                this.label = 1;
                Object remotePageBeanList = tangramDataRepository.getRemotePageBeanList(this);
                if (remotePageBeanList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = remotePageBeanList;
                coroutineScope = coroutineScope2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            CoroutineScopeKt.ensureActive(coroutineScope);
            DefaultPageManager.INSTANCE.initData((List) obj);
            return Unit.INSTANCE;
        }
    }

    static {
        DefaultPageManager defaultPageManager = new DefaultPageManager();
        INSTANCE = defaultPageManager;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(DataStatus.INITIAL);
        _dataStatus = MutableStateFlow;
        dataStatus = MutableStateFlow;
        workerDispatcher = Dispatchers.getDefault();
        pageMap = new ConcurrentHashMap<>();
        ignoreUpdate = new AtomicBoolean(false);
        defaultPageManager.addDBObserver();
    }

    private DefaultPageManager() {
    }

    private final Job addDBObserver() {
        return BuildersKt__Builders_commonKt.launch$default(getWorkerScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    private final PageBean filter(final PageBean pageBean) {
        Stream<SegmentBean> stream;
        List list;
        if (pageBean == null) {
            return null;
        }
        List<SegmentBean> segmentsList = pageBean.getSegmentsList();
        if (segmentsList != null && (stream = segmentsList.stream()) != null) {
            final Function1 function1 = new Function1() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DefaultPageManager.filter$lambda$0((SegmentBean) obj));
                }
            };
            Stream<SegmentBean> streamFilter = stream.filter(new Predicate() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$$ExternalSyntheticLambda1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return DefaultPageManager.filter$lambda$1(function1, obj);
                }
            });
            if (streamFilter != null) {
                final Function1 function2 = new Function1() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DefaultPageManager.filter$lambda$5(pageBean, (SegmentBean) obj);
                    }
                };
                Stream<R> map = streamFilter.map(new Function() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$$ExternalSyntheticLambda3
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return DefaultPageManager.filter$lambda$6(function2, obj);
                    }
                });
                if (map != 0) {
                    final Function1 function3 = new Function1() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(DefaultPageManager.filter$lambda$7((SegmentBean) obj));
                        }
                    };
                    Stream streamFilter2 = map.filter(new Predicate() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultPageManager$$ExternalSyntheticLambda5
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            return DefaultPageManager.filter$lambda$8(function3, obj);
                        }
                    });
                    if (streamFilter2 != null && (list = (List) streamFilter2.collect(Collectors.toList())) != null) {
                        pageBean.setSegmentsList(new CopyOnWriteArrayList(list));
                    }
                }
            }
        }
        return pageBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filter$lambda$0(SegmentBean segmentBean) {
        return BaseDataKt.isShowNow(segmentBean.getShowStatus());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filter$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SegmentBean filter$lambda$5(PageBean pageBean, SegmentBean segmentBean) {
        DefaultPageManager defaultPageManager = INSTANCE;
        Intrinsics.checkNotNull(segmentBean);
        defaultPageManager.setParentProperties(pageBean, segmentBean);
        List<BaseData> items = segmentBean.getItems();
        if (items != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                if (BaseDataKt.isShowNow(((BaseData) obj).getShowStatus())) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null) {
                segmentBean.setItems(new CopyOnWriteArrayList(mutableList));
            }
        }
        List<BaseData> items2 = segmentBean.getItems();
        if (items2 != null) {
            for (BaseData baseData : items2) {
                DefaultPageManager defaultPageManager2 = INSTANCE;
                defaultPageManager2.setParentProperties(segmentBean, baseData);
                defaultPageManager2.filterItems(baseData);
            }
        }
        return segmentBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SegmentBean filter$lambda$6(Function1 function1, Object obj) {
        return (SegmentBean) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filter$lambda$7(SegmentBean segmentBean) {
        List<BaseData> items = segmentBean.getItems();
        return !(items == null || items.isEmpty()) || TangramUtils.INSTANCE.isHookType(segmentBean.getStyleId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean filter$lambda$8(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    private final void filterItems(BaseData baseData) {
        List<BaseData> subItems = baseData != null ? baseData.getSubItems() : null;
        if (subItems == null || subItems.isEmpty()) {
            return;
        }
        List<BaseData> list = subItems;
        for (BaseData baseData2 : list) {
            DefaultPageManager defaultPageManager = INSTANCE;
            defaultPageManager.setParentProperties(baseData, baseData2);
            defaultPageManager.filterItems(baseData2);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (BaseDataKt.isShowNow(((BaseData) obj).getShowStatus())) {
                arrayList.add(obj);
            }
        }
        baseData.setSubItems(new CopyOnWriteArrayList(CollectionsKt.toMutableList((Collection) arrayList)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initData(List<PageBean> newData) {
        pageMap.putAll(toPageMap(newData));
        _dataStatus.setValue(DataStatus.READY);
    }

    private final void setParentProperties(BaseData parent, BaseData child) {
        String rootPageName;
        String rootScreenType;
        TrackingData.TrackingContext properties;
        Map<String, String> view;
        String str;
        TrackingData.TrackingContext properties2;
        Map<String, String> view2;
        if (parent instanceof PageBean) {
            TrackingData trackingData = parent.getTrackingData();
            rootScreenType = "";
            if (trackingData == null || (properties2 = trackingData.getProperties()) == null || (view2 = properties2.getView()) == null || (rootPageName = view2.get("page_name")) == null) {
                rootPageName = "";
            }
            TrackingData trackingData2 = parent.getTrackingData();
            if (trackingData2 != null && (properties = trackingData2.getProperties()) != null && (view = properties.getView()) != null && (str = view.get("screen_type")) != null) {
                rootScreenType = str;
            }
        } else {
            rootPageName = parent.getRootPageName();
            rootScreenType = parent.getRootScreenType();
        }
        child.setParent_id(parent.getId());
        child.setRootPageName(rootPageName);
        child.setRootScreenType(rootScreenType);
    }

    private final Map<String, PageBean> toPageMap(List<PageBean> newData) {
        ArrayList<PageBean> arrayList = new ArrayList();
        for (Object obj : newData) {
            if (!StringsKt.isBlank(((PageBean) obj).getPageCategory())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (PageBean pageBean : arrayList) {
            arrayList2.add(TuplesKt.to(pageBean.getPageCategory(), pageBean));
        }
        return MapsKt.toMap(arrayList2);
    }

    @Override // com.disney.wdpro.tangram.core.service.PageDataManager
    public void addNewData(List<PageBean> newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        _dataStatus.setValue(DataStatus.UPDATING);
        String json = TangramUtils.gson.toJson(newData);
        initData(newData);
        ignoreUpdate.set(true);
        BuildersKt__Builders_commonKt.launch$default(getWorkerScope(), null, null, new C04551(json, null), 3, null);
    }

    @Override // com.disney.wdpro.tangram.core.service.BaseDataManager
    public StateFlow getDataStatus() {
        return dataStatus;
    }

    @Override // com.disney.wdpro.tangram.core.service.PageDataManager
    public PageBean getPageBean(String category) {
        return filter((PageBean) TangramEngineHelperKt.safeGet(pageMap, category));
    }

    @Override // com.disney.wdpro.tangram.core.service.BaseDataManager
    public CoroutineDispatcher getWorkerDispatcher() {
        return workerDispatcher;
    }

    @Override // com.disney.wdpro.tangram.core.service.BaseDataManager
    public CoroutineScope getWorkerScope() {
        return PageDataManager.DefaultImpls.getWorkerScope(this);
    }

    @Override // com.disney.wdpro.tangram.core.service.PageDataManager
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
