package l2;

import ah0.d;
import android.content.Context;
import android.net.Uri;
import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zg0.j;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001*B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001a\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJB\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u001d0\f2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u001d2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0086@¢\u0006\u0004\b\u001f\u0010 J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\fH\u0086@¢\u0006\u0004\b\"\u0010#J0\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010$\u001a\u00020\r2\u0010\b\u0002\u0010'\u001a\n\u0018\u00010%j\u0004\u0018\u0001`&H\u0086@¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R \u00100\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010.R \u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\r0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010.R \u00103\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010.R \u00105\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020!0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010.RF\u00107\u001a4\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\n06\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u001d0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010.R4\u00109\u001a\"\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\r\u0012\f\u0012\n\u0018\u00010%j\u0004\u0018\u0001`&08\u0012\u0004\u0012\u00020\r0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010.¨\u0006:"}, d2 = {"Lzi0/c0;", "", "Lah0/d;", "conversationClient", "<init>", "(Lah0/d;)V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "message", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "f", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "reply", "k", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;", "form", "i", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entry", "h", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "attachmentList", "g", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/InputStream;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "conversationEntry", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "remoteConfiguration", "d", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lah0/d;", "Lzg0/j;", "b", "Lzg0/j;", "sendReply", "sendMessage", "sendForm", "e", "sendCancel", "", "retrieveTranscript", "Lkotlin/Triple;", "sendAttachments", "Lkotlin/Pair;", "retryEntry", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c0 {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int j = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final ah0.d conversationClient;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final j<OptionItem, ConversationEntry> sendReply;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final j<String, ConversationEntry> sendMessage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final j<Message.FormMessage, ConversationEntry> sendForm;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final j<ConversationEntry, ConversationEntry> sendCancel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final j<Unit, InputStream> retrieveTranscript;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final j<Triple<Context, List<Uri>, String>, List<Result<ConversationEntry>>> sendAttachments;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final j<Pair<ConversationEntry, RemoteConfiguration>, ConversationEntry> retryEntry;

    /* JADX INFO: renamed from: zi0.c0$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lzi0/c0$a;", "Lzg0/h;", "Lzi0/c0;", "Lah0/d;", "<init>", "()V", "", "THROTTLE_INTERVAL", "J", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion extends zg0.h<c0, ah0.d> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final c0 l(ah0.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "it");
            return new c0(dVar, null);
        }

        private Companion() {
            super(new Function1() { // from class: zi0.b0
                public final Object invoke(Object obj) {
                    return c0.Companion.l((d) obj);
                }
            }, (Function1) null, (Function2) null, 6, (DefaultConstructorMarker) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result;", "Ljava/io/InputStream;", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ThrottledConversationClient$retrieveTranscript$2", f = "ConversationClientExt.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<Unit, Continuation<? super Result<? extends InputStream>>, Object> {
        int o;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Unit unit, Continuation<? super Result<? extends InputStream>> continuation) {
            return create(unit, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c0.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ah0.d dVar = c0.this.conversationClient;
            this.o = 1;
            Object objE = dVar.e(this);
            return objE == coroutine_suspended ? coroutine_suspended : objE;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u00060\u0004H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "it", "Lkotlin/Pair;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ThrottledConversationClient$retryEntry$2", f = "ConversationClientExt.kt", i = {0}, l = {134, 135}, m = "invokeSuspend", n = {"entry"}, s = {"L$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<Pair<? extends ConversationEntry, ? extends RemoteConfiguration>, Continuation<? super Result<? extends ConversationEntry>>, Object> {
        int o;
        /* synthetic */ Object p;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Pair<? extends ConversationEntry, RemoteConfiguration> pair, Continuation<? super Result<? extends ConversationEntry>> continuation) {
            return create(pair, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = c0.this.new c(continuation);
            cVar.p = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
        
            if (r6 == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
        
            if (r6 == r0) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L60
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                java.lang.Object r1 = r5.p
                com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry r1 = (com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L48
            L22:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.p
                kotlin.Pair r6 = (kotlin.Pair) r6
                java.lang.Object r1 = r6.getFirst()
                com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry r1 = (com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry) r1
                java.lang.Object r6 = r6.getSecond()
                com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration r6 = (com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration) r6
                if (r6 == 0) goto L4e
                zi0.c0 r4 = l2.c0.this
                ah0.d r4 = l2.c0.a(r4)
                r5.p = r1
                r5.o = r3
                java.lang.Object r6 = r4.i(r1, r6, r5)
                if (r6 != r0) goto L48
                goto L5f
            L48:
                com.salesforce.android.smi.common.api.Result r6 = (com.salesforce.android.smi.common.api.Result) r6
                if (r6 != 0) goto L4d
                goto L4e
            L4d:
                return r6
            L4e:
                zi0.c0 r6 = l2.c0.this
                ah0.d r6 = l2.c0.a(r6)
                r3 = 0
                r5.p = r3
                r5.o = r2
                java.lang.Object r6 = r6.g(r1, r5)
                if (r6 != r0) goto L60
            L5f:
                return r0
            L60:
                com.salesforce.android.smi.common.api.Result r6 = (com.salesforce.android.smi.common.api.Result) r6
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: zi0.c0.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ThrottledConversationClient$sendAttachment$2", f = "ConversationClientExt.kt", i = {}, l = {124, 125}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nConversationClientExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationClientExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ThrottledConversationClient$sendAttachment$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1#2:145\n*E\n"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends ConversationEntry>>, Object> {
        int o;
        final /* synthetic */ Uri p;
        final /* synthetic */ Context q;
        final /* synthetic */ c0 r;
        final /* synthetic */ String s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Uri uri, Context context, c0 c0Var, String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.p = uri;
            this.q = context;
            this.r = c0Var;
            this.s = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.p, this.q, this.r, this.s, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003d  */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
        
            if (r10 == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
        
            if (r10 == r0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r10)
                goto L4e
            L12:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1a:
                kotlin.ResultKt.throwOnFailure(r10)
                r6 = r9
                goto L36
            L1f:
                kotlin.ResultKt.throwOnFailure(r10)
                android.net.Uri r4 = r9.p
                if (r4 == 0) goto L39
                r10 = r3
                android.content.Context r3 = r9.q
                r9.o = r10
                r5 = 0
                r7 = 2
                r8 = 0
                r6 = r9
                java.lang.Object r10 = l2.j.r(r3, r4, r5, r6, r7, r8)
                if (r10 != r0) goto L36
                goto L4d
            L36:
                java.io.File r10 = (java.io.File) r10
                goto L3b
            L39:
                r6 = r9
                r10 = 0
            L3b:
                if (r10 == 0) goto L54
                zi0.c0 r9 = r6.r
                java.lang.String r1 = r6.s
                ah0.d r9 = l2.c0.a(r9)
                r6.o = r2
                java.lang.Object r10 = r9.n(r10, r1, r6)
                if (r10 != r0) goto L4e
            L4d:
                return r0
            L4e:
                com.salesforce.android.smi.common.api.Result r10 = (com.salesforce.android.smi.common.api.Result) r10
                if (r10 != 0) goto L53
                goto L54
            L53:
                return r10
            L54:
                com.salesforce.android.smi.common.api.Result$Error r9 = new com.salesforce.android.smi.common.api.Result$Error
                java.lang.Exception r10 = new java.lang.Exception
                java.lang.String r0 = "File not found"
                r10.<init>(r0)
                r9.<init>(r10)
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: zi0.c0.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends ConversationEntry>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00010\u00020\u00012 \u0010\u0004\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result;", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "it", "Lkotlin/Triple;", "Landroid/content/Context;", "Landroid/net/Uri;", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ThrottledConversationClient$sendAttachments$2", f = "ConversationClientExt.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<Triple<? extends Context, ? extends List<? extends Uri>, ? extends String>, Continuation<? super Result<? extends List<? extends Result<? extends ConversationEntry>>>>, Object> {
        int o;
        /* synthetic */ Object p;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ThrottledConversationClient$sendAttachments$2$1", f = "ConversationClientExt.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nConversationClientExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConversationClientExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ThrottledConversationClient$sendAttachments$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1563#2:145\n1634#2,3:146\n*S KotlinDebug\n*F\n+ 1 ConversationClientExt.kt\ncom/salesforce/android/smi/ui/internal/common/domain/extensions/ThrottledConversationClient$sendAttachments$2$1\n*L\n114#1:145\n114#1:146,3\n*E\n"})
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends Result<? extends ConversationEntry>>>, Object> {
            int o;
            private /* synthetic */ Object p;
            final /* synthetic */ List<Uri> q;
            final /* synthetic */ c0 r;
            final /* synthetic */ Context s;
            final /* synthetic */ String t;

            /* JADX INFO: renamed from: zi0.c0$e$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ThrottledConversationClient$sendAttachments$2$1$1$1", f = "ConversationClientExt.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0108a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends ConversationEntry>>, Object> {
                int o;
                final /* synthetic */ c0 p;
                final /* synthetic */ Context q;
                final /* synthetic */ Uri r;
                final /* synthetic */ String s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0108a(c0 c0Var, Context context, Uri uri, String str, Continuation<? super C0108a> continuation) {
                    super(2, continuation);
                    this.p = c0Var;
                    this.q = context;
                    this.r = uri;
                    this.s = str;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0108a(this.p, this.q, this.r, this.s, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.o;
                    if (i != 0) {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    c0 c0Var = this.p;
                    Context context = this.q;
                    Uri uri = this.r;
                    String str = this.s;
                    this.o = 1;
                    Object objF = c0Var.f(context, uri, str, this);
                    return objF == coroutine_suspended ? coroutine_suspended : objF;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Result<? extends ConversationEntry>> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(List<? extends Uri> list, c0 c0Var, Context context, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.q = list;
                this.r = c0Var;
                this.s = context;
                this.t = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.q, this.r, this.s, this.t, continuation);
                aVar.p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                p0 p0Var = (p0) this.p;
                List<Uri> list = this.q;
                c0 c0Var = this.r;
                Context context = this.s;
                String str = this.t;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (r0) null, new C0108a(c0Var, context, (Uri) it.next(), str, null), 3, (Object) null));
                    c0Var = c0Var;
                    context = context;
                    str = str;
                }
                this.o = 1;
                Object objA = kotlinx.coroutines.f.a(arrayList, this);
                return objA == coroutine_suspended ? coroutine_suspended : objA;
            }

            public final Object invoke(p0 p0Var, Continuation<? super List<? extends Result<? extends ConversationEntry>>> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Triple<? extends Context, ? extends List<? extends Uri>, String> triple, Continuation<? super Result<? extends List<? extends Result<? extends ConversationEntry>>>> continuation) {
            return create(triple, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = c0.this.new e(continuation);
            eVar.p = obj;
            return eVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Triple triple = (Triple) this.p;
                Context context = (Context) triple.getFirst();
                List list = (List) triple.getSecond();
                String str = (String) triple.getThird();
                p2 p2VarC = g1.c();
                a aVar = new a(list, c0.this, context, str, null);
                this.o = 1;
                obj = kotlinx.coroutines.i.g(p2VarC, aVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return new Result.Success(obj);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ThrottledConversationClient$sendCancel$2", f = "ConversationClientExt.kt", i = {}, l = {98}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<ConversationEntry, Continuation<? super Result<? extends ConversationEntry>>, Object> {
        int o;
        /* synthetic */ Object p;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ConversationEntry conversationEntry, Continuation<? super Result<? extends ConversationEntry>> continuation) {
            return create(conversationEntry, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = c0.this.new f(continuation);
            fVar.p = obj;
            return fVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ConversationEntry conversationEntry = (ConversationEntry) this.p;
            ah0.d dVar = c0.this.conversationClient;
            this.o = 1;
            Object objF = dVar.f(conversationEntry, this);
            return objF == coroutine_suspended ? coroutine_suspended : objF;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "it", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ThrottledConversationClient$sendForm$2", f = "ConversationClientExt.kt", i = {}, l = {93}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<Message.FormMessage, Continuation<? super Result<? extends ConversationEntry>>, Object> {
        int o;
        /* synthetic */ Object p;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Message.FormMessage formMessage, Continuation<? super Result<? extends ConversationEntry>> continuation) {
            return create(formMessage, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = c0.this.new g(continuation);
            gVar.p = obj;
            return gVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Message.FormMessage formMessage = (Message.FormMessage) this.p;
            ah0.d dVar = c0.this.conversationClient;
            this.o = 1;
            Object objD = dVar.d(formMessage, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "it", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ThrottledConversationClient$sendMessage$2", f = "ConversationClientExt.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<String, Continuation<? super Result<? extends ConversationEntry>>, Object> {
        int o;
        /* synthetic */ Object p;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = c0.this.new h(continuation);
            hVar.p = obj;
            return hVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) this.p;
            ah0.d dVar = c0.this.conversationClient;
            this.o = 1;
            Object objM = dVar.m(str, this);
            return objM == coroutine_suspended ? coroutine_suspended : objM;
        }

        public final Object invoke(String str, Continuation<? super Result<? extends ConversationEntry>> continuation) {
            return create(str, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "it", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.extensions.ThrottledConversationClient$sendReply$2", f = "ConversationClientExt.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<OptionItem, Continuation<? super Result<? extends ConversationEntry>>, Object> {
        int o;
        /* synthetic */ Object p;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(OptionItem optionItem, Continuation<? super Result<? extends ConversationEntry>> continuation) {
            return create(optionItem, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = c0.this.new i(continuation);
            iVar.p = obj;
            return iVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            OptionItem optionItem = (OptionItem) this.p;
            ah0.d dVar = c0.this.conversationClient;
            this.o = 1;
            Object objL = dVar.l(optionItem, this);
            return objL == coroutine_suspended ? coroutine_suspended : objL;
        }
    }

    public /* synthetic */ c0(ah0.d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar);
    }

    public static /* synthetic */ Object e(c0 c0Var, ConversationEntry conversationEntry, RemoteConfiguration remoteConfiguration, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            remoteConfiguration = null;
        }
        return c0Var.d(conversationEntry, remoteConfiguration, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object f(Context context, Uri uri, String str, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new d(uri, context, this, str, null), continuation);
    }

    @Nullable
    public final Object c(@NotNull Continuation<? super Result<? extends InputStream>> continuation) {
        return this.retrieveTranscript.c(Unit.INSTANCE, continuation);
    }

    @Nullable
    public final Object d(@NotNull ConversationEntry conversationEntry, @Nullable RemoteConfiguration remoteConfiguration, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        return this.retryEntry.c(new Pair(conversationEntry, remoteConfiguration), continuation);
    }

    @Nullable
    public final Object g(@NotNull Context context, @NotNull List<? extends Uri> list, @Nullable String str, @NotNull Continuation<? super Result<? extends List<? extends Result<? extends ConversationEntry>>>> continuation) {
        return this.sendAttachments.c(new Triple(context, list, str), continuation);
    }

    @Nullable
    public final Object h(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        return this.sendCancel.c(conversationEntry, continuation);
    }

    @Nullable
    public final Object i(@NotNull Message.FormMessage formMessage, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        return this.sendForm.c(formMessage, continuation);
    }

    @Nullable
    public final Object j(@NotNull String str, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        return this.sendMessage.c(str, continuation);
    }

    @Nullable
    public final Object k(@NotNull OptionItem optionItem, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        return this.sendReply.c(optionItem, continuation);
    }

    private c0(ah0.d dVar) {
        this.conversationClient = dVar;
        j.b bVar = j.g;
        this.sendReply = bVar.b(100L, new i(null));
        this.sendMessage = bVar.b(100L, new h(null));
        this.sendForm = bVar.b(100L, new g(null));
        this.sendCancel = bVar.b(100L, new f(null));
        this.retrieveTranscript = bVar.b(100L, new b(null));
        this.sendAttachments = bVar.b(100L, new e(null));
        this.retryEntry = bVar.b(100L, new c(null));
    }
}
