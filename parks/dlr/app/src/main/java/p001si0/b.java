package p001si0;

import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.remote.internal.dto.response.ConversationEntryEventResponse;
import com.squareup.moshi.h;
import java.net.URL;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.q0;
import ni0.FibonacciBackoff;
import ni0.a;
import oi0.c;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import okhttp3.sse.EventSources;
import org.jetbrains.annotations.NotNull;
import ri0.d;
import ym0.k;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 J2\u00020\u0001:\u0001OB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ9\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\"\b\u0002\u0010\u0013\u001a\u001c\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJY\u0010#\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001e\u001a\u00020\u000426\u0010\"\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00150\u001fH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b,\u0010-J3\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u001e\u0010\u0013\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0010¢\u0006\u0004\b.\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R8\u0010C\u001a&\u0012\f\u0012\n A*\u0004\u0018\u00010@0@ A*\u0012\u0012\f\u0012\n A*\u0004\u0018\u00010@0@\u0018\u00010?0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010BR8\u0010D\u001a&\u0012\f\u0012\n A*\u0004\u0018\u00010)0) A*\u0012\u0012\f\u0012\n A*\u0004\u0018\u00010)0)\u0018\u00010?0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010BR\u001c\u0010G\u001a\n A*\u0004\u0018\u00010E0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010FR \u0010N\u001a\u00020H8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010I\u0012\u0004\bL\u0010M\u001a\u0004\bJ\u0010K¨\u0006P"}, d2 = {"Lsi0/b;", "Lni0/a;", "Ljava/net/URL;", "baseUrl", "", "orgId", "Loi0/c;", "authorizationService", "", "retryCeiling", "<init>", "(Ljava/net/URL;Ljava/lang/String;Loi0/c;I)V", "lastEventId", "Lokhttp3/Request;", "n", "(Ljava/lang/String;)Lokhttp3/Request;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "readLastEvent", "Lzm0/i;", "Lli0/a;", "m", "(Lkotlin/jvm/functions/Function1;)Lzm0/i;", "", "throwable", "", "q", "(Ljava/lang/Throwable;)V", "id", "data", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "eventProcessor", "s", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lli0/a;", "message", "Lli0/a$c;", "l", "(Ljava/lang/String;)Lli0/a$c;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "o", "(Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload;", "r", "(Ljava/lang/String;Ljava/lang/String;)Lli0/a;", "t", "g", "Ljava/net/URL;", "h", "Ljava/lang/String;", "Lri0/d;", "i", "Lri0/d;", "retryInterceptor", "Lokhttp3/OkHttpClient;", "j", "Lokhttp3/OkHttpClient;", "httpClient", "Lokhttp3/sse/EventSource$Factory;", "k", "Lokhttp3/sse/EventSource$Factory;", "eventSourcesFactory", "Lcom/squareup/moshi/h;", "Lcom/salesforce/android/smi/remote/internal/dto/response/ConversationEntryEventResponse;", "kotlin.jvm.PlatformType", "Lcom/squareup/moshi/h;", "networkConversationEntryEventAdapter", "networkConversationEntryPayloadAdapter", "Ljava/util/logging/Logger;", "Ljava/util/logging/Logger;", "logger", "Lni0/c;", "Lni0/c;", "p", "()Lni0/c;", "getFibonacciBackoff$annotations", "()V", "fibonacciBackoff", "a", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Instrumented
public final class b extends a {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final URL baseUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final String orgId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final d retryInterceptor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final OkHttpClient httpClient;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final EventSource.Factory eventSourcesFactory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final h<ConversationEntryEventResponse> networkConversationEntryEventAdapter;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final h<EntryPayload> networkConversationEntryPayloadAdapter;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Logger logger;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    private final FibonacciBackoff fibonacciBackoff;

    /* JADX INFO: renamed from: si0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final /* synthetic */ class C0072b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConversationEntryType.values().length];
            try {
                iArr[ConversationEntryType.Message.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: si0.b$c, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lym0/v;", "Lli0/a;", "", "<anonymous>", "(Lym0/v;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.sse.ServerSentEventsService$createEventSource$1", f = "ServerSentEventsService.kt", i = {0}, l = {93, 165}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nServerSentEventsService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerSentEventsService.kt\ncom/salesforce/android/smi/remote/internal/api/sse/ServerSentEventsService$createEventSource$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n*L\n1#1,235:1\n1026#2,2:236\n*S KotlinDebug\n*F\n+ 1 ServerSentEventsService.kt\ncom/salesforce/android/smi/remote/internal/api/sse/ServerSentEventsService$createEventSource$1\n*L\n162#1:236,2\n*E\n"})
    static final class v extends SuspendLambda implements Function2<ym0.v<? super li0.a>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ Function1<Continuation<? super String>, Object> q;
        final /* synthetic */ b r;

        /* JADX INFO: renamed from: si0.b$c$a */
        @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"si0/b$c$a", "Lokhttp3/sse/EventSourceListener;", "Lokhttp3/sse/EventSource;", "eventSource", "Lokhttp3/Response;", "response", "", "onOpen", "(Lokhttp3/sse/EventSource;Lokhttp3/Response;)V", "", "id", EADetailsManagerImpl.TYPE, "data", "onEvent", "(Lokhttp3/sse/EventSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onClosed", "(Lokhttp3/sse/EventSource;)V", "", "t", "onFailure", "(Lokhttp3/sse/EventSource;Ljava/lang/Throwable;Lokhttp3/Response;)V", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nServerSentEventsService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerSentEventsService.kt\ncom/salesforce/android/smi/remote/internal/api/sse/ServerSentEventsService$createEventSource$1$eventSourceListener$1\n+ 2 Channel.kt\nkotlinx/coroutines/channels/ChannelKt\n*L\n1#1,235:1\n1026#2,2:236\n1026#2,2:238\n1026#2,2:240\n1026#2,2:242\n*S KotlinDebug\n*F\n+ 1 ServerSentEventsService.kt\ncom/salesforce/android/smi/remote/internal/api/sse/ServerSentEventsService$createEventSource$1$eventSourceListener$1\n*L\n104#1:236,2\n117#1:238,2\n138#1:240,2\n146#1:242,2\n*E\n"})
        public static final class a extends EventSourceListener {
            final /* synthetic */ b a;
            final /* synthetic */ String b;
            final /* synthetic */ ym0.v<li0.a> c;

            /* JADX INFO: renamed from: si0.b$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final /* synthetic */ class C0073a extends FunctionReferenceImpl implements Function2<String, String, li0.a> {
                C0073a(Object obj) {
                    super(2, obj, b.class, "processConversationEntryEvent", "processConversationEntryEvent(Ljava/lang/String;Ljava/lang/String;)Lcom/salesforce/android/smi/network/internal/api/sse/ServerSentEvent;", 0);
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final li0.a invoke(String str, String str2) {
                    Intrinsics.checkNotNullParameter(str, "p0");
                    Intrinsics.checkNotNullParameter(str2, "p1");
                    return ((b) ((CallableReference) this).receiver).r(str, str2);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(b bVar, String str, ym0.v<? super li0.a> vVar) {
                this.a = bVar;
                this.b = str;
                this.c = vVar;
            }

            public void onClosed(EventSource eventSource) {
                Intrinsics.checkNotNullParameter(eventSource, "eventSource");
                this.a.logger.log(Level.INFO, "Event source closed");
                Object objE = this.c.e(li0.a.AbstractC0059a.C0060a.a);
                b bVar = this.a;
                if (objE instanceof k.c) {
                    bVar.q(k.e(objE));
                }
                q0.e(this.c, "Server closed the connection", (Throwable) null, 2, (Object) null);
            }

            public void onEvent(EventSource eventSource, String id, String type, String data) {
                Intrinsics.checkNotNullParameter(eventSource, "eventSource");
                Intrinsics.checkNotNullParameter(data, "data");
                Logger logger = this.a.logger;
                Level level = Level.INFO;
                logger.log(level, "SSE Event Received: " + (type == null ? "Unknown" : type) + " | id: " + id);
                Logger logger2 = this.a.logger;
                StringBuilder sb = new StringBuilder();
                sb.append("SSE Event Data: ");
                sb.append(data);
                logger2.log(level, sb.toString());
                if (Intrinsics.areEqual(type, p001si0.a.Ping.getType())) {
                    Object objE = this.c.e(li0.a.AbstractC0059a.d.a);
                    b bVar = this.a;
                    if (objE instanceof k.c) {
                        bVar.q(k.e(objE));
                    }
                    k.b(objE);
                    return;
                }
                if (Intrinsics.areEqual(type, p001si0.a.ConversationMessage.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationMessageUpdated.getType()) || Intrinsics.areEqual(type, p001si0.a.ChoicesResponseMessage.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationParticipantChanged.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationTypingIndicator.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationTypingStartedIndicator.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationTypingStoppedIndicator.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationProgressIndicator.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationStreamingToken.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationDeliveryAcknowledgement.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationReadAcknowledgement.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationRoutingWorkResult.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationRoutingResult.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationCloseConversation.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationQueuePosition.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationSessionStatusChanged.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationSessionContext.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationUpdated.getType()) || Intrinsics.areEqual(type, p001si0.a.ConversationModalityConnection.getType())) {
                    Object objE2 = this.c.e(this.a.s(id, data, new C0073a(this.a)));
                    b bVar2 = this.a;
                    if (objE2 instanceof k.c) {
                        bVar2.q(k.e(objE2));
                    }
                    k.b(objE2);
                    return;
                }
                Logger logger3 = this.a.logger;
                Level level2 = Level.WARNING;
                if (type == null) {
                    type = "Unknown";
                }
                logger3.log(level2, "Unsupported event received " + type);
                Unit unit = Unit.INSTANCE;
            }

            public void onFailure(EventSource eventSource, Throwable t, Response response) {
                Object objValueOf;
                Intrinsics.checkNotNullParameter(eventSource, "eventSource");
                if (t == null || (objValueOf = t.getMessage()) == null) {
                    objValueOf = response != null ? Integer.valueOf(response.code()) : "Unknown";
                }
                String str = "Event source failure: " + objValueOf;
                this.a.logger.log(Level.WARNING, str);
                q0.c(this.c, str, t);
            }

            public void onOpen(EventSource eventSource, Response response) {
                Intrinsics.checkNotNullParameter(eventSource, "eventSource");
                Intrinsics.checkNotNullParameter(response, "response");
                this.a.logger.log(Level.INFO, "Event source opened with id: " + this.b);
                this.a.getFibonacciBackoff().c();
                Object objE = this.c.e(li0.a.AbstractC0059a.c.a);
                b bVar = this.a;
                if (objE instanceof k.c) {
                    bVar.q(k.e(objE));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(Function1<? super Continuation<? super String>, ? extends Object> function1, b bVar, Continuation<? super v> continuation) {
            super(2, continuation);
            this.q = function1;
            this.r = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(b bVar, EventSource eventSource) {
            bVar.logger.log(Level.INFO, "Cancelling event source");
            eventSource.cancel();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            v vVar = new v(this.q, this.r, continuation);
            vVar.p = obj;
            return vVar;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0065  */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
        
            if (r9 == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
        
            if (ym0.t.b(r1, r5, r8) == r0) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            ym0.v vVar;
            String str;
            Object objE;
            b bVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i == 1) {
                    vVar = (ym0.v) this.p;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            vVar = (ym0.v) this.p;
            Function1<Continuation<? super String>, Object> function1 = this.q;
            if (function1 != null) {
                this.p = vVar;
                this.o = 1;
                obj = function1.invoke(this);
            } else {
                str = null;
                Request requestN = this.r.n(str);
                a aVar = new a(this.r, str, vVar);
                this.r.logger.log(Level.INFO, "Event source connecting");
                objE = vVar.e(li0.a.AbstractC0059a.b.a);
                bVar = this.r;
                if (objE instanceof k.c) {
                    bVar.q(k.e(objE));
                }
                final EventSource eventSourceNewEventSource = this.r.eventSourcesFactory.newEventSource(requestN, aVar);
                final b bVar2 = this.r;
                Function0 function0 = new Function0() { // from class: si0.c
                    public final Object invoke() {
                        return b.v.c(bVar2, eventSourceNewEventSource);
                    }
                };
                this.p = null;
                this.o = 2;
            }
            return coroutine_suspended;
            str = (String) obj;
            Request requestN2 = this.r.n(str);
            a aVar2 = new a(this.r, str, vVar);
            this.r.logger.log(Level.INFO, "Event source connecting");
            objE = vVar.e(li0.a.AbstractC0059a.b.a);
            bVar = this.r;
            if (objE instanceof k.c) {
                bVar.q(k.e(objE));
            }
            final EventSource eventSourceNewEventSource2 = this.r.eventSourcesFactory.newEventSource(requestN2, aVar2);
            final b bVar3 = this.r;
            Function0 function2 = new Function0() { // from class: si0.c
                public final Object invoke() {
                    return b.v.c(bVar3, eventSourceNewEventSource2);
                }
            };
            this.p = null;
            this.o = 2;
        }

        public final Object invoke(ym0.v<? super li0.a> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: si0.b$d, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lzm0/j;", "Lli0/a;", "", "cause", "", "<unused var>", "", "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;J)Z"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.remote.internal.api.sse.ServerSentEventsService$startStream$1", f = "ServerSentEventsService.kt", i = {}, l = {63, 67}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function4<zm0.j<? super li0.a>, Throwable, Long, Continuation<? super Boolean>, Object> {
        int o;
        private /* synthetic */ Object p;
        /* synthetic */ Object q;

        j(Continuation<? super j> continuation) {
            super(4, continuation);
        }

        public final Object a(zm0.j<? super li0.a> jVar, Throwable th, long j, Continuation<? super Boolean> continuation) {
            j jVar2 = b.this.new j(continuation);
            jVar2.p = jVar;
            jVar2.q = th;
            return jVar2.invokeSuspend(Unit.INSTANCE);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return a((zm0.j) obj, (Throwable) obj2, ((Number) obj3).longValue(), (Continuation) obj4);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0086, code lost:
        
            if (kotlinx.coroutines.z0.b(r4, r9) == r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Boxing.boxBoolean(true);
            }
            ResultKt.throwOnFailure(obj);
            zm0.j jVar = (zm0.j) this.p;
            Throwable th = (Throwable) this.q;
            String message = th.getMessage();
            if (message == null) {
                message = "Unknown failure";
            }
            li0.a.c cVar = new li0.a.c(message, th);
            this.p = null;
            this.o = 1;
            if (jVar.emit(cVar, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
            int iB = b.this.getFibonacciBackoff().b();
            long jA = b.this.getFibonacciBackoff().a();
            b.this.logger.log(Level.INFO, "Retrying sse connection [" + iB + "] after [" + jA + "]ms");
            this.o = 2;
        }
    }

    public b(@NotNull URL url, @NotNull String str, @NotNull c cVar, int i) {
        Intrinsics.checkNotNullParameter(url, "baseUrl");
        Intrinsics.checkNotNullParameter(str, "orgId");
        Intrinsics.checkNotNullParameter(cVar, "authorizationService");
        this.baseUrl = url;
        this.orgId = str;
        d dVarB = d.INSTANCE.b(-1, i);
        this.retryInterceptor = dVarB;
        OkHttpClient.Builder builderAddInterceptor = getOkHttpClientBuilder().addInterceptor(cVar.getAuthorizationInterceptor()).addInterceptor(dVarB);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient okHttpClientBuild = builderAddInterceptor.connectTimeout(0L, timeUnit).readTimeout(30L, timeUnit).retryOnConnectionFailure(false).followRedirects(true).build();
        this.httpClient = okHttpClientBuild;
        this.eventSourcesFactory = EventSources.createFactory(okHttpClientBuild);
        this.networkConversationEntryEventAdapter = c().c(ConversationEntryEventResponse.class);
        this.networkConversationEntryPayloadAdapter = c().c(EntryPayload.class);
        this.logger = Logger.getLogger("SSEService");
        this.fibonacciBackoff = new FibonacciBackoff(-1, i);
    }

    private final li0.a.c l(String message) {
        li0.a.c cVar = new li0.a.c(message, null, 2, null);
        this.logger.log(Level.WARNING, cVar.getMessage());
        return cVar;
    }

    private final i<li0.a> m(Function1<? super Continuation<? super String>, ? extends Object> readLastEvent) {
        return zm0.k.f(new v(readLastEvent, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Request n(String lastEventId) throws Exception {
        HttpUrl.Builder builderNewBuilder;
        HttpUrl.Builder builderAddPathSegments;
        HttpUrl httpUrlBuild;
        HttpUrl httpUrl = HttpUrl.Companion.get(this.baseUrl);
        if (httpUrl == null || (builderNewBuilder = httpUrl.newBuilder()) == null || (builderAddPathSegments = builderNewBuilder.addPathSegments("eventrouter/v1/sse")) == null || (httpUrlBuild = builderAddPathSegments.build()) == null) {
            throw new Exception("Invalid SSE URL: " + this.baseUrl);
        }
        Request.Builder builderHeader = new Request.Builder().url(httpUrlBuild).header("X-Org-ID", this.orgId).header("Accept-Encoding", "").header("Accept", "text/event-stream").header("Cache-Control", "no-cache");
        if (lastEventId == null) {
            lastEventId = "0";
        }
        Request.Builder builderHeader2 = builderHeader.header("Last-Event-Id", lastEventId);
        return builderHeader2 == null ? builderHeader2.build() : OkHttp3Instrumentation.build(builderHeader2);
    }

    private final EntryPayload o(String id) {
        this.logger.log(Level.INFO, "Unknown conversation entry type, emitting an unknown event");
        return new EntryPayload.UnknownEntryPayload(id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(Throwable throwable) {
        this.logger.log(Level.WARNING, "trySend failure: " + (throwable != null ? throwable.getMessage() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final li0.a r(String id, String data) {
        li0.a.ConversationEntryEvent conversationEntryEvent;
        try {
            ConversationEntryEventResponse conversationEntryEventResponse = (ConversationEntryEventResponse) this.networkConversationEntryEventAdapter.fromJson(data);
            if (conversationEntryEventResponse != null) {
                try {
                    EntryPayload entryPayload = (EntryPayload) this.networkConversationEntryPayloadAdapter.fromJson(conversationEntryEventResponse.getConversationEntry().getPayload());
                    conversationEntryEvent = entryPayload != null ? new li0.a.ConversationEntryEvent(id, conversationEntryEventResponse.getConversationEntry().toCoreConversationEntry$remote_release(conversationEntryEventResponse.getConversationId(), entryPayload)) : null;
                } catch (Exception e) {
                    if (C0072b.a[conversationEntryEventResponse.getConversationEntry().getEntryType().ordinal()] != 1) {
                        throw e;
                    }
                    conversationEntryEvent = new li0.a.ConversationEntryEvent(id, conversationEntryEventResponse.getConversationEntry().toCoreConversationEntry$remote_release(conversationEntryEventResponse.getConversationId(), o(conversationEntryEventResponse.getConversationEntry().getIdentifier())));
                }
                if (conversationEntryEvent != null) {
                    return conversationEntryEvent;
                }
            }
            return l("Invalid conversation entry event");
        } catch (Exception e2) {
            return l("Invalid conversation entry payload: " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final li0.a s(String id, String data, Function2<? super String, ? super String, ? extends li0.a> eventProcessor) {
        return id == null ? l("Received null conversation entry event id") : (li0.a) eventProcessor.invoke(id, data);
    }

    @NotNull
    /* JADX INFO: renamed from: p, reason: from getter */
    public final FibonacciBackoff getFibonacciBackoff() {
        return this.fibonacciBackoff;
    }

    @NotNull
    public final i<li0.a> t(@NotNull Function1<? super Continuation<? super String>, ? extends Object> readLastEvent) {
        Intrinsics.checkNotNullParameter(readLastEvent, "readLastEvent");
        return zm0.k.g(zm0.k.Y(zm0.k.e(m(readLastEvent), Integer.MAX_VALUE, (ym0.a) null, 2, (Object) null), new j(null)));
    }

    public /* synthetic */ b(URL url, String str, c cVar, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(url, str, cVar, (i2 & 8) != 0 ? 5 : i);
    }
}
