package com.disney.wdpro.family_and_friends_ui.flutter.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\f\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003J\u0006\u0010\u000e\u001a\u00020\u0004J\u0006\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\u0004J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0002R\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueue;", "", "onFailed", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "state", "Lcom/disney/wdpro/family_and_friends_ui/flutter/util/FnfEmbedLaunchQueueState;", "handler", "Landroid/os/Handler;", "retryToken", "enqueueAndAttempt", "launch", "onEmbedReady", "markDelivered", "dispose", "attemptLaunch", "retryIfPending", "Companion", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FnfEmbedLaunchQueue {
    private static final int MAX_RETRIES = 3;
    private static final long RETRY_DELAY_MS = 300;

    @NotNull
    private final Handler handler;

    @Nullable
    private final Function0<Unit> onFailed;

    @NotNull
    private final Object retryToken;

    @NotNull
    private FnfEmbedLaunchQueueState state;

    /* JADX WARN: Illegal instructions before constructor call */
    public FnfEmbedLaunchQueue() {
        Function0 function0 = null;
        this(function0, 1, function0);
    }

    private final void attemptLaunch() {
        FnfEmbedLaunchQueueState fnfEmbedLaunchQueueState = this.state;
        FnfEmbedLaunchQueueState.Pending pending = fnfEmbedLaunchQueueState instanceof FnfEmbedLaunchQueueState.Pending ? (FnfEmbedLaunchQueueState.Pending) fnfEmbedLaunchQueueState : null;
        if (pending == null) {
            return;
        }
        this.state = new FnfEmbedLaunchQueueState.Dispatching(pending.getLaunch(), pending.getRetryCount());
        pending.getLaunch().invoke();
        if (pending.getRetryCount() < 3) {
            this.handler.postAtTime(new Runnable() { // from class: wo.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.retryIfPending();
                }
            }, this.retryToken, SystemClock.uptimeMillis() + (((long) (pending.getRetryCount() + 1)) * RETRY_DELAY_MS));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryIfPending() {
        FnfEmbedLaunchQueueState fnfEmbedLaunchQueueState = this.state;
        FnfEmbedLaunchQueueState.Dispatching dispatching = fnfEmbedLaunchQueueState instanceof FnfEmbedLaunchQueueState.Dispatching ? (FnfEmbedLaunchQueueState.Dispatching) fnfEmbedLaunchQueueState : null;
        if (dispatching == null) {
            return;
        }
        int retryCount = dispatching.getRetryCount() + 1;
        FnfFlutterLog fnfFlutterLog = FnfFlutterLog.INSTANCE;
        fnfFlutterLog.d("FnfEmbedLaunchQueue: retry #" + retryCount);
        if (retryCount <= 3) {
            this.state = new FnfEmbedLaunchQueueState.Pending(dispatching.getLaunch(), retryCount);
            attemptLaunch();
            return;
        }
        fnfFlutterLog.d("FnfEmbedLaunchQueue: max retries reached, giving up");
        this.state = FnfEmbedLaunchQueueState.Failed.INSTANCE;
        Function0<Unit> function0 = this.onFailed;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void dispose() {
        this.handler.removeCallbacksAndMessages(this.retryToken);
        this.state = FnfEmbedLaunchQueueState.Idle.INSTANCE;
    }

    public final void enqueueAndAttempt(@NotNull Function0<Unit> launch) {
        Intrinsics.checkNotNullParameter(launch, "launch");
        this.state = new FnfEmbedLaunchQueueState.Pending(launch, 0, 2, null);
        attemptLaunch();
    }

    public final void markDelivered() {
        this.state = FnfEmbedLaunchQueueState.Delivered.INSTANCE;
        this.handler.removeCallbacksAndMessages(this.retryToken);
    }

    public final void onEmbedReady() {
        FnfFlutterLog fnfFlutterLog = FnfFlutterLog.INSTANCE;
        fnfFlutterLog.d("FnfEmbedLaunchQueue: onEmbedReady received");
        this.handler.removeCallbacksAndMessages(this.retryToken);
        FnfEmbedLaunchQueueState fnfEmbedLaunchQueueState = this.state;
        if (fnfEmbedLaunchQueueState instanceof FnfEmbedLaunchQueueState.Pending) {
            this.state = FnfEmbedLaunchQueueState.Delivered.INSTANCE;
            fnfFlutterLog.d("FnfEmbedLaunchQueue: dispatching pending launch");
            ((FnfEmbedLaunchQueueState.Pending) fnfEmbedLaunchQueueState).getLaunch().invoke();
        } else if (fnfEmbedLaunchQueueState instanceof FnfEmbedLaunchQueueState.Dispatching) {
            fnfFlutterLog.d("FnfEmbedLaunchQueue: onEmbedReady skipped, dispatch already in-flight");
        } else {
            fnfFlutterLog.d("FnfEmbedLaunchQueue: onEmbedReady but no pending launch");
        }
    }

    public FnfEmbedLaunchQueue(@Nullable Function0<Unit> function0) {
        this.onFailed = function0;
        this.state = FnfEmbedLaunchQueueState.Idle.INSTANCE;
        this.handler = new Handler(Looper.getMainLooper());
        this.retryToken = new Object();
    }

    public /* synthetic */ FnfEmbedLaunchQueue(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function0);
    }
}
