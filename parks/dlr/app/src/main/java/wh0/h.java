package wh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedInlineMetadata;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006*\b\u0012\u0004\u0012\u00020\u00000\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0000*\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedInlineMetadata;", "", "parentId", "Lwh0/g;", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedInlineMetadata;J)Lwh0/g;", "", "a", "(Ljava/util/List;J)Ljava/util/List;", "c", "(Lwh0/g;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/CitedInlineMetadata;", "d", "(Ljava/util/List;)Ljava/util/List;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseCitedInlineMetadata.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseCitedInlineMetadata.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/citation/DatabaseCitedInlineMetadataKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1563#2:44\n1634#2,3:45\n1563#2:48\n1634#2,3:49\n*S KotlinDebug\n*F\n+ 1 DatabaseCitedInlineMetadata.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/citation/DatabaseCitedInlineMetadataKt\n*L\n38#1:44\n38#1:45,3\n42#1:48\n42#1:49,3\n*E\n"})
public final class h {
    @NotNull
    public static final List<DatabaseCitedInlineMetadata> a(@NotNull List<CitedInlineMetadata> list, long j) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<CitedInlineMetadata> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b((CitedInlineMetadata) it.next(), j));
        }
        return arrayList;
    }

    @NotNull
    public static final DatabaseCitedInlineMetadata b(@NotNull CitedInlineMetadata citedInlineMetadata, long j) {
        Intrinsics.checkNotNullParameter(citedInlineMetadata, "<this>");
        return new DatabaseCitedInlineMetadata(j, citedInlineMetadata.getClaim(), citedInlineMetadata.getCitedLocationOffset(), 0L, 8, null);
    }

    @NotNull
    public static final CitedInlineMetadata c(@NotNull DatabaseCitedInlineMetadata databaseCitedInlineMetadata) {
        Intrinsics.checkNotNullParameter(databaseCitedInlineMetadata, "<this>");
        return new CitedInlineMetadata(databaseCitedInlineMetadata.getClaim(), databaseCitedInlineMetadata.getCitedLocationOffset());
    }

    @NotNull
    public static final List<CitedInlineMetadata> d(@NotNull List<DatabaseCitedInlineMetadata> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<DatabaseCitedInlineMetadata> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(c((DatabaseCitedInlineMetadata) it.next()));
        }
        return arrayList;
    }
}
