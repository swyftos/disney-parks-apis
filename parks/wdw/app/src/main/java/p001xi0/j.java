package p001xi0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\f*\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lxi0/j;", "Lxi0/a;", "Ljava/util/UUID;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;", "<init>", "()V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;", "conversationEntry", "", "g", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/ConversationEntry;)V", "value", "", "f", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$SessionContextPayload;)Z", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j extends a<UUID, EntryPayload.SessionContextPayload> {
    @Override // p001xi0.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean b(@NotNull EntryPayload.SessionContextPayload sessionContextPayload, @NotNull EntryPayload.SessionContextPayload sessionContextPayload2) {
        Intrinsics.checkNotNullParameter(sessionContextPayload, "<this>");
        Intrinsics.checkNotNullParameter(sessionContextPayload2, "value");
        return Intrinsics.areEqual(sessionContextPayload.getId(), sessionContextPayload2.getId());
    }

    public final void g(@NotNull ConversationEntry conversationEntry) {
        Intrinsics.checkNotNullParameter(conversationEntry, "conversationEntry");
        EntryPayload payload = conversationEntry.getPayload();
        if (payload instanceof EntryPayload.SessionContextPayload) {
            c(conversationEntry.getConversationId(), payload);
        }
    }
}
