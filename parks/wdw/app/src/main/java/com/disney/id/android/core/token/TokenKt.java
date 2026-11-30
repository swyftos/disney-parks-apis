package com.disney.id.android.core.token;

import com.couchbase.lite.internal.core.C4Constants;
import java.time.Instant;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a\b\u0010\u0003\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, d2 = {"FUTURE_CREATED_AT_TOLERANCE_MILLIS", C4Constants.LogDomain.DEFAULT, "MILLIS_PER_SECOND", "currentEpochSecond", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TokenKt {
    private static final long FUTURE_CREATED_AT_TOLERANCE_MILLIS = 5000;
    private static final long MILLIS_PER_SECOND = 1000;

    /* JADX INFO: Access modifiers changed from: private */
    public static final long currentEpochSecond() {
        return Instant.now().getEpochSecond();
    }
}
