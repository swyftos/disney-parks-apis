package com.disney.wdpro.async_messaging.salesforce.repository;

import android.content.Context;
import androidx.lifecycle.x;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 02\u00020\u0001:\u0001$B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001c\u001a\u00020\n2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n0\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010\u0016J$\u0010'\u001a\u00020\n2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\n0\u001aH\u0096@¢\u0006\u0004\b'\u0010\u001dJ\u001d\u0010*\u001a\u00020\n2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0(H\u0017¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010.\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/disney/wdpro/async_messaging/salesforce/repository/i;", "Lcom/disney/wdpro/async_messaging/salesforce/repository/l;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/async_messaging/salesforce/m;", "salesForce", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/async_messaging/salesforce/m;)V", "", "token", "", "f", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "clearStorage", "e", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/x;", "asyncScope", "c", "(Landroidx/lifecycle/x;)V", "g", "()V", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "onUnreadCount", "j", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/a;", "hiddenPreChat", "h", "(Lcom/disney/wdpro/async_messaging/salesforce/android/smi/messaging/features/core/a;)V", "getConversationId", "()Ljava/lang/String;", "a", "Lcom/disney/wdpro/async_messaging/salesforce/repository/q;", "onSurvey", "d", "Lkotlin/Function0;", "onExit", "i", "(Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "Landroid/content/Context;", "Lcom/disney/wdpro/async_messaging/salesforce/m;", "isInitialized", "()Z", "Companion", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSalesForceClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SalesForceClient.kt\ncom/disney/wdpro/async_messaging/salesforce/repository/DefaultSalesForceClient\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,216:1\n1282#2,6:217\n*S KotlinDebug\n*F\n+ 1 SalesForceClient.kt\ncom/disney/wdpro/async_messaging/salesforce/repository/DefaultSalesForceClient\n*L\n210#1:217,6\n*E\n"})
public final class i implements l {
    private static final long SAMPLE_INTERVAL = 1000;

