package th0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.event.ParticipantChangedOperation;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.modality.Modality;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u000e\u0010\u0011R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, d2 = {"Lth0/f;", "", "", "entryId", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;", "operation", "displayName", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/modality/Modality;", "supportedModalities", "", "unitId", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;Ljava/lang/String;Ljava/util/List;J)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;", "c", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/event/ParticipantChangedOperation;", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", "J", "()J", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String entryId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final ParticipantChangedOperation operation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final String displayName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private final List<Modality> supportedModalities;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long unitId;

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull String str, @NotNull ParticipantChangedOperation participantChangedOperation, @NotNull String str2, @Nullable List<? extends Modality> list, long j) {
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(participantChangedOperation, "operation");
        Intrinsics.checkNotNullParameter(str2, "displayName");
        this.entryId = str;
        this.operation = participantChangedOperation;
        this.displayName = str2;
        this.supportedModalities = list;
        this.unitId = j;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEntryId() {
        return this.entryId;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ParticipantChangedOperation getOperation() {
        return this.operation;
    }

    @Nullable
    public final List<Modality> d() {
        return this.supportedModalities;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getUnitId() {
        return this.unitId;
    }

    public /* synthetic */ f(String str, ParticipantChangedOperation participantChangedOperation, String str2, List list, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, participantChangedOperation, str2, (i & 8) != 0 ? null : list, (i & 16) != 0 ? 0L : j);
    }
}
