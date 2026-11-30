package ai0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntryStatus;
import ii0.DatabaseConversationEntry;
import ii0.DatabaseConversationEntryWithRelated;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b!\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0014\u001a\u00020\u0013H§@¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fH§@¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001cH§@¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lai0/j2;", "Lai0/j;", "Lii0/d;", "<init>", "()V", "entry", "", "g", "(Lii0/d;)J", "Ljava/util/UUID;", "conversationId", "timestamp", "", "isOlderThanTimestamp", "Lw8/o0;", "", "Lii0/f;", "e", "(Ljava/util/UUID;JZ)Lw8/o0;", "", "identifier", "d", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entryId", "errorMessage", "errorCode", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;", "status", "i", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntryStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class j2 implements j<DatabaseConversationEntry> {
    public static /* synthetic */ w8.o0 f(j2 j2Var, UUID uuid, long j, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readPagedList");
        }
        if ((i & 2) != 0) {
            j = Long.MAX_VALUE;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return j2Var.e(uuid, j, z);
    }

    public abstract Object d(String str, Continuation<? super DatabaseConversationEntryWithRelated> continuation);

    public abstract w8.o0<Integer, DatabaseConversationEntryWithRelated> e(UUID conversationId, long timestamp, boolean isOlderThanTimestamp);

    public abstract long g(DatabaseConversationEntry entry);

    public abstract Object h(String str, String str2, Integer num, Continuation<? super Integer> continuation);

    public abstract Object i(String str, ConversationEntryStatus conversationEntryStatus, Continuation<? super Integer> continuation);
}
