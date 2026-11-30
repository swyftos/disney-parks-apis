package th0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.RoutingType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.routing.RoutingFailureType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingResultPayload;", "", "entryId", "Lth0/l;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingResultPayload;Ljava/lang/String;)Lth0/l;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class m {
    @NotNull
    public static final DatabaseRoutingResult a(@NotNull EntryPayload.RoutingResultPayload routingResultPayload, @NotNull String str) {
        Intrinsics.checkNotNullParameter(routingResultPayload, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        String id = routingResultPayload.getId();
        String recordId = routingResultPayload.getRecordId();
        if (recordId == null) {
            recordId = "";
        }
        RoutingFailureType failureType = routingResultPayload.getFailureType();
        RoutingType routingType = routingResultPayload.getRoutingType();
        String failureReason = routingResultPayload.getFailureReason();
        if (failureReason == null) {
            failureReason = "";
        }
        return new DatabaseRoutingResult(id, recordId, failureType, routingType, failureReason, routingResultPayload.getEstimatedWaitTime(), str);
    }
}
