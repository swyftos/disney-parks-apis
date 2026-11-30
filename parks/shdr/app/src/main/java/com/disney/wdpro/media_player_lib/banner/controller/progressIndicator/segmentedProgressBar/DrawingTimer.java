package com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.disney.wdpro.media_player_lib.banner.util.BannerUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DrawingTimer {
    public static final Companion Companion = new Companion(null);
    private Job currentJob;
    private int currentTick;
    private final Lazy lifecycleObserver$delegate;
    private final LifecycleOwner lifecycleOwner;
    private Listener listener;
    private TimerState timerState;
    private int totalTicks;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public interface Listener {
        void onTick(int i, int i2);
    }

    public enum TimerState {
        RUNNING,
        PAUSED,
        SLEEP,
        IDLE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    /* JADX INFO: renamed from: com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar.DrawingTimer$runDrawingTask$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DrawingTimer.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!DrawingTimer.this.lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                    DrawingTimer.this.sleepTimer();
                    return Unit.INSTANCE;
                }
                if (DrawingTimer.this.currentTick <= DrawingTimer.this.totalTicks) {
                    Listener listener = DrawingTimer.this.getListener();
                    if (listener != null) {
                        listener.onTick(DrawingTimer.this.currentTick, DrawingTimer.this.totalTicks);
                    }
                    DrawingTimer.this.currentTick++;
                    this.label = 1;
                    if (DelayKt.delay(50L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    DrawingTimer.this.reset();
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DrawingTimer.this.runDrawingTask();
            return Unit.INSTANCE;
        }
    }

    public DrawingTimer(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.lifecycleOwner = lifecycleOwner;
        this.currentJob = JobKt__JobKt.Job$default(null, 1, null);
        this.totalTicks = 30;
        this.timerState = TimerState.IDLE;
        this.lifecycleObserver$delegate = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar.DrawingTimer$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return DrawingTimer.lifecycleObserver_delegate$lambda$0(this.f$0);
            }
        });
    }

    private final LifecycleObserver getLifecycleObserver() {
        return (LifecycleObserver) this.lifecycleObserver$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar.DrawingTimer$lifecycleObserver$2$1] */
    public static final DrawingTimer$lifecycleObserver$2$1 lifecycleObserver_delegate$lambda$0(final DrawingTimer drawingTimer) {
        return new DefaultLifecycleObserver() { // from class: com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar.DrawingTimer$lifecycleObserver$2$1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.this$0.reset();
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onPause(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.this$0.sleepTimer();
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onResume(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.this$0.wakUpTimer();
            }
        };
    }

    private final void requireMinimumTickTime(long j) {
        if (j >= 1000) {
            return;
        }
        throw new IllegalArgumentException("A minimum of 1000 milliseconds is required, but input is " + j + " milliseconds.");
    }

    private final void resumeTimer() {
        TimerState timerState = this.timerState;
        TimerState timerState2 = TimerState.RUNNING;
        if (timerState == timerState2 || this.totalTicks <= 0) {
            return;
        }
        this.timerState = timerState2;
        runDrawingTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runDrawingTask() {
        this.currentJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.lifecycleOwner), BannerUtils.INSTANCE.getExceptionHandler(), null, new AnonymousClass1(null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sleepTimer() {
        if (pause()) {
            this.timerState = TimerState.SLEEP;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wakUpTimer() {
        if (this.timerState != TimerState.SLEEP) {
            return;
        }
        resumeTimer();
    }

    public final Listener getListener() {
        return this.listener;
    }

    public final boolean isRunning() {
        return this.timerState == TimerState.RUNNING;
    }

    public final boolean pause() {
        if (this.timerState != TimerState.RUNNING) {
            return false;
        }
        this.timerState = TimerState.PAUSED;
        Job.DefaultImpls.cancel$default(this.currentJob, null, 1, null);
        return true;
    }

    public final void reset() {
        pause();
        this.timerState = TimerState.IDLE;
        this.currentTick = 0;
    }

    public final void resume() {
        if (this.timerState == TimerState.PAUSED) {
            this.timerState = TimerState.RUNNING;
            runDrawingTask();
        }
    }

    public final void setListener(Listener listener) {
        this.listener = listener;
    }

    public final void start(long j) {
        requireMinimumTickTime(j);
        if (this.timerState == TimerState.IDLE) {
            this.totalTicks = (int) (j / 50);
        }
        Lifecycle lifecycle = this.lifecycleOwner.getLifecycle();
        lifecycle.removeObserver(getLifecycleObserver());
        lifecycle.addObserver(getLifecycleObserver());
        resumeTimer();
    }
}
