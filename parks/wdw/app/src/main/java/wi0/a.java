package wi0;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.ConversationEntryType;
import java.util.UUID;
import jk0.e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import oo0.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zi0.d;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0015B#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lwi0/a;", "", "Lzi0/d;", "conversationStore", "Ljk0/e;", "restService", "Lkotlinx/coroutines/l0;", "ioDispatcher", "<init>", "(Lzi0/d;Ljk0/e;Lkotlinx/coroutines/l0;)V", "", "inboundHighWatermark", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "conversationEntry", "", "e", "(Ljava/lang/Long;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)Z", "Lcom/salesforce/android/smi/common/api/Result;", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "a", "Lzi0/d;", "b", "Ljk0/e;", "c", "Lkotlinx/coroutines/l0;", "Lsi0/j;", "d", "Lsi0/j;", "markAsReadThrottled", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final d conversationStore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final e restService;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final l0 ioDispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final j<ConversationEntry, ConversationEntry> markAsReadThrottled;

    /* JADX INFO: renamed from: wi0.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lwi0/a$a;", "", "<init>", "()V", "Lzi0/d;", "conversationStore", "Ljk0/e;", "restService", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lwi0/a;", "a", "(Lzi0/d;Ljk0/e;Lkotlinx/coroutines/l0;)Lwi0/a;", "", "READ_THROTTLE_INTERVAL", "J", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ a b(Companion companion, d dVar, e eVar, l0 l0Var, int i, Object obj) {
            if ((i & 4) != 0) {
                l0Var = g1.b();
            }
            return companion.a(dVar, eVar, l0Var);
        }

        @NotNull
        public final a a(@NotNull d conversationStore, @NotNull e restService, @NotNull l0 ioDispatcher) {
            Intrinsics.checkNotNullParameter(conversationStore, "conversationStore");
            Intrinsics.checkNotNullParameter(restService, "restService");
            Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
            return new a(conversationStore, restService, ioDispatcher, null);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "it"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ReadAcknowledger$markAsReadThrottled$1", f = "ReadAcknowledger.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<ConversationEntry, Continuation<? super Result<? extends ConversationEntry>>, Object> {
        int o;
        /* synthetic */ Object p;

        /* JADX INFO: renamed from: wi0.a$b$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/salesforce/android/smi/common/api/Result;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/salesforce/android/smi/common/api/Result;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ReadAcknowledger$markAsReadThrottled$1$1", f = "ReadAcknowledger.kt", i = {}, l = {29, 31}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0057a extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends ConversationEntry>>, Object> {
            int o;
            final /* synthetic */ a p;
            final /* synthetic */ ConversationEntry q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0057a(a aVar, ConversationEntry conversationEntry, Continuation<? super C0057a> continuation) {
                super(2, continuation);
                this.p = aVar;
                this.q = conversationEntry;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0057a(this.p, this.q, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
            
                if (r6 == r0) goto L17;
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
                    return (Result) obj;
                }
                ResultKt.throwOnFailure(obj);
                d dVar = this.p.conversationStore;
                UUID conversationId = this.q.getConversationId();
                this.o = 1;
                obj = dVar.c(conversationId, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
                if (!this.p.e((Long) obj, this.q)) {
                    return Result.Empty.INSTANCE;
                }
                a aVar = this.p;
                ConversationEntry conversationEntry = this.q;
                this.o = 2;
                obj = aVar.g(conversationEntry, this);
            }

            public final Object invoke(p0 p0Var, Continuation<? super Result<? extends ConversationEntry>> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ConversationEntry conversationEntry, Continuation<? super Result<? extends ConversationEntry>> continuation) {
            return create(conversationEntry, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = a.this.new b(continuation);
            bVar.p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConversationEntry conversationEntry = (ConversationEntry) this.p;
                if (conversationEntry.getSender().isLocal()) {
                    return new Result.Error(new IllegalArgumentException("Sender cannot be the local participant"));
                }
                l0 l0Var = a.this.ioDispatcher;
                C0057a c0057a = new C0057a(a.this, conversationEntry, null);
                this.o = 1;
                obj = i.g(l0Var, c0057a, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (Result) obj;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.core.internal.data.remote.ReadAcknowledger", f = "ReadAcknowledger.kt", i = {0}, l = {54}, m = "sendReadAck", n = {"conversationEntry"}, s = {"L$0"}, v = 1)
    static final class c extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int r;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return a.this.g(null, this);
        }
    }

    public /* synthetic */ a(d dVar, e eVar, l0 l0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, eVar, l0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(Long inboundHighWatermark, ConversationEntry conversationEntry) {
        return inboundHighWatermark == null || conversationEntry.getTimestamp() >= inboundHighWatermark.longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(ConversationEntry conversationEntry, Continuation<? super Result<? extends ConversationEntry>> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.r = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar.r;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                e eVar = this.restService;
                UUID conversationId = conversationEntry.getConversationId();
                String identifier = conversationEntry.getIdentifier();
                cVar.o = conversationEntry;
                cVar.r = 1;
                if (eVar.Q(conversationId, identifier, cVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                conversationEntry = (ConversationEntry) cVar.o;
                ResultKt.throwOnFailure(obj);
            }
            return new Result.Success(conversationEntry);
        } catch (Exception e) {
            return new Result.Error(e);
        }
    }

    @Nullable
    public final Object f(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation) {
        return conversationEntry.getEntryType() != ConversationEntryType.StreamingToken ? this.markAsReadThrottled.c(conversationEntry, continuation) : Result.Empty.INSTANCE;
    }

    private a(d dVar, e eVar, l0 l0Var) {
        this.conversationStore = dVar;
        this.restService = eVar;
        this.ioDispatcher = l0Var;
        this.markAsReadThrottled = j.Companion.d(j.INSTANCE, 0L, new b(null), 1, null);
    }
}
