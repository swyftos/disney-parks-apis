package fi0;

import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b*\b\u0012\u0004\u0012\u00020\u00000\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u000b\u001a\u00020\u0000*\u00020\u0005H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\b*\b\u0012\u0004\u0012\u00020\u00050\bH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListValue;", "Ljava/util/UUID;", "conversationId", "", "parentChoiceListId", "Lfi0/a;", "a", "(Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListValue;Ljava/util/UUID;Ljava/lang/String;)Lfi0/a;", "", "b", "(Ljava/util/List;Ljava/util/UUID;Ljava/lang/String;)Ljava/util/List;", "c", "(Lfi0/a;)Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListValue;", "d", "(Ljava/util/List;)Ljava/util/List;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseChoiceListValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseChoiceListValue.kt\ncom/salesforce/android/smi/database/room/model/prechat/choicelist/DatabaseChoiceListValueKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1563#2:65\n1634#2,3:66\n1563#2:69\n1634#2,3:70\n*S KotlinDebug\n*F\n+ 1 DatabaseChoiceListValue.kt\ncom/salesforce/android/smi/database/room/model/prechat/choicelist/DatabaseChoiceListValueKt\n*L\n50#1:65\n50#1:66,3\n63#1:69\n63#1:70,3\n*E\n"})
public final class b {
    @NotNull
    public static final DatabaseChoiceListValue a(@NotNull ChoiceListValue choiceListValue, @NotNull UUID uuid, @NotNull String str) {
        Intrinsics.checkNotNullParameter(choiceListValue, "<this>");
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        Intrinsics.checkNotNullParameter(str, "parentChoiceListId");
        return new DatabaseChoiceListValue(choiceListValue.getOrder(), choiceListValue.getChoiceListValueName(), choiceListValue.getChoiceListValueId(), choiceListValue.isDefaultValue(), choiceListValue.getLabel(), str, uuid);
    }

    @NotNull
    public static final List<DatabaseChoiceListValue> b(@NotNull List<ChoiceListValue> list, @NotNull UUID uuid, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(uuid, "conversationId");
        Intrinsics.checkNotNullParameter(str, "parentChoiceListId");
        List<ChoiceListValue> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(a((ChoiceListValue) it.next(), uuid, str));
        }
        return arrayList;
    }

    @NotNull
    public static final ChoiceListValue c(@NotNull DatabaseChoiceListValue databaseChoiceListValue) {
        Intrinsics.checkNotNullParameter(databaseChoiceListValue, "<this>");
        return new ChoiceListValue(databaseChoiceListValue.getOrder(), databaseChoiceListValue.getChoiceListValueName(), databaseChoiceListValue.getChoiceListValueId(), databaseChoiceListValue.getIsDefaultValue(), databaseChoiceListValue.getLabel());
    }

    @NotNull
    public static final List<ChoiceListValue> d(@NotNull List<DatabaseChoiceListValue> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<DatabaseChoiceListValue> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(c((DatabaseChoiceListValue) it.next()));
        }
        return arrayList;
    }
}
