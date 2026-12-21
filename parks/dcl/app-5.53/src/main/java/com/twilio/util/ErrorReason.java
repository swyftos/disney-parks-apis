package com.twilio.util;

import com.twilio.voice.EventKeys;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: TwilioException.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b)\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-¨\u0006."}, d2 = {"Lcom/twilio/util/ErrorReason;", "", EventKeys.VALUE_KEY, "", "description", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "getValue", "()I", "Unknown", "Cancelled", "Timeout", "MediaUploadError", "MediaFetchError", "TooManyAttachments", "UnsupportedEmailBodyContentType", "UnsupportedEmailHistoryContentType", "TransportDisconnected", "NetworkBecameUnreachable", "Unauthorized", "TokenExpired", "TokenUpdatedLocally", "TooManyRequests", "HostnameUnverified", "SslHandshakeError", "CloseMessageReceived", "CannotParse", "RetrierReachedMaxAttempsCount", "RetrierReachedMaxTime", "ContentTemplatesFetchError", "CommandRecoverableError", "CommandPermanentError", "NoContentSid", "ContentMediaDownloadError", "CreateClientError", "UpdateTokenError", "OpenStreamError", "OpenDocumentError", "OpenCollectionError", "MutateOperationAborted", "MutateCollectionItemNotFound", "MismatchedLastUserAccount", "ClientShutdown", "IteratorError", "shared-public_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum ErrorReason {
    Unknown(0, "Unknown error"),
    Cancelled(1, "Job was cancelled"),
    Timeout(2, "Timeout occurred"),
    MediaUploadError(3, "Media upload error"),
    MediaFetchError(4, "Media fetch error"),
    TooManyAttachments(5, "Too many attachments. See ConversationLimits.mediaAttachmentsCountLimit"),
    UnsupportedEmailBodyContentType(6, "Unsupported email body content type. See ConversationLimits.emailBodiesAllowedContentTypes"),
    UnsupportedEmailHistoryContentType(7, "Unsupported email history content type. See ConversationLimits.emailHistoriesAllowedContentTypes"),
    TransportDisconnected(8, "Transport has been disconnected"),
    NetworkBecameUnreachable(9, "Network became unreachable"),
    Unauthorized(10, "Unauthorized"),
    TokenExpired(11, "Token expired"),
    TokenUpdatedLocally(12, "Transport disconnected, token updated locally and will be used at reconnect"),
    TooManyRequests(13, "Request failed with 429 reply"),
    HostnameUnverified(14, "Failed on ssl handshake: CERTIFICATE_VERIFY_FAILED"),
    SslHandshakeError(15, "Failed on ssl handshake: UNAUTHORIZED"),
    CloseMessageReceived(16, "Twilsock received a close message from the server"),
    CannotParse(17, "Error parsing incoming message"),
    RetrierReachedMaxAttempsCount(18, "Retrier reached max attempts count"),
    RetrierReachedMaxTime(19, "Retrier reached max time"),
    ContentTemplatesFetchError(20, "Content templates fetch error"),
    CommandRecoverableError(21, "Command finished with recoverable error"),
    CommandPermanentError(22, "Command finished with permanent error"),
    NoContentSid(23, "Cannot return content data for this message, because contentSid is null"),
    ContentMediaDownloadError(24, "Media download error"),
    CreateClientError(25, "Create client error"),
    UpdateTokenError(26, "Update token error"),
    OpenStreamError(27, "Open stream error. Probably stream has been just removed remotely"),
    OpenDocumentError(28, "Open document error. Probably document has been just removed remotely"),
    OpenCollectionError(29, "Open map error. Probably map has been just removed remotely"),
    MutateOperationAborted(30, "Mutate operation has been aborted. Mutator returned `null` value"),
    MutateCollectionItemNotFound(31, "Mutate operation failed: Collection item not found"),
    MismatchedLastUserAccount(32, "Last user account does not match the current user account from twilio token. Create client with matching twilio token or set the useLastUserCache parameter to false."),
    ClientShutdown(33, "SyncClient already shutdown"),
    IteratorError(34, "Error while iterating over the collection");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String description;
    private final int value;

    public static EnumEntries<ErrorReason> getEntries() {
        return $ENTRIES;
    }

    ErrorReason(int i, String str) {
        this.value = i;
        this.description = str;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getValue() {
        return this.value;
    }
}
