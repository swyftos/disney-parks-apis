package gh0;

import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.CoreConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006JT\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH¦@¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0013\u0010\u0014J@\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH¦@¢\u0006\u0004\b\u001c\u0010\u001dJE\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\u001e2\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010!\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0007\u001a\u00020\u0004H¦@¢\u0006\u0004\b!\u0010\u0014J\u001f\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001e2\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u001e2\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b$\u0010#JB\u0010+\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2 \b\u0002\u0010*\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'H¦@¢\u0006\u0004\b+\u0010,JB\u0010-\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2 \b\u0002\u0010*\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'H¦@¢\u0006\u0004\b-\u0010,JB\u00100\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.2 \b\u0002\u0010*\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'H¦@¢\u0006\u0004\b0\u00101JD\u00103\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u00102\u001a\u00020\u00182 \b\u0002\u0010*\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010'H¦@¢\u0006\u0004\b3\u00104¨\u00065"}, d2 = {"Lgh0/d;", "", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "result", "Ljava/util/UUID;", "i", "(Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "activeModalities", "Lcom/salesforce/android/smi/network/data/domain/participant/CoreParticipant;", "participants", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "preChatFields", "Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;", "termsAndConditions", "a", "(Ljava/util/UUID;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/prechat/termsAndConditions/TermsAndConditions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "limit", "conversationId", "", "olderThanTimestamp", "", "sortedByActivityDescending", "l", "(ILjava/util/UUID;Ljava/lang/Long;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzm0/i;", "d", "(ILjava/util/UUID;Ljava/lang/Long;Z)Lzm0/i;", "c", "j", "(Ljava/util/UUID;)Lzm0/i;", "e", "", "entryId", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "transactionBlock", "f", "(Ljava/util/UUID;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;", "conversationEntry", "k", "(Ljava/util/UUID;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/CoreConversationEntry;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endedAt", "g", "(Ljava/util/UUID;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface d {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ Object a(d dVar, int i, UUID uuid, Long l, boolean z, Continuation continuation, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readList");
            }
            if ((i2 & 2) != 0) {
                uuid = null;
            }
            if ((i2 & 4) != 0) {
                l = null;
            }
            if ((i2 & 8) != 0) {
                z = false;
            }
            return dVar.l(i, uuid, l, z, continuation);
        }

        public static /* synthetic */ i b(d dVar, int i, UUID uuid, Long l, boolean z, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readListAsFlow");
            }
            if ((i2 & 2) != 0) {
                uuid = null;
            }
            if ((i2 & 4) != 0) {
                l = null;
            }
            if ((i2 & 8) != 0) {
                z = false;
            }
            return dVar.d(i, uuid, l, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object c(d dVar, UUID uuid, List list, List list2, List list3, TermsAndConditions termsAndConditions, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: save");
            }
            if ((i & 4) != 0) {
                list2 = CollectionsKt.emptyList();
            }
            return dVar.a(uuid, list, list2, (i & 8) != 0 ? null : list3, (i & 16) != 0 ? null : termsAndConditions, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object d(d dVar, UUID uuid, long j, Function1 function1, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateEndedAt");
            }
            if ((i & 2) != 0) {
                j = new Date().getTime();
            }
            long j2 = j;
            if ((i & 4) != 0) {
                function1 = null;
            }
            return dVar.g(uuid, j2, function1, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object e(d dVar, UUID uuid, CoreConversationEntry coreConversationEntry, Function1 function1, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLastActivityTimestamp");
            }
            if ((i & 4) != 0) {
                function1 = null;
            }
            return dVar.k(uuid, coreConversationEntry, function1, continuation);
        }
    }

    @Nullable
    Object a(@NotNull UUID uuid, @NotNull List<? extends Modality> list, @NotNull List<CoreParticipant> list2, @Nullable List<? extends PreChatField> list3, @Nullable TermsAndConditions termsAndConditions, @NotNull Continuation<? super Conversation> continuation);

    @Nullable
    Object b(@NotNull UUID uuid, @NotNull String str, @Nullable Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    Object c(@NotNull UUID uuid, @NotNull Continuation<? super Long> continuation);

    @NotNull
    i<List<Conversation>> d(int limit, @Nullable UUID conversationId, @Nullable Long olderThanTimestamp, boolean sortedByActivityDescending);

    @NotNull
    i<Long> e(@NotNull UUID id);

    @Nullable
    Object f(@NotNull UUID uuid, @NotNull String str, @Nullable Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    Object g(@NotNull UUID uuid, long j, @Nullable Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    Object h(@NotNull UUID uuid, @NotNull Continuation<? super Conversation> continuation);

    @Nullable
    Object i(@NotNull Conversation conversation, @NotNull Continuation<? super UUID> continuation);

    @NotNull
    i<Long> j(@NotNull UUID id);

    @Nullable
    Object k(@NotNull UUID uuid, @NotNull CoreConversationEntry coreConversationEntry, @Nullable Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Integer> continuation);

    @Nullable
    Object l(int i, @Nullable UUID uuid, @Nullable Long l, boolean z, @NotNull Continuation<? super List<? extends Conversation>> continuation);
}
