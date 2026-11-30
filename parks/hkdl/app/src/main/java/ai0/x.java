package ai0;

import ii0.DatabaseConversation;
import ii0.DatabaseConversationWithRelated;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ui0.ConversationInboundHighWatermarkUpdate;
import ui0.ConversationOutboundHighWatermarkUpdate;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b!\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\b\u0010\tJH\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH§@¢\u0006\u0004\b\u0012\u0010\u0013JM\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00110\u00142\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH'¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0018\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\fH§@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\fH§@¢\u0006\u0004\b\u001b\u0010\u0019J\u0018\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH§@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H§@¢\u0006\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lai0/x;", "Lai0/c7;", "Lii0/c;", "<init>", "()V", "Ljava/util/UUID;", "conversationId", "Lii0/i;", "j", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", "", "timestamp", "", "orderByActivityDescending", "isOlderThanTimestamp", "", "k", "(ILjava/util/UUID;JZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lln0/i;", "m", "(ILjava/util/UUID;JZZ)Lln0/i;", "lastActivityTimestamp", "p", "(Ljava/util/UUID;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endedAt", "o", "Lui0/b;", "conversationInboundHighWatermarkUpdate", "q", "(Lui0/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lui0/c;", "conversationOutboundHighWatermarkUpdate", "r", "(Lui0/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class x extends c7<DatabaseConversation> {
    public static /* synthetic */ Object l(x xVar, int i, UUID uuid, long j, boolean z, boolean z2, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readList");
        }
        if ((i2 & 2) != 0) {
            uuid = null;
        }
        UUID uuid2 = uuid;
        if ((i2 & 4) != 0) {
            j = Long.MAX_VALUE;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            z = false;
        }
        boolean z3 = z;
        if ((i2 & 16) != 0) {
            z2 = true;
        }
        return xVar.k(i, uuid2, j2, z3, z2, continuation);
    }

    public static /* synthetic */ ln0.i n(x xVar, int i, UUID uuid, long j, boolean z, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readListAsFlow");
        }
        if ((i2 & 2) != 0) {
            uuid = null;
        }
        UUID uuid2 = uuid;
        if ((i2 & 4) != 0) {
            j = Long.MAX_VALUE;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            z = false;
        }
        boolean z3 = z;
        if ((i2 & 16) != 0) {
            z2 = true;
        }
        return xVar.m(i, uuid2, j2, z3, z2);
    }

    public abstract Object j(UUID uuid, Continuation<? super DatabaseConversationWithRelated> continuation);

    public abstract Object k(int i, UUID uuid, long j, boolean z, boolean z2, Continuation<? super List<DatabaseConversationWithRelated>> continuation);

    public abstract ln0.i<List<DatabaseConversationWithRelated>> m(int limit, UUID conversationId, long timestamp, boolean orderByActivityDescending, boolean isOlderThanTimestamp);

    public abstract Object o(UUID uuid, long j, Continuation<? super Integer> continuation);

    public abstract Object p(UUID uuid, long j, Continuation<? super Integer> continuation);

    public abstract Object q(ConversationInboundHighWatermarkUpdate conversationInboundHighWatermarkUpdate, Continuation<? super Integer> continuation);

    public abstract Object r(ConversationOutboundHighWatermarkUpdate conversationOutboundHighWatermarkUpdate, Continuation<? super Integer> continuation);
}
