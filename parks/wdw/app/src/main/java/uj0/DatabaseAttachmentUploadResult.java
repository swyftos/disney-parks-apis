package uj0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadErrorType;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadResult;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadResultType;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: uj0.a, reason: from toString */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0016B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001a\u0010\u000e¨\u0006\u001e"}, d2 = {"Luj0/a;", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "resultType", "", "referenceId", "errorMessage", "errorType", "<init>", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "result", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "d", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "b", "Ljava/lang/String;", "c", "e", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseAttachmentUploadResult {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final AttachmentUploadResultType resultType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    private final String referenceId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final String errorMessage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    private final String errorType;

    /* JADX INFO: renamed from: uj0.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Luj0/a$a;", "", "<init>", "()V", "Luj0/a;", "databaseResult", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "a", "(Luj0/a;)Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: uj0.a$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final /* synthetic */ class C0051a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[AttachmentUploadResultType.values().length];
                try {
                    iArr[AttachmentUploadResultType.CompletedAttachmentUploadResult.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AttachmentUploadResultType.PendingAttachmentUploadResult.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AttachmentUploadResultType.ErrorAttachmentUploadResult.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:23:0x0049  */
        @NotNull
        public final AttachmentUploadResult a(@NotNull DatabaseAttachmentUploadResult databaseResult) throws NoWhenBranchMatchedException {
            UUID uuidRandomUUID;
            AttachmentUploadErrorType attachmentUploadErrorTypeValueOf;
            Intrinsics.checkNotNullParameter(databaseResult, "databaseResult");
            int i = C0051a.a[databaseResult.getResultType().ordinal()];
            if (i == 1) {
                return new AttachmentUploadResult.Completed();
            }
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                String errorType = databaseResult.getErrorType();
                if (errorType == null || (attachmentUploadErrorTypeValueOf = AttachmentUploadErrorType.valueOf(errorType)) == null) {
                    attachmentUploadErrorTypeValueOf = AttachmentUploadErrorType.InternalServerError;
                }
                return new AttachmentUploadResult.Error(databaseResult.getErrorMessage(), attachmentUploadErrorTypeValueOf);
            }
            String referenceId = databaseResult.getReferenceId();
            if (referenceId != null) {
                try {
                    uuidRandomUUID = UUID.fromString(referenceId);
                } catch (IllegalArgumentException unused) {
                    uuidRandomUUID = UUID.randomUUID();
                }
                if (uuidRandomUUID == null) {
                    uuidRandomUUID = UUID.randomUUID();
                }
            } else {
                uuidRandomUUID = UUID.randomUUID();
            }
            Intrinsics.checkNotNull(uuidRandomUUID);
            return new AttachmentUploadResult.Pending(uuidRandomUUID);
        }

        private Companion() {
        }
    }

    public DatabaseAttachmentUploadResult(@NotNull AttachmentUploadResultType attachmentUploadResultType, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(attachmentUploadResultType, "resultType");
        this.resultType = attachmentUploadResultType;
        this.referenceId = str;
        this.errorMessage = str2;
        this.errorType = str3;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getErrorType() {
        return this.errorType;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final AttachmentUploadResultType getResultType() {
        return this.resultType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseAttachmentUploadResult)) {
            return false;
        }
        DatabaseAttachmentUploadResult databaseAttachmentUploadResult = (DatabaseAttachmentUploadResult) other;
        return this.resultType == databaseAttachmentUploadResult.resultType && Intrinsics.areEqual(this.referenceId, databaseAttachmentUploadResult.referenceId) && Intrinsics.areEqual(this.errorMessage, databaseAttachmentUploadResult.errorMessage) && Intrinsics.areEqual(this.errorType, databaseAttachmentUploadResult.errorType);
    }

    public int hashCode() {
        int iHashCode = this.resultType.hashCode() * 31;
        String str = this.referenceId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorMessage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorType;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DatabaseAttachmentUploadResult(resultType=" + this.resultType + ", referenceId=" + this.referenceId + ", errorMessage=" + this.errorMessage + ", errorType=" + this.errorType + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DatabaseAttachmentUploadResult(@NotNull AttachmentUploadResult attachmentUploadResult) {
        Intrinsics.checkNotNullParameter(attachmentUploadResult, "result");
        boolean z = attachmentUploadResult instanceof AttachmentUploadResult.Error;
        this(attachmentUploadResult.getResultType(), attachmentUploadResult instanceof AttachmentUploadResult.Pending ? ((AttachmentUploadResult.Pending) attachmentUploadResult).getReferenceId().toString() : null, z ? ((AttachmentUploadResult.Error) attachmentUploadResult).getErrorMessage() : null, z ? ((AttachmentUploadResult.Error) attachmentUploadResult).getErrorType().name() : null);
    }
}
