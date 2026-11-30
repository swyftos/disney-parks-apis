package com.disney.id.android.core.logging;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/id/android/core/logging/LogCategory;", C4Constants.LogDomain.DEFAULT, "tag", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "BRIDGE", "CONNECTIVITY", "DEFAULT", "DSL", "GUEST", "INITIALIZE", "SECURE", "SHARED", InternalSDKError.ErrorCodeNames.SERVERERROR, InternalSDKError.ErrorCodeNames.REQUEST, "TOKEN", "UI", "UNSECURE", "STREAMING_INTERFACE", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum LogCategory {
    BRIDGE("Bridge"),
    CONNECTIVITY("Connectivity"),
    DEFAULT("Default"),
    DSL("DSL"),
    GUEST("Guest"),
    INITIALIZE("Initialize"),
    SECURE("Secure"),
    SHARED("Shared"),
    RESPONSE("Response"),
    REQUEST("Request"),
    TOKEN("Token"),
    UI("UI"),
    UNSECURE("Unsecure"),
    STREAMING_INTERFACE("Streaming Interface");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String tag;

    LogCategory(String str) {
        this.tag = str;
    }

    @NotNull
    public static EnumEntries<LogCategory> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }
}
