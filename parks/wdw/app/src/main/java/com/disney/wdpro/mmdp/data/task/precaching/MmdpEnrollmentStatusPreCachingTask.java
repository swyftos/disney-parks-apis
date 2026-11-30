package com.disney.wdpro.mmdp.data.task.precaching;

import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.x0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.authentication.AuthenticationEvent;
import com.disney.wdpro.ma.support.authentication.LoginExtensionsKt;
import com.disney.wdpro.ma.support.core.AppCoroutineScope;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.cache.MmdpEnrollmentFlowCompletionCache;
import com.disney.wdpro.mmdp.data.task.executor.MmdpTask;
import com.disney.wdpro.mmdp.data.use_case.enrollment.MmdpClearEnrollmentStatusRefreshTimestampUseCase;
import com.disney.wdpro.mmdp.data.use_case.enrollment.MmdpGetEnrollmentInformationPreCachingEnabledUseCase;
import com.disney.wdpro.mmdp.data.use_case.enrollment.MmdpGetGuestEligibilityInformation;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001dR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/mmdp/data/task/precaching/MmdpEnrollmentStatusPreCachingTask;", "Lcom/disney/wdpro/mmdp/data/task/executor/MmdpTask;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/support/authentication/AuthenticationEvent;", "authenticationLiveData", "Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetGuestEligibilityInformation;", "getGuestEligibilityInformation", "Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetEnrollmentInformationPreCachingEnabledUseCase;", "preCachingEnabledUseCase", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;", "enrollmentFlowCompletionCache", "Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpClearEnrollmentStatusRefreshTimestampUseCase;", "clearEnrollmentStatusRefreshTimestampUseCase", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Landroidx/lifecycle/m0;Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetGuestEligibilityInformation;Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetEnrollmentInformationPreCachingEnabledUseCase;Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpClearEnrollmentStatusRefreshTimestampUseCase;)V", "", "subscribeToLoginLiveData", "()V", "", "swid", "callGetEnrollmentStatusIfPreCachingEnabled", "(Ljava/lang/String;)V", "start", "stop", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetGuestEligibilityInformation;", "Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpGetEnrollmentInformationPreCachingEnabledUseCase;", "Lcom/disney/wdpro/mmdp/data/cache/MmdpEnrollmentFlowCompletionCache;", "Lcom/disney/wdpro/mmdp/data/use_case/enrollment/MmdpClearEnrollmentStatusRefreshTimestampUseCase;", "Lkotlinx/coroutines/f2;", "getEnrollmentInformationJob", "Lkotlinx/coroutines/f2;", "Landroidx/lifecycle/s0;", "authenticationObserver", "Landroidx/lifecycle/s0;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpEnrollmentStatusPreCachingTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpEnrollmentStatusPreCachingTask.kt\ncom/disney/wdpro/mmdp/data/task/precaching/MmdpEnrollmentStatusPreCachingTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,85:1\n1#2:86\n*E\n"})
public final class MmdpEnrollmentStatusPreCachingTask implements MmdpTask {

    @NotNull
    private final m0<AuthenticationEvent> authenticationLiveData;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final s0<AuthenticationEvent> authenticationObserver;

    @NotNull
    private final MmdpClearEnrollmentStatusRefreshTimestampUseCase clearEnrollmentStatusRefreshTimestampUseCase;

    @NotNull
    private final MmdpEnrollmentFlowCompletionCache enrollmentFlowCompletionCache;

    @Nullable
    private f2 getEnrollmentInformationJob;

    @NotNull
    private final MmdpGetGuestEligibilityInformation getGuestEligibilityInformation;

