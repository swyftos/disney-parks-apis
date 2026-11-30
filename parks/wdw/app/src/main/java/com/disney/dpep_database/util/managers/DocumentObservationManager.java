package com.disney.dpep_database.util.managers;

import android.os.Handler;
import android.os.Looper;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import io.flutter.plugin.common.MethodChannel;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/dpep_database/util/managers/DocumentObservationManager;", C4Constants.LogDomain.DEFAULT, "Lio/flutter/plugin/common/MethodChannel;", "methodChannel", "<init>", "(Lio/flutter/plugin/common/MethodChannel;)V", C4Constants.LogDomain.DEFAULT, MethodChannelParams.CHANNEL_NAME, "docId", MethodChannelParams.ROUTING_ID, C4Constants.LogDomain.DEFAULT, "onListen", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "onCancel", "(Ljava/lang/String;)V", "onListenPrivate", "onCancelPrivate", "dispose", "()V", "Lio/flutter/plugin/common/MethodChannel;", "Landroid/os/Handler;", "mainHandler", "Landroid/os/Handler;", "Lkotlinx/coroutines/p0;", "scope", "Lkotlinx/coroutines/p0;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/f2;", "observationJobs", "Ljava/util/concurrent/ConcurrentHashMap;", "privateObservationJobs", "dpep_database_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DocumentObservationManager {

    @NotNull
    private final Handler mainHandler;

    @NotNull
    private final MethodChannel methodChannel;

    @NotNull
    private final ConcurrentHashMap<String, f2> observationJobs;

    @NotNull
    private final ConcurrentHashMap<String, f2> privateObservationJobs;

    @NotNull
    private final p0 scope;

    public DocumentObservationManager(@NotNull MethodChannel methodChannel) {
        Intrinsics.checkNotNullParameter(methodChannel, "methodChannel");
        this.methodChannel = methodChannel;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.scope = q0.a(b3.b((f2) null, 1, (Object) null).plus(g1.a()));
        this.observationJobs = new ConcurrentHashMap<>();
        this.privateObservationJobs = new ConcurrentHashMap<>();
    }

    public final void dispose() {
        q0.f(this.scope, (CancellationException) null, 1, (Object) null);
        this.observationJobs.clear();
        this.privateObservationJobs.clear();
    }

    public final void onCancel(@NotNull String routingId) {
        Intrinsics.checkNotNullParameter(routingId, MethodChannelParams.ROUTING_ID);
        f2 f2Var = this.observationJobs.get(routingId);
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.observationJobs.remove(routingId);
    }

    public final void onCancelPrivate(@NotNull String routingId) {
        Intrinsics.checkNotNullParameter(routingId, MethodChannelParams.ROUTING_ID);
        f2 f2Var = this.privateObservationJobs.get(routingId);
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.privateObservationJobs.remove(routingId);
    }

    public final void onListen(@NotNull String channelName, @NotNull String docId, @NotNull String routingId) {
        Intrinsics.checkNotNullParameter(channelName, MethodChannelParams.CHANNEL_NAME);
        Intrinsics.checkNotNullParameter(docId, "docId");
        Intrinsics.checkNotNullParameter(routingId, MethodChannelParams.ROUTING_ID);
        f2 f2Var = this.observationJobs.get(routingId);
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.observationJobs.put(routingId, kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new DocumentObservationManager$onListen$job$1(channelName, docId, routingId, this, null), 3, (Object) null));
    }

    public final void onListenPrivate(@NotNull String channelName, @NotNull String docId, @NotNull String routingId) {
        Intrinsics.checkNotNullParameter(channelName, MethodChannelParams.CHANNEL_NAME);
        Intrinsics.checkNotNullParameter(docId, "docId");
        Intrinsics.checkNotNullParameter(routingId, MethodChannelParams.ROUTING_ID);
        f2 f2Var = this.privateObservationJobs.get(routingId);
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.privateObservationJobs.put(routingId, kotlinx.coroutines.i.d(this.scope, (CoroutineContext) null, (r0) null, new DocumentObservationManager$onListenPrivate$job$1(channelName, docId, routingId, this, null), 3, (Object) null));
    }
}
