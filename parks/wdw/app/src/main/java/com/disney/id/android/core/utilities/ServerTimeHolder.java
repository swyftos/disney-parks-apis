package com.disney.id.android.core.utilities;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001e\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH&J\b\u0010\n\u001a\u00020\u0005H&J\b\u0010\u000b\u001a\u00020\u0005H&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/utilities/ServerTimeHolder;", C4Constants.LogDomain.DEFAULT, "recordServerTime", C4Constants.LogDomain.DEFAULT, "serverEpochMillis", C4Constants.LogDomain.DEFAULT, "recordServerTimeFromHeader", "dateHeaderValue", C4Constants.LogDomain.DEFAULT, "ageHeaderValue", "correctedNowMillis", "correctedNowSeconds", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface ServerTimeHolder {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void recordServerTimeFromHeader$default(ServerTimeHolder serverTimeHolder, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: recordServerTimeFromHeader");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        serverTimeHolder.recordServerTimeFromHeader(str, str2);
    }

    long correctedNowMillis();

    long correctedNowSeconds();

    void recordServerTime(long serverEpochMillis);

    void recordServerTimeFromHeader(@Nullable String dateHeaderValue, @Nullable String ageHeaderValue);
}
