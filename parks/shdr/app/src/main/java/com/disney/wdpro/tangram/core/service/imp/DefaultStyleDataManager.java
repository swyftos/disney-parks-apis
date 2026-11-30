package com.disney.wdpro.tangram.core.service.imp;

import com.disney.wdpro.tangram.config.model.SimpleStyle;
import com.disney.wdpro.tangram.config.model.StyleScheme;
import com.disney.wdpro.tangram.config.model.StyleTemplate;
import com.disney.wdpro.tangram.config.model.StyleTheme;
import com.disney.wdpro.tangram.config.model.StyleThemeBean;
import com.disney.wdpro.tangram.config.repository.TangramDataRepository;
import com.disney.wdpro.tangram.core.service.DataStatus;
import com.disney.wdpro.tangram.core.service.StyleDataManager;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.util.TangramEngineHelperKt;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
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
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\u0016\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0016J\u000e\u0010\"\u001a\u00020\u001eH\u0096@¢\u0006\u0002\u0010#J\u0014\u0010$\u001a\u0004\u0018\u00010\u00152\b\u0010%\u001a\u0004\u0018\u00010\u0015H\u0016J$\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020(2\b\u0010%\u001a\u0004\u0018\u00010\u00152\b\u0010)\u001a\u0004\u0018\u00010\u0015H\u0016J\u001e\u0010*\u001a\u0004\u0018\u00010+2\b\u0010%\u001a\u0004\u0018\u00010\u00152\b\u0010)\u001a\u0004\u0018\u00010\u0015H\u0016J(\u0010&\u001a\u00020\u001e2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030-2\b\u0010%\u001a\u0004\u0018\u00010\u00152\b\u0010)\u001a\u0004\u0018\u00010\u0015H\u0016J\"\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020+2\u0006\u00100\u001a\u00020\u00162\b\b\u0002\u00101\u001a\u000202H\u0002J\u0010\u00103\u001a\u00020\u001e2\u0006\u00104\u001a\u000205H\u0002J\u0018\u00106\u001a\u00020\u001e2\u0006\u00107\u001a\u0002082\u0006\u00100\u001a\u00020\u0016H\u0002J\u0018\u00109\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020;2\u0006\u00100\u001a\u00020\u0016H\u0002J\u0018\u0010<\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020>2\u0006\u00100\u001a\u00020\u0016H\u0002J\u0018\u0010?\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020A2\u0006\u00100\u001a\u00020\u0016H\u0002J\u0018\u0010B\u001a\u00020\u001e2\u0006\u0010C\u001a\u00020D2\u0006\u00100\u001a\u00020\u0016H\u0002J;\u0010E\u001a\u00020\u001e\"\u0010\b\u0000\u0010F*\n\u0012\u0006\u0012\u0004\u0018\u0001HF0G2\u0006\u0010H\u001a\u0002HF2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002HF0JH\u0002¢\u0006\u0002\u0010KJ\"\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160J2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\"\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00180J2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u0016\u0010O\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002J\u001c\u0010P\u001a\b\u0012\u0004\u0012\u00020!0 2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/tangram/core/service/imp/DefaultStyleDataManager;", "Lcom/disney/wdpro/tangram/core/service/StyleDataManager;", "<init>", "()V", "_dataStatus", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/disney/wdpro/tangram/core/service/DataStatus;", "dataStatus", "Lkotlinx/coroutines/flow/StateFlow;", "getDataStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "workerDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getWorkerDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "setWorkerDispatcher", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "gson", "Lcom/google/gson/Gson;", "styleThemeMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/disney/wdpro/tangram/config/model/StyleTheme;", "simpleStyleTemplateMap", "Lcom/disney/wdpro/tangram/config/model/StyleTemplate;", "ignoreUpdate", "Ljava/util/concurrent/atomic/AtomicBoolean;", "addDBObserver", "Lkotlinx/coroutines/Job;", "addNewData", "", "newData", "", "Lcom/disney/wdpro/tangram/config/model/StyleScheme;", "loadFromCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStyleType", "styleId", "initStyle", "card", "Lcom/disney/wdpro/tangram/dataparser/concrete/Card;", "themeId", "getStyle", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle;", "cell", "Lcom/disney/wdpro/tangram/structure/BaseCell;", "initParentOrThemeStyle", "simpleStyle", "theme", "isCard", "", "initStyleWrapper", "sourceData", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$StyleBean;", "setParentOrThemeColor", "colorWrap", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$ColorWrap;", "setParentOrThemeFont", "fontWrap", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$FontWrap;", "setParentOrThemeLayout", "layout", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$Layout;", "setParentOrThemeMargin", "marginWrap", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$MarginWrap;", "setParentOrThemeSize", "sizeWrap", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$SizeWrap;", "setParentStyle", "T", "Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseParent;", "baseParent", "baseParentMap", "", "(Lcom/disney/wdpro/tangram/config/model/SimpleStyle$BaseParent;Ljava/util/Map;)V", "toStyleThemeMap", "styleSchemeList", "toSimpleStyleTemplateMap", "initData", "addHookCardForHomePageLegal", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DefaultStyleDataManager implements StyleDataManager {
    public static final DefaultStyleDataManager INSTANCE;
    private static final MutableStateFlow _dataStatus;
    private static final StateFlow dataStatus;
    private static final Gson gson;
    private static AtomicBoolean ignoreUpdate;
    private static final ConcurrentHashMap<String, StyleTemplate> simpleStyleTemplateMap;
    private static final ConcurrentHashMap<String, StyleTheme> styleThemeMap;
    private static CoroutineDispatcher workerDispatcher;

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultStyleDataManager$addDBObserver$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultStyleDataManager$addDBObserver$1", f = "DefaultStyleDataManager.kt", l = {EACTags.CARD_SEQUENCE_NUMBER}, m = "invokeSuspend")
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
                final Flow styleSchemesFlow = TangramDataRepository.INSTANCE.getStyleSchemesFlow();
                Flow flow = new Flow() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultStyleDataManager$addDBObserver$1$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultStyleDataManager$addDBObserver$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultStyleDataManager$addDBObserver$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                        @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultStyleDataManager$addDBObserver$1$invokeSuspend$$inlined$filter$1$2", f = "DefaultStyleDataManager.kt", l = {50}, m = "emit")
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
                                if (!DefaultStyleDataManager.ignoreUpdate.getAndSet(false)) {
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
                        Object objCollect = styleSchemesFlow.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                FlowCollector flowCollector = new FlowCollector() { // from class: com.disney.wdpro.tangram.core.service.imp.DefaultStyleDataManager.addDBObserver.1.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(List<StyleScheme> list, Continuation continuation) {
                        DefaultStyleDataManager.INSTANCE.initData(list);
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

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultStyleDataManager$addNewData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultStyleDataManager$addNewData$1", f = "DefaultStyleDataManager.kt", l = {64}, m = "invokeSuspend")
    static final class C04571 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<StyleScheme> $newData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04571(List<StyleScheme> list, Continuation continuation) {
            super(2, continuation);
            this.$newData = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04571(this.$newData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TangramDataRepository tangramDataRepository = TangramDataRepository.INSTANCE;
                List<StyleScheme> list = this.$newData;
                this.label = 1;
                if (tangramDataRepository.insertRemoteStyleList(list, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.tangram.core.service.imp.DefaultStyleDataManager$loadFromCache$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.tangram.core.service.imp.DefaultStyleDataManager$loadFromCache$2", f = "DefaultStyleDataManager.kt", l = {70}, m = "invokeSuspend")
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
                DefaultStyleDataManager._dataStatus.setValue(DataStatus.UPDATING);
                TangramDataRepository tangramDataRepository = TangramDataRepository.INSTANCE;
                this.L$0 = coroutineScope2;
                this.label = 1;
                Object remoteStyleList = tangramDataRepository.getRemoteStyleList(this);
                if (remoteStyleList == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = remoteStyleList;
                coroutineScope = coroutineScope2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            CoroutineScopeKt.ensureActive(coroutineScope);
            DefaultStyleDataManager.INSTANCE.initData((List) obj);
            return Unit.INSTANCE;
        }
    }

    static {
        DefaultStyleDataManager defaultStyleDataManager = new DefaultStyleDataManager();
        INSTANCE = defaultStyleDataManager;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(DataStatus.INITIAL);
        _dataStatus = MutableStateFlow;
        dataStatus = MutableStateFlow;
        workerDispatcher = Dispatchers.getDefault();
        gson = TangramUtils.gson;
        styleThemeMap = new ConcurrentHashMap<>();
        simpleStyleTemplateMap = new ConcurrentHashMap<>();
        ignoreUpdate = new AtomicBoolean(false);
        defaultStyleDataManager.addDBObserver();
    }

    private DefaultStyleDataManager() {
    }

    private final Job addDBObserver() {
        return BuildersKt__Builders_commonKt.launch$default(getWorkerScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    private final List<StyleScheme> addHookCardForHomePageLegal(List<StyleScheme> newData) {
        Iterator<T> it = newData.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((StyleScheme) it.next()).getId(), TangramUtils.HOME_PAGE_HOOK_LEGAL_STYLE_ID)) {
                return newData;
            }
        }
        StyleScheme styleScheme = new StyleScheme(null, null, null, null, 15, null);
        styleScheme.setType(TangramUtils.HOME_PAGE_HOOK_LEGAL_TYPE);
        styleScheme.setId(TangramUtils.HOME_PAGE_HOOK_LEGAL_STYLE_ID);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(newData);
        arrayList.add(styleScheme);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initData(List<StyleScheme> newData) {
        styleThemeMap.putAll(toStyleThemeMap(newData));
        simpleStyleTemplateMap.putAll(toSimpleStyleTemplateMap(newData));
        _dataStatus.setValue(DataStatus.READY);
    }

    private final void initParentOrThemeStyle(SimpleStyle simpleStyle, StyleTheme theme, boolean isCard) {
        SimpleStyle.StyleBean styleBean = simpleStyle.getStyleBean();
        if (styleBean == null) {
            return;
        }
        initStyleWrapper(styleBean);
        SimpleStyle.Layout layout = simpleStyle.getLayout();
        if (layout != null) {
            setParentOrThemeLayout(layout, theme);
        }
        if (isCard) {
            return;
        }
        SimpleStyle.ColorWrap color = styleBean.getColor();
        if (color != null) {
            setParentOrThemeColor(color, theme);
        }
        SimpleStyle.FontWrap font = styleBean.getFont();
        if (font != null) {
            setParentOrThemeFont(font, theme);
        }
    }

    static /* synthetic */ void initParentOrThemeStyle$default(DefaultStyleDataManager defaultStyleDataManager, SimpleStyle simpleStyle, StyleTheme styleTheme, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        defaultStyleDataManager.initParentOrThemeStyle(simpleStyle, styleTheme, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initStyleWrapper(SimpleStyle.StyleBean sourceData) {
        Map<String, SimpleStyle.BaseColor> sourceColor$tangram_release = sourceData.getSourceColor$tangram_release();
        int i = 1;
        Map map = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        if (sourceColor$tangram_release != null) {
            SimpleStyle.ColorWrap colorWrap = new SimpleStyle.ColorWrap(map, i, objArr7 == true ? 1 : 0);
            colorWrap.getColorsMap().putAll(sourceColor$tangram_release);
            sourceData.setColor(colorWrap);
        }
        Map<String, SimpleStyle.BaseFont> sourceFont$tangram_release = sourceData.getSourceFont$tangram_release();
        if (sourceFont$tangram_release != null) {
            SimpleStyle.FontWrap fontWrap = new SimpleStyle.FontWrap(objArr6 == true ? 1 : 0, i, objArr5 == true ? 1 : 0);
            fontWrap.getFontsMap().putAll(sourceFont$tangram_release);
            sourceData.setFont(fontWrap);
        }
        SimpleStyle.Layout layout = sourceData.getLayout();
        if (layout != null) {
            Map<String, SimpleStyle.LayoutParam> sourceSize$tangram_release = layout.getSourceSize$tangram_release();
            if (sourceSize$tangram_release != null) {
                SimpleStyle.SizeWrap sizeWrap = new SimpleStyle.SizeWrap(objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
                sizeWrap.getSizesMap().putAll(sourceSize$tangram_release);
                layout.setSize(sizeWrap);
            }
            Map<String, SimpleStyle.Margin> sourceMargin$tangram_release = layout.getSourceMargin$tangram_release();
            if (sourceMargin$tangram_release != null) {
                SimpleStyle.MarginWrap marginWrap = new SimpleStyle.MarginWrap(objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
                marginWrap.getMarginsMap().putAll(sourceMargin$tangram_release);
                layout.setMargin(marginWrap);
            }
        }
    }

    private final void setParentOrThemeColor(SimpleStyle.ColorWrap colorWrap, StyleTheme theme) {
        Map<String, SimpleStyle.BaseColor> color;
        StyleThemeBean styleBean = theme.getStyleBean();
        if (styleBean == null || (color = styleBean.getColor()) == null || color.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, SimpleStyle.BaseColor> entry : colorWrap.getColorsMap().entrySet()) {
            SimpleStyle.BaseColor value = entry.getValue();
            if (value == null) {
                String key = entry.getKey();
                SimpleStyle.BaseColor baseColor = new SimpleStyle.BaseColor();
                baseColor.setParent(color.get(entry.getKey()));
                linkedHashMap.put(key, baseColor);
            } else {
                INSTANCE.setParentStyle(value, color);
            }
        }
        colorWrap.getColorsMap().putAll(linkedHashMap);
    }

    private final void setParentOrThemeFont(SimpleStyle.FontWrap fontWrap, StyleTheme theme) {
        Map<String, SimpleStyle.BaseFont> font;
        StyleThemeBean styleBean = theme.getStyleBean();
        if (styleBean == null || (font = styleBean.getFont()) == null || font.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, SimpleStyle.BaseFont> entry : fontWrap.getFontsMap().entrySet()) {
            String key = entry.getKey();
            SimpleStyle.BaseFont value = entry.getValue();
            if (value == null) {
                SimpleStyle.BaseFont baseFont = new SimpleStyle.BaseFont();
                baseFont.setParent(font.get(key));
                linkedHashMap.put(key, baseFont);
            } else {
                INSTANCE.setParentStyle(value, font);
            }
        }
        fontWrap.getFontsMap().putAll(linkedHashMap);
    }

    private final void setParentOrThemeLayout(SimpleStyle.Layout layout, StyleTheme theme) {
        StyleThemeBean styleBean = theme.getStyleBean();
        if (styleBean == null || styleBean.getLayout() == null) {
            return;
        }
        SimpleStyle.MarginWrap margin = layout.getMargin();
        if (margin != null) {
            setParentOrThemeMargin(margin, theme);
        }
        SimpleStyle.SizeWrap size = layout.getSize();
        if (size != null) {
            setParentOrThemeSize(size, theme);
        }
    }

    private final void setParentOrThemeMargin(SimpleStyle.MarginWrap marginWrap, StyleTheme theme) {
        StyleThemeBean.ThemeLayout layout;
        StyleThemeBean styleBean = theme.getStyleBean();
        Map<String, SimpleStyle.Margin> margin = (styleBean == null || (layout = styleBean.getLayout()) == null) ? null : layout.getMargin();
        if (margin == null || margin.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, SimpleStyle.Margin> entry : marginWrap.getMarginsMap().entrySet()) {
            String key = entry.getKey();
            SimpleStyle.Margin value = entry.getValue();
            if (value == null) {
                SimpleStyle.Margin margin2 = new SimpleStyle.Margin();
                margin2.setParent(margin.get(key));
                linkedHashMap.put(key, margin2);
            } else {
                INSTANCE.setParentStyle(value, margin);
            }
        }
        marginWrap.getMarginsMap().putAll(linkedHashMap);
    }

    private final void setParentOrThemeSize(SimpleStyle.SizeWrap sizeWrap, StyleTheme theme) {
        StyleThemeBean.ThemeLayout layout;
        StyleThemeBean styleBean = theme.getStyleBean();
        Map<String, SimpleStyle.LayoutParam> size = (styleBean == null || (layout = styleBean.getLayout()) == null) ? null : layout.getSize();
        if (size == null || size.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, SimpleStyle.LayoutParam> entry : sizeWrap.getSizesMap().entrySet()) {
            String key = entry.getKey();
            SimpleStyle.LayoutParam value = entry.getValue();
            if (value == null) {
                SimpleStyle.LayoutParam layoutParam = new SimpleStyle.LayoutParam();
                layoutParam.setParent(size.get(key));
                linkedHashMap.put(key, layoutParam);
            } else {
                INSTANCE.setParentStyle(value, size);
            }
        }
        sizeWrap.getSizesMap().putAll(linkedHashMap);
    }

    private final <T extends SimpleStyle.BaseParent<T>> void setParentStyle(T baseParent, Map<String, ? extends T> baseParentMap) {
        String parentKey = baseParent.getParentKey();
        if (parentKey == null || StringsKt.isBlank(parentKey)) {
            return;
        }
        baseParent.setParent(baseParentMap.get(parentKey));
    }

    private final Map<String, StyleTemplate> toSimpleStyleTemplateMap(List<StyleScheme> styleSchemeList) {
        List list = CollectionsKt.toList(styleSchemeList);
        ArrayList<StyleScheme> arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(StyleScheme.THEME_TYPE_NAME, ((StyleScheme) obj).getType())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (StyleScheme styleScheme : arrayList) {
            arrayList2.add(TuplesKt.to(styleScheme.getId(), styleScheme.toStyleTemplate()));
        }
        return MapsKt.toMap(arrayList2);
    }

    private final Map<String, StyleTheme> toStyleThemeMap(List<StyleScheme> styleSchemeList) {
        List list = CollectionsKt.toList(styleSchemeList);
        ArrayList<StyleScheme> arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(StyleScheme.THEME_TYPE_NAME, ((StyleScheme) obj).getType())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (StyleScheme styleScheme : arrayList) {
            arrayList2.add(TuplesKt.to(styleScheme.getId(), styleScheme.toStyleTheme(gson)));
        }
        return MapsKt.toMap(arrayList2);
    }

    @Override // com.disney.wdpro.tangram.core.service.StyleDataManager
    public void addNewData(List<StyleScheme> newData) {
        Intrinsics.checkNotNullParameter(newData, "newData");
        _dataStatus.setValue(DataStatus.UPDATING);
        initData(newData);
        ignoreUpdate.set(true);
        BuildersKt__Builders_commonKt.launch$default(getWorkerScope(), null, null, new C04571(newData, null), 3, null);
    }

    @Override // com.disney.wdpro.tangram.core.service.BaseDataManager
    public StateFlow getDataStatus() {
        return dataStatus;
    }

    @Override // com.disney.wdpro.tangram.core.service.StyleDataManager
    public SimpleStyle getStyle(String styleId, String themeId) {
        StyleTemplate styleTemplate;
        if (styleId == null || StringsKt.isBlank(styleId) || (styleTemplate = (StyleTemplate) TangramEngineHelperKt.safeGet(simpleStyleTemplateMap, styleId)) == null) {
            return null;
        }
        SimpleStyle simpleStyle = styleTemplate.toSimpleStyle(gson);
        if (themeId != null && !StringsKt.isBlank(themeId)) {
            StyleTheme styleTheme = (StyleTheme) TangramEngineHelperKt.safeGet(styleThemeMap, themeId);
            if (styleTheme == null) {
                return null;
            }
            initParentOrThemeStyle(simpleStyle, styleTheme, false);
        }
        return simpleStyle;
    }

    @Override // com.disney.wdpro.tangram.core.service.StyleDataManager
    public String getStyleType(String styleId) {
        StyleTemplate styleTemplate = (StyleTemplate) TangramEngineHelperKt.safeGet(simpleStyleTemplateMap, styleId);
        if (styleTemplate != null) {
            return styleTemplate.getType();
        }
        return null;
    }

    @Override // com.disney.wdpro.tangram.core.service.BaseDataManager
    public CoroutineDispatcher getWorkerDispatcher() {
        return workerDispatcher;
    }

    @Override // com.disney.wdpro.tangram.core.service.BaseDataManager
    public CoroutineScope getWorkerScope() {
        return StyleDataManager.DefaultImpls.getWorkerScope(this);
    }

    @Override // com.disney.wdpro.tangram.core.service.StyleDataManager
    public void initStyle(Card card, String styleId, String themeId) {
        StyleTheme styleTheme;
        StyleTemplate styleTemplate;
        Intrinsics.checkNotNullParameter(card, "card");
        if (styleId == null || StringsKt.isBlank(styleId) || themeId == null || StringsKt.isBlank(themeId) || (styleTheme = (StyleTheme) TangramEngineHelperKt.safeGet(styleThemeMap, themeId)) == null || (styleTemplate = (StyleTemplate) TangramEngineHelperKt.safeGet(simpleStyleTemplateMap, styleId)) == null) {
            return;
        }
        SimpleStyle simpleStyle = styleTemplate.toSimpleStyle(gson);
        initParentOrThemeStyle(simpleStyle, styleTheme, true);
        card.getBaseData().setSimpleStyle(simpleStyle);
    }

    @Override // com.disney.wdpro.tangram.core.service.StyleDataManager
    public void initStyle(BaseCell<?> cell, String styleId, String themeId) {
        StyleTheme styleTheme;
        StyleTemplate styleTemplate;
        Intrinsics.checkNotNullParameter(cell, "cell");
        if (styleId == null || StringsKt.isBlank(styleId) || themeId == null || StringsKt.isBlank(themeId) || (styleTheme = (StyleTheme) TangramEngineHelperKt.safeGet(styleThemeMap, themeId)) == null || (styleTemplate = (StyleTemplate) TangramEngineHelperKt.safeGet(simpleStyleTemplateMap, styleId)) == null) {
            return;
        }
        SimpleStyle simpleStyle = styleTemplate.toSimpleStyle(gson);
        initParentOrThemeStyle(simpleStyle, styleTheme, false);
        cell.getBaseData().setSimpleStyle(simpleStyle);
    }

    @Override // com.disney.wdpro.tangram.core.service.StyleDataManager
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
