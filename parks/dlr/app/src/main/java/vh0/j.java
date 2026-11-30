package vh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\n*\b\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "", "parentEntryId", "", "index", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;", "formatType", "Lvh0/i;", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;Ljava/lang/String;ILcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;)Lvh0/i;", "", "a", "(Ljava/util/List;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/MessageFormat$FormatType;)Ljava/util/List;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseOptionItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseOptionItem.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseOptionItemKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n25#1,27:91\n1563#2:88\n1634#2,2:89\n1636#2:118\n1573#2:120\n1604#2,4:121\n1#3:119\n*S KotlinDebug\n*F\n+ 1 DatabaseOptionItem.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseOptionItemKt\n*L\n55#1:91,27\n54#1:88\n54#1:89,2\n54#1:118\n86#1:120\n86#1:121,4\n*E\n"})
public final class j {
    @NotNull
    public static final List<DatabaseOptionItem> a(@NotNull List<? extends OptionItem> list, @NotNull String str, @NotNull MessageFormat.FormatType formatType) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        Intrinsics.checkNotNullParameter(formatType, "formatType");
        List<? extends OptionItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(b((OptionItem) obj, str, i, formatType));
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    @NotNull
    public static final DatabaseOptionItem b(@NotNull OptionItem optionItem, @NotNull String str, int i, @NotNull MessageFormat.FormatType formatType) {
        String str2;
        String title;
        OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem;
        String str3;
        OptionItem.TypedOptionItem.ExperienceTypeOptionItem experienceTypeOptionItem;
        Map<String, Object> values;
        TitleItem optionValue;
        String title2;
        Intrinsics.checkNotNullParameter(optionItem, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        Intrinsics.checkNotNullParameter(formatType, "formatType");
        String optionId = optionItem.getOptionId();
        List listListOf = null;
        if (!(optionItem instanceof OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem)) {
            if (optionItem instanceof OptionItem.TypedOptionItem.TitleOptionItem) {
                title = ((OptionItem.TypedOptionItem.TitleOptionItem) optionItem).getTitleItem().getTitle();
            } else {
                str2 = null;
            }
            if (optionItem instanceof OptionItem.TypedOptionItem.TitleOptionItem) {
                titleOptionItem = (OptionItem.TypedOptionItem.TitleOptionItem) optionItem;
            } else {
                titleOptionItem = null;
            }
            if (titleOptionItem != null || (optionValue = titleOptionItem.getOptionValue()) == null || (title2 = optionValue.getTitle()) == null) {
                str3 = str2;
            } else {
                str3 = title2;
            }
            if (optionItem instanceof OptionItem.TypedOptionItem.ExperienceTypeOptionItem) {
                experienceTypeOptionItem = (OptionItem.TypedOptionItem.ExperienceTypeOptionItem) optionItem;
            } else {
                experienceTypeOptionItem = null;
            }
            if (experienceTypeOptionItem != null && (values = experienceTypeOptionItem.getValues()) != null) {
                listListOf = CollectionsKt.listOf(values);
            }
            return new DatabaseOptionItem(optionId, str2, formatType, i, str3, listListOf, str);
        }
        title = ((OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem) optionItem).getTitle();
        str2 = title;
        if (optionItem instanceof OptionItem.TypedOptionItem.TitleOptionItem) {
            titleOptionItem = (OptionItem.TypedOptionItem.TitleOptionItem) optionItem;
        } else {
            titleOptionItem = null;
        }
        if (titleOptionItem != null) {
            str3 = str2;
        } else {
            str3 = str2;
        }
        if (optionItem instanceof OptionItem.TypedOptionItem.ExperienceTypeOptionItem) {
            experienceTypeOptionItem = (OptionItem.TypedOptionItem.ExperienceTypeOptionItem) optionItem;
        } else {
            experienceTypeOptionItem = null;
        }
        if (experienceTypeOptionItem != null) {
            listListOf = CollectionsKt.listOf(values);
        }
        return new DatabaseOptionItem(optionId, str2, formatType, i, str3, listListOf, str);
    }
}
