package ai0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.result.RecordResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/RecordResult;", "", "parentEntryId", "Lai0/f;", "b", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/result/RecordResult;Ljava/lang/String;)Lai0/f;", "", "a", "(Ljava/util/List;)Ljava/util/List;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDatabaseRecordResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatabaseRecordResult.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/form/response/DatabaseRecordResultKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1563#2:37\n1634#2,3:38\n*S KotlinDebug\n*F\n+ 1 DatabaseRecordResult.kt\ncom/salesforce/android/smi/database/room/model/entryPayload/message/component/form/response/DatabaseRecordResultKt\n*L\n32#1:37\n32#1:38,3\n*E\n"})
public final class g {
    @JvmName(name = "databaseRecordResultAsModel")
    @NotNull
    public static final List<RecordResult> a(@Nullable List<f> list) {
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        List<f> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (f fVar : list2) {
            arrayList.add(new RecordResult(fVar.getRecordReferenceId(), fVar.getIsCreated(), fVar.getResultMessage()));
        }
        return arrayList;
    }

    @NotNull
    public static final f b(@NotNull RecordResult recordResult, @NotNull String str) {
        Intrinsics.checkNotNullParameter(recordResult, "<this>");
        Intrinsics.checkNotNullParameter(str, "parentEntryId");
        return new f(str, recordResult.getRecordReferenceId(), recordResult.isCreated(), recordResult.getResultMessage());
    }
}
