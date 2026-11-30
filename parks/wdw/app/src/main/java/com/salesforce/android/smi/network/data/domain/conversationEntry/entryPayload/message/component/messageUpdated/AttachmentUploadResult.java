package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated;

import com.squareup.moshi.JsonClass;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "", "resultType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "getResultType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "Completed", "Pending", "Error", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult$Completed;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult$Error;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult$Pending;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AttachmentUploadResult {

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult$Completed;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "<init>", "()V", "resultType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "getResultType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Completed implements AttachmentUploadResult {

        @NotNull
        private final AttachmentUploadResultType resultType = AttachmentUploadResultType.CompletedAttachmentUploadResult;

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadResult
        @NotNull
        public AttachmentUploadResultType getResultType() {
            return this.resultType;
        }
    }

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult$Pending;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "referenceId", "Ljava/util/UUID;", "<init>", "(Ljava/util/UUID;)V", "getReferenceId", "()Ljava/util/UUID;", "resultType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "getResultType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Pending implements AttachmentUploadResult {

        @NotNull
        private final UUID referenceId;

        @NotNull
        private final AttachmentUploadResultType resultType;

        /* JADX WARN: Illegal instructions before constructor call */
        public Pending() {
            UUID uuid = null;
            this(uuid, 1, uuid);
        }

        @NotNull
        public final UUID getReferenceId() {
            return this.referenceId;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadResult
        @NotNull
        public AttachmentUploadResultType getResultType() {
            return this.resultType;
        }

        public Pending(@NotNull UUID uuid) {
            Intrinsics.checkNotNullParameter(uuid, "referenceId");
            this.referenceId = uuid;
            this.resultType = AttachmentUploadResultType.PendingAttachmentUploadResult;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Pending(UUID uuid, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                uuid = UUID.randomUUID();
                Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID(...)");
            }
            this(uuid);
        }
    }

    @NotNull
    AttachmentUploadResultType getResultType();

    @JsonClass(generateAdapter = true)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult$Error;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResult;", "errorMessage", "", "errorType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadErrorType;", "<init>", "(Ljava/lang/String;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadErrorType;)V", "getErrorMessage", "()Ljava/lang/String;", "getErrorType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadErrorType;", "resultType", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "getResultType", "()Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadResultType;", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error implements AttachmentUploadResult {

        @Nullable
        private final String errorMessage;

        @NotNull
        private final AttachmentUploadErrorType errorType;

        @NotNull
        private final AttachmentUploadResultType resultType;

        public Error(@Nullable String str, @NotNull AttachmentUploadErrorType attachmentUploadErrorType) {
            Intrinsics.checkNotNullParameter(attachmentUploadErrorType, "errorType");
            this.errorMessage = str;
            this.errorType = attachmentUploadErrorType;
            this.resultType = AttachmentUploadResultType.ErrorAttachmentUploadResult;
        }

        @Nullable
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        public final AttachmentUploadErrorType getErrorType() {
            return this.errorType;
        }

        @Override // com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated.AttachmentUploadResult
        @NotNull
        public AttachmentUploadResultType getResultType() {
            return this.resultType;
        }

        public /* synthetic */ Error(String str, AttachmentUploadErrorType attachmentUploadErrorType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, attachmentUploadErrorType);
        }
    }
}
