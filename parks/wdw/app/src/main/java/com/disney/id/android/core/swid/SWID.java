package com.disney.id.android.core.swid;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/swid/SWID;", C4Constants.LogDomain.DEFAULT, "generateAnonymousSWID", C4Constants.LogDomain.DEFAULT, "set", C4Constants.LogDomain.DEFAULT, "swid", "get", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface SWID {
    @NotNull
    String generateAnonymousSWID();

    @NotNull
    String get();

    void set(@NotNull String swid);
}
