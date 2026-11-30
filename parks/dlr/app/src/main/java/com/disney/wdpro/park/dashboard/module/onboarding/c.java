package com.disney.wdpro.park.dashboard.module.onboarding;

import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.module.onboarding.ClientCardSource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\b\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/onboarding/c;", "", "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource;", "clientCardSource", "<init>", "(Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource;)V", "", "b", "()Z", "c", "Lcom/disney/wdpro/support/dashboard/Constraints;", "constraints", "", "d", "(Lcom/disney/wdpro/support/dashboard/Constraints;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource;", "a", "()Lcom/disney/wdpro/support/dashboard/module/onboarding/ClientCardSource;", "_isEnabled", "Z", "get_isEnabled", "f", "(Z)V", "_isOptedIn", "get_isOptedIn", "g", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class c {
    public static final int $stable = 8;
    private boolean _isEnabled;
    private boolean _isOptedIn;

    @NotNull
    private final ClientCardSource clientCardSource;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.dashboard.module.onboarding.ClientCardSourceWrapper$refresh$2", f = "ClientCardSourceWrapper.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Constraints $constraints;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Constraints constraints, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$constraints = constraints;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return c.this.new a(this.$constraints, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ClientCardSource clientCardSource = c.this.getClientCardSource();
                boolean onProperty = this.$constraints.getOnProperty();
                this.label = 1;
                obj = clientCardSource.fetchStatus(onProperty, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ClientCardSource.EnrollmentStatus enrollmentStatus = (ClientCardSource.EnrollmentStatus) obj;
            c.this.f(enrollmentStatus != ClientCardSource.EnrollmentStatus.DISABLED);
            c.this.g(enrollmentStatus == ClientCardSource.EnrollmentStatus.COMPLETED);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public c(@NotNull ClientCardSource clientCardSource) {
        Intrinsics.checkNotNullParameter(clientCardSource, "clientCardSource");
        this.clientCardSource = clientCardSource;
    }

    static /* synthetic */ Object e(c cVar, Constraints constraints, Continuation<? super Unit> continuation) {
        Object objG = q0.g(cVar.new a(constraints, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ClientCardSource getClientCardSource() {
        return this.clientCardSource;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean get_isEnabled() {
        return this._isEnabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean get_isOptedIn() {
        return this._isOptedIn;
    }

    @Nullable
    public Object d(@NotNull Constraints constraints, @NotNull Continuation<? super Unit> continuation) {
        return e(this, constraints, continuation);
    }

    protected final void f(boolean z) {
        this._isEnabled = z;
    }

    protected final void g(boolean z) {
        this._isOptedIn = z;
    }
}
