package apptentive.com.android.feedback.model.payloads;

import apptentive.com.android.core.TypeAliasesKt;
import apptentive.com.android.feedback.ApptentiveDefaultClient;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationPayload.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\f\b\u0002\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\tH\u0016R\u0015\u0010\u0005\u001a\u00060\u0006j\u0002`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lapptentive/com/android/feedback/model/payloads/ConversationPayload;", "Lapptentive/com/android/feedback/model/payloads/Payload;", "nonce", "", AssuranceConstants.SocketURLKeys.SESSION_ID, "clientCreatedAt", "", "Lapptentive/com/android/core/TimeInterval;", "clientCreatedAtUtcOffset", "", "(Ljava/lang/String;Ljava/lang/String;DI)V", "getClientCreatedAt", "()D", "getClientCreatedAtUtcOffset", "()I", "getSessionId", "()Ljava/lang/String;", "equals", "", "other", "", "hashCode", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ConversationPayload extends Payload {
    private final double clientCreatedAt;
    private final int clientCreatedAtUtcOffset;
    private final String sessionId;

    public /* synthetic */ ConversationPayload(String str, String str2, double d, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? ApptentiveDefaultClient.INSTANCE.getSessionId() : str2, (i2 & 4) != 0 ? TypeAliasesKt.getTimeSeconds() : d, (i2 & 8) != 0 ? TypeAliasesKt.getUtcOffset() : i);
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final double getClientCreatedAt() {
        return this.clientCreatedAt;
    }

    public final int getClientCreatedAtUtcOffset() {
        return this.clientCreatedAtUtcOffset;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationPayload(String str, String str2, double d, int i) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "nonce");
        Intrinsics.checkNotNullParameter(str2, AssuranceConstants.SocketURLKeys.SESSION_ID);
        this.sessionId = str2;
        this.clientCreatedAt = d;
        this.clientCreatedAtUtcOffset = i;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationPayload) || !super.equals(other)) {
            return false;
        }
        ConversationPayload conversationPayload = (ConversationPayload) other;
        return Intrinsics.areEqual(this.sessionId, conversationPayload.sessionId) && this.clientCreatedAt == conversationPayload.clientCreatedAt && this.clientCreatedAtUtcOffset == conversationPayload.clientCreatedAtUtcOffset;
    }

    @Override // apptentive.com.android.feedback.model.payloads.Payload
    public int hashCode() {
        return (((((super.hashCode() * 31) + this.sessionId.hashCode()) * 31) + Double.hashCode(this.clientCreatedAt)) * 31) + this.clientCreatedAtUtcOffset;
    }
}
