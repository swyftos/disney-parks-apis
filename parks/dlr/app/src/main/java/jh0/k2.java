package jh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh0.DatabaseConversationEntry;
import rh0.DatabaseConversationEntryWithRelated;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b!\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u0013H§@¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fH§@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001cH§@¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Ljh0/k2;", "Ljh0/k;", "Lrh0/d;", "<init>", "()V", "entry", "", "g", "(Lrh0/d;)J", "Ljava/util/UUID;", "conversationId", "timestamp", "", "isOlderThanTimestamp", "Ld9/o0;", "", "Lrh0/f;", "e", "(Ljava/util/UUID;JZ)Ld9/o0;", "", "identifier", "d", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entryId", "errorMessage", "errorCode", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "i", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class k2 implements k<DatabaseConversationEntry> {
    public static /* synthetic */ d9.o0 f(k2 k2Var, UUID uuid, long j, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readPagedList");
        }
        if ((i & 2) != 0) {
            j = Long.MAX_VALUE;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return k2Var.e(uuid, j, z);
    }

    @Nullable
    public abstract Object d(@NotNull String str, @NotNull Continuation<? super DatabaseConversationEntryWithRelated> continuation);

    @NotNull
    public abstract d9.o0<Integer, DatabaseConversationEntryWithRelated> e(@NotNull UUID conversationId, long timestamp, boolean isOlderThanTimestamp);

    public abstract long g(@NotNull DatabaseConversationEntry entry);

    @Nullable
    public abstract Object h(@NotNull String str, @Nullable String str2, @Nullable Integer num, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    public abstract Object i(@NotNull String str, @NotNull ConversationEntryStatus conversationEntryStatus, @NotNull Continuation<? super Integer> continuation);
}
