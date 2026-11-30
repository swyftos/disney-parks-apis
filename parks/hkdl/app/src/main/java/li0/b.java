package li0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.StaticContentFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0000*\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$CancelActionFormat;", "", "messageId", "Lli0/a;", "a", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$CancelActionFormat;Ljava/lang/String;)Lli0/a;", "b", "(Lli0/a;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/format/StaticContentFormat$CancelActionFormat;", "database_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b {
    public static final DatabaseCancelAction a(StaticContentFormat.CancelActionFormat cancelActionFormat, String str) {
        Intrinsics.checkNotNullParameter(cancelActionFormat, "<this>");
        Intrinsics.checkNotNullParameter(str, "messageId");
        return new DatabaseCancelAction(str, null, cancelActionFormat.getSequenceId(), cancelActionFormat.getTimestamp(), 2, null);
    }

    public static final StaticContentFormat.CancelActionFormat b(DatabaseCancelAction databaseCancelAction) {
        Intrinsics.checkNotNullParameter(databaseCancelAction, "<this>");
        return new StaticContentFormat.CancelActionFormat(databaseCancelAction.getSequenceId(), databaseCancelAction.getTimestamp());
    }
}
