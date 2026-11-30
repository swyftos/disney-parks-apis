package com.disney.id.android.core.token;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H&J\u0018\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H&J\u0010\u0010\b\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H&J\u0018\u0010\t\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u0004H&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/token/TokenHolder;", C4Constants.LogDomain.DEFAULT, "getDeviceToken", "Lcom/disney/id/android/model/Token;", "Lcom/disney/id/android/model/StreamingToken;", "setDeviceToken", C4Constants.LogDomain.DEFAULT, "deviceToken", "getStreamingToken", "setStreamingToken", "streamingToken", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface TokenHolder {
    @Nullable
    com.disney.id.android.model.Token getDeviceToken();

    @Nullable
    com.disney.id.android.model.Token getStreamingToken();

    void setDeviceToken(@Nullable com.disney.id.android.model.Token deviceToken);

    void setStreamingToken(@Nullable com.disney.id.android.model.Token streamingToken);
}
