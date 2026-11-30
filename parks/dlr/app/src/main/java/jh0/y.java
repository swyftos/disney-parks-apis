package jh0;

import di0.ConversationInboundHighWatermarkUpdate;
import di0.ConversationOutboundHighWatermarkUpdate;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh0.DatabaseConversation;
import rh0.DatabaseConversationWithRelated;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b!\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\b\u0010\tJH\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH§@¢\u0006\u0004\b\u0012\u0010\u0013JM\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00110\u00142\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH'¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0018\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\fH§@¢\u0006\u0004\b\u0018\u0010\u0019J \u0010\u001b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\fH§@¢\u0006\u0004\b\u001b\u0010\u0019J\u0018\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH§@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H§@¢\u0006\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Ljh0/y;", "Ljh0/e7;", "Lrh0/c;", "<init>", "()V", "Ljava/util/UUID;", "conversationId", "Lrh0/i;", "j", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", "", "timestamp", "", "orderByActivityDescending", "isOlderThanTimestamp", "", "k", "(ILjava/util/UUID;JZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzm0/i;", "m", "(ILjava/util/UUID;JZZ)Lzm0/i;", "lastActivityTimestamp", "p", "(Ljava/util/UUID;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endedAt", "o", "Ldi0/b;", "conversationInboundHighWatermarkUpdate", "q", "(Ldi0/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldi0/c;", "conversationOutboundHighWatermarkUpdate", "r", "(Ldi0/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class y extends e7<DatabaseConversation> {
    public static /* synthetic */ Object l(y yVar, int i, UUID uuid, long j, boolean z, boolean z2, Continuation continuation, int i2, Object obj) {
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
        return yVar.k(i, uuid2, j2, z3, z2, continuation);
    }

    public static /* synthetic */ zm0.i n(y yVar, int i, UUID uuid, long j, boolean z, boolean z2, int i2, Object obj) {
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
        return yVar.m(i, uuid2, j2, z3, z2);
    }

    @Nullable
    public abstract Object j(@NotNull UUID uuid, @NotNull Continuation<? super DatabaseConversationWithRelated> continuation);

    @Nullable
    public abstract Object k(int i, @Nullable UUID uuid, long j, boolean z, boolean z2, @NotNull Continuation<? super List<DatabaseConversationWithRelated>> continuation);

    @NotNull
    public abstract zm0.i<List<DatabaseConversationWithRelated>> m(int limit, @Nullable UUID conversationId, long timestamp, boolean orderByActivityDescending, boolean isOlderThanTimestamp);

    @Nullable
    public abstract Object o(@NotNull UUID uuid, long j, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    public abstract Object p(@NotNull UUID uuid, long j, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    public abstract Object q(@NotNull ConversationInboundHighWatermarkUpdate conversationInboundHighWatermarkUpdate, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    public abstract Object r(@NotNull ConversationOutboundHighWatermarkUpdate conversationOutboundHighWatermarkUpdate, @NotNull Continuation<? super Integer> continuation);
}
