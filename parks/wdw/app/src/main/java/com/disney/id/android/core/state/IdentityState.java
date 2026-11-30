package com.disney.id.android.core.state;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/id/android/core/state/IdentityState;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", InternalSDKError.ErrorCodeNames.NOT_INITIALIZED, "INITIALIZING", "READY", "DEGRADED", "PERMANENT_FAILURE", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum IdentityState {
    NOT_INITIALIZED,
    INITIALIZING,
    READY,
    DEGRADED,
    PERMANENT_FAILURE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<IdentityState> getEntries() {
        return $ENTRIES;
    }
}
