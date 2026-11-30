package wh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.Citation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedDetails;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.citations.CitedReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0006H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\t*\b\u0012\u0004\u0012\u00020\u00060\tH\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/Citation;", "", "entryId", "Lwh0/a;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/Citation;Ljava/lang/String;)Lwh0/a;", "Lwh0/c;", "b", "(Lwh0/c;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/citations/Citation;", "", "c", "(Ljava/util/List;)Ljava/util/List;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseCitation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseCitation.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/citation/DatabaseCitationKt\n+ 2 DatabaseCitedDetails.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/citation/DatabaseCitedDetailsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n42#2,3:49\n1563#3:52\n1634#3,3:53\n*S KotlinDebug\n*F\n+ 1 DatabaseCitation.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/citation/DatabaseCitationKt\n*L\n44#1:49,3\n47#1:52\n47#1:53,3\n*E\n"})
public final class b {
    @NotNull
    public static final DatabaseCitation a(@NotNull Citation citation, @NotNull String str) {
        Intrinsics.checkNotNullParameter(citation, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return new DatabaseCitation(str, 0L, 2, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final Citation b(@NotNull DatabaseCitationWithRelated databaseCitationWithRelated) throws NoWhenBranchMatchedException {
        CitedDetails.InlineMetadataCitedDetails inlineMetadataCitedDetails;
        Intrinsics.checkNotNullParameter(databaseCitationWithRelated, "<this>");
        CitedReference.LinkCitedReference linkCitedReferenceB = j.b(databaseCitationWithRelated.getCitedReference());
        DatabaseCitedDetailsWithRelated citedDetails = databaseCitationWithRelated.getCitedDetails();
        if (citedDetails != null) {
            if (e.a.a[citedDetails.getEntity().getCitedDetailsType().ordinal()] != 1) {
                throw new NoWhenBranchMatchedException();
            }
            inlineMetadataCitedDetails = new CitedDetails.InlineMetadataCitedDetails(h.d(citedDetails.b()));
        } else {
            inlineMetadataCitedDetails = null;
        }
        return new Citation(linkCitedReferenceB, inlineMetadataCitedDetails);
    }

    @NotNull
    public static final List<Citation> c(@NotNull List<DatabaseCitationWithRelated> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<DatabaseCitationWithRelated> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(b((DatabaseCitationWithRelated) it.next()));
        }
        return arrayList;
    }
}
