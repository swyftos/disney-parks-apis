package com.disney.id.android.session;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/disney/id/android/session/RevokeInfo;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "ABANDONED_LOGIN", C4Constants.LogDomain.DEFAULT, "STALE_ROTATED_TOKEN", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class RevokeInfo {
    public static final int $stable = 0;

    @NotNull
    public static final String ABANDONED_LOGIN = "revoke(abandoned_login)";

    @NotNull
    public static final RevokeInfo INSTANCE = new RevokeInfo();

    @NotNull
    public static final String STALE_ROTATED_TOKEN = "revoke(stale_rotated_token)";

    private RevokeInfo() {
    }
}
