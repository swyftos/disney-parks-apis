package com.go.disney.disneycruise.chat.data.remote.smack;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: ReconnectionManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002()B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\nJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010#\u001a\n \"*\u0004\u0018\u00010!0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/ReconnectionManager;", "", "", "fixedReconnectionDelay", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "chatMetricsAnalytics", "<init>", "(JLcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;)V", "", "incrementReconnectionAttempts", "()V", "triggerReconnectionIfNecessary", "start", "pause", "J", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "", "reconnectionAttempts", "I", "", "hasWorkToDo", "Z", "wait", "Lcom/go/disney/disneycruise/chat/data/remote/smack/ReconnectionManager$ReconnectionListener;", "reconnectionListener", "Lcom/go/disney/disneycruise/chat/data/remote/smack/ReconnectionManager$ReconnectionListener;", "getReconnectionListener", "()Lcom/go/disney/disneycruise/chat/data/remote/smack/ReconnectionManager$ReconnectionListener;", "setReconnectionListener", "(Lcom/go/disney/disneycruise/chat/data/remote/smack/ReconnectionManager$ReconnectionListener;)V", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "condition", "Ljava/util/concurrent/locks/Condition;", "getReconnectionTime", "()J", "reconnectionTime", "Companion", "ReconnectionListener", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class ReconnectionManager {
    private static final String DEBUG_TAG = "smack-" + ReconnectionManager.class.getSimpleName();
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final Condition condition;
    private final long fixedReconnectionDelay;
    private volatile boolean hasWorkToDo;
    private final ReentrantLock lock;
    private volatile int reconnectionAttempts;
    public volatile ReconnectionListener reconnectionListener;
    private volatile boolean wait;

    /* JADX INFO: compiled from: ReconnectionManager.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/ReconnectionManager$ReconnectionListener;", "", "reconnect", "", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface ReconnectionListener {
        void reconnect();
    }

    @Inject
    public ReconnectionManager(@Named("FIXED_RECONNECTION_DELAY") long j, ChatMetricsAnalytics chatMetricsAnalytics) {
        Intrinsics.checkNotNullParameter(chatMetricsAnalytics, "chatMetricsAnalytics");
        this.fixedReconnectionDelay = j;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
        this.reconnectionAttempts = 0;
        this.hasWorkToDo = true;
        this.wait = true;
        Thread thread = new Thread(new Runnable() { // from class: com.go.disney.disneycruise.chat.data.remote.smack.ReconnectionManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.triggerReconnectionIfNecessary();
            }
        });
        thread.setDaemon(true);
        thread.start();
    }

    public final ReconnectionListener getReconnectionListener() {
        ReconnectionListener reconnectionListener = this.reconnectionListener;
        if (reconnectionListener != null) {
            return reconnectionListener;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reconnectionListener");
        return null;
    }

    public final void setReconnectionListener(ReconnectionListener reconnectionListener) {
        Intrinsics.checkNotNullParameter(reconnectionListener, "<set-?>");
        this.reconnectionListener = reconnectionListener;
    }

    private final long getReconnectionTime() {
        if (this.reconnectionAttempts < 10) {
            return this.fixedReconnectionDelay;
        }
        if (this.reconnectionAttempts < 20) {
            return TimeUnit.SECONDS.toMillis(30L);
        }
        return this.reconnectionAttempts < 30 ? TimeUnit.MINUTES.toMillis(1L) : TimeUnit.MINUTES.toMillis(5L);
    }

    private final void incrementReconnectionAttempts() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            this.reconnectionAttempts++;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void start() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            LogInstrumentation.d(DEBUG_TAG, "start()");
            this.wait = false;
            try {
                this.condition.signal();
            } catch (IllegalMonitorStateException e) {
                this.chatMetricsAnalytics.recordHandledException(e);
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void pause() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            LogInstrumentation.d(DEBUG_TAG, "pause()");
            this.wait = true;
            this.reconnectionAttempts = 0;
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void triggerReconnectionIfNecessary() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        while (this.hasWorkToDo) {
            try {
                String str = DEBUG_TAG;
                LogInstrumentation.d(str, "at the beginning of triggerReconnectionIfNecessary()");
                if (this.wait) {
                    try {
                        LogInstrumentation.d(str, "before wait()");
                        this.condition.await();
                    } catch (InterruptedException e) {
                        this.chatMetricsAnalytics.recordHandledException(e);
                    }
                }
                if (this.hasWorkToDo) {
                    try {
                        long reconnectionTime = getReconnectionTime();
                        String str2 = DEBUG_TAG;
                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                        String str3 = String.format("before wait(1%d)", Arrays.copyOf(new Object[]{Long.valueOf(reconnectionTime)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                        LogInstrumentation.d(str2, str3);
                        this.condition.await(reconnectionTime, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException e2) {
                        this.chatMetricsAnalytics.recordHandledException(e2);
                    }
                    if (!this.wait) {
                        LogInstrumentation.d(DEBUG_TAG, "incrementing rec attempts and calling reconnectionListener.reconnect()");
                        incrementReconnectionAttempts();
                        getReconnectionListener().reconnect();
                        this.wait = true;
                    }
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        Unit unit = Unit.INSTANCE;
    }
}
