package com.segment.analytics.kotlin.core.platform.policies;

import com.segment.analytics.kotlin.core.Analytics;
import com.segment.analytics.kotlin.core.BaseEvent;
import com.urbanairship.AirshipConfigOptions;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/segment/analytics/kotlin/core/platform/policies/FrequencyFlushPolicy;", "Lcom/segment/analytics/kotlin/core/platform/policies/FlushPolicy;", "flushIntervalInMillis", "", "(J)V", "getFlushIntervalInMillis", "()J", "setFlushIntervalInMillis", "flushJob", "Lkotlinx/coroutines/Job;", "getFlushJob", "()Lkotlinx/coroutines/Job;", "setFlushJob", "(Lkotlinx/coroutines/Job;)V", "jobStarted", "", "getJobStarted", "()Z", "setJobStarted", "(Z)V", "schedule", "", AirshipConfigOptions.FEATURE_ANALYTICS, "Lcom/segment/analytics/kotlin/core/Analytics;", "shouldFlush", "unschedule", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FrequencyFlushPolicy implements FlushPolicy {
    private long flushIntervalInMillis;
    private Job flushJob;
    private boolean jobStarted;

    public FrequencyFlushPolicy() {
        this(0L, 1, null);
    }

    @Override // com.segment.analytics.kotlin.core.platform.policies.FlushPolicy
    public boolean shouldFlush() {
        return false;
    }

    public FrequencyFlushPolicy(long j) {
        this.flushIntervalInMillis = j;
    }

    public /* synthetic */ FrequencyFlushPolicy(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 30000L : j);
    }

    public final long getFlushIntervalInMillis() {
        return this.flushIntervalInMillis;
    }

    @Override // com.segment.analytics.kotlin.core.platform.policies.FlushPolicy
    public void reset() {
        FlushPolicy.DefaultImpls.reset(this);
    }

    public final void setFlushIntervalInMillis(long j) {
        this.flushIntervalInMillis = j;
    }

    @Override // com.segment.analytics.kotlin.core.platform.policies.FlushPolicy
    public void updateState(@NotNull BaseEvent baseEvent) {
        FlushPolicy.DefaultImpls.updateState(this, baseEvent);
    }

    @Nullable
    public final Job getFlushJob() {
        return this.flushJob;
    }

    public final void setFlushJob(@Nullable Job job) {
        this.flushJob = job;
    }

    public final boolean getJobStarted() {
        return this.jobStarted;
    }

    public final void setJobStarted(boolean z) {
        this.jobStarted = z;
    }

    @Override // com.segment.analytics.kotlin.core.platform.policies.FlushPolicy
    public void schedule(@NotNull Analytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, AirshipConfigOptions.FEATURE_ANALYTICS);
        if (this.jobStarted) {
            return;
        }
        this.jobStarted = true;
        this.flushJob = BuildersKt.launch$default(analytics.getAnalyticsScope(), analytics.getFileIODispatcher(), (CoroutineStart) null, new AnonymousClass1(analytics, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.segment.analytics.kotlin.core.platform.policies.FrequencyFlushPolicy$schedule$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Analytics $analytics;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Analytics analytics, Continuation continuation) {
            super(2, continuation);
            this.$analytics = analytics;
        }

        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = FrequencyFlushPolicy.this.new AnonymousClass1(this.$analytics, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                if (FrequencyFlushPolicy.this.getFlushIntervalInMillis() > 0) {
                    coroutineScope = coroutineScope2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
            while (CoroutineScopeKt.isActive(coroutineScope)) {
                this.$analytics.flush();
                long flushIntervalInMillis = FrequencyFlushPolicy.this.getFlushIntervalInMillis();
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(flushIntervalInMillis, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.segment.analytics.kotlin.core.platform.policies.FlushPolicy
    public void unschedule() {
        if (this.jobStarted) {
            this.jobStarted = false;
            Job job = this.flushJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
    }
}
