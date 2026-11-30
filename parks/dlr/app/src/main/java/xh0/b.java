package xh0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.error.ErrorDetails;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a!\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "Lxh0/a;", "", "errorCode", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/error/ErrorDetails;", "b", "(Ljava/util/List;Ljava/lang/String;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/error/ErrorDetails;", "entryId", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/error/ErrorDetails;Ljava/lang/String;)Ljava/util/List;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseErrorDetail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseErrorDetail.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/errorMessage/DatabaseErrorDetailKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1563#2:40\n1634#2,3:41\n1563#2:44\n1634#2,3:45\n*S KotlinDebug\n*F\n+ 1 DatabaseErrorDetail.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/errorMessage/DatabaseErrorDetailKt\n*L\n29#1:40\n29#1:41,3\n33#1:44\n33#1:45,3\n*E\n"})
public final class b {
    @NotNull
    public static final List<DatabaseErrorDetail> a(@NotNull ErrorDetails errorDetails, @NotNull String str) {
        Intrinsics.checkNotNullParameter(errorDetails, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        List<String> errorMessages = errorDetails.getErrorMessages();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(errorMessages, 10));
        Iterator<T> it = errorMessages.iterator();
        while (it.hasNext()) {
            arrayList.add(new DatabaseErrorDetail(str, (String) it.next(), 0L, 4, null));
        }
        return arrayList;
    }

    @NotNull
    public static final ErrorDetails b(@NotNull List<DatabaseErrorDetail> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, "errorCode");
        List<DatabaseErrorDetail> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((DatabaseErrorDetail) it.next()).getErrorMessage());
        }
        return new ErrorDetails(str, arrayList);
    }
}
