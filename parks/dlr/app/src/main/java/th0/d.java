package th0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.conversation.ConversationUpdateOperation;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rh0.DatabaseParticipant;
import rh0.DatabaseParticipantWithRelated;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lth0/e;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ConversationUpdatedPayload;", "b", "(Lth0/e;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ConversationUpdatedPayload;", "", "entryId", "Lth0/c;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ConversationUpdatedPayload;Ljava/lang/String;)Lth0/c;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseConversationUpdated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseConversationUpdated.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/event/DatabaseConversationUpdatedKt\n+ 2 DatabaseConversationUpdateOperation.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/event/DatabaseConversationUpdateOperationKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 DatabaseParticipant.kt\ncom/salesforce/android/smi/database/room/model/DatabaseParticipantKt\n*L\n1#1,50:1\n36#2:51\n37#2:55\n32#2,3:56\n38#2:60\n1563#3:52\n1634#3,2:53\n1636#3:59\n40#4,22:61\n*S KotlinDebug\n*F\n+ 1 DatabaseConversationUpdated.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/event/DatabaseConversationUpdatedKt\n*L\n41#1:51\n41#1:55\n41#1:56,3\n41#1:60\n41#1:52\n41#1:53,2\n41#1:59\n42#1:61,22\n*E\n"})
public final class d {
    @NotNull
    public static final DatabaseConversationUpdated a(@NotNull EntryPayload.ConversationUpdatedPayload conversationUpdatedPayload, @NotNull String str) {
        Intrinsics.checkNotNullParameter(conversationUpdatedPayload, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return new DatabaseConversationUpdated(str, conversationUpdatedPayload.getUpdatedBy().getSubject());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final EntryPayload.ConversationUpdatedPayload b(@NotNull DatabaseConversationUpdatedWithRelated databaseConversationUpdatedWithRelated) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(databaseConversationUpdatedWithRelated, "<this>");
        String entryId = databaseConversationUpdatedWithRelated.getBase().getEntryId();
        List<DatabaseConversationUpdateOperation> listC = databaseConversationUpdatedWithRelated.c();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC, 10));
        for (DatabaseConversationUpdateOperation databaseConversationUpdateOperation : listC) {
            if (b.a.a[databaseConversationUpdateOperation.getUpdateType().ordinal()] != 1) {
                throw new NoWhenBranchMatchedException();
            }
            arrayList.add(new ConversationUpdateOperation.ModalityUpdate(databaseConversationUpdateOperation.a(), databaseConversationUpdateOperation.getTransitionType()));
        }
        DatabaseParticipant participant = new DatabaseParticipantWithRelated(databaseConversationUpdatedWithRelated.getUpdatedBy()).getParticipant();
        return new EntryPayload.ConversationUpdatedPayload(entryId, arrayList, new CoreParticipant(participant.getSubject(), participant.getIsLocal(), participant.getApp(), ParticipantRoleType.INSTANCE.enumValueOf(participant.getRole()), participant.getContext(), participant.getDisplayName(), null));
    }
}
