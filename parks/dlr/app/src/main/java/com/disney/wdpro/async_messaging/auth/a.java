package com.disney.wdpro.async_messaging.auth;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.midichlorian.annotations.Async;
import java.util.concurrent.Future;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H'¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/async_messaging/auth/a;", "", "Ljava/util/concurrent/Future;", "", "b", "()Ljava/util/concurrent/Future;", "a", "async-messaging_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface a {
    @Async
    @NotNull
    Future<String> a();

    @Async
    @NotNull
    Future<String> b();
}
