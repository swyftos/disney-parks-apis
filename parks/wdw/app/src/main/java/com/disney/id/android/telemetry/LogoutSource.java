package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/id/android/telemetry/LogoutSource;", C4Constants.LogDomain.DEFAULT, "rawValue", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "PUBLIC_API", "WEBVIEW_BRIDGE", "TOKEN_PROVIDER", "AUTO_REFRESH_ERROR", "SSO_TOKEN_EXCHANGE", "LEGACY_TOKEN_UPGRADE", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum LogoutSource {
    PUBLIC_API("public-api"),
    WEBVIEW_BRIDGE("webview-bridge"),
    TOKEN_PROVIDER("token-provider"),
    AUTO_REFRESH_ERROR("auto-refresh-error"),
    SSO_TOKEN_EXCHANGE("sso-token-exchange"),
    LEGACY_TOKEN_UPGRADE("legacy-token-upgrade");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String rawValue;

    LogoutSource(String str) {
        this.rawValue = str;
    }

    @NotNull
    public static EnumEntries<LogoutSource> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
