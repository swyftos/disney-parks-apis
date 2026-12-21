package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.contentprovider.AepUIContentProvider;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ContentCardUIProvider.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J4\u0010\u0011\u001a\u00020\u00122\u001e\u0010\u0013\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\u0004\u0012\u00020\u00120\u0014H\u0082@ø\u0001\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0015J&\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000bH\u0096@ø\u0001\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0017J.\u0010\u0018\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0\b0\u00070\u000bH\u0086@ø\u0001\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u0011\u0010\u0019\u001a\u00020\u0012H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0017R#\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u0006X\u0082\u0004ø\u0001\u0000¢\u0006\u0002\n\u0000R+\u0010\n\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0\b0\u00070\u000bX\u0082\u0004ø\u0001\u0000¢\u0006\u0002\n\u0000R#\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00070\u000eX\u0082\u0004ø\u0001\u0000¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardUIProvider;", "Lcom/adobe/marketing/mobile/aepcomposeui/contentprovider/AepUIContentProvider;", "surface", "Lcom/adobe/marketing/mobile/messaging/Surface;", "(Lcom/adobe/marketing/mobile/messaging/Surface;)V", "_contentFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlin/Result;", "", "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepUITemplate;", "aepUiFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "contentFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSurface", "()Lcom/adobe/marketing/mobile/messaging/Surface;", "getAepUITemplateList", "", "completion", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getContent", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getContentCardUI", "refreshContent", "Companion", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SourceDebugExtension({"SMAP\nContentCardUIProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentCardUIProvider.kt\ncom/adobe/marketing/mobile/messaging/ContentCardUIProvider\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,171:1\n53#2:172\n55#2:176\n50#3:173\n55#3:175\n106#4:174\n*S KotlinDebug\n*F\n+ 1 ContentCardUIProvider.kt\ncom/adobe/marketing/mobile/messaging/ContentCardUIProvider\n*L\n42#1:172\n42#1:176\n42#1:173\n42#1:175\n42#1:174\n*E\n"})
public final class ContentCardUIProvider implements AepUIContentProvider {
    private static final String SELF_TAG = "ContentCardUIProvider";
    private final MutableStateFlow<Result<List<AepUITemplate>>> _contentFlow;
    private final Flow<Result<List<AepUI<?, ?>>>> aepUiFlow;
    private final StateFlow<Result<List<AepUITemplate>>> contentFlow;
    private final Surface surface;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContent$1, reason: invalid class name */
    /* JADX INFO: compiled from: ContentCardUIProvider.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.messaging.ContentCardUIProvider", f = "ContentCardUIProvider.kt", i = {0}, l = {80}, m = "getContent", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ContentCardUIProvider.this.getContent(this);
        }
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$getContentCardUI$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ContentCardUIProvider.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    @DebugMetadata(c = "com.adobe.marketing.mobile.messaging.ContentCardUIProvider", f = "ContentCardUIProvider.kt", i = {0}, l = {58}, m = "getContentCardUI", n = {"this"}, s = {"L$0"})
    static final class C01181 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01181(Continuation<? super C01181> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ContentCardUIProvider.this.getContentCardUI(this);
        }
    }

    public ContentCardUIProvider(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.surface = surface;
        Result.Companion companion = Result.Companion;
        final MutableStateFlow<Result<List<AepUITemplate>>> MutableStateFlow = StateFlowKt.MutableStateFlow(Result.box-impl(Result.constructor-impl(CollectionsKt.emptyList())));
        this._contentFlow = MutableStateFlow;
        this.contentFlow = MutableStateFlow;
        this.aepUiFlow = new Flow<Result<? extends List<? extends AepUI<?, ?>>>>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = MutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", CoreConstants.Wrapper.Type.REACT_NATIVE, "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ContentCardUIProvider.kt\ncom/adobe/marketing/mobile/messaging/ContentCardUIProvider\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n54#2:223\n43#3,2:224\n1603#4,9:226\n1855#4:235\n1856#4:237\n1612#4:238\n1#5:236\n*S KotlinDebug\n*F\n+ 1 ContentCardUIProvider.kt\ncom/adobe/marketing/mobile/messaging/ContentCardUIProvider\n*L\n44#1:226,9\n44#1:235\n44#1:237\n44#1:238\n44#1:236\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
                @DebugMetadata(c = "com.adobe.marketing.mobile.messaging.ContentCardUIProvider$special$$inlined$map$1$2", f = "ContentCardUIProvider.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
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

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    Object obj2;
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
                    Object obj3 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj3);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        Object obj4 = ((Result) obj).unbox-impl();
                        if (Result.isSuccess-impl(obj4)) {
                            ArrayList arrayList = new ArrayList();
                            Iterator<T> it = ((List) obj4).iterator();
                            while (it.hasNext()) {
                                AepUI<?, ?> aepUI$messaging_phoneRelease = ContentCardSchemaDataUtils.INSTANCE.getAepUI$messaging_phoneRelease((AepUITemplate) it.next());
                                if (aepUI$messaging_phoneRelease != null) {
                                    arrayList.add(aepUI$messaging_phoneRelease);
                                }
                            }
                            obj2 = Result.constructor-impl(arrayList);
                        } else {
                            obj2 = Result.constructor-impl(obj4);
                        }
                        Result result = Result.box-impl(obj2);
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(result, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj3);
                    }
                    return Unit.INSTANCE;
                }
            }
        };
    }

    public final Surface getSurface() {
        return this.surface;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getContentCardUI(Continuation<? super Flow<? extends Result<? extends List<? extends AepUI<?, ?>>>>> continuation) {
        C01181 c01181;
        if (continuation instanceof C01181) {
            c01181 = (C01181) continuation;
            int i = c01181.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01181.label = i - Integer.MIN_VALUE;
            } else {
                c01181 = new C01181(continuation);
            }
        } else {
            c01181 = new C01181(continuation);
        }
        Object obj = c01181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01181.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c01181.L$0 = this;
            c01181.label = 1;
            if (getContent(c01181) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (ContentCardUIProvider) c01181.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return this.aepUiFlow;
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.contentprovider.AepUIContentProvider
    public Object refreshContent(Continuation<? super Unit> continuation) {
        Object content = getContent(continuation);
        return content == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? content : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.adobe.marketing.mobile.aepcomposeui.contentprovider.AepUIContentProvider
    public Object getContent(Continuation<? super Flow<? extends Result<? extends List<? extends AepUITemplate>>>> continuation) {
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Function1<Result<? extends List<? extends AepUITemplate>>, Unit> function1 = new Function1<Result<? extends List<? extends AepUITemplate>>, Unit>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardUIProvider.getContent.2
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m384invoke(((Result) obj2).unbox-impl());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m384invoke(Object obj2) {
                    ContentCardUIProvider contentCardUIProvider = ContentCardUIProvider.this;
                    if (Result.isSuccess-impl(obj2)) {
                        contentCardUIProvider._contentFlow.setValue(Result.box-impl(Result.constructor-impl((List) obj2)));
                    }
                    ContentCardUIProvider contentCardUIProvider2 = ContentCardUIProvider.this;
                    Throwable th = Result.exceptionOrNull-impl(obj2);
                    if (th != null) {
                        Log.error(MessagingConstants.LOG_TAG, ContentCardUIProvider.SELF_TAG, "Failed to get content: " + th.getMessage(), new Object[0]);
                        contentCardUIProvider2._contentFlow.setValue(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(th))));
                    }
                }
            };
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            if (getAepUITemplateList(function1, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (ContentCardUIProvider) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return this.contentFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getAepUITemplateList(final Function1<? super Result<? extends List<? extends AepUITemplate>>, Unit> function1, Continuation<? super Unit> continuation) {
        final List listMutableListOf = CollectionsKt.mutableListOf(new Surface[]{this.surface});
        Messaging.getPropositionsForSurfaces(listMutableListOf, new AdobeCallbackWithError<Map<Surface, ? extends List<? extends Proposition>>>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardUIProvider.getAepUITemplateList.2
            @Override // com.adobe.marketing.mobile.AdobeCallback
            public void call(Map<Surface, ? extends List<? extends Proposition>> resultMap) {
                Collection collectionEmptyList;
                AepUITemplate aepUITemplateBuildTemplate$messaging_phoneRelease;
                if (resultMap == null) {
                    Function1<Result<? extends List<? extends AepUITemplate>>, Unit> function2 = function1;
                    Result.Companion companion = Result.Companion;
                    function2.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new Throwable("resultMap null for surfaces " + CollectionsKt.joinToString$default(listMutableListOf, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null))))));
                    return;
                }
                Log.debug(MessagingConstants.LOG_TAG, ContentCardUIProvider.SELF_TAG, "getPropositionsForSurfaces callback contained Null Map", new Object[0]);
                ArrayList arrayList = new ArrayList();
                List<? extends Proposition> list = resultMap.get(this.getSurface());
                if (list == null) {
                    collectionEmptyList = CollectionsKt.emptyList();
                } else {
                    collectionEmptyList = new ArrayList();
                    for (Proposition proposition : list) {
                        try {
                            aepUITemplateBuildTemplate$messaging_phoneRelease = ContentCardSchemaDataUtils.INSTANCE.buildTemplate$messaging_phoneRelease(proposition);
                        } catch (IllegalArgumentException e) {
                            Log.error(MessagingConstants.LOG_TAG, ContentCardUIProvider.SELF_TAG, "Failed to build template: proposition ID : " + proposition.getUniqueId() + ' ' + e.getMessage(), new Object[0]);
                            String uniqueId = proposition.getUniqueId();
                            Intrinsics.checkNotNullExpressionValue(uniqueId, "proposition.uniqueId");
                            arrayList.add(uniqueId);
                            aepUITemplateBuildTemplate$messaging_phoneRelease = null;
                        }
                        if (aepUITemplateBuildTemplate$messaging_phoneRelease != null) {
                            collectionEmptyList.add(aepUITemplateBuildTemplate$messaging_phoneRelease);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    Function1<Result<? extends List<? extends AepUITemplate>>, Unit> function3 = function1;
                    Result.Companion companion2 = Result.Companion;
                    function3.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new Throwable("Failed to build template for propositions " + CollectionsKt.joinToString$default(arrayList, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null))))));
                }
                function1.invoke(Result.box-impl(Result.constructor-impl(collectionEmptyList)));
            }

            @Override // com.adobe.marketing.mobile.AdobeCallbackWithError
            public void fail(AdobeError error) {
                Function1<Result<? extends List<? extends AepUITemplate>>, Unit> function2 = function1;
                Result.Companion companion = Result.Companion;
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to retrieve propositions for surface ");
                sb.append(CollectionsKt.joinToString$default(listMutableListOf, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                sb.append(" Adobe Error : ");
                sb.append(error != null ? error.toString() : null);
                function2.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new Throwable(sb.toString())))));
            }
        });
        return Unit.INSTANCE;
    }
}
