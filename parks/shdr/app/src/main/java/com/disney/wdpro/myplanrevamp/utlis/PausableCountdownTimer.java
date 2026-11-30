package com.disney.wdpro.myplanrevamp.utlis;

import androidx.lifecycle.LifecycleCoroutineScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\t2\u001c\u0010\u0010\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\fJ\u0006\u0010\u0015\u001a\u00020\fJ\u0006\u0010\u0016\u001a\u00020\tJ\u0006\u0010\u0017\u001a\u00020\u0007J\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/utlis/PausableCountdownTimer;", "", "<init>", "()V", "countdownJob", "Lkotlinx/coroutines/Job;", "isPaused", "", "remainingTimeMs", "", "tickIntervalMs", "start", "", "lifecycleScope", "Landroidx/lifecycle/LifecycleCoroutineScope;", "totalDelayMs", "onFinished", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Landroidx/lifecycle/LifecycleCoroutineScope;JLkotlin/jvm/functions/Function1;)V", "pause", "reset", "getRemainingTime", "isRunning", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PausableCountdownTimer {
    private Job countdownJob;
    private boolean isPaused;
    private long remainingTimeMs;
    private final long tickIntervalMs = 100;

    /* JADX INFO: renamed from: com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer$start$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer$start$1", f = "PausableCountdownTimer.kt", l = {42, EACTags.PIN_USAGE_POLICY}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $onFinished;
        long J$0;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$onFinished = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = PausableCountdownTimer.this.new AnonymousClass1(this.$onFinished, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0073  */
        /* JADX WARN: Code duplicated, block: B:25:0x007d  */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0065, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(r4, r8) == r0) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0090, code lost:
        
            if (r9.invoke(r8) == r0) goto L29;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0065 -> B:22:0x0068). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L13
                kotlin.ResultKt.throwOnFailure(r9)
                goto L93
            L13:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1c:
                long r4 = r8.J$0
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
                kotlin.ResultKt.throwOnFailure(r9)
                goto L68
            L26:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
                r1 = r9
            L2e:
                com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer r9 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.this
                long r4 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.access$getRemainingTimeMs$p(r9)
                r6 = 0
                int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r9 <= 0) goto L73
                boolean r9 = kotlinx.coroutines.CoroutineScopeKt.isActive(r1)
                if (r9 == 0) goto L73
                com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer r9 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.this
                boolean r9 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.access$isPaused$p(r9)
                if (r9 == 0) goto L4b
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L4b:
                com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer r9 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.this
                long r4 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.access$getTickIntervalMs$p(r9)
                com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer r9 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.this
                long r6 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.access$getRemainingTimeMs$p(r9)
                long r4 = kotlin.ranges.RangesKt.coerceAtMost(r4, r6)
                r8.L$0 = r1
                r8.J$0 = r4
                r8.label = r3
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r4, r8)
                if (r9 != r0) goto L68
                goto L92
            L68:
                com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer r9 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.this
                long r6 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.access$getRemainingTimeMs$p(r9)
                long r6 = r6 - r4
                com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.access$setRemainingTimeMs$p(r9, r6)
                goto L2e
            L73:
                com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer r9 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.this
                long r3 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.access$getRemainingTimeMs$p(r9)
                int r9 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                if (r9 > 0) goto L98
                com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer r9 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.this
                boolean r9 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.access$isPaused$p(r9)
                if (r9 != 0) goto L98
                kotlin.jvm.functions.Function1 r9 = r8.$onFinished
                r1 = 0
                r8.L$0 = r1
                r8.label = r2
                java.lang.Object r9 = r9.invoke(r8)
                if (r9 != r0) goto L93
            L92:
                return r0
            L93:
                com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer r8 = com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.this
                r8.reset()
            L98:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.myplanrevamp.utlis.PausableCountdownTimer.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static /* synthetic */ void start$default(PausableCountdownTimer pausableCountdownTimer, LifecycleCoroutineScope lifecycleCoroutineScope, long j, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 5000;
        }
        pausableCountdownTimer.start(lifecycleCoroutineScope, j, function1);
    }

    /* JADX INFO: renamed from: getRemainingTime, reason: from getter */
    public final long getRemainingTimeMs() {
        return this.remainingTimeMs;
    }

    public final boolean isPaused() {
        return isRunning() && this.isPaused;
    }

    public final boolean isRunning() {
        return this.remainingTimeMs > 0;
    }

    public final void pause() {
        this.isPaused = true;
        Job job = this.countdownJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
    }

    public final void reset() {
        pause();
        this.remainingTimeMs = 0L;
    }

    public final void start(LifecycleCoroutineScope lifecycleScope, long totalDelayMs, Function1 onFinished) {
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        Job job = this.countdownJob;
        if (job == null || !job.isActive() || this.isPaused) {
            this.isPaused = false;
            long j = this.remainingTimeMs;
            if (j > 0) {
                totalDelayMs = j;
            }
            this.remainingTimeMs = totalDelayMs;
            this.countdownJob = BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new AnonymousClass1(onFinished, null), 3, null);
        }
    }
}
