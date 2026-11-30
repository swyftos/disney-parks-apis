package rh0;

import com.salesforce.android.smi.network.data.domain.conversation.Conversation;
import com.salesforce.android.smi.network.data.domain.conversation.CoreConversation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.ConversationEntry;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantClientMenu;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import com.salesforce.android.smi.network.data.domain.participant.CoreParticipant;
import com.salesforce.android.smi.network.data.domain.participant.Participant;
import com.salesforce.android.smi.network.data.domain.participant.ParticipantRoleType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.termsAndConditions.TermsAndConditions;
import ei0.DatabaseTermsAndConditions;
import gi0.DatabaseActiveParticipant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import th0.DatabaseEntriesWithRelated;
import th0.DatabaseParticipantMenuWithRelated;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00000\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0004*\b\u0012\u0004\u0012\u00020\u00070\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lrh0/i;", "Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "b", "(Lrh0/i;)Lcom/salesforce/android/smi/network/data/domain/conversation/Conversation;", "", "c", "(Ljava/util/List;)Ljava/util/List;", "Lgi0/a;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "a", "reduceToCommonSupportedModalities", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseConversationWithRelated.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseConversationWithRelated.kt\ncom/salesforce/android/smi/database/room/model/DatabaseConversationWithRelatedKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 DatabaseParticipant.kt\ncom/salesforce/android/smi/database/room/model/DatabaseParticipantKt\n*L\n1#1,127:1\n102#1,3:128\n105#1:143\n106#1,3:154\n110#1,4:160\n114#1:167\n102#1,3:180\n105#1:195\n106#1,3:206\n110#1,4:212\n114#1:219\n1374#2:131\n1460#2,2:132\n1208#2,2:134\n1236#2,4:136\n1462#2,3:140\n1617#2,9:144\n1869#2:153\n1870#2:158\n1626#2:159\n1563#2:164\n1634#2,2:165\n1636#2:179\n1374#2:183\n1460#2,2:184\n1208#2,2:186\n1236#2,4:188\n1462#2,3:192\n1617#2,9:196\n1869#2:205\n1870#2:210\n1626#2:211\n1563#2:216\n1634#2,2:217\n1636#2:231\n774#2:232\n865#2:233\n1563#2:234\n1634#2,3:235\n866#2:238\n1563#2:239\n1634#2,3:240\n1374#2:243\n1460#2,2:244\n1208#2,2:246\n1236#2,4:248\n1462#2,3:252\n1617#2,9:255\n1869#2:264\n1870#2:267\n1626#2:268\n1563#2:269\n1634#2,2:270\n1636#2:283\n1563#2:284\n1634#2,3:285\n2851#2,7:288\n1#3:157\n1#3:209\n1#3:265\n1#3:266\n51#4,11:168\n51#4,11:220\n51#4,11:272\n*S KotlinDebug\n*F\n+ 1 DatabaseConversationWithRelated.kt\ncom/salesforce/android/smi/database/room/model/DatabaseConversationWithRelatedKt\n*L\n75#1:128,3\n75#1:143\n75#1:154,3\n75#1:160,4\n75#1:167\n81#1:180,3\n81#1:195\n81#1:206,3\n81#1:212,4\n81#1:219\n75#1:131\n75#1:132,2\n75#1:134,2\n75#1:136,4\n75#1:140,3\n75#1:144,9\n75#1:153\n75#1:158\n75#1:159\n75#1:164\n75#1:165,2\n75#1:179\n81#1:183\n81#1:184,2\n81#1:186,2\n81#1:188,4\n81#1:192,3\n81#1:196,9\n81#1:205\n81#1:210\n81#1:211\n81#1:216\n81#1:217,2\n81#1:231\n81#1:232\n81#1:233\n82#1:234\n82#1:235,3\n81#1:238\n96#1:239\n96#1:240,3\n104#1:243\n104#1:244,2\n104#1:246,2\n104#1:248,4\n104#1:252,3\n105#1:255,9\n105#1:264\n105#1:267\n105#1:268\n113#1:269\n113#1:270,2\n113#1:283\n122#1:284\n122#1:285,3\n123#1:288,7\n75#1:157\n81#1:209\n105#1:266\n75#1:168,11\n81#1:220,11\n114#1:272,11\n*E\n"})
public final class j {
    private static final List<Modality> a(List<DatabaseActiveParticipant> list) {
        Object obj;
        Set setEmptySet;
        List<DatabaseActiveParticipant> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            List<Modality> listB = ((DatabaseActiveParticipant) it.next()).b();
            if (listB == null || (setEmptySet = CollectionsKt.toSet(listB)) == null) {
                setEmptySet = SetsKt.emptySet();
            }
            arrayList.add(setEmptySet);
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            Object next = it2.next();
            while (it2.hasNext()) {
                next = CollectionsKt.intersect((Set) next, (Set) it2.next());
            }
            obj = next;
        } else {
            obj = null;
        }
        Set setEmptySet2 = (Set) obj;
        if (setEmptySet2 == null) {
            setEmptySet2 = SetsKt.emptySet();
        }
        return CollectionsKt.toList(SetsKt.plus(setEmptySet2, Modality.Messaging));
    }

    @NotNull
    public static final Conversation b(@NotNull DatabaseConversationWithRelated databaseConversationWithRelated) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(databaseConversationWithRelated, "<this>");
        UUID identifier = databaseConversationWithRelated.getConversation().getIdentifier();
        String developerName = databaseConversationWithRelated.getConversation().getDeveloperName();
        List<DatabaseParticipantWithRelated> listG = databaseConversationWithRelated.g();
        List<DatabaseConversationEntryWithRelated> listB = databaseConversationWithRelated.b();
        ArrayList<Pair> arrayList = new ArrayList();
        Iterator<T> it = listB.iterator();
        while (true) {
            i = 16;
            i2 = 10;
            if (!it.hasNext()) {
                break;
            }
            DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated = (DatabaseConversationEntryWithRelated) it.next();
            List<DatabaseEntriesWithRelated> listD = databaseConversationEntryWithRelated.d();
            if (listD == null) {
                listD = CollectionsKt.emptyList();
            }
            List<DatabaseEntriesWithRelated> list = listD;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(databaseConversationEntryWithRelated.getConversationEntry().getIdentifier(), obj);
            }
            CollectionsKt.addAll(arrayList, MapsKt.toList(linkedHashMap));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) pair.getFirst();
            DatabaseEntriesWithRelated databaseEntriesWithRelated = (DatabaseEntriesWithRelated) pair.getSecond();
            DatabaseParticipantMenuWithRelated clientMenu = databaseEntriesWithRelated.getClientMenu();
            Pair pair2 = clientMenu != null ? TuplesKt.to(databaseEntriesWithRelated.getParticipant().getSubject(), th0.j.b(clientMenu, str)) : null;
            if (pair2 != null) {
                arrayList2.add(pair2);
            }
        }
        Map map = MapsKt.toMap(arrayList2);
        List<DatabaseParticipantWithRelated> list2 = listG;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (DatabaseParticipantWithRelated databaseParticipantWithRelated : list2) {
            ParticipantClientMenu participantClientMenu = (ParticipantClientMenu) map.get(databaseParticipantWithRelated.getParticipant().getSubject());
            DatabaseParticipant participant = databaseParticipantWithRelated.getParticipant();
            arrayList3.add(new CoreParticipant(participant.getSubject(), participant.getIsLocal(), participant.getApp(), ParticipantRoleType.INSTANCE.enumValueOf(participant.getRole()), participant.getContext(), participant.getDisplayName(), participantClientMenu));
        }
        Long createdAt = databaseConversationWithRelated.getConversation().getCreatedAt();
        Long endedAt = databaseConversationWithRelated.getConversation().getEndedAt();
        DatabaseConversationEntryWithRelated inboundHighWatermarkEntry = databaseConversationWithRelated.getInboundHighWatermarkEntry();
        ConversationEntry conversationEntryD = inboundHighWatermarkEntry != null ? g.d(inboundHighWatermarkEntry, databaseConversationWithRelated) : null;
        DatabaseConversationEntryWithRelated outboundHighWatermarkEntry = databaseConversationWithRelated.getOutboundHighWatermarkEntry();
        ConversationEntry conversationEntryD2 = outboundHighWatermarkEntry != null ? g.d(outboundHighWatermarkEntry, databaseConversationWithRelated) : null;
        List<PreChatField> listC = ei0.b.c(databaseConversationWithRelated.h());
        List<DatabaseParticipantWithRelated> listG2 = databaseConversationWithRelated.g();
        List<DatabaseConversationEntryWithRelated> listB2 = databaseConversationWithRelated.b();
        ArrayList<Pair> arrayList4 = new ArrayList();
        for (DatabaseConversationEntryWithRelated databaseConversationEntryWithRelated2 : listB2) {
            List<DatabaseEntriesWithRelated> listD2 = databaseConversationEntryWithRelated2.d();
            if (listD2 == null) {
                listD2 = CollectionsKt.emptyList();
            }
            List<DatabaseEntriesWithRelated> list3 = listD2;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, i2)), i));
            for (Object obj2 : list3) {
                linkedHashMap2.put(databaseConversationEntryWithRelated2.getConversationEntry().getIdentifier(), obj2);
                endedAt = endedAt;
            }
            CollectionsKt.addAll(arrayList4, MapsKt.toList(linkedHashMap2));
            endedAt = endedAt;
            i = 16;
            i2 = 10;
        }
        Long l = endedAt;
        ArrayList arrayList5 = new ArrayList();
        for (Pair pair3 : arrayList4) {
            String str2 = (String) pair3.getFirst();
            DatabaseEntriesWithRelated databaseEntriesWithRelated2 = (DatabaseEntriesWithRelated) pair3.getSecond();
            DatabaseParticipantMenuWithRelated clientMenu2 = databaseEntriesWithRelated2.getClientMenu();
            Pair pair4 = clientMenu2 != null ? TuplesKt.to(databaseEntriesWithRelated2.getParticipant().getSubject(), th0.j.b(clientMenu2, str2)) : null;
            if (pair4 != null) {
                arrayList5.add(pair4);
            }
        }
        Map map2 = MapsKt.toMap(arrayList5);
        List<DatabaseParticipantWithRelated> list4 = listG2;
        ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
        for (DatabaseParticipantWithRelated databaseParticipantWithRelated2 : list4) {
            ParticipantClientMenu participantClientMenu2 = (ParticipantClientMenu) map2.get(databaseParticipantWithRelated2.getParticipant().getSubject());
            DatabaseParticipant participant2 = databaseParticipantWithRelated2.getParticipant();
            arrayList6.add(new CoreParticipant(participant2.getSubject(), participant2.getIsLocal(), participant2.getApp(), ParticipantRoleType.INSTANCE.enumValueOf(participant2.getRole()), participant2.getContext(), participant2.getDisplayName(), participantClientMenu2));
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : arrayList6) {
            Participant participant3 = (Participant) obj3;
            if (!participant3.isLocal()) {
                List<DatabaseActiveParticipant> listA = databaseConversationWithRelated.a();
                ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
                Iterator<T> it2 = listA.iterator();
                while (it2.hasNext()) {
                    arrayList8.add(((DatabaseActiveParticipant) it2.next()).getSubject());
                }
                if (arrayList8.contains(participant3.getSubject())) {
                }
            }
            arrayList7.add(obj3);
        }
        DatabaseConversationEntryWithRelated lastActivity = databaseConversationWithRelated.getLastActivity();
        ConversationEntry conversationEntryD3 = lastActivity != null ? g.d(lastActivity, databaseConversationWithRelated) : null;
        Long preChatSubmissionTimestamp = databaseConversationWithRelated.getConversation().getPreChatSubmissionTimestamp();
        DatabaseTermsAndConditions termsAndConditions = databaseConversationWithRelated.getConversation().getTermsAndConditions();
        TermsAndConditions termsAndConditionsB = termsAndConditions != null ? ei0.e.b(termsAndConditions) : null;
        int size = databaseConversationWithRelated.i().size();
        List<Modality> listA2 = databaseConversationWithRelated.getConversation().a();
        if (listA2 == null) {
            listA2 = CollectionsKt.emptyList();
        }
        Set mutableSet = CollectionsKt.toMutableSet(listA2);
        mutableSet.add(Modality.Messaging);
        return new CoreConversation(identifier, developerName, arrayList3, createdAt, l, conversationEntryD, conversationEntryD2, listC, arrayList7, conversationEntryD3, preChatSubmissionTimestamp, termsAndConditionsB, size, CollectionsKt.toList(mutableSet), databaseConversationWithRelated.getConversation().getModalityTransitionType(), a(databaseConversationWithRelated.a()));
    }

    @NotNull
    public static final List<Conversation> c(@NotNull List<DatabaseConversationWithRelated> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<DatabaseConversationWithRelated> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b((DatabaseConversationWithRelated) it.next()));
        }
        return arrayList;
    }
}
