package com.disney.wdpro.tangram.core.service.imp;

import android.text.TextUtils;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.RemoteDataSourceBean;
import com.disney.wdpro.tangram.config.model.RouteData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.model.ShowStatus;
import com.disney.wdpro.tangram.config.model.TrackingData;
import com.disney.wdpro.tangram.config.repository.TangramDataRepository;
import com.disney.wdpro.tangram.core.service.DataStatus;
import com.disney.wdpro.tangram.core.service.SourceDataManager;
import com.disney.wdpro.tangram.util.TangramEngineHelperKt;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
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
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0016\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cH\u0016J\u000e\u0010\u001d\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\u0004\u0018\u00010\u00142\b\u0010 \u001a\u0004\u0018\u00010\u0013H\u0016J\u001c\u0010!\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010 \u001a\u0004\u0018\u00010\u0013H\u0016J,\u0010$\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010 \u001a\u0004\u0018\u00010\u00132\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u001cH\u0002J,\u0010&\u001a\u00020'2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010 \u001a\u0004\u0018\u00010\u00132\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u001cH\u0002J\u0012\u0010(\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\"\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020#2\b\u0010,\u001a\u0004\u0018\u00010#H\u0002J\"\u0010-\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020#2\b\u0010,\u001a\u0004\u0018\u00010#H\u0002J\u0018\u0010.\u001a\u00020\u001a2\u000e\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u001cH\u0016J\u0010\u00100\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010#J\u0010\u00101\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010#J\"\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014032\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cH\u0002J\u0016\u0010!\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/disney/wdpro/tangram/core/service/imp/DefaultSourceDataManager;", "Lcom/disney/wdpro/tangram/core/service/SourceDataManager;", "<init>", "()V", "_dataStatus", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/disney/wdpro/tangram/core/service/DataStatus;", "dataStatus", "Lkotlinx/coroutines/flow/StateFlow;", "getDataStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "workerDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getWorkerDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setWorkerDispatcher", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "dataMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/disney/wdpro/tangram/config/model/RemoteDataSourceBean;", "ignoreUpdate", "Ljava/util/concurrent/atomic/AtomicBoolean;", "addDBObserver", "Lkotlinx/coroutines/Job;", "addNewData", "", "dataSourceList", "", "loadFromCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getData", "sourceCode", "initData", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "initDataRecursion", "sourceItems", "fillCardData", "", "initItemSourceDataRecursion", "copyBaseValue", FacialPassConstants.KEY_REQUEST_SOURCE, "target", "parent", "copyValue", "initRouteChains", "baseDataList", "initRouteChain", "initTrackChain", "toDataMap", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DefaultSourceDataManager implements SourceDataManager {
    public static final DefaultSourceDataManager INSTANCE;
    private static final MutableStateFlow _dataStatus;
    private static final ConcurrentHashMap<String, RemoteDataSourceBean> dataMap;
    private static final StateFlow dataStatus;
    private static AtomicBoolean ignoreUpdate;
    private static CoroutineDispatcher workerDispatcher;

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultSourceDataManager$addDBObserver$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultSourceDataManager$addDBObserver$1", f = "DefaultSourceDataManager.kt", l = {EACTags.PIN_USAGE_POLICY}, m = "invokeSuspend")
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
                final Flow dataSourceBeanFlow = TangramDataRepository.INSTANCE.getDataSourceBeanFlow();
                Flow flow = new Flow() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultSourceDataManager$addDBObserver$1$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultSourceDataManager$addDBObserver$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultSourceDataManager$addDBObserver$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                        @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultSourceDataManager$addDBObserver$1$invokeSuspend$$inlined$filter$1$2", f = "DefaultSourceDataManager.kt", l = {50}, m = "emit")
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
                                if (!DefaultSourceDataManager.ignoreUpdate.getAndSet(false)) {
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
                        Object objCollect = dataSourceBeanFlow.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                FlowCollector flowCollector = new FlowCollector() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultSourceDataManager.addDBObserver.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(List<RemoteDataSourceBean> list, Continuation continuation) {
                        DefaultSourceDataManager.INSTANCE.initData(list);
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

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultSourceDataManager$addNewData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultSourceDataManager$addNewData$1", f = "DefaultSourceDataManager.kt", l = {EACTags.DYNAMIC_EXTERNAL_AUTHENTIFICATION}, m = "invokeSuspend")
    static final class C04561 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<RemoteDataSourceBean> $dataSourceList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04561(List<RemoteDataSourceBean> list, Continuation continuation) {
            super(2, continuation);
            this.$dataSourceList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04561(this.$dataSourceList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TangramDataRepository tangramDataRepository = TangramDataRepository.INSTANCE;
                List<RemoteDataSourceBean> list = this.$dataSourceList;
                this.label = 1;
                if (tangramDataRepository.insertRemoteDataSourceList(list, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultSourceDataManager$loadFromCache$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultSourceDataManager$loadFromCache$2", f = "DefaultSourceDataManager.kt", l = {66}, m = "invokeSuspend")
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
                DefaultSourceDataManager._dataStatus.setValue(DataStatus.UPDATING);
                TangramDataRepository tangramDataRepository = TangramDataRepository.INSTANCE;
                this.L$0 = coroutineScope2;
                this.label = 1;
                Object remoteDataSourceList = tangramDataRepository.getRemoteDataSourceList(this);
                if (remoteDataSourceList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = remoteDataSourceList;
                coroutineScope = coroutineScope2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            CoroutineScopeKt.ensureActive(coroutineScope);
            DefaultSourceDataManager.INSTANCE.initData((List) obj);
            return Unit.INSTANCE;
        }
    }

    static {
        DefaultSourceDataManager defaultSourceDataManager = new DefaultSourceDataManager();
        INSTANCE = defaultSourceDataManager;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(DataStatus.INITIAL);
        _dataStatus = MutableStateFlow;
        dataStatus = MutableStateFlow;
        workerDispatcher = Dispatchers.getDefault();
        dataMap = new ConcurrentHashMap<>();
        ignoreUpdate = new AtomicBoolean(false);
        defaultSourceDataManager.addDBObserver();
    }

    private DefaultSourceDataManager() {
    }

    private final Job addDBObserver() {
        return BuildersKt__Builders_commonKt.launch$default(getWorkerScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    private final void copyBaseValue(BaseData source, BaseData target, BaseData parent) {
        String parent_id;
        target.setId(TextUtils.isEmpty(source.getId()) ? target.getId() : source.getId());
        if (TextUtils.isEmpty(source.getParent_id())) {
            parent_id = parent != null ? parent.getId() : null;
        } else {
            parent_id = source.getParent_id();
        }
        target.setParent_id(parent_id);
        String name = source.getName();
        if (name == null) {
            name = target.getName();
        }
        target.setName(name);
        String componentName = source.getComponentName();
        if (componentName == null) {
            componentName = target.getComponentName();
        }
        target.setComponentName(componentName);
        String title = source.getTitle();
        if (title == null) {
            title = target.getTitle();
        }
        target.setTitle(title);
        String subTitle = source.getSubTitle();
        if (subTitle == null) {
            subTitle = target.getSubTitle();
        }
        target.setSubTitle(subTitle);
        String text = source.getText();
        if (text == null) {
            text = target.getText();
        }
        target.setText(text);
        String image = source.getImage();
        if (image == null) {
            image = target.getImage();
        }
        target.setImage(image);
        Integer order = source.getOrder();
        if (order == null) {
            order = target.getOrder();
        }
        target.setOrder(order);
        String background = source.getBackground();
        if (background == null) {
            background = target.getBackground();
        }
        target.setBackground(background);
        ShowStatus showStatus = source.getShowStatus();
        if (showStatus == null) {
            showStatus = target.getShowStatus();
        }
        target.setShowStatus(showStatus);
        JsonElement customDataJsonElement = source.getCustomDataJsonElement();
        if (customDataJsonElement == null) {
            customDataJsonElement = target.getCustomDataJsonElement();
        }
        target.setCustomDataJsonElement(customDataJsonElement);
        target.setItemSourceCode(source.getItemSourceCode());
    }

    private final void copyValue(BaseData source, BaseData target, BaseData parent) {
        copyBaseValue(source, target, parent);
        RouteData router = source.getRouter();
        if (router == null && (router = target.getRouter()) == null) {
            router = new RouteData(null, null, null, null, null, null, null, null, 255, null);
        }
        target.setRouter(router);
        RouteData router2 = target.getRouter();
        if (router2 != null) {
            Map<String, JsonElement> customDataMap = source.getCustomDataMap();
            if (customDataMap == null) {
                customDataMap = router2.get_customData$tangram_release();
            }
            router2.set_customData$tangram_release(customDataMap);
        }
        TrackingData trackingData = source.getTrackingData();
        if (trackingData == null && (trackingData = target.getTrackingData()) == null) {
            trackingData = new TrackingData(null, null, null, null, null, 31, null);
        }
        target.setTrackingData(trackingData);
        TrackingData trackingData2 = target.getTrackingData();
        if (trackingData2 != null) {
            Map<String, JsonElement> customDataMap2 = source.getCustomDataMap();
            if (customDataMap2 == null) {
                customDataMap2 = trackingData2.get_customData$tangram_release();
            }
            trackingData2.set_customData$tangram_release(customDataMap2);
        }
        target.setAccessibilityData(source.getAccessibilityData());
    }

    private final boolean fillCardData(BaseData baseData, String sourceCode, List<? extends BaseData> sourceItems) {
        List<? extends BaseData> list;
        List<BaseData> itemsList;
        List<BaseData> items = baseData instanceof SegmentBean ? ((SegmentBean) baseData).getItems() : baseData != null ? baseData.getSubItems() : null;
        List<BaseData> list2 = items;
        if (list2 != null && !list2.isEmpty()) {
            List<BaseData> list3 = items;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list3) {
                if (!((BaseData) obj).getNeedDataSource()) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            if (!mutableList.isEmpty()) {
                int i = 0;
                for (Object obj2 : CollectionsKt.toList(mutableList)) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    BaseData baseData2 = (BaseData) obj2;
                    String sourceCode2 = baseData2.getSourceCode();
                    if (sourceCode2 == null) {
                        sourceCode2 = baseData != null ? baseData.getSourceCode() : null;
                        if (sourceCode2 == null) {
                            sourceCode2 = sourceCode;
                        }
                    }
                    ConcurrentHashMap<String, RemoteDataSourceBean> concurrentHashMap = dataMap;
                    RemoteDataSourceBean remoteDataSourceBean = (RemoteDataSourceBean) TangramEngineHelperKt.safeGet(concurrentHashMap, sourceCode2);
                    if (((remoteDataSourceBean == null || (itemsList = remoteDataSourceBean.getItemsList()) == null) ? 0 : itemsList.size()) > i) {
                        DefaultSourceDataManager defaultSourceDataManager = INSTANCE;
                        RemoteDataSourceBean remoteDataSourceBean2 = (RemoteDataSourceBean) TangramEngineHelperKt.safeGet(concurrentHashMap, sourceCode2);
                        defaultSourceDataManager.initDataRecursion(baseData2, sourceCode2, remoteDataSourceBean2 != null ? remoteDataSourceBean2.getItemsList() : null);
                    }
                    i = i2;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list3) {
                if (((BaseData) obj3).getNeedDataSource()) {
                    arrayList2.add(obj3);
                }
            }
            List mutableList2 = CollectionsKt.toMutableList((Collection) arrayList2);
            if (!mutableList2.isEmpty() && (list = sourceItems) != null && !list.isEmpty()) {
                int size = sourceItems.size() - mutableList2.size();
                ArrayList arrayList3 = new ArrayList();
                if (size > 0) {
                    String json = TangramUtils.gson.toJson(CollectionsKt.last(mutableList2));
                    if (1 <= size) {
                        int i3 = 1;
                        while (true) {
                            BaseData baseData3 = (BaseData) TangramUtils.gson.fromJson(json, BaseData.class);
                            Intrinsics.checkNotNull(baseData3);
                            arrayList3.add(baseData3);
                            if (i3 == size) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
                mutableList2.addAll(arrayList3);
                Iterator<BaseData> it = items.iterator();
                int i4 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i4 = -1;
                        break;
                    }
                    if (it.next().getNeedDataSource()) {
                        break;
                    }
                    i4++;
                }
                items.addAll(i4 + 1, arrayList3);
                int iCoerceAtMost = RangesKt.coerceAtMost(sourceItems.size(), mutableList2.size());
                int size2 = mutableList2.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    BaseData baseData4 = (BaseData) mutableList2.get(i5);
                    if (i5 >= iCoerceAtMost) {
                        items.remove(baseData4);
                    } else {
                        INSTANCE.copyValue(sourceItems.get(i5), baseData4, baseData);
                        RouteData router = baseData4.getRouter();
                        if (router != null) {
                            router.setParent(baseData != null ? baseData.getRouter() : null);
                        }
                        TrackingData trackingData = baseData4.getTrackingData();
                        if (trackingData != null) {
                            trackingData.setParent(baseData != null ? baseData.getTrackingData() : null);
                        }
                    }
                }
                int i6 = 0;
                for (Object obj4 : CollectionsKt.toList(items)) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    BaseData baseData5 = (BaseData) obj4;
                    if (i6 >= sourceItems.size()) {
                        return true;
                    }
                    BaseData baseData6 = (BaseData) CollectionsKt.getOrNull(sourceItems, i6);
                    DefaultSourceDataManager defaultSourceDataManager2 = INSTANCE;
                    String sourceCode3 = baseData5.getSourceCode();
                    if (sourceCode3 == null) {
                        sourceCode3 = baseData != null ? baseData.getSourceCode() : null;
                        if (sourceCode3 == null) {
                            sourceCode3 = sourceCode;
                        }
                    }
                    defaultSourceDataManager2.initDataRecursion(baseData5, sourceCode3, baseData6 != null ? baseData6.getSubItems() : null);
                    i6 = i7;
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initData(List<RemoteDataSourceBean> dataSourceList) {
        dataMap.putAll(toDataMap(dataSourceList));
        _dataStatus.setValue(DataStatus.READY);
    }

    private final void initDataRecursion(BaseData baseData, String sourceCode, List<? extends BaseData> sourceItems) {
        fillCardData(baseData, sourceCode, sourceItems);
        initRouteChain(baseData);
        initTrackChain(baseData);
    }

    private final void initItemSourceDataRecursion(BaseData baseData) {
        List<BaseData> itemsList;
        RemoteDataSourceBean remoteDataSourceBean;
        List<BaseData> itemsList2;
        BaseData baseData2;
        List<BaseData> items = baseData instanceof SegmentBean ? ((SegmentBean) baseData).getItems() : baseData != null ? baseData.getSubItems() : null;
        List<BaseData> list = items;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<BaseData> list2 = items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            String itemSourceCode = ((BaseData) obj).getItemSourceCode();
            if (itemSourceCode != null && itemSourceCode.length() > 0) {
                arrayList.add(obj);
            }
        }
        for (BaseData baseData3 : CollectionsKt.toMutableList((Collection) arrayList)) {
            ConcurrentHashMap<String, RemoteDataSourceBean> concurrentHashMap = dataMap;
            RemoteDataSourceBean remoteDataSourceBean2 = (RemoteDataSourceBean) TangramEngineHelperKt.safeGet(concurrentHashMap, baseData3.getItemSourceCode());
            if (remoteDataSourceBean2 != null && (itemsList = remoteDataSourceBean2.getItemsList()) != null && (!itemsList.isEmpty()) && (remoteDataSourceBean = (RemoteDataSourceBean) TangramEngineHelperKt.safeGet(concurrentHashMap, baseData3.getItemSourceCode())) != null && (itemsList2 = remoteDataSourceBean.getItemsList()) != null && (baseData2 = itemsList2.get(0)) != null) {
                INSTANCE.copyValue(baseData2, baseData3, baseData);
            }
        }
        Iterator it = CollectionsKt.toList(list2).iterator();
        while (it.hasNext()) {
            INSTANCE.initItemSourceDataRecursion((BaseData) it.next());
        }
    }

    private final Map<String, RemoteDataSourceBean> toDataMap(List<RemoteDataSourceBean> dataSourceList) {
        List<RemoteDataSourceBean> list = dataSourceList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RemoteDataSourceBean remoteDataSourceBean : list) {
            arrayList.add(TuplesKt.to(remoteDataSourceBean.getCode(), remoteDataSourceBean));
        }
        return MapsKt.toMap(arrayList);
    }

    @Override // com.disney.wdpro.tangram.core.service.SourceDataManager
    public void addNewData(List<RemoteDataSourceBean> dataSourceList) {
        Intrinsics.checkNotNullParameter(dataSourceList, "dataSourceList");
        _dataStatus.setValue(DataStatus.UPDATING);
        initData(dataSourceList);
        ignoreUpdate.set(true);
        BuildersKt__Builders_commonKt.launch$default(getWorkerScope(), null, null, new C04561(dataSourceList, null), 3, null);
    }

    @Override // com.disney.wdpro.tangram.core.service.SourceDataManager
    public RemoteDataSourceBean getData(String sourceCode) {
        return (RemoteDataSourceBean) TangramEngineHelperKt.safeGet(dataMap, sourceCode);
    }

    @Override // com.disney.wdpro.tangram.core.service.BaseDataManager
    public StateFlow getDataStatus() {
        return dataStatus;
    }

    @Override // com.disney.wdpro.tangram.core.service.BaseDataManager
    public CoroutineDispatcher getWorkerDispatcher() {
        return workerDispatcher;
    }

    @Override // com.disney.wdpro.tangram.core.service.BaseDataManager
    public CoroutineScope getWorkerScope() {
        return SourceDataManager.DefaultImpls.getWorkerScope(this);
    }

    @Override // com.disney.wdpro.tangram.core.service.SourceDataManager
    public void initData(BaseData baseData, String sourceCode) {
        RemoteDataSourceBean remoteDataSourceBean = (RemoteDataSourceBean) TangramEngineHelperKt.safeGet(dataMap, sourceCode);
        initDataRecursion(baseData, sourceCode, remoteDataSourceBean != null ? remoteDataSourceBean.getItemsList() : null);
        initItemSourceDataRecursion(baseData);
    }

    public final void initRouteChain(BaseData baseData) {
        RouteData router;
        String method;
        String originalPath;
        List<BaseData> items = baseData instanceof SegmentBean ? ((SegmentBean) baseData).getItems() : baseData != null ? baseData.getSubItems() : null;
        List<BaseData> list = items;
        if (list == null || list.isEmpty() || baseData == null || (router = baseData.getRouter()) == null || (method = router.getMethod()) == null || method.length() == 0 || (originalPath = router.getOriginalPath()) == null || originalPath.length() == 0) {
            return;
        }
        ArrayList<BaseData> arrayList = new ArrayList();
        for (Object obj : items) {
            BaseData baseData2 = (BaseData) obj;
            RouteData router2 = baseData2.getRouter();
            if (router2 != null && router2.isInvalid() && baseData2.getNeedDataSource()) {
                arrayList.add(obj);
            }
        }
        for (BaseData baseData3 : arrayList) {
            RouteData router3 = baseData3.getRouter();
            Map<String, JsonElement> customData = router3 != null ? router3.getCustomData() : null;
            RouteData router4 = baseData3.getRouter();
            if (router4 != null) {
                router4.set_customData$tangram_release(customData);
                router4.setParent(router);
            } else {
                RouteData routeData = new RouteData(null, null, null, null, null, null, null, null, 255, null);
                routeData.set_customData$tangram_release(customData);
                routeData.setParent(router);
                router4 = routeData;
            }
            baseData3.setRouter(router4);
        }
    }

    @Override // com.disney.wdpro.tangram.core.service.SourceDataManager
    public void initRouteChains(List<? extends BaseData> baseDataList) {
        Intrinsics.checkNotNullParameter(baseDataList, "baseDataList");
        Iterator<T> it = baseDataList.iterator();
        while (it.hasNext()) {
            INSTANCE.initRouteChain((BaseData) it.next());
        }
    }

    public final void initTrackChain(BaseData baseData) {
        TrackingData trackingData;
        List<BaseData> items = baseData instanceof SegmentBean ? ((SegmentBean) baseData).getItems() : baseData != null ? baseData.getSubItems() : null;
        List<BaseData> list = items;
        if (list == null || list.isEmpty() || baseData == null || (trackingData = baseData.getTrackingData()) == null || trackingData.isInvalid()) {
            return;
        }
        ArrayList<BaseData> arrayList = new ArrayList();
        for (Object obj : items) {
            BaseData baseData2 = (BaseData) obj;
            RouteData router = baseData2.getRouter();
            if (router != null && router.isInvalid() && baseData2.getNeedDataSource()) {
                arrayList.add(obj);
            }
        }
        for (BaseData baseData3 : arrayList) {
            TrackingData trackingData2 = baseData3.getTrackingData();
            Map<String, JsonElement> customData = trackingData2 != null ? trackingData2.getCustomData() : null;
            TrackingData trackingData3 = baseData3.getTrackingData();
            if (trackingData3 != null) {
                trackingData3.set_customData$tangram_release(customData);
                trackingData3.setParent(trackingData);
            } else {
                TrackingData trackingData4 = new TrackingData(null, null, null, null, null, 31, null);
                trackingData4.set_customData$tangram_release(customData);
                trackingData4.setParent(trackingData);
                trackingData3 = trackingData4;
            }
            baseData3.setTrackingData(trackingData3);
        }
    }

    @Override // com.disney.wdpro.tangram.core.service.SourceDataManager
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
