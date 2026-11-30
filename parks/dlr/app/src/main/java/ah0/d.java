package ah0;

import com.salesforce.android.smi.common.api.Result;
import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.internal.dto.response.remoteconfig.RemoteConfiguration;
import d9.i0;
import java.io.File;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\fJ6\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00022\n\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012H¦@¢\u0006\u0004\b\u0015\u0010\u0016J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010\u0018\u001a\u00020\u0017H¦@¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H¦@¢\u0006\u0004\b\u001d\u0010\u001eJ*\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010\u001f\u001a\u00020\n2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH¦@¢\u0006\u0004\b \u0010!J\u001e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010\u001f\u001a\u00020\nH¦@¢\u0006\u0004\b\"\u0010#J\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010%\u001a\u00020$H¦@¢\u0006\u0004\b&\u0010'J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010(\u001a\u00020\nH¦@¢\u0006\u0004\b)\u0010#J\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010+\u001a\u00020*H¦@¢\u0006\u0004\b,\u0010-J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b.\u0010\u0005J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010\u001f\u001a\u00020\nH¦@¢\u0006\u0004\b/\u0010#J\u0016\u00101\u001a\b\u0012\u0004\u0012\u0002000\u0002H¦@¢\u0006\u0004\b1\u0010\u0005R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R \u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00104¨\u00068"}, d2 = {"Lah0/d;", "", "Lcom/salesforce/android/smi/common/api/Result;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageSize", "Lzm0/i;", "Ld9/i0;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "j", "(I)Lzm0/i;", "Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;", "Lcom/salesforce/android/smi/core/data/domain/remoteConfiguration/RemoteConfiguration;", "remoteConfiguration", "", "createConversationOnSubmit", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "modality", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "k", "(Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;ZLcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "message", "m", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/File;", "file", "n", "(Ljava/io/File;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "conversationEntry", "i", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lcom/salesforce/android/smi/network/internal/dto/response/remoteconfig/RemoteConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "reply", "l", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entry", "f", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;", "form", "d", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$FormMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "h", "Ljava/io/InputStream;", "e", "Lbh0/a$b;", "o", "()Lzm0/i;", "events", "a", "conversation", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface d {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ zm0.i a(d dVar, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: conversationEntriesPaged");
            }
            if ((i2 & 1) != 0) {
                i = 10;
            }
            return dVar.j(i);
        }

        public static /* synthetic */ Object b(d dVar, RemoteConfiguration remoteConfiguration, boolean z, Modality modality, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: submitRemoteConfiguration");
            }
            if ((i & 2) != 0) {
                z = true;
            }
            if ((i & 4) != 0) {
                modality = Modality.Messaging;
            }
            return dVar.k(remoteConfiguration, z, modality, continuation);
        }
    }

    @NotNull
    zm0.i<Result<Conversation>> a();

    @Nullable
    Object b(@NotNull Continuation<? super Result<Unit>> continuation);

    @Nullable
    Object c(@NotNull Continuation<? super Result<Unit>> continuation);

    @Nullable
    Object d(@NotNull Message.FormMessage formMessage, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation);

    @Nullable
    Object e(@NotNull Continuation<? super Result<? extends InputStream>> continuation);

    @Nullable
    Object f(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation);

    @Nullable
    Object g(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation);

    @Nullable
    Object h(@NotNull ConversationEntry conversationEntry, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation);

    @Nullable
    Object i(@NotNull ConversationEntry conversationEntry, @NotNull RemoteConfiguration remoteConfiguration, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation);

    @NotNull
    zm0.i<Result<i0<ConversationEntry>>> j(int pageSize);

    @Nullable
    Object k(@NotNull RemoteConfiguration remoteConfiguration, boolean z, @NotNull Modality modality, @NotNull Continuation<? super Result<? extends Conversation>> continuation);

    @Nullable
    Object l(@NotNull OptionItem optionItem, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation);

    @Nullable
    Object m(@NotNull String str, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation);

    @Nullable
    Object n(@NotNull File file, @Nullable String str, @NotNull Continuation<? super Result<? extends ConversationEntry>> continuation);

    @NotNull
    zm0.i<bh0.a.b> o();
}
