package ki0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.EntryPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingWorkResultPayload;", "", "entryId", "Lki0/n;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/EntryPayload$RoutingWorkResultPayload;Ljava/lang/String;)Lki0/n;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class o {
    public static final DatabaseRoutingWorkResult a(EntryPayload.RoutingWorkResultPayload routingWorkResultPayload, String str) {
        Intrinsics.checkNotNullParameter(routingWorkResultPayload, "<this>");
        Intrinsics.checkNotNullParameter(str, "entryId");
        return new DatabaseRoutingWorkResult(routingWorkResultPayload.getId(), routingWorkResultPayload.getWorkType(), str);
    }
}
