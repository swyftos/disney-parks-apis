package th0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantClientMenu;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh0.DatabaseParticipant;
import rh0.DatabaseParticipantWithRelated;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\b\u001a\u00020\u0000*\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\n*\b\u0012\u0004\u0012\u00020\u00060\n2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/entries/ParticipantChangedEntry;", "", "entryId", "Lth0/f;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/entries/ParticipantChangedEntry;Ljava/lang/String;)Lth0/f;", "Lth0/h;", "parentMessageIdentifier", "b", "(Lth0/h;Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/entries/ParticipantChangedEntry;", "", "c", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseEntries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseEntries.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/event/DatabaseEntriesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DatabaseParticipant.kt\ncom/salesforce/android/smi/database/room/model/DatabaseParticipantKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1#2:71\n41#3,21:72\n1563#4:93\n1634#4,3:94\n*S KotlinDebug\n*F\n+ 1 DatabaseEntries.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/event/DatabaseEntriesKt\n*L\n58#1:72,21\n67#1:93\n67#1:94,3\n*E\n"})
public final class g {
    @NotNull
    public static final f a(@NotNull ParticipantChangedEntry participantChangedEntry, @NotNull String str) {
        Intrinsics.checkNotNullParameter(participantChangedEntry, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return new f(str, participantChangedEntry.getOperation(), participantChangedEntry.getDisplayName(), participantChangedEntry.getSupportedModalities(), 0L, 16, null);
    }

    @NotNull
    public static final ParticipantChangedEntry b(@NotNull DatabaseEntriesWithRelated databaseEntriesWithRelated, @Nullable String str) {
        DatabaseParticipantMenuWithRelated clientMenu;
        Intrinsics.checkNotNullParameter(databaseEntriesWithRelated, "<this>");
        ParticipantClientMenu participantClientMenuB = null;
        if (str != null && (clientMenu = databaseEntriesWithRelated.getClientMenu()) != null) {
            participantClientMenuB = j.b(clientMenu, str);
        }
        ParticipantClientMenu participantClientMenu = participantClientMenuB;
        DatabaseParticipant participant = new DatabaseParticipantWithRelated(databaseEntriesWithRelated.getParticipant()).getParticipant();
        return new ParticipantChangedEntry(new CoreParticipant(participant.getSubject(), participant.getIsLocal(), participant.getApp(), ParticipantRoleType.INSTANCE.enumValueOf(participant.getRole()), participant.getContext(), participant.getDisplayName(), participantClientMenu), databaseEntriesWithRelated.getBase().getOperation(), databaseEntriesWithRelated.getBase().getDisplayName(), participantClientMenu, databaseEntriesWithRelated.getBase().d());
    }

    @NotNull
    public static final List<ParticipantChangedEntry> c(@NotNull List<DatabaseEntriesWithRelated> list, @Nullable String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<DatabaseEntriesWithRelated> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b((DatabaseEntriesWithRelated) it.next(), str));
        }
        return arrayList;
    }

    public static /* synthetic */ List d(List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return c(list, str);
    }
}
