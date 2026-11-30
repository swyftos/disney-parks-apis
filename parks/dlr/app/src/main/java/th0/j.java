package th0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.entries.ParticipantClientMenu;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import vh0.DatabaseOptionItem;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0000*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/entries/ParticipantClientMenu;", "", "entryId", "Lth0/i;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/entries/ParticipantClientMenu;Ljava/lang/String;)Lth0/i;", "Lth0/k;", "parentMessageIdentifier", "b", "(Lth0/k;Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/entries/ParticipantClientMenu;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseParticipantMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseParticipantMenu.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/event/DatabaseParticipantMenuKt\n+ 2 DatabaseOptionItem.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseOptionItemKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n54#2:43\n55#2:47\n25#2,27:48\n56#2:76\n1563#3:44\n1634#3,2:45\n1636#3:75\n1563#3:77\n1634#3,3:78\n*S KotlinDebug\n*F\n+ 1 DatabaseParticipantMenu.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/event/DatabaseParticipantMenuKt\n*L\n38#1:43\n38#1:47\n38#1:48,27\n38#1:76\n38#1:44\n38#1:45,2\n38#1:75\n41#1:77\n41#1:78,3\n*E\n"})
public final class j {
    @NotNull
    public static final i a(@NotNull ParticipantClientMenu participantClientMenu, @NotNull String str) {
        Intrinsics.checkNotNullParameter(participantClientMenu, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return new i(str);
    }

    @NotNull
    public static final ParticipantClientMenu b(@NotNull DatabaseParticipantMenuWithRelated databaseParticipantMenuWithRelated, @NotNull String str) {
        String str2;
        Object titleOptionItem;
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(databaseParticipantMenuWithRelated, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentMessageIdentifier");
        List<DatabaseOptionItem> listA = databaseParticipantMenuWithRelated.a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        for (DatabaseOptionItem databaseOptionItem : listA) {
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(OptionItem.SelectionsOptionItem.class))) {
                String optionId = databaseOptionItem.getOptionId();
                String optionValue = databaseOptionItem.getOptionValue();
                if (optionValue == null) {
                    optionValue = databaseOptionItem.getTitle();
                }
                titleOptionItem = new OptionItem.SelectionsOptionItem(optionId, str, optionValue);
                str2 = str;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ExperienceTypeOptionItem.class))) {
                List<Map<String, Object>> listA2 = databaseOptionItem.a();
                if (listA2 == null || (mapEmptyMap = (Map) CollectionsKt.firstOrNull(listA2)) == null) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
                str2 = str;
                titleOptionItem = new OptionItem.TypedOptionItem.ExperienceTypeOptionItem(databaseOptionItem.getOptionId(), str2, mapEmptyMap, null, 8, null);
            } else {
                str2 = str;
                String str3 = "";
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem.class))) {
                    String optionId2 = databaseOptionItem.getOptionId();
                    String title = databaseOptionItem.getTitle();
                    Object participantClientMenuOptionItem = new OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem(optionId2, str2, title == null ? "" : title, null, 8, null);
                    str2 = str2;
                    titleOptionItem = participantClientMenuOptionItem;
                } else {
                    String optionId3 = databaseOptionItem.getOptionId();
                    String title2 = databaseOptionItem.getTitle();
                    if (title2 == null) {
                        title2 = "";
                    }
                    TitleItem.DefaultTitleItem defaultTitleItem = new TitleItem.DefaultTitleItem(title2, null, 2, null);
                    String optionValue2 = databaseOptionItem.getOptionValue();
                    if (optionValue2 == null) {
                        String title3 = databaseOptionItem.getTitle();
                        if (title3 != null) {
                            str3 = title3;
                        }
                    } else {
                        str3 = optionValue2;
                    }
                    titleOptionItem = new OptionItem.TypedOptionItem.TitleOptionItem(optionId3, str2, defaultTitleItem, new TitleItem.DefaultTitleItem(str3, null, 2, null));
                }
            }
            arrayList.add((OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem) titleOptionItem);
            str = str2;
        }
        return new ParticipantClientMenu(arrayList);
    }
}
