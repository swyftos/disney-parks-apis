package com.disney.id.android.core.token;

import java.time.Instant;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\t\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0002¨\u0006\u0002"}, d2 = {"currentEpochSecond", "", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TokenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long currentEpochSecond() {
        return Instant.now().getEpochSecond();
    }
}
