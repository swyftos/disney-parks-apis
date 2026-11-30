package vh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import java.util.ArrayList;
import java.util.Iterator;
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

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0000*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\n*\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$TitleItemWithInteractions;", "", "entryId", "Lvh0/g;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$TitleItemWithInteractions;Ljava/lang/String;)Lvh0/g;", "Lvh0/h;", "parentEntryId", "b", "(Lvh0/h;Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/titleItem/TitleItem$TitleItemWithInteractions;", "", "c", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseItemWIthInteractions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseItemWIthInteractions.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseItemWIthInteractionsKt\n+ 2 DatabaseOptionItem.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseOptionItemKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n54#2:60\n55#2:64\n25#2,27:65\n56#2:93\n1563#3:61\n1634#3,2:62\n1636#3:92\n1563#3:94\n1634#3,3:95\n*S KotlinDebug\n*F\n+ 1 DatabaseItemWIthInteractions.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseItemWIthInteractionsKt\n*L\n54#1:60\n54#1:64\n54#1:65,27\n54#1:93\n54#1:61\n54#1:62,2\n54#1:92\n58#1:94\n58#1:95,3\n*E\n"})
public final class f {
    @NotNull
    public static final DatabaseItemWithInteractions a(@NotNull TitleItem.TitleItemWithInteractions titleItemWithInteractions, @NotNull String str) {
        Intrinsics.checkNotNullParameter(titleItemWithInteractions, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return new DatabaseItemWithInteractions(str, titleItemWithInteractions.getTitleItem().getTitle(), titleItemWithInteractions.getTitleItem().getSubTitle(), titleItemWithInteractions.getTitleItem().getImageId(), 0L, 16, null);
    }

    @NotNull
    public static final TitleItem.TitleItemWithInteractions b(@NotNull DatabaseItemWithInteractionsWithRelated databaseItemWithInteractionsWithRelated, @NotNull String str) {
        String str2;
        Object titleOptionItem;
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(databaseItemWithInteractionsWithRelated, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        TitleItem.TitleImageItem titleImageItem = new TitleItem.TitleImageItem(databaseItemWithInteractionsWithRelated.getItemWithInteractions().getImageId(), databaseItemWithInteractionsWithRelated.getItemWithInteractions().getTitle(), databaseItemWithInteractionsWithRelated.getItemWithInteractions().getSubTitle());
        List<DatabaseOptionItem> listA = databaseItemWithInteractionsWithRelated.a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        for (DatabaseOptionItem databaseOptionItem : listA) {
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.TitleOptionItem.class);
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
                boolean zAreEqual = Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem.class));
                String str3 = "";
                if (zAreEqual) {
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
            arrayList.add((OptionItem.TypedOptionItem.TitleOptionItem) titleOptionItem);
            str = str2;
        }
        return new TitleItem.TitleItemWithInteractions(titleImageItem, arrayList);
    }

    @NotNull
    public static final List<TitleItem.TitleItemWithInteractions> c(@NotNull List<DatabaseItemWithInteractionsWithRelated> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        List<DatabaseItemWithInteractionsWithRelated> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b((DatabaseItemWithInteractionsWithRelated) it.next(), str));
        }
        return arrayList;
    }
}
