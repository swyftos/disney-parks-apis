package com.disney.wdpro.dash.couchbase.session_sync;

import com.couchbase.lite.ReplicatorActivityLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/couchbase/lite/ReplicatorActivityLevel;", "level", "", "a", "(Lcom/couchbase/lite/ReplicatorActivityLevel;)Ljava/lang/String;", "dash-android_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class e {
    @NotNull
    public static final String a(@NotNull ReplicatorActivityLevel replicatorActivityLevel) {
        Intrinsics.checkNotNullParameter(replicatorActivityLevel, "level");
        return replicatorActivityLevel.name();
    }
}
