package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import androidx.compose.ui.util.AndroidTrace_androidKt;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrefetchScheduler.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 %2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002$%B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0002J\u0010\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0016H\u0016J\b\u0010\u001c\u001a\u00020\u0018H\u0002J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u0007H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Landroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler;", "Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "Landroidx/compose/foundation/lazy/layout/PriorityPrefetchScheduler;", "Landroid/view/View$OnAttachStateChangeListener;", "Ljava/lang/Runnable;", "Landroid/view/Choreographer$FrameCallback;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "prefetchRequests", "Ljava/util/PriorityQueue;", "Landroidx/compose/foundation/lazy/layout/PriorityTask;", "prefetchScheduled", "", "choreographer", "Landroid/view/Choreographer;", "kotlin.jvm.PlatformType", "scope", "Landroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler$PrefetchRequestScopeImpl;", "isActive", "frameStartTimeNanos", "", "run", "", "runRequest", "doFrame", "frameTimeNanos", "startExecution", "scheduleLowPriorityPrefetch", "prefetchRequest", "Landroidx/compose/foundation/lazy/layout/PrefetchRequest;", "scheduleHighPriorityPrefetch", "onViewAttachedToWindow", "v", "onViewDetachedFromWindow", "PrefetchRequestScopeImpl", "Companion", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AndroidPrefetchScheduler implements PrefetchScheduler, PriorityPrefetchScheduler, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {
    public static final int $stable = 0;
    public static final Companion Companion = null;
    private static long frameIntervalNs;
    private final Choreographer choreographer;
    private long frameStartTimeNanos;
    private boolean isActive;
    private final PriorityQueue<PriorityTask> prefetchRequests;
    private boolean prefetchScheduled;
    private final PrefetchRequestScopeImpl scope;
    private final View view;

    /* JADX INFO: compiled from: PrefetchScheduler.android.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler$Companion;", "", "<init>", "()V", "frameIntervalNs", "", "calculateFrameIntervalIfNeeded", "", "view", "Landroid/view/View;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private Companion() {
        }

        public static final /* synthetic */ void access$calculateFrameIntervalIfNeeded(Companion r0, View r1) {
            r0.calculateFrameIntervalIfNeeded(r1);
        }

        private final void calculateFrameIntervalIfNeeded(View r5) {
            if (AndroidPrefetchScheduler.access$getFrameIntervalNs$cp() != 0) goto L13;
            Display r4 = r5.getDisplay();
            if (r5.isInEditMode() == true) goto L10;
            if (r4 == null) goto L10;
            float r6 = r4.getRefreshRate();
            if (r6 < 30.0f) goto L10;
        L11:
            AndroidPrefetchScheduler.access$setFrameIntervalNs$cp((long) (1000000000 / r6));
            return;
        L10:
            r6 = 60.0f;
            goto L11
        }
    }

    /* JADX INFO: compiled from: PrefetchScheduler.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\nH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler$PrefetchRequestScopeImpl;", "Landroidx/compose/foundation/lazy/layout/PrefetchRequestScope;", "<init>", "()V", "isFrameIdle", "", "()Z", "setFrameIdle", "(Z)V", "nextFrameTimeNs", "", "getNextFrameTimeNs", "()J", "setNextFrameTimeNs", "(J)V", "availableTimeNanos", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PrefetchRequestScopeImpl implements PrefetchRequestScope {
        public static final int $stable = 8;
        private boolean isFrameIdle;
        private long nextFrameTimeNs;

        static {
        }

        public PrefetchRequestScopeImpl() {
        }

        public final boolean isFrameIdle() {
            return this.isFrameIdle;
        }

        public final void setFrameIdle(boolean r1) {
            this.isFrameIdle = r1;
        }

        public final long getNextFrameTimeNs() {
            return this.nextFrameTimeNs;
        }

        public final void setNextFrameTimeNs(long r1) {
            this.nextFrameTimeNs = r1;
        }

        @Override // androidx.compose.foundation.lazy.layout.PrefetchRequestScope
        public long availableTimeNanos() {
            if (this.isFrameIdle == false) goto L7;
            return Long.MAX_VALUE;
        L7:
            return Math.max(0, this.nextFrameTimeNs - System.nanoTime());
        }
    }

    public static /* synthetic */ int $r8$lambda$2xvkIU_rEmCEWWG62oOWZ_nGFYI(PriorityTask r0, PriorityTask r1) {
        return prefetchRequests$lambda$0(r0, r1);
    }

    static {
        Companion = new Companion(null);
        $stable = 8;
    }

    public static final /* synthetic */ long access$getFrameIntervalNs$cp() {
        return frameIntervalNs;
    }

    public static final /* synthetic */ void access$setFrameIntervalNs$cp(long r0) {
        frameIntervalNs = r0;
    }

    public AndroidPrefetchScheduler(View r4) {
        this.view = r4;
        this.prefetchRequests = new PriorityQueue(11, new AndroidPrefetchScheduler$$ExternalSyntheticLambda0());
        this.choreographer = Choreographer.getInstance();
        this.scope = new PrefetchRequestScopeImpl();
        Companion.access$calculateFrameIntervalIfNeeded(Companion, r4);
        r4.addOnAttachStateChangeListener(this);
        if (r4.isAttachedToWindow() == false) goto L6;
        onViewAttachedToWindow(r4);
        return;
    }

    private static final int prefetchRequests$lambda$0(PriorityTask r0, PriorityTask r1) {
        return Intrinsics.compare(r1.getPriority(), r0.getPriority());
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.prefetchRequests.isEmpty() == false) goto L5;
    L33:
        this.prefetchScheduled = false;
        return;
    L5:
        if (this.prefetchScheduled == false) goto L33;
        if (this.isActive == false) goto L33;
        if (this.view.getWindowVisibility() != 0) goto L33;
        long r2 = TimeUnit.MILLISECONDS.toNanos(this.view.getDrawingTime());
        PrefetchRequestScopeImpl r0 = this.scope;
        if (System.nanoTime() <= ((((long) 2) * frameIntervalNs) + r2)) goto L14;
        boolean r4 = true;
    L15:
        r0.setFrameIdle(r4);
        this.scope.setNextFrameTimeNs(Math.max(this.frameStartTimeNanos, r2) + frameIntervalNs);
        boolean r1 = false;
    L17:
        if (this.prefetchRequests.isEmpty() == true) goto L28;
        if (r1 == true) goto L28;
        if (this.scope.isFrameIdle() == true) goto L21;
        r1 = runRequest();
        goto L17
    L21:
        Trace.beginSection("compose:lazy:prefetch:idle_frame");
        r1 = runRequest();     // Catch: Throwable -> L24
        Trace.endSection();
    L24:
        th = move-exception;
        Trace.endSection();
        throw th;
    L28:
        if (r1 == false) goto L30;
        this.choreographer.postFrameCallback(this);
    L31:
        AndroidTrace_androidKt.traceValue("compose:lazy:prefetch:available_time_nanos", 0);
        return;
    L30:
        this.prefetchScheduled = false;
        goto L31
    L14:
        r4 = false;
        goto L15
    }

    private final boolean runRequest() {
        long r0 = this.scope.availableTimeNanos();
        AndroidTrace_androidKt.traceValue("compose:lazy:prefetch:available_time_nanos", r0);
        boolean r1 = true;
        if (r0 <= 0) goto L9;
        PriorityTask r2 = this.prefetchRequests.peek();
        Intrinsics.checkNotNull(r2);
        if (r2.getRequest().execute(this.scope) == true) goto L8;
        this.prefetchRequests.poll();
        r1 = false;
    L8:
        this.scope.setFrameIdle(false);
    L9:
        return r1;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long r2) {
        if (this.isActive == false) goto L6;
        this.frameStartTimeNanos = r2;
        this.view.post(this);
        return;
    }

    private final void startExecution() {
        if (this.prefetchScheduled == true) goto L6;
        this.prefetchScheduled = true;
        this.view.post(this);
        return;
    }

    @Override // androidx.compose.foundation.lazy.layout.PriorityPrefetchScheduler
    public void scheduleLowPriorityPrefetch(PrefetchRequest r4) {
        this.prefetchRequests.add(new PriorityTask(PriorityTask.Companion.getLow(), r4));
        startExecution();
    }

    @Override // androidx.compose.foundation.lazy.layout.PriorityPrefetchScheduler
    public void scheduleHighPriorityPrefetch(PrefetchRequest r4) {
        this.prefetchRequests.add(new PriorityTask(PriorityTask.Companion.getHigh(), r4));
        startExecution();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View r1) {
        this.isActive = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View r2) {
        this.isActive = false;
        this.view.removeCallbacks(this);
        this.choreographer.removeFrameCallback(this);
    }
}
