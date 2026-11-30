package com.twilio.twilsock.util;

import com.twilio.twilsock.client.Status;
import com.twilio.util.ErrorInfo;
import com.twilio.util.ErrorReason;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: commonUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"toErrorInfo", "Lcom/twilio/util/ErrorInfo;", "Lcom/twilio/twilsock/client/Status;", "reason", "Lcom/twilio/util/ErrorReason;", "twilsock_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class CommonUtilsKt {
    public static /* synthetic */ ErrorInfo toErrorInfo$default(Status status, ErrorReason errorReason, int i, Object obj) {
        if ((i & 1) != 0) {
            errorReason = ErrorReason.Unknown;
        }
        return toErrorInfo(status, errorReason);
    }

    public static final ErrorInfo toErrorInfo(Status status, ErrorReason reason) {
        Intrinsics.checkNotNullParameter(status, "<this>");
        Intrinsics.checkNotNullParameter(reason, "reason");
        int code = status.getCode();
        Integer errorCode = status.getErrorCode();
        int iIntValue = errorCode != null ? errorCode.intValue() : 0;
        String status2 = status.getStatus();
        String description = status.getDescription();
        if (description == null) {
            description = "";
        }
        return new ErrorInfo(reason, code, iIntValue, status2, description);
    }
}
