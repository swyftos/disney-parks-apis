package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantChangedEntry;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0001\"\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"filterInvalid", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$ParticipantChangedPayload;", "INVALID_ROLES", "", "Lcom/salesforce/android/smi/network/data/domain/participant/ParticipantRoleType;", "data_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEntryPayloadExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntryPayloadExt.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayloadExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,10:1\n1#2:11\n774#3:12\n865#3,2:13\n*S KotlinDebug\n*F\n+ 1 EntryPayloadExt.kt\ncom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayloadExtKt\n*L\n6#1:12\n6#1:13,2\n*E\n"})
public final class EntryPayloadExtKt {

    @NotNull
    private static final List<ParticipantRoleType> INVALID_ROLES = CollectionsKt.listOf(new ParticipantRoleType[]{ParticipantRoleType.Supervisor, ParticipantRoleType.Router});

    @Nullable
    public static final EntryPayload.ParticipantChangedPayload filterInvalid(@NotNull EntryPayload.ParticipantChangedPayload participantChangedPayload) {
        Intrinsics.checkNotNullParameter(participantChangedPayload, "<this>");
        List<ParticipantChangedEntry> entries = participantChangedPayload.getEntries();
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            if (!INVALID_ROLES.contains(((ParticipantChangedEntry) obj).getParticipant().getRoleType())) {
                arrayList.add(obj);
            }
        }
        participantChangedPayload.setEntries(arrayList);
        if (participantChangedPayload.getEntries().isEmpty()) {
            return null;
        }
        return participantChangedPayload;
    }
}
