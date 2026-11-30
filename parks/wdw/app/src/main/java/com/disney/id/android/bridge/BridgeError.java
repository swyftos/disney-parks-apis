package com.disney.id.android.bridge;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/bridge/BridgeError;", C4Constants.LogDomain.DEFAULT, "description", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "CONNECT", "EXECUTOR", "JAVASCRIPT", "NO_DATA", "SETTING_DATA", "TIMEOUT", "USER_CANCELLED", "WEB_BRIDGE_MISSING", "WEB_BRIDGE_TIMEOUT", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum BridgeError {
    CONNECT("ERROR_CONNECT"),
    EXECUTOR("ERROR_EXECUTOR_NOT_SET"),
    JAVASCRIPT("ERROR_JAVASCRIPT_ERROR"),
    NO_DATA("ERROR_NO_DATA_FOUND"),
    SETTING_DATA("ERROR_SETTING_DATA"),
    TIMEOUT("ERROR_TIMEOUT"),
    USER_CANCELLED("USER_CANCELLED"),
    WEB_BRIDGE_MISSING("ERROR_WEB_BRIDGE_MISSING"),
    WEB_BRIDGE_TIMEOUT("ERROR_WEB_BRIDGE_TIMEOUT");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String description;

    BridgeError(String str) {
        this.description = str;
    }

    @NotNull
    public static EnumEntries<BridgeError> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }
}
