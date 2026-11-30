package com.disney.wdpro.opp.dine.data.services.util;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"CONNECTION_TIMEOUT_MILLISECONDS", "", "CONVERSATION_ID_HEADER_KEY", "", "CORRELATION_ID_HEADER_KEY", "APP_VERSION_HEADER_KEY", "NEW_RELIC_SESSION_ID_HEADER_KEY", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class RequestConstantsKt {

    @NotNull
    public static final String APP_VERSION_HEADER_KEY = "X-Disney-Internal-MobileOrder-App-Version";
    public static final int CONNECTION_TIMEOUT_MILLISECONDS = 60000;

    @NotNull
    public static final String CONVERSATION_ID_HEADER_KEY = "X-Conversation-Id";

    @NotNull
    public static final String CORRELATION_ID_HEADER_KEY = "X-Correlation-ID";

    @NotNull
    public static final String NEW_RELIC_SESSION_ID_HEADER_KEY = "x-disney-internal-new-relic-session-id";
}
