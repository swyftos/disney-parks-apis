package com.disney.wdpro.dash.couchbase.session_sync;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/f;", "", "", "b", "()Ljava/lang/String;", "Lcom/disney/wdpro/dash/couchbase/session_sync/a;", "event", "", "a", "(Lcom/disney/wdpro/dash/couchbase/session_sync/a;)Z", "docId", "errorCode", "", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface f {
    boolean a(@NotNull a event);

    @NotNull
    String b();

    void c(@NotNull String docId, @Nullable String errorCode);
}
