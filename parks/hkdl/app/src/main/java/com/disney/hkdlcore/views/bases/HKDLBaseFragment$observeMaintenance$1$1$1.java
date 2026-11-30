package com.disney.hkdlcore.views.bases;

import androidx.lifecycle.e0;
import androidx.lifecycle.u;
import androidx.lifecycle.z0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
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

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.hkdlcore.views.bases.HKDLBaseFragment$observeMaintenance$1$1$1", f = "HKDLBaseFragment.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class HKDLBaseFragment$observeMaintenance$1$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ MaintenanceDomain $it;
    final /* synthetic */ MaintenanceUseCase $maintenanceUseCase;
    final /* synthetic */ HKDLBaseFragment<Binding> $this_runCatching;
    int label;

    /* JADX INFO: renamed from: com.disney.hkdlcore.views.bases.HKDLBaseFragment$observeMaintenance$1$1$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.views.bases.HKDLBaseFragment$observeMaintenance$1$1$1$1", f = "HKDLBaseFragment.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MaintenanceDomain $it;
        final /* synthetic */ MaintenanceUseCase $maintenanceUseCase;
        final /* synthetic */ HKDLBaseFragment<Binding> $this_runCatching;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(HKDLBaseFragment<Binding> hKDLBaseFragment, MaintenanceUseCase maintenanceUseCase, MaintenanceDomain maintenanceDomain, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_runCatching = hKDLBaseFragment;
            this.$maintenanceUseCase = maintenanceUseCase;
            this.$it = maintenanceDomain;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$this_runCatching, this.$maintenanceUseCase, this.$it, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HKDLBaseFragment<Binding> hKDLBaseFragment = this.$this_runCatching;
                MaintenanceUseCase maintenanceUseCase = this.$maintenanceUseCase;
                MaintenanceDomain maintenanceDomain = this.$it;
                this.label = 1;
                if (hKDLBaseFragment.handleMaintenance(maintenanceUseCase, maintenanceDomain, this) == coroutine_suspended) {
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
    HKDLBaseFragment$observeMaintenance$1$1$1(HKDLBaseFragment<Binding> hKDLBaseFragment, MaintenanceUseCase maintenanceUseCase, MaintenanceDomain maintenanceDomain, Continuation<? super HKDLBaseFragment$observeMaintenance$1$1$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = hKDLBaseFragment;
        this.$maintenanceUseCase = maintenanceUseCase;
        this.$it = maintenanceDomain;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HKDLBaseFragment$observeMaintenance$1$1$1(this.$this_runCatching, this.$maintenanceUseCase, this.$it, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            e0 viewLifecycleOwner = this.$this_runCatching.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            u.b bVar = u.b.RESUMED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_runCatching, this.$maintenanceUseCase, this.$it, null);
            this.label = 1;
            if (z0.b(viewLifecycleOwner, bVar, anonymousClass1, this) == coroutine_suspended) {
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
