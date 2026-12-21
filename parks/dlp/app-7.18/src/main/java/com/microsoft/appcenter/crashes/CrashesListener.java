package com.microsoft.appcenter.crashes;

import com.microsoft.appcenter.crashes.ingestion.models.ErrorAttachmentLog;
import com.microsoft.appcenter.crashes.model.ErrorReport;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
public interface CrashesListener {
    Iterable<ErrorAttachmentLog> getErrorAttachments(ErrorReport errorReport);

    void onBeforeSending(ErrorReport errorReport);

    void onSendingFailed(ErrorReport errorReport, Exception exc);

    void onSendingSucceeded(ErrorReport errorReport);

    boolean shouldAwaitUserConfirmation();

    boolean shouldProcess(ErrorReport errorReport);
}
