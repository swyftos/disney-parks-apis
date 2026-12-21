package com.adobe.marketing.mobile.util;

import androidx.core.app.NotificationManagerCompat;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.SerialWorkDispatcher.WorkProcessor;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SerialWorkDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0017\u0018\u0000 /*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004/012B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0006\u0010\u001e\u001a\u00020\u000fJ\b\u0010\u001f\u001a\u00020\u0004H\u0002J\b\u0010 \u001a\u00020\u001bH\u0002J\u0013\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00028\u0000¢\u0006\u0002\u0010#J\u0006\u0010$\u001a\u00020\u001bJ\u000f\u0010%\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0002\u0010&J\b\u0010'\u001a\u00020\u001dH\u0002J\u000f\u0010(\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0002\u0010&J\u0006\u0010)\u001a\u00020\u001bJ\u0010\u0010*\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\nH\u0007J\u000e\u0010+\u001a\u00020\u001d2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010,\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010-\u001a\u00020\u001dJ\u0006\u0010.\u001a\u00020\u001bR\u000e\u0010\b\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R%\u0010\u0010\u001a\f0\u0011R\b\u0012\u0004\u0012\u00028\u00000\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;", "T", "", "name", "", "workHandler", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;)V", "activenessMutex", "executorService", "Ljava/util/concurrent/ExecutorService;", "finalJob", "Ljava/lang/Runnable;", "initialJob", "state", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$State;", "workProcessor", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkProcessor;", "getWorkProcessor", "()Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkProcessor;", "workProcessor$delegate", "Lkotlin/Lazy;", "workProcessorFuture", "Ljava/util/concurrent/Future;", "workQueue", "Ljava/util/Queue;", "canWork", "", "cleanup", "", "getState", "getTag", "hasWork", "offer", "item", "(Ljava/lang/Object;)Z", "pause", "peekWorkItem", "()Ljava/lang/Object;", "prepare", "removeWorkItem", "resume", "setExecutorService", "setFinalJob", "setInitialJob", "shutdown", "start", "Companion", "State", "WorkHandler", "WorkProcessor", "core_phoneRelease"}, k = 1, mv = {1, NotificationManagerCompat.IMPORTANCE_MAX, 1}, xi = 48)
public class SerialWorkDispatcher<T> {
    private static final String LOG_TAG = "SerialWorkDispatcher";
    private final Object activenessMutex;
    private ExecutorService executorService;
    private volatile Runnable finalJob;
    private volatile Runnable initialJob;
    private final String name;
    private volatile State state;
    private final WorkHandler<T> workHandler;

    /* JADX INFO: renamed from: workProcessor$delegate, reason: from kotlin metadata */
    private final Lazy workProcessor;
    private Future<?> workProcessorFuture;
    private final Queue<T> workQueue;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SerialWorkDispatcher.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$State;", "", "(Ljava/lang/String;I)V", "NOT_STARTED", "ACTIVE", "PAUSED", "SHUTDOWN", "core_phoneRelease"}, k = 1, mv = {1, NotificationManagerCompat.IMPORTANCE_MAX, 1}, xi = 48)
    public enum State {
        NOT_STARTED,
        ACTIVE,
        PAUSED,
        SHUTDOWN
    }

    /* JADX INFO: compiled from: SerialWorkDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0001H&¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;", "W", "", "doWork", "", "item", "(Ljava/lang/Object;)Z", "core_phoneRelease"}, k = 1, mv = {1, NotificationManagerCompat.IMPORTANCE_MAX, 1}, xi = 48)
    public interface WorkHandler<W> {
        boolean doWork(W item);
    }

    protected boolean canWork() {
        return true;
    }

    public SerialWorkDispatcher(String str, WorkHandler<T> workHandler) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(workHandler, "workHandler");
        this.name = str;
        this.workHandler = workHandler;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor()");
        this.executorService = executorServiceNewSingleThreadExecutor;
        this.workQueue = new ConcurrentLinkedQueue();
        this.workProcessor = LazyKt.lazy(new Function0<SerialWorkDispatcher<T>.WorkProcessor>(this) { // from class: com.adobe.marketing.mobile.util.SerialWorkDispatcher$workProcessor$2
            final /* synthetic */ SerialWorkDispatcher<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final SerialWorkDispatcher<T>.WorkProcessor m3062invoke() {
                return this.this$0.new WorkProcessor();
            }
        });
        this.state = State.NOT_STARTED;
        this.activenessMutex = new Object();
    }

    /* JADX INFO: compiled from: SerialWorkDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$Companion;", "", "()V", "LOG_TAG", "", "core_phoneRelease"}, k = 1, mv = {1, NotificationManagerCompat.IMPORTANCE_MAX, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final SerialWorkDispatcher<T>.WorkProcessor getWorkProcessor() {
        return (WorkProcessor) this.workProcessor.getValue();
    }

    public final void setInitialJob(Runnable initialJob) {
        Intrinsics.checkNotNullParameter(initialJob, "initialJob");
        this.initialJob = initialJob;
    }

    public final void setFinalJob(Runnable finalJob) {
        Intrinsics.checkNotNullParameter(finalJob, "finalJob");
        this.finalJob = finalJob;
    }

    public final boolean offer(T item) {
        synchronized (this.activenessMutex) {
            if (this.state == State.SHUTDOWN) {
                return false;
            }
            this.workQueue.offer(item);
            if (this.state == State.ACTIVE) {
                resume();
            }
            return true;
        }
    }

    private final void prepare() {
        Runnable runnable = this.initialJob;
        if (runnable == null) {
            return;
        }
        this.executorService.submit(runnable);
    }

    public final boolean start() {
        synchronized (this.activenessMutex) {
            if (this.state == State.SHUTDOWN) {
                throw new IllegalStateException("Cannot start SerialWorkDispatcher (" + this.name + "). Already shutdown.");
            }
            if (this.state != State.NOT_STARTED) {
                Log.debug("MobileCore", getTag(), "SerialWorkDispatcher (" + this.name + ") has already started.", new Object[0]);
                return false;
            }
            this.state = State.ACTIVE;
            prepare();
            resume();
            return true;
        }
    }

    public final boolean pause() {
        synchronized (this.activenessMutex) {
            if (this.state == State.SHUTDOWN) {
                throw new IllegalStateException("Cannot pause SerialWorkDispatcher (" + this.name + "). Already shutdown.");
            }
            if (this.state != State.ACTIVE) {
                Log.debug("MobileCore", getTag(), "SerialWorkDispatcher (" + this.name + ") is not active.", new Object[0]);
                return false;
            }
            this.state = State.PAUSED;
            return true;
        }
    }

    public final boolean resume() {
        synchronized (this.activenessMutex) {
            if (this.state == State.SHUTDOWN) {
                throw new IllegalStateException("Cannot resume SerialWorkDispatcher (" + this.name + "). Already shutdown.");
            }
            if (this.state == State.NOT_STARTED) {
                Log.debug("MobileCore", getTag(), "SerialWorkDispatcher (" + this.name + ") has not started.", new Object[0]);
                return false;
            }
            this.state = State.ACTIVE;
            Future<?> future = this.workProcessorFuture;
            if ((future != null && !future.isDone()) || !canWork()) {
                return true;
            }
            this.workProcessorFuture = this.executorService.submit(getWorkProcessor());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasWork() {
        return this.workQueue.peek() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T removeWorkItem() {
        return this.workQueue.poll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T peekWorkItem() {
        return this.workQueue.peek();
    }

    private final void cleanup() {
        Runnable runnable = this.finalJob;
        if (runnable == null) {
            return;
        }
        this.executorService.submit(runnable);
    }

    public final void shutdown() {
        synchronized (this.activenessMutex) {
            try {
                State state = this.state;
                State state2 = State.SHUTDOWN;
                if (state == state2) {
                    return;
                }
                this.state = state2;
                Future<?> future = this.workProcessorFuture;
                if (future != null) {
                    future.cancel(true);
                }
                this.workProcessorFuture = null;
                this.workQueue.clear();
                Unit unit = Unit.INSTANCE;
                cleanup();
                this.executorService.shutdown();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final State getState() {
        return this.state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTag() {
        return "SerialWorkDispatcher-" + this.name;
    }

    /* JADX INFO: compiled from: SerialWorkDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0081\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkProcessor;", "Ljava/lang/Runnable;", "(Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;)V", "run", "", "core_phoneRelease"}, k = 1, mv = {1, NotificationManagerCompat.IMPORTANCE_MAX, 1}, xi = 48)
    public final class WorkProcessor implements Runnable {
        public WorkProcessor() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            while (true) {
                if (Thread.interrupted() || ((SerialWorkDispatcher) SerialWorkDispatcher.this).state != State.ACTIVE || !SerialWorkDispatcher.this.canWork() || !SerialWorkDispatcher.this.hasWork()) {
                    z = true;
                    break;
                }
                try {
                    Object objPeekWorkItem = SerialWorkDispatcher.this.peekWorkItem();
                    if (objPeekWorkItem != null) {
                        if (!((SerialWorkDispatcher) SerialWorkDispatcher.this).workHandler.doWork(objPeekWorkItem)) {
                            z = false;
                            break;
                        }
                        SerialWorkDispatcher.this.removeWorkItem();
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                    Log.warning("MobileCore", SerialWorkDispatcher.this.getTag(), "Exception encountered while processing item. " + e, new Object[0]);
                }
            }
            Object obj = ((SerialWorkDispatcher) SerialWorkDispatcher.this).activenessMutex;
            SerialWorkDispatcher<T> serialWorkDispatcher = SerialWorkDispatcher.this;
            synchronized (obj) {
                try {
                    ((SerialWorkDispatcher) serialWorkDispatcher).workProcessorFuture = null;
                    if (z && ((SerialWorkDispatcher) serialWorkDispatcher).state == State.ACTIVE && serialWorkDispatcher.hasWork()) {
                        Log.trace("MobileCore", serialWorkDispatcher.getTag(), "Auto resuming work processor.", new Object[0]);
                        serialWorkDispatcher.resume();
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void setExecutorService(ExecutorService executorService) {
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        this.executorService = executorService;
    }
}
