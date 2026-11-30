package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.contentprovider.AepUIContentProvider;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.services.Log;
import com.disney.wdpro.scanner.zxing.client.utils.Constants;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ContentCardUIProvider.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J(\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u0007H\u0082@ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017JD\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u00072\u001e\u0010\u0019\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b0\u001a0\u0007H\u0002ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u00070\u001fH\u0097@ø\u0001\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0017J.\u0010 \u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t0\b0\u00070\u001fH\u0087@ø\u0001\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0017J#\u0010!\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t0\b0\u00070\u001fø\u0001\u0000J4\u0010\"\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\b0\u001a0\u0007H\u0082@ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000ø\u0001\u0000¢\u0006\u0004\b#\u0010\u0017J\u001d\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u00070\u001fH\u0016ø\u0001\u0000J\u0011\u0010%\u001a\u00020&H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0017R+\u0010\u0005\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t0\b0\u00070\u0006X\u0082\u0004ø\u0001\u0000¢\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u00070\u0006X\u0082\u0004ø\u0001\u0000¢\u0006\u0002\n\u0000R+\u0010\f\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t0\b0\u00070\rX\u0082\u0004ø\u0001\u0000¢\u0006\u0002\n\u0000R#\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u00070\rX\u0082\u0004ø\u0001\u0000¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006("}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardUIProvider;", "Lcom/adobe/marketing/mobile/aepcomposeui/contentprovider/AepUIContentProvider;", "surface", "Lcom/adobe/marketing/mobile/messaging/Surface;", "(Lcom/adobe/marketing/mobile/messaging/Surface;)V", "_aepUIFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlin/Result;", "", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "_contentFlow", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "aepUIFlow", "Lkotlinx/coroutines/flow/StateFlow;", "contentFlow", "getSurface", "()Lcom/adobe/marketing/mobile/messaging/Surface;", "uiEventObserver", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "getUiEventObserver$messaging_phoneRelease", "()Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepUIEventObserver;", "fetchContent", "fetchContent-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAepUITemplateList", "propositionsResult", "", "Lcom/adobe/marketing/mobile/messaging/Proposition;", "getAepUITemplateList-bjn95JY", "(Ljava/lang/Object;)Ljava/lang/Object;", "getContent", "Lkotlinx/coroutines/flow/Flow;", "getContentCardUI", "getContentCardUIFlow", "getPropositionsForSurface", "getPropositionsForSurface-IoAF18A", "getUIContent", "refreshContent", "", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ContentCardUIProvider implements AepUIContentProvider {
    private static final String SELF_TAG = "ContentCardUIProvider";
    private final MutableStateFlow<Result<List<AepUI<?, ?>>>> _aepUIFlow;
    private final MutableStateFlow<Result<List<AepUITemplate>>> _contentFlow;
    private final StateFlow<Result<List<AepUI<?, ?>>>> aepUIFlow;
    private final StateFlow<Result<List<AepUITemplate>>> contentFlow;
    private final Surface surface;
    private final AepUIEventObserver uiEventObserver;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: ContentCardUIProvider.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.adobe.marketing.mobile.messaging.ContentCardUIProvider", f = "ContentCardUIProvider.kt", i = {0, 0, 0}, l = {149}, m = "getContent", n = {"this", "$this$update$iv", "prevValue$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ContentCardUIProvider.this.getContent((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContentCardUI$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ContentCardUIProvider.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.adobe.marketing.mobile.messaging.ContentCardUIProvider", f = "ContentCardUIProvider.kt", i = {0}, l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_SYNC_FAILED}, m = "getContentCardUI", n = {"this"}, s = {"L$0"})
    static final class C00531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00531(Continuation<? super C00531> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ContentCardUIProvider.this.getContentCardUI((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$refreshContent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ContentCardUIProvider.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.adobe.marketing.mobile.messaging.ContentCardUIProvider", f = "ContentCardUIProvider.kt", i = {0}, l = {120}, m = "refreshContent", n = {"this"}, s = {"L$0"})
    static final class C00561 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00561(Continuation<? super C00561> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ContentCardUIProvider.this.refreshContent((Continuation) this);
        }
    }

    public ContentCardUIProvider(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.surface = surface;
        Result.Companion companion = Result.Companion;
        MutableStateFlow<Result<List<AepUITemplate>>> MutableStateFlow = StateFlowKt.MutableStateFlow(Result.box-impl(Result.constructor-impl(CollectionsKt.emptyList())));
        this._contentFlow = MutableStateFlow;
        this.contentFlow = FlowKt.asStateFlow(MutableStateFlow);
        Result.Companion companion2 = Result.Companion;
        MutableStateFlow<Result<List<AepUI<?, ?>>>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(Result.box-impl(Result.constructor-impl(CollectionsKt.emptyList())));
        this._aepUIFlow = MutableStateFlow2;
        this.aepUIFlow = FlowKt.asStateFlow(MutableStateFlow2);
        this.uiEventObserver = new AepUIEventObserver() { // from class: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$uiEventObserver$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v7, types: [com.adobe.marketing.mobile.messaging.ContentCardSchemaDataUtils] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver
            public void onEvent(UIEvent<?, ?> event) {
                Object value;
                Intrinsics.checkNotNullParameter(event, "event");
                AepUI aepUi = event.getAepUi();
                Object obj = ((Result) this.this$0._aepUIFlow.getValue()).unbox-impl();
                if (Result.isSuccess-impl(obj)) {
                    if (Result.isFailure-impl(obj)) {
                        obj = null;
                    }
                    List listEmptyList = (List) obj;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    String id = aepUi.getTemplate().getId();
                    List<AepUI> list = listEmptyList;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (AepUI aepUICopyAepUI$messaging_phoneRelease : list) {
                        if (Intrinsics.areEqual(aepUICopyAepUI$messaging_phoneRelease.getTemplate().getId(), id)) {
                            aepUICopyAepUI$messaging_phoneRelease = aepUICopyAepUI$messaging_phoneRelease == aepUi ? ContentCardSchemaDataUtils.INSTANCE.copyAepUI$messaging_phoneRelease(aepUi) : aepUi;
                        }
                        arrayList.add(aepUICopyAepUI$messaging_phoneRelease);
                    }
                    ArrayList arrayList2 = arrayList;
                    MutableStateFlow mutableStateFlow = this.this$0._aepUIFlow;
                    do {
                        value = mutableStateFlow.getValue();
                        ((Result) value).unbox-impl();
                        Result.Companion companion3 = Result.Companion;
                    } while (!mutableStateFlow.compareAndSet(value, Result.box-impl(Result.constructor-impl(arrayList2))));
                }
            }
        };
    }

    public final Surface getSurface() {
        return this.surface;
    }

    /* JADX INFO: renamed from: getUiEventObserver$messaging_phoneRelease, reason: from getter */
    public final AepUIEventObserver getUiEventObserver() {
        return this.uiEventObserver;
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContentCardUIFlow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ContentCardUIProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Result;", "", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;"}, k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContentCardUIFlow$1", f = "ContentCardUIProvider.kt", i = {0}, l = {89, Constants.INACTIVITY_DELAY_SECOND}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
    static final class C00541 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends List<? extends AepUI<?, ?>>>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C00541(Continuation<? super C00541> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> c00541 = ContentCardUIProvider.this.new C00541(continuation);
            c00541.L$0 = obj;
            return c00541;
        }

        public final Object invoke(FlowCollector<? super Result<? extends List<? extends AepUI<?, ?>>>> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r1, r5.this$0.aepUIFlow, (kotlin.coroutines.Continuation) r5) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.L$0;
                this.L$0 = flowCollector;
                this.label = 1;
                if (ContentCardUIProvider.this.refreshContent((Continuation) this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            this.L$0 = null;
            this.label = 2;
        }
    }

    public final Flow<Result<List<AepUI<?, ?>>>> getContentCardUIFlow() {
        return FlowKt.flow(new C00541(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Deprecated(message = "Use getContentCardUIFlow() instead.", replaceWith = @ReplaceWith(expression = "getContentCardUIFlow()", imports = {}))
    public final Object getContentCardUI(Continuation<? super Flow<? extends Result<? extends List<? extends AepUI<?, ?>>>>> continuation) {
        C00531 c00531;
        if (continuation instanceof C00531) {
            c00531 = (C00531) continuation;
            if ((c00531.label & Integer.MIN_VALUE) != 0) {
                c00531.label -= Integer.MIN_VALUE;
            } else {
                c00531 = new C00531(continuation);
            }
        } else {
            c00531 = new C00531(continuation);
        }
        Object obj = c00531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c00531.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c00531.L$0 = this;
            c00531.label = 1;
            if (refreshContent(c00531) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (ContentCardUIProvider) c00531.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return this.aepUIFlow;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.adobe.marketing.mobile.aepcomposeui.contentprovider.AepUIContentProvider
    public Object refreshContent(Continuation<? super Unit> continuation) {
        C00561 c00561;
        Object objM135fetchContentIoAF18A;
        Object value;
        Object value2;
        Object obj;
        if (continuation instanceof C00561) {
            c00561 = (C00561) continuation;
            if ((c00561.label & Integer.MIN_VALUE) != 0) {
                c00561.label -= Integer.MIN_VALUE;
            } else {
                c00561 = new C00561(continuation);
            }
        } else {
            c00561 = new C00561(continuation);
        }
        Object obj2 = c00561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c00561.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj2);
            c00561.L$0 = this;
            c00561.label = 1;
            objM135fetchContentIoAF18A = m135fetchContentIoAF18A(c00561);
            if (objM135fetchContentIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (ContentCardUIProvider) c00561.L$0;
            ResultKt.throwOnFailure(obj2);
            objM135fetchContentIoAF18A = ((Result) obj2).unbox-impl();
        }
        MutableStateFlow<Result<List<AepUITemplate>>> mutableStateFlow = this._contentFlow;
        do {
            value = mutableStateFlow.getValue();
            ((Result) value).unbox-impl();
        } while (!mutableStateFlow.compareAndSet(value, Result.box-impl(objM135fetchContentIoAF18A)));
        MutableStateFlow<Result<List<AepUI<?, ?>>>> mutableStateFlow2 = this._aepUIFlow;
        do {
            value2 = mutableStateFlow2.getValue();
            ((Result) value2).unbox-impl();
            if (Result.isSuccess-impl(objM135fetchContentIoAF18A)) {
                Object objEmptyList = CollectionsKt.emptyList();
                if (!Result.isFailure-impl(objM135fetchContentIoAF18A)) {
                    objEmptyList = objM135fetchContentIoAF18A;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = ((Iterable) objEmptyList).iterator();
                while (it.hasNext()) {
                    AepUI aepUI$messaging_phoneRelease$default = ContentCardSchemaDataUtils.getAepUI$messaging_phoneRelease$default(ContentCardSchemaDataUtils.INSTANCE, (AepUITemplate) it.next(), null, 2, null);
                    if (aepUI$messaging_phoneRelease$default != null) {
                        arrayList.add(aepUI$messaging_phoneRelease$default);
                    }
                }
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(arrayList);
            } else {
                Result.Companion companion2 = Result.Companion;
                Throwable th = Result.exceptionOrNull-impl(objM135fetchContentIoAF18A);
                if (th == null) {
                    th = new Throwable("Failed to process propositions for surface " + this.surface.getUri() + ": Unknown Error");
                }
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
        } while (!mutableStateFlow2.compareAndSet(value2, Result.box-impl(obj)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0060 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0072  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0061 -> B:19:0x0065). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.adobe.marketing.mobile.aepcomposeui.contentprovider.AepUIContentProvider
    @kotlin.Deprecated(message = "Use getUIContent instead", replaceWith = @kotlin.ReplaceWith(expression = "getUIContent", imports = {}))
    public java.lang.Object getContent(kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends kotlin.Result<? extends java.util.List<? extends com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate>>>> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.adobe.marketing.mobile.messaging.ContentCardUIProvider.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r7
            com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContent$1 r0 = (com.adobe.marketing.mobile.messaging.ContentCardUIProvider.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContent$1 r0 = new com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContent$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L42
            if (r2 != r3) goto L3a
            java.lang.Object r6 = r0.L$2
            java.lang.Object r2 = r0.L$1
            kotlinx.coroutines.flow.MutableStateFlow r2 = (kotlinx.coroutines.flow.MutableStateFlow) r2
            java.lang.Object r4 = r0.L$0
            com.adobe.marketing.mobile.messaging.ContentCardUIProvider r4 = (com.adobe.marketing.mobile.messaging.ContentCardUIProvider) r4
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r7 = r7.unbox-impl()
            goto L65
        L3a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L42:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.MutableStateFlow<kotlin.Result<java.util.List<com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate>>> r7 = r6._contentFlow
            r2 = r7
        L48:
            java.lang.Object r7 = r2.getValue()
            r4 = r7
            kotlin.Result r4 = (kotlin.Result) r4
            r4.unbox-impl()
            r0.L$0 = r6
            r0.L$1 = r2
            r0.L$2 = r7
            r0.label = r3
            java.lang.Object r4 = r6.m135fetchContentIoAF18A(r0)
            if (r4 != r1) goto L61
            return r1
        L61:
            r5 = r4
            r4 = r6
            r6 = r7
            r7 = r5
        L65:
            kotlin.Result r7 = kotlin.Result.box-impl(r7)
            boolean r6 = r2.compareAndSet(r6, r7)
            if (r6 == 0) goto L72
            kotlinx.coroutines.flow.StateFlow<kotlin.Result<java.util.List<com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate>>> r6 = r4.contentFlow
            return r6
        L72:
            r6 = r4
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.ContentCardUIProvider.getContent(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getUIContent$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ContentCardUIProvider.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/Result;", "", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;"}, k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getUIContent$1", f = "ContentCardUIProvider.kt", i = {0}, l = {165, 166}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
    static final class C00551 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends List<? extends AepUITemplate>>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C00551(Continuation<? super C00551> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> c00551 = ContentCardUIProvider.this.new C00551(continuation);
            c00551.L$0 = obj;
            return c00551;
        }

        public final Object invoke(FlowCollector<? super Result<? extends List<? extends AepUITemplate>>> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r1, r5.this$0.contentFlow, (kotlin.coroutines.Continuation) r5) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                flowCollector = (FlowCollector) this.L$0;
                this.L$0 = flowCollector;
                this.label = 1;
                if (ContentCardUIProvider.this.refreshContent((Continuation) this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            this.L$0 = null;
            this.label = 2;
        }
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.contentprovider.AepUIContentProvider
    public Flow<Result<List<AepUITemplate>>> getUIContent() {
        return FlowKt.flow(new C00551(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: fetchContent-IoAF18A, reason: not valid java name */
    public final Object m135fetchContentIoAF18A(Continuation<? super Result<? extends List<? extends AepUITemplate>>> continuation) {
        ContentCardUIProvider$fetchContent$1 contentCardUIProvider$fetchContent$1;
        Object objM137getPropositionsForSurfaceIoAF18A;
        if (continuation instanceof ContentCardUIProvider$fetchContent$1) {
            contentCardUIProvider$fetchContent$1 = (ContentCardUIProvider$fetchContent$1) continuation;
            if ((contentCardUIProvider$fetchContent$1.label & Integer.MIN_VALUE) != 0) {
                contentCardUIProvider$fetchContent$1.label -= Integer.MIN_VALUE;
            } else {
                contentCardUIProvider$fetchContent$1 = new ContentCardUIProvider$fetchContent$1(this, continuation);
            }
        } else {
            contentCardUIProvider$fetchContent$1 = new ContentCardUIProvider$fetchContent$1(this, continuation);
        }
        Object obj = contentCardUIProvider$fetchContent$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = contentCardUIProvider$fetchContent$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            contentCardUIProvider$fetchContent$1.L$0 = this;
            contentCardUIProvider$fetchContent$1.label = 1;
            objM137getPropositionsForSurfaceIoAF18A = m137getPropositionsForSurfaceIoAF18A(contentCardUIProvider$fetchContent$1);
            if (objM137getPropositionsForSurfaceIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (ContentCardUIProvider) contentCardUIProvider$fetchContent$1.L$0;
            ResultKt.throwOnFailure(obj);
            objM137getPropositionsForSurfaceIoAF18A = ((Result) obj).unbox-impl();
        }
        return this.m136getAepUITemplateListbjn95JY(objM137getPropositionsForSurfaceIoAF18A);
    }

    /* JADX INFO: renamed from: getAepUITemplateList-bjn95JY, reason: not valid java name */
    private final Object m136getAepUITemplateListbjn95JY(Object propositionsResult) {
        ArrayList arrayListEmptyList;
        List<Proposition> list;
        AepUITemplate aepUITemplateBuildTemplate$messaging_phoneRelease;
        if (Result.isSuccess-impl(propositionsResult)) {
            if (Result.isFailure-impl(propositionsResult)) {
                propositionsResult = null;
            }
            Map map = (Map) propositionsResult;
            if (map == null || (list = (List) map.get(this.surface)) == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                for (Proposition proposition : list) {
                    try {
                        aepUITemplateBuildTemplate$messaging_phoneRelease = ContentCardSchemaDataUtils.INSTANCE.buildTemplate$messaging_phoneRelease(proposition);
                    } catch (IllegalArgumentException e) {
                        Log.error(MessagingConstants.LOG_TAG, SELF_TAG, "Failed to build template for proposition ID : " + proposition.getUniqueId() + ' ' + e.getMessage(), new Object[0]);
                        aepUITemplateBuildTemplate$messaging_phoneRelease = null;
                    }
                    if (aepUITemplateBuildTemplate$messaging_phoneRelease != null) {
                        arrayList.add(aepUITemplateBuildTemplate$messaging_phoneRelease);
                    }
                }
                arrayListEmptyList = arrayList;
            }
            Result.Companion companion = Result.Companion;
            return Result.constructor-impl(arrayListEmptyList);
        }
        Result.Companion companion2 = Result.Companion;
        Throwable th = Result.exceptionOrNull-impl(propositionsResult);
        if (th == null) {
            th = new Throwable("Failed to retrieve propositions for surface " + this.surface.getUri() + ": Unknown Error");
        }
        return Result.constructor-impl(ResultKt.createFailure(th));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: getPropositionsForSurface-IoAF18A, reason: not valid java name */
    public final Object m137getPropositionsForSurfaceIoAF18A(Continuation<? super Result<? extends Map<Surface, ? extends List<? extends Proposition>>>> continuation) {
        ContentCardUIProvider$getPropositionsForSurface$1 contentCardUIProvider$getPropositionsForSurface$1;
        if (continuation instanceof ContentCardUIProvider$getPropositionsForSurface$1) {
            contentCardUIProvider$getPropositionsForSurface$1 = (ContentCardUIProvider$getPropositionsForSurface$1) continuation;
            if ((contentCardUIProvider$getPropositionsForSurface$1.label & Integer.MIN_VALUE) != 0) {
                contentCardUIProvider$getPropositionsForSurface$1.label -= Integer.MIN_VALUE;
            } else {
                contentCardUIProvider$getPropositionsForSurface$1 = new ContentCardUIProvider$getPropositionsForSurface$1(this, continuation);
            }
        } else {
            contentCardUIProvider$getPropositionsForSurface$1 = new ContentCardUIProvider$getPropositionsForSurface$1(this, continuation);
        }
        Object result = contentCardUIProvider$getPropositionsForSurface$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = contentCardUIProvider$getPropositionsForSurface$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(result);
            contentCardUIProvider$getPropositionsForSurface$1.L$0 = this;
            contentCardUIProvider$getPropositionsForSurface$1.label = 1;
            Continuation continuation2 = (Continuation) contentCardUIProvider$getPropositionsForSurface$1;
            CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation2), 1);
            cancellableContinuationImpl.initCancellability();
            final CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
            Messaging.getPropositionsForSurfaces(CollectionsKt.listOf(getSurface()), new AdobeCallbackWithError<Map<Surface, ? extends List<? extends Proposition>>>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getPropositionsForSurface$2$callback$1
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public void call(Map<Surface, ? extends List<? extends Proposition>> resultMap) {
                    if (resultMap == null) {
                        Continuation continuation3 = cancellableContinuation;
                        Result.Companion companion = Result.Companion;
                        Result result2 = Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new Throwable("No propositions found for surfaces " + this.getSurface().getUri()))));
                        Result.Companion companion2 = Result.Companion;
                        continuation3.resumeWith(Result.constructor-impl(result2));
                        return;
                    }
                    Continuation continuation4 = cancellableContinuation;
                    Result.Companion companion3 = Result.Companion;
                    Result result3 = Result.box-impl(Result.constructor-impl(resultMap));
                    Result.Companion companion4 = Result.Companion;
                    continuation4.resumeWith(Result.constructor-impl(result3));
                }

                @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
                public void fail(AdobeError error) {
                    Continuation continuation3 = cancellableContinuation;
                    Result.Companion companion = Result.Companion;
                    Result result2 = Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new Throwable("Failed to retrieve propositions for surface " + this.getSurface().getUri() + " Adobe Error : " + (error != null ? error.getErrorName() : null)))));
                    Result.Companion companion2 = Result.Companion;
                    continuation3.resumeWith(Result.constructor-impl(result2));
                }
            });
            cancellableContinuation.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getPropositionsForSurface$2$1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Throwable th) {
                    Log.debug(MessagingConstants.LOG_TAG, "ContentCardUIProvider", "getPropositionsForSurface connection cancelled", new Object[0]);
                }
            });
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation2);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(result);
        }
        return ((Result) result).unbox-impl();
    }
}
