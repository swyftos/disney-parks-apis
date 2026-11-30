package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.AdobeCallbackWithError;
import com.adobe.marketing.mobile.AdobeError;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.InboxEvent;
import com.adobe.marketing.mobile.aepcomposeui.UIEvent;
import com.adobe.marketing.mobile.aepcomposeui.contentprovider.AepInboxContentProvider;
import com.adobe.marketing.mobile.aepcomposeui.observers.AepInboxEventObserver;
import com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.AepUITemplate;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.InboxTemplate;
import com.adobe.marketing.mobile.services.Log;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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

/* JADX INFO: compiled from: MessagingInboxProvider.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 !2\u00020\u0001:\u0002!\"B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0082@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u0016H\u0016J4\u0010\u0017\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00180\u0011H\u0082@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u0011\u0010\u001c\u001a\u00020\u001dH\u0096@ø\u0001\u0002¢\u0006\u0002\u0010\u0014J\u001e\u0010\u001e\u001a\u00020\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002ø\u0001\u0002¢\u0006\u0002\u0010 R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006#"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/MessagingInboxProvider;", "Lcom/adobe/marketing/mobile/aepcomposeui/contentprovider/AepInboxContentProvider;", "surface", "Lcom/adobe/marketing/mobile/messaging/Surface;", "(Lcom/adobe/marketing/mobile/messaging/Surface;)V", "_inboxStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState;", "inboxEventObserver", "Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepInboxEventObserver;", "getInboxEventObserver$messaging_phoneRelease", "()Lcom/adobe/marketing/mobile/aepcomposeui/observers/AepInboxEventObserver;", "inboxStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getSurface", "()Lcom/adobe/marketing/mobile/messaging/Surface;", "fetchInbox", "Lkotlin/Result;", "Lcom/adobe/marketing/mobile/messaging/MessagingInboxProvider$InboxProposition;", "fetchInbox-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInboxUI", "Lkotlinx/coroutines/flow/Flow;", "getPropositionsForSurface", "", "", "Lcom/adobe/marketing/mobile/messaging/Proposition;", "getPropositionsForSurface-IoAF18A", "refresh", "", "toInboxUIState", "result", "(Ljava/lang/Object;)Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState;", "Companion", "InboxProposition", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class MessagingInboxProvider implements AepInboxContentProvider {
    private static final String SELF_TAG = "MessagingInboxProvider";
    private final MutableStateFlow<InboxUIState> _inboxStateFlow;
    private final AepInboxEventObserver inboxEventObserver;
    private final StateFlow<InboxUIState> inboxStateFlow;
    private final Surface surface;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.MessagingInboxProvider$refresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MessagingInboxProvider.kt */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.adobe.marketing.mobile.messaging.MessagingInboxProvider", f = "MessagingInboxProvider.kt", i = {0, 0, 0}, l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_MOVED_REGION}, m = "refresh", n = {"this", "$this$update$iv", "prevValue$iv"}, s = {"L$0", "L$1", "L$2"})
    static final class C00571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00571(Continuation<? super C00571> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MessagingInboxProvider.this.refresh((Continuation) this);
        }
    }

    public MessagingInboxProvider(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.surface = surface;
        MutableStateFlow<InboxUIState> MutableStateFlow = StateFlowKt.MutableStateFlow(InboxUIState.Loading.INSTANCE);
        this._inboxStateFlow = MutableStateFlow;
        this.inboxStateFlow = FlowKt.asStateFlow(MutableStateFlow);
        this.inboxEventObserver = new AepInboxEventObserver() { // from class: com.adobe.marketing.mobile.messaging.MessagingInboxProvider$inboxEventObserver$1
            @Override // com.adobe.marketing.mobile.aepcomposeui.observers.AepInboxEventObserver
            public void onInboxEvent(InboxEvent event) {
                Object value;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof InboxEvent.Display) {
                    MutableStateFlow mutableStateFlow = this.this$0._inboxStateFlow;
                    do {
                        value = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value, InboxUIState.Success.copy$default(((InboxEvent.Display) event).getInboxUIState(), null, null, true, 3, null)));
                }
            }

            @Override // com.adobe.marketing.mobile.aepcomposeui.observers.AepUIEventObserver
            public void onEvent(UIEvent<?, ?> event) {
                Object value;
                InboxUIState.Success success;
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof UIEvent.Dismiss) {
                    InboxUIState inboxUIState = (InboxUIState) this.this$0._inboxStateFlow.getValue();
                    if (inboxUIState instanceof InboxUIState.Success) {
                        String id = event.getAepUi().getTemplate().getId();
                        MutableStateFlow mutableStateFlow = this.this$0._inboxStateFlow;
                        do {
                            value = mutableStateFlow.getValue();
                            success = (InboxUIState.Success) inboxUIState;
                            List<AepUI<?, ?>> items = success.getItems();
                            arrayList = new ArrayList();
                            for (Object obj : items) {
                                if (!Intrinsics.areEqual(((AepUI) obj).getTemplate().getId(), id)) {
                                    arrayList.add(obj);
                                }
                            }
                        } while (!mutableStateFlow.compareAndSet(value, InboxUIState.Success.copy$default(success, null, arrayList, false, 5, null)));
                    }
                }
            }
        };
    }

    public final Surface getSurface() {
        return this.surface;
    }

    /* JADX INFO: compiled from: MessagingInboxProvider.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/MessagingInboxProvider$InboxProposition;", "", "inbox", "Lcom/adobe/marketing/mobile/messaging/Proposition;", "contentCards", "", "(Lcom/adobe/marketing/mobile/messaging/Proposition;Ljava/util/List;)V", "getContentCards", "()Ljava/util/List;", "getInbox", "()Lcom/adobe/marketing/mobile/messaging/Proposition;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class InboxProposition {
        public static final int $stable = 8;
        private final List<Proposition> contentCards;
        private final Proposition inbox;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InboxProposition copy$default(InboxProposition inboxProposition, Proposition proposition, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                proposition = inboxProposition.inbox;
            }
            if ((i & 2) != 0) {
                list = inboxProposition.contentCards;
            }
            return inboxProposition.copy(proposition, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Proposition getInbox() {
            return this.inbox;
        }

        public final List<Proposition> component2() {
            return this.contentCards;
        }

        public final InboxProposition copy(Proposition inbox, List<? extends Proposition> contentCards) {
            Intrinsics.checkNotNullParameter(inbox, "inbox");
            Intrinsics.checkNotNullParameter(contentCards, "contentCards");
            return new InboxProposition(inbox, contentCards);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InboxProposition)) {
                return false;
            }
            InboxProposition inboxProposition = (InboxProposition) other;
            return Intrinsics.areEqual(this.inbox, inboxProposition.inbox) && Intrinsics.areEqual(this.contentCards, inboxProposition.contentCards);
        }

        public int hashCode() {
            return (this.inbox.hashCode() * 31) + this.contentCards.hashCode();
        }

        public String toString() {
            return "InboxProposition(inbox=" + this.inbox + ", contentCards=" + this.contentCards + ')';
        }

        /* JADX WARN: Multi-variable type inference failed */
        public InboxProposition(Proposition proposition, List<? extends Proposition> list) {
            Intrinsics.checkNotNullParameter(proposition, "inbox");
            Intrinsics.checkNotNullParameter(list, "contentCards");
            this.inbox = proposition;
            this.contentCards = list;
        }

        public final Proposition getInbox() {
            return this.inbox;
        }

        public final List<Proposition> getContentCards() {
            return this.contentCards;
        }
    }

    private final InboxUIState toInboxUIState(Object result) {
        AepUI<?, ?> aepUI$messaging_phoneRelease;
        InboxProposition inboxProposition = (InboxProposition) (Result.isFailure-impl(result) ? null : result);
        if (inboxProposition != null) {
            InboxTemplate inboxTemplateCreateInboxTemplate$messaging_phoneRelease = ContentCardSchemaDataUtils.INSTANCE.createInboxTemplate$messaging_phoneRelease(inboxProposition.getInbox());
            if (inboxTemplateCreateInboxTemplate$messaging_phoneRelease == null) {
                return new InboxUIState.Error(new Throwable("Failed to create inbox template, invalid inbox proposition content"));
            }
            List<Proposition> contentCards = inboxProposition.getContentCards();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = contentCards.iterator();
            while (it.hasNext()) {
                AepUITemplate aepUITemplateBuildTemplate$messaging_phoneRelease = ContentCardSchemaDataUtils.INSTANCE.buildTemplate$messaging_phoneRelease((Proposition) it.next());
                if (aepUITemplateBuildTemplate$messaging_phoneRelease != null) {
                    aepUI$messaging_phoneRelease = ContentCardSchemaDataUtils.INSTANCE.getAepUI$messaging_phoneRelease(aepUITemplateBuildTemplate$messaging_phoneRelease, inboxTemplateCreateInboxTemplate$messaging_phoneRelease.isUnreadEnabled() ? ContentCardSchemaDataUtils.INSTANCE.getReadStatus$messaging_phoneRelease(aepUITemplateBuildTemplate$messaging_phoneRelease.getId()) : null);
                } else {
                    aepUI$messaging_phoneRelease = null;
                }
                if (aepUI$messaging_phoneRelease != null) {
                    arrayList.add(aepUI$messaging_phoneRelease);
                }
            }
            ArrayList arrayList2 = arrayList;
            List<PropositionItem> items = inboxProposition.getInbox().getItems();
            Intrinsics.checkNotNullExpressionValue(items, "inboxProposition.inbox.items");
            PropositionItem propositionItem = (PropositionItem) CollectionsKt.getOrNull(items, 0);
            if (propositionItem != null) {
                ContentCardMapper.INSTANCE.getInstance().storeInboxPropositionItem(inboxTemplateCreateInboxTemplate$messaging_phoneRelease.getId(), propositionItem);
            }
            return new InboxUIState.Success(inboxTemplateCreateInboxTemplate$messaging_phoneRelease, arrayList2, false);
        }
        Throwable th = Result.exceptionOrNull-impl(result);
        if (th == null) {
            th = new Throwable("Failed to create inbox, unknown error");
        }
        return new InboxUIState.Error(th);
    }

    /* JADX INFO: renamed from: com.adobe.marketing.mobile.messaging.MessagingInboxProvider$getInboxUI$1, reason: invalid class name */
    /* JADX INFO: compiled from: MessagingInboxProvider.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState;"}, k = 3, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.adobe.marketing.mobile.messaging.MessagingInboxProvider$getInboxUI$1", f = "MessagingInboxProvider.kt", i = {0, 1}, l = {92, 93, 94}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super InboxUIState>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = MessagingInboxProvider.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(FlowCollector<? super InboxUIState> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r1, r6.this$0.inboxStateFlow, (kotlin.coroutines.Continuation) r6) == r0) goto L21;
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
                FlowCollector flowCollector2 = (FlowCollector) this.L$0;
                this.L$0 = flowCollector2;
                this.label = 1;
                if (flowCollector2.emit(InboxUIState.Loading.INSTANCE, (Continuation) this) != coroutine_suspended) {
                    flowCollector = flowCollector2;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            this.L$0 = flowCollector;
            this.label = 2;
            if (MessagingInboxProvider.this.refresh((Continuation) this) != coroutine_suspended) {
                this.L$0 = null;
                this.label = 3;
            }
            return coroutine_suspended;
        }
    }

    @Override // com.adobe.marketing.mobile.aepcomposeui.contentprovider.AepInboxContentProvider
    public Flow<InboxUIState> getInboxUI() {
        return FlowKt.flow(new AnonymousClass1(null));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0076 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0077  */
    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:26:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0077 -> B:22:0x0078). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.adobe.marketing.mobile.aepcomposeui.contentprovider.AepInboxContentProvider
    public java.lang.Object refresh(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.adobe.marketing.mobile.messaging.MessagingInboxProvider.C00571
            if (r0 == 0) goto L14
            r0 = r7
            com.adobe.marketing.mobile.messaging.MessagingInboxProvider$refresh$1 r0 = (com.adobe.marketing.mobile.messaging.MessagingInboxProvider.C00571) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.adobe.marketing.mobile.messaging.MessagingInboxProvider$refresh$1 r0 = new com.adobe.marketing.mobile.messaging.MessagingInboxProvider$refresh$1
            r0.<init>(r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L46
            if (r2 != r3) goto L3e
            java.lang.Object r6 = r0.L$3
            com.adobe.marketing.mobile.messaging.MessagingInboxProvider r6 = (com.adobe.marketing.mobile.messaging.MessagingInboxProvider) r6
            java.lang.Object r2 = r0.L$2
            java.lang.Object r4 = r0.L$1
            kotlinx.coroutines.flow.MutableStateFlow r4 = (kotlinx.coroutines.flow.MutableStateFlow) r4
            java.lang.Object r5 = r0.L$0
            com.adobe.marketing.mobile.messaging.MessagingInboxProvider r5 = (com.adobe.marketing.mobile.messaging.MessagingInboxProvider) r5
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.Result r7 = (kotlin.Result) r7
            java.lang.Object r7 = r7.unbox-impl()
            goto L78
        L3e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L46:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.MutableStateFlow<com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState> r7 = r6._inboxStateFlow
        L4b:
            java.lang.Object r2 = r7.getValue()
            r4 = r2
            com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState r4 = (com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState) r4
            com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState$Loading r4 = com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState.Loading.INSTANCE
            com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState r4 = (com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState) r4
            boolean r2 = r7.compareAndSet(r2, r4)
            if (r2 == 0) goto L4b
            kotlinx.coroutines.flow.MutableStateFlow<com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState> r7 = r6._inboxStateFlow
            r4 = r7
        L5f:
            java.lang.Object r2 = r4.getValue()
            r7 = r2
            com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState r7 = (com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState) r7
            r0.L$0 = r6
            r0.L$1 = r4
            r0.L$2 = r2
            r0.L$3 = r6
            r0.label = r3
            java.lang.Object r7 = r6.m145fetchInboxIoAF18A(r0)
            if (r7 != r1) goto L77
            return r1
        L77:
            r5 = r6
        L78:
            com.adobe.marketing.mobile.aepcomposeui.state.InboxUIState r6 = r6.toInboxUIState(r7)
            boolean r6 = r4.compareAndSet(r2, r6)
            if (r6 == 0) goto L85
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L85:
            r6 = r5
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.MessagingInboxProvider.refresh(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: fetchInbox-IoAF18A, reason: not valid java name */
    public final Object m145fetchInboxIoAF18A(Continuation<? super Result<InboxProposition>> continuation) {
        MessagingInboxProvider$fetchInbox$1 messagingInboxProvider$fetchInbox$1;
        Object objM146getPropositionsForSurfaceIoAF18A;
        ArrayList arrayListEmptyList;
        if (continuation instanceof MessagingInboxProvider$fetchInbox$1) {
            messagingInboxProvider$fetchInbox$1 = (MessagingInboxProvider$fetchInbox$1) continuation;
            if ((messagingInboxProvider$fetchInbox$1.label & Integer.MIN_VALUE) != 0) {
                messagingInboxProvider$fetchInbox$1.label -= Integer.MIN_VALUE;
            } else {
                messagingInboxProvider$fetchInbox$1 = new MessagingInboxProvider$fetchInbox$1(this, continuation);
            }
        } else {
            messagingInboxProvider$fetchInbox$1 = new MessagingInboxProvider$fetchInbox$1(this, continuation);
        }
        Object obj = messagingInboxProvider$fetchInbox$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = messagingInboxProvider$fetchInbox$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            messagingInboxProvider$fetchInbox$1.L$0 = this;
            messagingInboxProvider$fetchInbox$1.label = 1;
            objM146getPropositionsForSurfaceIoAF18A = m146getPropositionsForSurfaceIoAF18A(messagingInboxProvider$fetchInbox$1);
            if (objM146getPropositionsForSurfaceIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (MessagingInboxProvider) messagingInboxProvider$fetchInbox$1.L$0;
            ResultKt.throwOnFailure(obj);
            objM146getPropositionsForSurfaceIoAF18A = ((Result) obj).unbox-impl();
        }
        if (Result.isFailure-impl(objM146getPropositionsForSurfaceIoAF18A)) {
            Result.Companion companion = Result.Companion;
            Throwable th = Result.exceptionOrNull-impl(objM146getPropositionsForSurfaceIoAF18A);
            if (th == null) {
                th = new Throwable("Failed to fetch propositions for surface: " + this.surface.getUri());
            }
            return Result.constructor-impl(ResultKt.createFailure(th));
        }
        ArrayList arrayList = null;
        if (Result.isFailure-impl(objM146getPropositionsForSurfaceIoAF18A)) {
            objM146getPropositionsForSurfaceIoAF18A = null;
        }
        Map mapEmptyMap = (Map) objM146getPropositionsForSurfaceIoAF18A;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        List list = (List) mapEmptyMap.get(this.surface);
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                Proposition proposition = (Proposition) obj2;
                List<PropositionItem> items = proposition.getItems();
                Intrinsics.checkNotNullExpressionValue(items, "it.items");
                if (!items.isEmpty() && proposition.getItems().get(0).getSchema() == SchemaType.INBOX) {
                    arrayList2.add(obj2);
                }
            }
            arrayList = arrayList2;
        }
        ArrayList arrayList3 = arrayList;
        if (arrayList3 == null || arrayList3.isEmpty()) {
            Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "No inbox proposition found for surface: " + this.surface.getUri(), new Object[0]);
            Result.Companion companion2 = Result.Companion;
            return Result.constructor-impl(ResultKt.createFailure(new Throwable("No inbox proposition found for surface: " + this.surface.getUri())));
        }
        Proposition proposition2 = (Proposition) CollectionsKt.first(arrayList);
        List list2 = (List) mapEmptyMap.get(this.surface);
        if (list2 == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : list2) {
                Proposition proposition3 = (Proposition) obj3;
                List<PropositionItem> items2 = proposition3.getItems();
                Intrinsics.checkNotNullExpressionValue(items2, "it.items");
                if (!items2.isEmpty() && proposition3.getItems().get(0).getSchema() == SchemaType.CONTENT_CARD) {
                    arrayList4.add(obj3);
                }
            }
            arrayListEmptyList = arrayList4;
        }
        Result.Companion companion3 = Result.Companion;
        return Result.constructor-impl(new InboxProposition(proposition2, arrayListEmptyList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: getPropositionsForSurface-IoAF18A, reason: not valid java name */
    public final Object m146getPropositionsForSurfaceIoAF18A(Continuation<? super Result<? extends Map<Surface, ? extends List<? extends Proposition>>>> continuation) {
        MessagingInboxProvider$getPropositionsForSurface$1 messagingInboxProvider$getPropositionsForSurface$1;
        if (continuation instanceof MessagingInboxProvider$getPropositionsForSurface$1) {
            messagingInboxProvider$getPropositionsForSurface$1 = (MessagingInboxProvider$getPropositionsForSurface$1) continuation;
            if ((messagingInboxProvider$getPropositionsForSurface$1.label & Integer.MIN_VALUE) != 0) {
                messagingInboxProvider$getPropositionsForSurface$1.label -= Integer.MIN_VALUE;
            } else {
                messagingInboxProvider$getPropositionsForSurface$1 = new MessagingInboxProvider$getPropositionsForSurface$1(this, continuation);
            }
        } else {
            messagingInboxProvider$getPropositionsForSurface$1 = new MessagingInboxProvider$getPropositionsForSurface$1(this, continuation);
        }
        Object result = messagingInboxProvider$getPropositionsForSurface$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = messagingInboxProvider$getPropositionsForSurface$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(result);
            messagingInboxProvider$getPropositionsForSurface$1.L$0 = this;
            messagingInboxProvider$getPropositionsForSurface$1.label = 1;
            Continuation continuation2 = (Continuation) messagingInboxProvider$getPropositionsForSurface$1;
            CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation2), 1);
            cancellableContinuationImpl.initCancellability();
            final CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
            Messaging.getPropositionsForSurfaces(CollectionsKt.listOf(getSurface()), new AdobeCallbackWithError<Map<Surface, ? extends List<? extends Proposition>>>() { // from class: com.adobe.marketing.mobile.messaging.MessagingInboxProvider$getPropositionsForSurface$2$callback$1
                @Override // com.adobe.marketing.mobile.AdobeCallback
                public void call(Map<Surface, ? extends List<? extends Proposition>> resultMap) {
                    if (resultMap == null || resultMap.isEmpty()) {
                        Continuation continuation3 = cancellableContinuation;
                        Result.Companion companion = Result.Companion;
                        Result result2 = Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new Throwable("Received null propositions map for surface: " + this.getSurface().getUri()))));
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
                    StringBuilder sb = new StringBuilder("Failed to get propositions: ");
                    String errorName = error != null ? error.getErrorName() : null;
                    if (errorName == null) {
                        errorName = "Unknown error";
                    }
                    Result result2 = Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new Throwable(sb.append(errorName).toString()))));
                    Result.Companion companion2 = Result.Companion;
                    continuation3.resumeWith(Result.constructor-impl(result2));
                }
            });
            cancellableContinuation.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.adobe.marketing.mobile.messaging.MessagingInboxProvider$getPropositionsForSurface$2$1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Throwable th) {
                    Log.debug(MessagingConstants.LOG_TAG, "MessagingInboxProvider", "getPropositionsForSurface cancelled", new Object[0]);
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

    /* JADX INFO: renamed from: getInboxEventObserver$messaging_phoneRelease, reason: from getter */
    public final AepInboxEventObserver getInboxEventObserver() {
        return this.inboxEventObserver;
    }
}
