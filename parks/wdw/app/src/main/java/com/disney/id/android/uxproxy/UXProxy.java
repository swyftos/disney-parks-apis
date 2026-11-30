package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/uxproxy/UXProxy;", C4Constants.LogDomain.DEFAULT, "show", C4Constants.LogDomain.DEFAULT, "flowControl", "Lcom/disney/id/android/uxproxy/FlowControl;", UXProxyConstants.Telemetry.FLOW_KEY, C4Constants.LogDomain.DEFAULT, "flowDSL", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface UXProxy {
    void show(@NotNull FlowControl flowControl, @NotNull String flow, @Nullable String flowDSL);
}
