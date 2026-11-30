package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/id/android/model/ReportingHeaders;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "HEADER_NAME_CLIENT_CAPABILITIES", C4Constants.LogDomain.DEFAULT, "HEADER_NAME_CONVERSATION_ID", "HEADER_NAME_ONEID_REPORTING", "HEADER_NAME_TRANSACTION_ID", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ReportingHeaders {
    public static final int $stable = 0;

    @NotNull
    public static final String HEADER_NAME_CLIENT_CAPABILITIES = "X-Identity-Client-Capabilities";

    @NotNull
    public static final String HEADER_NAME_CONVERSATION_ID = "conversation-id";

    @NotNull
    public static final String HEADER_NAME_ONEID_REPORTING = "oneid-reporting";

    @NotNull
    public static final String HEADER_NAME_TRANSACTION_ID = "correlation-id";

    @NotNull
    public static final ReportingHeaders INSTANCE = new ReportingHeaders();

    private ReportingHeaders() {
    }
}
