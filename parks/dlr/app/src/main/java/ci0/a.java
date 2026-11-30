package ci0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.AbstractStreamingToken;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingTokenType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.StreamingTokenValidationResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0081\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0012R\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\f\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\b8\u0016X\u0097\u0004¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010\u0012R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b\u001e\u0010\u0012R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\u001a\u0010/¨\u00060"}, d2 = {"Lci0/a;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/AbstractStreamingToken;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenType;", "tokenType", "", "sequenceNumber", "", "timestamp", "", "targetMessageIdentifier", "batchNumber", "turnId", "text", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenValidationResult;", "streamingTokenValidationResult", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenType;IJLjava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenValidationResult;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenType;", "getTokenType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenType;", "b", "I", "getSequenceNumber", "c", "J", "getTimestamp", "()J", "d", "Ljava/lang/String;", "getTargetMessageIdentifier", "e", "getBatchNumber", "f", "getTurnId", "g", "h", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenValidationResult;", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/streamingToken/StreamingTokenValidationResult;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class a implements AbstractStreamingToken {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final StreamingTokenType tokenType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int sequenceNumber;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long timestamp;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final String targetMessageIdentifier;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int batchNumber;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final String turnId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private final String text;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private final StreamingTokenValidationResult streamingTokenValidationResult;

    public a(@NotNull StreamingTokenType streamingTokenType, int i, long j, @NotNull String str, int i2, @NotNull String str2, @Nullable String str3, @Nullable StreamingTokenValidationResult streamingTokenValidationResult) {
        Intrinsics.checkNotNullParameter(streamingTokenType, "tokenType");
        Intrinsics.checkNotNullParameter(str, "targetMessageIdentifier");
        Intrinsics.checkNotNullParameter(str2, "turnId");
        this.tokenType = streamingTokenType;
        this.sequenceNumber = i;
        this.timestamp = j;
        this.targetMessageIdentifier = str;
        this.batchNumber = i2;
        this.turnId = str2;
        this.text = str3;
        this.streamingTokenValidationResult = streamingTokenValidationResult;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final StreamingTokenValidationResult getStreamingTokenValidationResult() {
        return this.streamingTokenValidationResult;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof a)) {
            return false;
        }
        a aVar = (a) other;
        return this.tokenType == aVar.tokenType && this.sequenceNumber == aVar.sequenceNumber && this.timestamp == aVar.timestamp && Intrinsics.areEqual(this.targetMessageIdentifier, aVar.targetMessageIdentifier) && this.batchNumber == aVar.batchNumber && Intrinsics.areEqual(this.turnId, aVar.turnId) && Intrinsics.areEqual(this.text, aVar.text) && Intrinsics.areEqual(this.streamingTokenValidationResult, aVar.streamingTokenValidationResult);
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.AbstractStreamingToken
    public int getBatchNumber() {
        return this.batchNumber;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.AbstractStreamingToken
    public int getSequenceNumber() {
        return this.sequenceNumber;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.AbstractStreamingToken
    @NotNull
    public String getTargetMessageIdentifier() {
        return this.targetMessageIdentifier;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.AbstractStreamingToken
    public long getTimestamp() {
        return this.timestamp;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.AbstractStreamingToken
    @NotNull
    public StreamingTokenType getTokenType() {
        return this.tokenType;
    }

    @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.streamingToken.AbstractStreamingToken
    @NotNull
    public String getTurnId() {
        return this.turnId;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.tokenType.hashCode() * 31) + Integer.hashCode(this.sequenceNumber)) * 31) + Long.hashCode(this.timestamp)) * 31) + this.targetMessageIdentifier.hashCode()) * 31) + Integer.hashCode(this.batchNumber)) * 31) + this.turnId.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        StreamingTokenValidationResult streamingTokenValidationResult = this.streamingTokenValidationResult;
        return iHashCode2 + (streamingTokenValidationResult != null ? streamingTokenValidationResult.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String string;
        String targetMessageIdentifier = getTargetMessageIdentifier();
        StreamingTokenType tokenType = getTokenType();
        int sequenceNumber = getSequenceNumber();
        StreamingTokenValidationResult streamingTokenValidationResult = this.streamingTokenValidationResult;
        if (streamingTokenValidationResult == null || (string = streamingTokenValidationResult.toString()) == null) {
            string = "";
        }
        return "targetMessageId: " + targetMessageIdentifier + ", tokenType: " + tokenType + ", sequenceNumber: " + sequenceNumber + string;
    }
}
