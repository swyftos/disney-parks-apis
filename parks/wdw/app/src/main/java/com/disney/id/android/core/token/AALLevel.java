package com.disney.id.android.core.token;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000ej\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000f"}, d2 = {"Lcom/disney/id/android/core/token/AALLevel;", C4Constants.LogDomain.DEFAULT, "urn", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getUrn$IdentitySDK_release", "()Ljava/lang/String;", "AAL1", "AAL2", InternalSDKError.ErrorCodeNames.UNKNOWN, "isPrivilegedLevel", C4Constants.LogDomain.DEFAULT, "isPrivilegedLevel$IdentitySDK_release", "()Z", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum AALLevel {
    AAL1("urn:twdc:identity:aal1"),
    AAL2("urn:twdc:identity:aal2"),
    UNKNOWN(C4Constants.LogDomain.DEFAULT);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String urn;

    AALLevel(String str) {
        this.urn = str;
    }

    @NotNull
    public static EnumEntries<AALLevel> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    /* JADX INFO: renamed from: getUrn$IdentitySDK_release, reason: from getter */
    public final String getUrn() {
        return this.urn;
    }

    public final boolean isPrivilegedLevel$IdentitySDK_release() {
        return this == AAL2;
    }
}
