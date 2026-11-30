package vh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.attachment.FileAsset;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.titleItem.TitleItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0000*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat$CarouselFormat;", "", "entryId", "Lvh0/c;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat$CarouselFormat;Ljava/lang/String;)Lvh0/c;", "Lvh0/e;", "parentEntryId", "b", "(Lvh0/e;Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/ChoicesFormat$CarouselFormat;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseCarousel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseCarousel.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseCarouselKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 DatabaseAttachment.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseAttachmentKt\n*L\n1#1,59:1\n1563#2:60\n1634#2,3:61\n1563#2:64\n1634#2,3:65\n1563#2:69\n1634#2,2:70\n1636#2:110\n1563#2:111\n1634#2,3:112\n99#3:68\n58#3,38:72\n*S KotlinDebug\n*F\n+ 1 DatabaseCarousel.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/DatabaseCarouselKt\n*L\n39#1:60\n39#1:61,3\n44#1:64\n44#1:65,3\n51#1:69\n51#1:70,2\n51#1:110\n56#1:111\n56#1:112,3\n51#1:68\n51#1:72,38\n*E\n"})
public final class d {
    @NotNull
    public static final c a(@NotNull ChoicesFormat.CarouselFormat carouselFormat, @NotNull String str) {
        Intrinsics.checkNotNullParameter(carouselFormat, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return new c(str);
    }

    @NotNull
    public static final ChoicesFormat.CarouselFormat b(@NotNull DatabaseCarouselWithRelated databaseCarouselWithRelated, @NotNull String str) {
        Intrinsics.checkNotNullParameter(databaseCarouselWithRelated, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        List<TitleItem.TitleItemWithInteractions> listC = f.c(databaseCarouselWithRelated.b(), str);
        List<DatabaseAttachment> listA = databaseCarouselWithRelated.a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        for (DatabaseAttachment databaseAttachment : listA) {
            arrayList.add(new FileAsset.ImageAsset.CarouselImage(new FileAsset.GenericAsset(databaseAttachment.getId(), databaseAttachment.getParentEntryId(), databaseAttachment.getUrl(), databaseAttachment.getName(), null, databaseAttachment.getMimeType(), databaseAttachment.g())));
        }
        return new ChoicesFormat.CarouselFormat(listC, arrayList);
    }
}