    @NotNull
    private final MmdpGetEnrollmentInformationPreCachingEnabledUseCase preCachingEnabledUseCase;

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.data.task.precaching.MmdpEnrollmentStatusPreCachingTask$callGetEnrollmentStatusIfPreCachingEnabled$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.data.task.precaching.MmdpEnrollmentStatusPreCachingTask$callGetEnrollmentStatusIfPreCachingEnabled$1", f = "MmdpEnrollmentStatusPreCachingTask.kt", i = {0}, l = {74}, m = "invokeSuspend", n = {"preCachingEnabled"}, s = {"Z$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $swid;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$swid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpEnrollmentStatusPreCachingTask.this.new AnonymousClass1(this.$swid, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zIsPreCachingEnabled = MmdpEnrollmentStatusPreCachingTask.this.preCachingEnabledUseCase.isPreCachingEnabled();
                if (zIsPreCachingEnabled) {
                    Reflection.getOrCreateKotlinClass(MmdpGetGuestEligibilityInformation.class).getSimpleName();
                    MmdpGetGuestEligibilityInformation mmdpGetGuestEligibilityInformation = MmdpEnrollmentStatusPreCachingTask.this.getGuestEligibilityInformation;
                    String str = this.$swid;
                    this.Z$0 = zIsPreCachingEnabled;
                    this.label = 1;
                    if (mmdpGetGuestEligibilityInformation.invoke(str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MmdpEnrollmentStatusPreCachingTask(@NotNull AuthenticationManager authenticationManager, @NotNull m0<AuthenticationEvent> m0Var, @NotNull MmdpGetGuestEligibilityInformation mmdpGetGuestEligibilityInformation, @NotNull MmdpGetEnrollmentInformationPreCachingEnabledUseCase mmdpGetEnrollmentInformationPreCachingEnabledUseCase, @NotNull MmdpEnrollmentFlowCompletionCache mmdpEnrollmentFlowCompletionCache, @NotNull MmdpClearEnrollmentStatusRefreshTimestampUseCase mmdpClearEnrollmentStatusRefreshTimestampUseCase) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(m0Var, "authenticationLiveData");
        Intrinsics.checkNotNullParameter(mmdpGetGuestEligibilityInformation, "getGuestEligibilityInformation");
        Intrinsics.checkNotNullParameter(mmdpGetEnrollmentInformationPreCachingEnabledUseCase, "preCachingEnabledUseCase");
        Intrinsics.checkNotNullParameter(mmdpEnrollmentFlowCompletionCache, "enrollmentFlowCompletionCache");
        Intrinsics.checkNotNullParameter(mmdpClearEnrollmentStatusRefreshTimestampUseCase, "clearEnrollmentStatusRefreshTimestampUseCase");
        this.authenticationManager = authenticationManager;
        this.authenticationLiveData = m0Var;
        this.getGuestEligibilityInformation = mmdpGetGuestEligibilityInformation;
        this.preCachingEnabledUseCase = mmdpGetEnrollmentInformationPreCachingEnabledUseCase;
        this.enrollmentFlowCompletionCache = mmdpEnrollmentFlowCompletionCache;
        this.clearEnrollmentStatusRefreshTimestampUseCase = mmdpClearEnrollmentStatusRefreshTimestampUseCase;
        this.authenticationObserver = new s0() { // from class: com.disney.wdpro.mmdp.data.task.precaching.a
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                MmdpEnrollmentStatusPreCachingTask.authenticationObserver$lambda$0(this.a, (AuthenticationEvent) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void authenticationObserver$lambda$0(MmdpEnrollmentStatusPreCachingTask mmdpEnrollmentStatusPreCachingTask, AuthenticationEvent authenticationEvent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(authenticationEvent, "authenticationEvent");
        if (!(authenticationEvent instanceof AuthenticationEvent.GuestLoggedIn)) {
            if (!(authenticationEvent instanceof AuthenticationEvent.GuestLoggedOut)) {
                throw new NoWhenBranchMatchedException();
            }
            mmdpEnrollmentStatusPreCachingTask.clearEnrollmentStatusRefreshTimestampUseCase.clearTimestamp();
        } else {
            String loggedInUserSwid = LoginExtensionsKt.getLoggedInUserSwid(mmdpEnrollmentStatusPreCachingTask.authenticationManager);
            if (loggedInUserSwid != null) {
                mmdpEnrollmentStatusPreCachingTask.callGetEnrollmentStatusIfPreCachingEnabled(loggedInUserSwid);
            }
        }
    }

    private final void callGetEnrollmentStatusIfPreCachingEnabled(String swid) {
        this.getEnrollmentInformationJob = i.d(AppCoroutineScope.INSTANCE, g1.b(), (r0) null, new AnonymousClass1(swid, null), 2, (Object) null);
    }

    private final void subscribeToLoginLiveData() {
        this.authenticationLiveData.removeObserver(this.authenticationObserver);
        this.authenticationLiveData.observe(x0.i.a(), this.authenticationObserver);
    }

    @Override // com.disney.wdpro.mmdp.data.task.executor.MmdpTask
    public void start() {
        this.enrollmentFlowCompletionCache.isCompleted();
        if (this.enrollmentFlowCompletionCache.isCompleted()) {
            return;
        }
        subscribeToLoginLiveData();
        String loggedInUserSwid = LoginExtensionsKt.getLoggedInUserSwid(this.authenticationManager);
        if (loggedInUserSwid != null) {
            callGetEnrollmentStatusIfPreCachingEnabled(loggedInUserSwid);
        }
    }

    @Override // com.disney.wdpro.mmdp.data.task.executor.MmdpTask
    public void stop() {
        this.authenticationLiveData.removeObserver(this.authenticationObserver);
        f2 f2Var = this.getEnrollmentInformationJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
    }
}
