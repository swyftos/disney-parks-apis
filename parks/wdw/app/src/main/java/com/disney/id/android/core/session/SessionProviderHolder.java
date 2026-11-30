package com.disney.id.android.core.session;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.SessionProvider;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/session/SessionProviderHolder;", C4Constants.LogDomain.DEFAULT, "get", "Lcom/disney/id/android/SessionProvider;", "set", C4Constants.LogDomain.DEFAULT, "sessionProvider", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface SessionProviderHolder {
    @Nullable
    SessionProvider get();

    void set(@Nullable SessionProvider sessionProvider);
}
