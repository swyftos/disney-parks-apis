package com.disney.id.android.tracker;

import android.content.Context;
import android.os.Build;
import com.disney.id.android.Connectivity;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.OneIDEventQueue.SenderThread;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.twilio.voice.EventKeys;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jivesoftware.smackx.amp.packet.AMPExtension;
import org.jivesoftware.smackx.softwareinfo.form.SoftwareInfoForm;

/* JADX INFO: compiled from: OneIDEventQueue.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0087\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006*\u0001?\b\u0000\u0018\u0000 B2\u00020\u0001:\u0002BCB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\nR\"\u0010\u0013\u001a\u00020\u00128\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R0\u0010)\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0'j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r`(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u001c\u00101\u001a\n 0*\u0004\u0018\u00010/0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001c\u0010:\u001a\n 0*\u0004\u0018\u000109098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, d2 = {"Lcom/disney/id/android/tracker/OneIDEventQueue;", "Lcom/disney/id/android/tracker/EventQueue;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "Lcom/disney/id/android/tracker/OneIDTrackerEvent;", "event", "", "addEventToQueue", "(Lcom/disney/id/android/tracker/OneIDTrackerEvent;)V", "", "key", "", "value", "addToBaseParameters", "(Ljava/lang/String;Ljava/lang/Object;)V", "enqueue", "Lcom/disney/id/android/logging/Logger;", "logger", "Lcom/disney/id/android/logging/Logger;", "getLogger$OneID_release", "()Lcom/disney/id/android/logging/Logger;", "setLogger$OneID_release", "(Lcom/disney/id/android/logging/Logger;)V", "Lcom/disney/id/android/tracker/Sender;", "sender", "Lcom/disney/id/android/tracker/Sender;", "getSender$OneID_release", "()Lcom/disney/id/android/tracker/Sender;", "setSender$OneID_release", "(Lcom/disney/id/android/tracker/Sender;)V", "Lcom/disney/id/android/Connectivity;", AnalyticsConstants.CONNECTIVITY, "Lcom/disney/id/android/Connectivity;", "getConnectivity$OneID_release", "()Lcom/disney/id/android/Connectivity;", "setConnectivity$OneID_release", "(Lcom/disney/id/android/Connectivity;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "baseParameters", "Ljava/util/HashMap;", "", "delayAfterSuccessfulLogAttempt", "J", "timeToWaitAfterFailure", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "serialExecutor", "Ljava/util/concurrent/ExecutorService;", "Lcom/disney/id/android/tracker/CircularEventTrackingQueue;", "requestQueue", "Lcom/disney/id/android/tracker/CircularEventTrackingQueue;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/Condition;", AMPExtension.Condition.ATTRIBUTE_NAME, "Ljava/util/concurrent/locks/Condition;", "Ljava/lang/Thread;", "mThread", "Ljava/lang/Thread;", "com/disney/id/android/tracker/OneIDEventQueue$eventQueueConnectivityListener$1", "eventQueueConnectivityListener", "Lcom/disney/id/android/tracker/OneIDEventQueue$eventQueueConnectivityListener$1;", "Companion", "SenderThread", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOneIDEventQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneIDEventQueue.kt\ncom/disney/id/android/tracker/OneIDEventQueue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
public final class OneIDEventQueue implements EventQueue {
    private static final String TAG = OneIDEventQueue.class.getSimpleName();
    private final HashMap<String, Object> baseParameters;
    private final Condition condition;

    @Inject
    public Connectivity connectivity;
    private final long delayAfterSuccessfulLogAttempt;
    private final OneIDEventQueue$eventQueueConnectivityListener$1 eventQueueConnectivityListener;
    private final ReentrantLock lock;

    @Inject
    public Logger logger;
    private Thread mThread;
    private CircularEventTrackingQueue requestQueue;

    @Inject
    public Sender sender;
    private final ExecutorService serialExecutor;
    private final long timeToWaitAfterFailure;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.disney.id.android.Connectivity$Listener, com.disney.id.android.tracker.OneIDEventQueue$eventQueueConnectivityListener$1] */
    public OneIDEventQueue(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        HashMap<String, Object> map = new HashMap<>();
        this.baseParameters = map;
        this.delayAfterSuccessfulLogAttempt = TimeUnit.SECONDS.toMillis(2L);
        this.timeToWaitAfterFailure = TimeUnit.MINUTES.toMillis(1L);
        this.serialExecutor = Executors.newFixedThreadPool(1);
        this.requestQueue = new CircularEventTrackingQueue(appContext, "tracking_event");
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
        ?? r5 = new Connectivity.Listener() { // from class: com.disney.id.android.tracker.OneIDEventQueue$eventQueueConnectivityListener$1
            @Override // com.disney.id.android.Connectivity.Listener
            public void onConnected() {
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String str = OneIDEventQueue.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, "Received onConnect", null, 4, null);
                ReentrantLock reentrantLock2 = this.this$0.lock;
                OneIDEventQueue oneIDEventQueue = this.this$0;
                reentrantLock2.lock();
                try {
                    if (oneIDEventQueue.requestQueue.size() > 0) {
                        if (oneIDEventQueue.mThread == null) {
                            oneIDEventQueue.mThread = oneIDEventQueue.new SenderThread();
                            Thread thread = oneIDEventQueue.mThread;
                            Intrinsics.checkNotNull(thread, "null cannot be cast to non-null type com.disney.id.android.tracker.OneIDEventQueue.SenderThread");
                            ((OneIDEventQueue.SenderThread) thread).start();
                        }
                        oneIDEventQueue.condition.signal();
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                    reentrantLock2.unlock();
                }
            }

            @Override // com.disney.id.android.Connectivity.Listener
            public void onDisconnected() {
                Logger logger$OneID_release = this.this$0.getLogger$OneID_release();
                String str = OneIDEventQueue.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                Logger.DefaultImpls.d$default(logger$OneID_release, str, "Received onDisconnect", null, 4, null);
            }
        };
        this.eventQueueConnectivityListener = r5;
        OneIDDagger.getComponent().inject(this);
        map.put("make_model", Build.MANUFACTURER + " " + Build.MODEL);
        map.put(SoftwareInfoForm.OS, "Android " + Build.VERSION.RELEASE);
        map.put(EventKeys.SDK_VERSION_KEY, "Android 4.12.5");
        getConnectivity$OneID_release().addListener(r5);
    }

    public final Logger getLogger$OneID_release() {
        Logger logger = this.logger;
        if (logger != null) {
            return logger;
        }
        Intrinsics.throwUninitializedPropertyAccessException("logger");
        return null;
    }

    public final Sender getSender$OneID_release() {
        Sender sender = this.sender;
        if (sender != null) {
            return sender;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sender");
        return null;
    }

    public final Connectivity getConnectivity$OneID_release() {
        Connectivity connectivity = this.connectivity;
        if (connectivity != null) {
            return connectivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException(AnalyticsConstants.CONNECTIVITY);
        return null;
    }

    @Override // com.disney.id.android.tracker.EventQueue
    public void addToBaseParameters(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.baseParameters.put(key, value);
    }

    @Override // com.disney.id.android.tracker.EventQueue
    public void enqueue(OneIDTrackerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        for (String str : this.baseParameters.keySet()) {
            Object obj = this.baseParameters.get(str);
            if (obj != null) {
                Intrinsics.checkNotNull(str);
                event.setParameter$OneID_release(str, (String) obj);
            }
        }
        addEventToQueue(event);
    }

    private final void addEventToQueue(final OneIDTrackerEvent event) {
        this.serialExecutor.execute(new Runnable() { // from class: com.disney.id.android.tracker.OneIDEventQueue$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OneIDEventQueue.addEventToQueue$lambda$2(this.f$0, event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventToQueue$lambda$2(OneIDEventQueue this$0, OneIDTrackerEvent event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(event, "$event");
        this$0.requestQueue.add(event);
        ReentrantLock reentrantLock = this$0.lock;
        reentrantLock.lock();
        try {
            if (this$0.getConnectivity$OneID_release().isConnected()) {
                if (this$0.mThread == null) {
                    SenderThread senderThread = this$0.new SenderThread();
                    this$0.mThread = senderThread;
                    Intrinsics.checkNotNull(senderThread, "null cannot be cast to non-null type com.disney.id.android.tracker.OneIDEventQueue.SenderThread");
                    senderThread.start();
                }
                this$0.condition.signal();
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: compiled from: OneIDEventQueue.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/disney/id/android/tracker/OneIDEventQueue$SenderThread;", "Ljava/lang/Thread;", "(Lcom/disney/id/android/tracker/OneIDEventQueue;)V", "run", "", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOneIDEventQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneIDEventQueue.kt\ncom/disney/id/android/tracker/OneIDEventQueue$SenderThread\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
    public final class SenderThread extends Thread {

        /* JADX INFO: compiled from: OneIDEventQueue.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Sender.SenderResponse.values().length];
                try {
                    iArr[Sender.SenderResponse.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Sender.SenderResponse.FAILURE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Sender.SenderResponse.FAILURE_PERMANENT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public SenderThread() {
            super("EventQueueThread");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v3, types: [T, com.disney.id.android.tracker.OneIDTrackerEvent] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock reentrantLock;
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    try {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        ReentrantLock reentrantLock2 = OneIDEventQueue.this.lock;
                        OneIDEventQueue oneIDEventQueue = OneIDEventQueue.this;
                        reentrantLock2.lock();
                        try {
                            if (oneIDEventQueue.getConnectivity$OneID_release().isConnected() && oneIDEventQueue.requestQueue.size() != 0) {
                                objectRef.element = oneIDEventQueue.requestQueue.peek();
                                Unit unit = Unit.INSTANCE;
                                reentrantLock2.unlock();
                                OneIDTrackerEvent oneIDTrackerEvent = (OneIDTrackerEvent) objectRef.element;
                                Sender.SenderResponse senderResponseSend = oneIDTrackerEvent != null ? OneIDEventQueue.this.getSender$OneID_release().send(oneIDTrackerEvent) : null;
                                int i = senderResponseSend == null ? -1 : WhenMappings.$EnumSwitchMapping$0[senderResponseSend.ordinal()];
                                if (i == 1) {
                                    OneIDEventQueue.this.requestQueue.loggingAttemptSuccessful();
                                } else if (i != 2) {
                                    if (i != 3) {
                                        Logger logger$OneID_release = OneIDEventQueue.this.getLogger$OneID_release();
                                        String str = OneIDEventQueue.TAG;
                                        Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                                        Logger.DefaultImpls.e$default(logger$OneID_release, str, "SenderThread: response case not found", null, 4, null);
                                    } else {
                                        OneIDEventQueue.this.requestQueue.loggingAttemptUnexpectedFailure();
                                    }
                                }
                                Thread.sleep(senderResponseSend == Sender.SenderResponse.SUCCESS ? OneIDEventQueue.this.delayAfterSuccessfulLogAttempt : OneIDEventQueue.this.timeToWaitAfterFailure);
                            }
                            reentrantLock2.unlock();
                            ReentrantLock reentrantLock3 = OneIDEventQueue.this.lock;
                            OneIDEventQueue oneIDEventQueue2 = OneIDEventQueue.this;
                            reentrantLock3.lock();
                            oneIDEventQueue2.mThread = null;
                            Unit unit2 = Unit.INSTANCE;
                            reentrantLock3.unlock();
                            return;
                        } catch (Throwable th) {
                            reentrantLock2.unlock();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        ReentrantLock reentrantLock4 = OneIDEventQueue.this.lock;
                        OneIDEventQueue oneIDEventQueue3 = OneIDEventQueue.this;
                        reentrantLock4.lock();
                        try {
                            oneIDEventQueue3.mThread = null;
                            Unit unit3 = Unit.INSTANCE;
                            throw th2;
                        } finally {
                            reentrantLock4.unlock();
                        }
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    reentrantLock = OneIDEventQueue.this.lock;
                    OneIDEventQueue oneIDEventQueue4 = OneIDEventQueue.this;
                    reentrantLock.lock();
                    try {
                        oneIDEventQueue4.mThread = null;
                        Unit unit4 = Unit.INSTANCE;
                        return;
                    } finally {
                        reentrantLock.unlock();
                    }
                } catch (Exception e) {
                    Logger logger$OneID_release2 = OneIDEventQueue.this.getLogger$OneID_release();
                    String str2 = OneIDEventQueue.TAG;
                    Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                    Logger.DefaultImpls.e$default(logger$OneID_release2, str2, e.toString(), null, 4, null);
                    reentrantLock = OneIDEventQueue.this.lock;
                    OneIDEventQueue oneIDEventQueue5 = OneIDEventQueue.this;
                    reentrantLock.lock();
                    try {
                        oneIDEventQueue5.mThread = null;
                        Unit unit5 = Unit.INSTANCE;
                        return;
                    } finally {
                        reentrantLock.unlock();
                    }
                }
            }
            ReentrantLock reentrantLock5 = OneIDEventQueue.this.lock;
            OneIDEventQueue oneIDEventQueue6 = OneIDEventQueue.this;
            reentrantLock5.lock();
            try {
                oneIDEventQueue6.mThread = null;
                Unit unit6 = Unit.INSTANCE;
            } finally {
                reentrantLock5.unlock();
            }
        }
    }
}