    @NotNull
    private static final String SURVEY_MATCH = "/survey/";

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.async_messaging.salesforce.m salesForce;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bR2\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\f0\t8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/disney/wdpro/async_messaging/salesforce/repository/i$b", "Lui0/l;", "Lui0/a;", "entry", "Lkotlin/Function0;", "", UXProxyConstants.FlowControl.CONTENT_KEY, "d", "(Lui0/a;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", PassesResourceConstants.AffiliationConstants.NAME, "Lpl/a;", "entryRenderMode", "Lkotlin/jvm/functions/Function1;", "getEntryRenderMode", "()Lkotlin/jvm/functions/Function1;", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class b implements ui0.l {
        private final Function1<ui0.a, pl.a> entryRenderMode = new Function1() { // from class: com.disney.wdpro.async_messaging.salesforce.repository.j
            public final Object invoke(Object obj) {
                return i.b.f((ui0.a) obj);
            }
        };

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[pl.a.values().length];
                try {
                    iArr[pl.a.None.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[pl.a.Existing.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final pl.a f(ui0.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "entry");
            if ((aVar instanceof ui0.a.a) && (((ui0.a.a) aVar).getPayload() instanceof EntryPayload.MessagePayload)) {
                ConversationEntry conversationEntry = (ConversationEntry) aVar;
                if (!(zi0.g.f(conversationEntry) instanceof StaticContentFormat.WebViewFormat)) {
                    return pl.a.Existing;
                }
                StaticContentFormat.WebViewFormat webViewFormatF = zi0.g.f(conversationEntry);
                Intrinsics.checkNotNull(webViewFormatF, "null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat.WebViewFormat");
                return StringsKt.contains$default(webViewFormatF.getUrl(), i.SURVEY_MATCH, false, 2, (Object) null) ? pl.a.None : pl.a.Existing;
            }
            return pl.a.Existing;
        }

        public /* bridge */ void a(Function2<? super n1.m, ? super Integer, Unit> function2, n1.m mVar, int i) {
            ui0.l.b.b(this, function2, mVar, i);
        }

        public /* bridge */ void b(String str, Function2<? super n1.m, ? super Integer, Unit> function2, n1.m mVar, int i) {
            ui0.l.b.d(this, str, function2, mVar, i);
        }

        public /* bridge */ void c(Function2<? super n1.m, ? super Integer, Unit> function2, n1.m mVar, int i) {
            ui0.l.b.c(this, function2, mVar, i);
        }

        public void d(ui0.a aVar, Function2<? super n1.m, ? super Integer, Unit> function2, n1.m mVar, int i) {
            Intrinsics.checkNotNullParameter(aVar, "entry");
            Intrinsics.checkNotNullParameter(function2, UXProxyConstants.FlowControl.CONTENT_KEY);
            mVar.s(-1726580953);
            if (w.P()) {
                w.Y(-1726580953, i, -1, "com.disney.wdpro.async_messaging.salesforce.repository.DefaultSalesForceClient.hideSurveyMessage.<no name provided>.ChatFeedEntry (SalesForceClient.kt:149)");
            }
            int i2 = a.$EnumSwitchMapping$0[((pl.a) this.entryRenderMode.invoke(aVar)).ordinal()];
            if (i2 == 1) {
                mVar.s(-1386914229);
                mVar.q();
            } else if (i2 != 2) {
                mVar.s(-44577927);
                mVar.q();
            } else {
                mVar.s(-1386912528);
                function2.invoke(mVar, Integer.valueOf((i >> 3) & 14));
                mVar.q();
            }
            if (w.P()) {
                w.X();
            }
            mVar.q();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.repository.DefaultSalesForceClient", f = "SalesForceClient.kt", i = {0, 1}, l = {110, 111}, m = "initialize", n = {"token", "token"}, s = {"L$0", "L$0"}, v = 1)
    static final class c extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return i.this.f(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    static final class d<T> implements zm0.j {
        final /* synthetic */ Function1<SurveyInterceptEvent, Unit> $onSurvey;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function1<? super SurveyInterceptEvent, Unit> function1) {
            this.$onSurvey = function1;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(bh0.a.b bVar, Continuation<? super Unit> continuation) {
            if (bVar instanceof bh0.a.b.a) {
                ConversationEntry conversationEntryB = ((bh0.a.b.a) bVar).b();
                if (conversationEntryB.getPayload() instanceof EntryPayload.MessagePayload) {
                    EntryPayload.MessagePayload payload = conversationEntryB.getPayload();
                    Intrinsics.checkNotNull(payload, "null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload.MessagePayload");
                    Message abstractMessage = payload.getAbstractMessage();
                    if (abstractMessage.getMessageType() == Message.ConversationEntryMessageType.StaticContentMessage) {
                        StaticContentFormat.WebViewFormat content = abstractMessage.getContent();
                        Intrinsics.checkNotNull(content, "null cannot be cast to non-null type com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat");
                        StaticContentFormat.WebViewFormat webViewFormat = (StaticContentFormat) content;
                        if (webViewFormat.getFormatType() == StaticContentFormat.StaticContentFormatType.WebView) {
                            StaticContentFormat.WebViewFormat webViewFormat2 = webViewFormat instanceof StaticContentFormat.WebViewFormat ? webViewFormat : null;
                            if (webViewFormat2 != null) {
                                Function1<SurveyInterceptEvent, Unit> function1 = this.$onSurvey;
                                webViewFormat2.getUrl();
                                conversationEntryB.getIdentifier();
                                if (StringsKt.contains$default(webViewFormat2.getUrl(), i.SURVEY_MATCH, false, 2, (Object) null)) {
                                    function1.invoke(new SurveyInterceptEvent(conversationEntryB.getIdentifier().toString(), webViewFormat2.getUrl()));
                                }
                            }
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", UXProxyConstants.Telemetry.RESULT_KEY, "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.wdpro.async_messaging.salesforce.repository.DefaultSalesForceClient$observeConversation$2", f = "SalesForceClient.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<Result<? extends Conversation>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Integer, Unit> $onUnreadCount;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super Integer, Unit> function1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$onUnreadCount = function1;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Result<? extends Conversation> result, Continuation<? super Unit> continuation) {
            return create(result, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.$onUnreadCount, continuation);
            eVar.L$0 = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            Result.Success success = (Result) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$onUnreadCount.invoke(Boxing.boxInt(success instanceof Result.Success ? ((Conversation) success.getData()).getUnreadMessageCount() : 0));
            return Unit.INSTANCE;
        }
    }

    @Inject
    public i(@NotNull Context context, @NotNull com.disney.wdpro.async_messaging.salesforce.m mVar) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(mVar, "salesForce");
        this.context = context;
        this.salesForce = mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(i iVar, Function0 function0, int i, n1.m mVar, int i2) {
        iVar.i(function0, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.l
    public void a() {
        this.salesForce.k().c(new b());
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.l
    @Nullable
    public Object b(@NotNull Continuation<? super Integer> continuation) {
        return this.salesForce.u(continuation);
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.l
    public void c(@NotNull x asyncScope) {
        Intrinsics.checkNotNullParameter(asyncScope, "asyncScope");
        this.salesForce.j().j(asyncScope);
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.l
    @Nullable
    public Object d(@NotNull Function1<? super SurveyInterceptEvent, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = this.salesForce.d().o().collect(new d(function1), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.l
    @Nullable
    public Object e(boolean z, @NotNull Continuation<? super Unit> continuation) {
        Object objQ = this.salesForce.q(z, continuation);
        return objQ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQ : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0064, code lost:
    
        if (r6.l(r0) == r1) goto L21;
     */
    @Override // com.disney.wdpro.async_messaging.salesforce.repository.l
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.label = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ah0.f.a aVar = ah0.f.a;
            Context context = this.context;
            cVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
            cVar.label = 1;
            if (aVar.d(context, str, cVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str = (String) cVar.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        com.disney.wdpro.async_messaging.salesforce.m mVar = this.salesForce;
        cVar.L$0 = SpillingKt.nullOutSpilledVariable(str);
        cVar.label = 2;
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.l
    public void g() {
        this.salesForce.j().stop();
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.l
    @NotNull
    public String getConversationId() {
        String string = this.salesForce.i().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.l
    public void h(@NotNull com.disney.wdpro.async_messaging.salesforce.android.smi.messaging.features.core.a hiddenPreChat) {
        Intrinsics.checkNotNullParameter(hiddenPreChat, "hiddenPreChat");
        this.salesForce.p(hiddenPreChat);
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.l
    public void i(@NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(function0, "onExit");
        n1.m mVarA = mVar.A(1168215341);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(this) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (w.P()) {
                w.Y(1168215341, i2, -1, "com.disney.wdpro.async_messaging.salesforce.repository.DefaultSalesForceClient.SalesForceUi (SalesForceClient.kt:208)");
            }
            com.salesforce.android.smi.ui.a aVarK = this.salesForce.k();
            boolean z = (i2 & 14) == 4;
            Object objN = mVarA.N();
            if (z || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.async_messaging.salesforce.repository.g
                    public final Object invoke() {
                        return i.m(function0);
                    }
                };
                mVarA.G(objN);
            }
            aVarK.b((Function0) objN, mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.async_messaging.salesforce.repository.h
                public final Object invoke(Object obj, Object obj2) {
                    return i.n(this.a, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.l
    public boolean isInitialized() {
        return this.salesForce.getIsSdkInitialized();
    }

    @Override // com.disney.wdpro.async_messaging.salesforce.repository.l
    @Nullable
    public Object j(@NotNull Function1<? super Integer, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Object objL = zm0.k.l(zm0.k.a0(this.salesForce.d().a(), 1000L), new e(function1, null), continuation);
        return objL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objL : Unit.INSTANCE;
    }
}
