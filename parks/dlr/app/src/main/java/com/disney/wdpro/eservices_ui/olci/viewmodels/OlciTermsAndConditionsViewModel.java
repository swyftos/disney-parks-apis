package com.disney.wdpro.eservices_ui.olci.viewmodels;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.CheckInTermsAndConditions;
import com.disney.wdpro.eservices_ui.olci.domain.repository.OlciTermsAndConditionsRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import zm0.d0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/OlciTermsAndConditionsViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciTermsAndConditionsRepository;", "olciTermsAndConditionsRepository", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciTermsAndConditionsRepository;)V", "", "fetchOlciTermsAndConditionsData", "()V", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciTermsAndConditionsRepository;", "Lzm0/d0;", "Lcom/disney/wdpro/eservices_ui/olci/viewmodels/OlciTermsAndConditionsScreenState;", "_olciTermsAndConditionsScreenState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "olciTermsAndConditionsScreenState", "Lkotlinx/coroutines/flow/StateFlow;", "getOlciTermsAndConditionsScreenState", "()Lkotlinx/coroutines/flow/StateFlow;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OlciTermsAndConditionsViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<OlciTermsAndConditionsScreenState> _olciTermsAndConditionsScreenState;

    @NotNull
    private final OlciTermsAndConditionsRepository olciTermsAndConditionsRepository;

    @NotNull
    private final StateFlow<OlciTermsAndConditionsScreenState> olciTermsAndConditionsScreenState;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.OlciTermsAndConditionsViewModel$fetchOlciTermsAndConditionsData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.OlciTermsAndConditionsViewModel$fetchOlciTermsAndConditionsData$1", f = "OlciTermsAndConditionsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nOlciTermsAndConditionsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OlciTermsAndConditionsViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/OlciTermsAndConditionsViewModel$fetchOlciTermsAndConditionsData$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,40:1\n230#2,5:41\n*S KotlinDebug\n*F\n+ 1 OlciTermsAndConditionsViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/OlciTermsAndConditionsViewModel$fetchOlciTermsAndConditionsData$1\n*L\n29#1:41,5\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OlciTermsAndConditionsViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CheckInTermsAndConditions checkInTermsAndConditionsFetchScreenContent = OlciTermsAndConditionsViewModel.this.olciTermsAndConditionsRepository.fetchScreenContent();
            d0 d0Var = OlciTermsAndConditionsViewModel.this._olciTermsAndConditionsScreenState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.b(value, ((OlciTermsAndConditionsScreenState) value).copy(checkInTermsAndConditionsFetchScreenContent)));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public OlciTermsAndConditionsViewModel(@NotNull OlciTermsAndConditionsRepository olciTermsAndConditionsRepository) {
        Intrinsics.checkNotNullParameter(olciTermsAndConditionsRepository, "olciTermsAndConditionsRepository");
        this.olciTermsAndConditionsRepository = olciTermsAndConditionsRepository;
        d0<OlciTermsAndConditionsScreenState> d0VarA = s0.a(new OlciTermsAndConditionsScreenState(null, 1, null));
        this._olciTermsAndConditionsScreenState = d0VarA;
        this.olciTermsAndConditionsScreenState = d0VarA;
        fetchOlciTermsAndConditionsData();
    }

    private final void fetchOlciTermsAndConditionsData() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @NotNull
    public final StateFlow<OlciTermsAndConditionsScreenState> getOlciTermsAndConditionsScreenState() {
        return this.olciTermsAndConditionsScreenState;
    }
}
