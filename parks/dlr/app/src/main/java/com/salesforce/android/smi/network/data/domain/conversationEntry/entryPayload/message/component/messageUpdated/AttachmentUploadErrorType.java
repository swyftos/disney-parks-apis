package com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.messageUpdated;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/messageUpdated/AttachmentUploadErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "StorageLimitExceeded", "AttachmentTooLarge", "AttachmentNotFound", "AttachmentUploadNotEnabled", "AttachmentUploadNotAllowed", "InternalServerError", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum AttachmentUploadErrorType {
    StorageLimitExceeded,
    AttachmentTooLarge,
    AttachmentNotFound,
    AttachmentUploadNotEnabled,
    AttachmentUploadNotAllowed,
    InternalServerError;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<AttachmentUploadErrorType> getEntries() {
        return $ENTRIES;
    }
}
