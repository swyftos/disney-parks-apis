package com.disney.hkdlprofile.login.views;

import android.content.Intent;
import androidx.lifecycle.u;
import androidx.lifecycle.z0;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import com.disney.hkdlcore.views.maintenance.MaintenanceActivity;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.hkdlprofile.login.views.SignInActivity$observeMaintenance$1$1", f = "SignInActivity.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class SignInActivity$observeMaintenance$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ StateFlow<Boolean> $maintenanceFlow;
    final /* synthetic */ MaintenanceDomain $maintenanceNeededForDomain;
    final /* synthetic */ SignInActivity $this_runCatching;
    int label;
    final /* synthetic */ SignInActivity this$0;

    /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.SignInActivity$observeMaintenance$1$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlprofile.login.views.SignInActivity$observeMaintenance$1$1$1", f = "SignInActivity.kt", i = {0}, l = {103}, m = "invokeSuspend", n = {"$this$repeatOnLifecycle"}, s = {"L$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ StateFlow<Boolean> $maintenanceFlow;
        final /* synthetic */ MaintenanceDomain $maintenanceNeededForDomain;
        final /* synthetic */ SignInActivity $this_runCatching;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ SignInActivity this$0;

        /* JADX INFO: renamed from: com.disney.hkdlprofile.login.views.SignInActivity$observeMaintenance$1$1$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "isMaintenance", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.hkdlprofile.login.views.SignInActivity$observeMaintenance$1$1$1$1", f = "SignInActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00151 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            final /* synthetic */ p0 $$this$repeatOnLifecycle;
            final /* synthetic */ MaintenanceDomain $maintenanceNeededForDomain;
            final /* synthetic */ SignInActivity $this_runCatching;
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ SignInActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00151(p0 p0Var, SignInActivity signInActivity, MaintenanceDomain maintenanceDomain, SignInActivity signInActivity2, Continuation<? super C00151> continuation) {
                super(2, continuation);
                this.$$this$repeatOnLifecycle = p0Var;
                this.this$0 = signInActivity;
                this.$maintenanceNeededForDomain = maintenanceDomain;
                this.$this_runCatching = signInActivity2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00151 c00151 = new C00151(this.$$this$repeatOnLifecycle, this.this$0, this.$maintenanceNeededForDomain, this.$this_runCatching, continuation);
                c00151.Z$0 = ((Boolean) obj).booleanValue();
                return c00151;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                Object obj2;
                boolean z = this.Z$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (z) {
                    i70.a aVar = this.this$0;
                    Serializable serializable = this.$maintenanceNeededForDomain;
                    SignInActivity signInActivity = this.$this_runCatching;
                    try {
                        Result.Companion companion = Result.Companion;
                        Intent intent = new Intent(aVar.getBaseContext(), (Class<?>) MaintenanceActivity.class);
                        intent.putExtra(SignInActivity.KEY_MAINTENANCE_DOMAIN, serializable);
                        signInActivity.launcher.a(intent);
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    Throwable th2 = Result.exceptionOrNull-impl(obj2);
                    if (th2 != null) {
                        th2.getLocalizedMessage();
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(StateFlow<Boolean> stateFlow, SignInActivity signInActivity, MaintenanceDomain maintenanceDomain, SignInActivity signInActivity2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$maintenanceFlow = stateFlow;
            this.this$0 = signInActivity;
            this.$maintenanceNeededForDomain = maintenanceDomain;
            this.$this_runCatching = signInActivity2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$maintenanceFlow, this.this$0, this.$maintenanceNeededForDomain, this.$this_runCatching, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<Boolean> stateFlow = this.$maintenanceFlow;
                C00151 c00151 = new C00151(p0Var, this.this$0, this.$maintenanceNeededForDomain, this.$this_runCatching, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (ln0.k.l(stateFlow, c00151, this) == coroutine_suspended) {
                    return coroutine_suspended;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SignInActivity$observeMaintenance$1$1(SignInActivity signInActivity, StateFlow<Boolean> stateFlow, SignInActivity signInActivity2, MaintenanceDomain maintenanceDomain, Continuation<? super SignInActivity$observeMaintenance$1$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = signInActivity;
        this.$maintenanceFlow = stateFlow;
        this.this$0 = signInActivity2;
        this.$maintenanceNeededForDomain = maintenanceDomain;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SignInActivity$observeMaintenance$1$1(this.$this_runCatching, this.$maintenanceFlow, this.this$0, this.$maintenanceNeededForDomain, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SignInActivity signInActivity = this.$this_runCatching;
            u.b bVar = u.b.RESUMED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$maintenanceFlow, this.this$0, this.$maintenanceNeededForDomain, signInActivity, null);
            this.label = 1;
            if (z0.b(signInActivity, bVar, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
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
