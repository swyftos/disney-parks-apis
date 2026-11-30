package com.disney.id.android.core.utilities;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u000f\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0003H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/utilities/DeviceClock;", C4Constants.LogDomain.DEFAULT, "elapsedRealtimeMillis", C4Constants.LogDomain.DEFAULT, "bootCount", C4Constants.LogDomain.DEFAULT, "()Ljava/lang/Integer;", "wallClockMillis", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DeviceClock {
    @Nullable
    Integer bootCount();

    long elapsedRealtimeMillis();

    long wallClockMillis();
}
