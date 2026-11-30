package com.disney.wdpro.eservices_ui.olci.viewmodels;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeDetailCopies;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeError;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ArrivalTimeRange;
import com.disney.wdpro.eservices_ui.olci.domain.repository.ArrivalTimeRepository;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.ArrivalTimeData;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.ArrivalTimeScreenState;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ArrivalTimeViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ArrivalTimeRepository;", "arrivalTimeRepository", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ArrivalTimeRepository;)V", "", "loadScreenData", "()V", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;", "timeSlot", "onTimeSlotSelected", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ArrivalTimeRange;)V", "Lkotlin/Function0;", "onSaveSuccess", "onSaveClick", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/ArrivalTimeRepository;", "Lzm0/d0;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/ArrivalTimeScreenState;", "_uiState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nArrivalTimeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrivalTimeViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ArrivalTimeViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,63:1\n230#2,5:64\n230#2,5:69\n*S KotlinDebug\n*F\n+ 1 ArrivalTimeViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ArrivalTimeViewModel\n*L\n40#1:64,5\n51#1:69,5\n*E\n"})
public final class ArrivalTimeViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<ArrivalTimeScreenState> _uiState;

    @NotNull
    private final ArrivalTimeRepository arrivalTimeRepository;

    @NotNull
    private final StateFlow<ArrivalTimeScreenState> uiState;

    /* JADX INFO: renamed from: com.disney.wdpro.eservices_ui.olci.viewmodels.ArrivalTimeViewModel$loadScreenData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.viewmodels.ArrivalTimeViewModel$loadScreenData$1", f = "ArrivalTimeViewModel.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nArrivalTimeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArrivalTimeViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ArrivalTimeViewModel$loadScreenData$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,63:1\n230#2,5:64\n*S KotlinDebug\n*F\n+ 1 ArrivalTimeViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/ArrivalTimeViewModel$loadScreenData$1\n*L\n29#1:64,5\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArrivalTimeViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ArrivalTimeRepository arrivalTimeRepository = ArrivalTimeViewModel.this.arrivalTimeRepository;
                this.label = 1;
                obj = arrivalTimeRepository.fetchArrivalTimeData(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ArrivalTimeData arrivalTimeData = (ArrivalTimeData) obj;
            d0 d0Var = ArrivalTimeViewModel.this._uiState;
            ArrivalTimeViewModel arrivalTimeViewModel = ArrivalTimeViewModel.this;
            do {
                value = d0Var.getValue();
            } while (!d0Var.b(value, ArrivalTimeScreenState.copy$default((ArrivalTimeScreenState) value, false, arrivalTimeData, arrivalTimeViewModel.arrivalTimeRepository.getSelectedTimeSlot(), false, null, 24, null)));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public ArrivalTimeViewModel(@NotNull ArrivalTimeRepository arrivalTimeRepository) {
        Intrinsics.checkNotNullParameter(arrivalTimeRepository, "arrivalTimeRepository");
        this.arrivalTimeRepository = arrivalTimeRepository;
        d0<ArrivalTimeScreenState> d0VarA = s0.a(new ArrivalTimeScreenState(false, null, null, false, null, 31, null));
        this._uiState = d0VarA;
        this.uiState = k.c(d0VarA);
        loadScreenData();
    }

    private final void loadScreenData() {
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @NotNull
    public final StateFlow<ArrivalTimeScreenState> getUiState() {
        return this.uiState;
    }

    public final void onSaveClick(@NotNull Function0<Unit> onSaveSuccess) {
        Object value;
        ArrivalTimeScreenState arrivalTimeScreenState;
        String invalidTime;
        ArrivalTimeDetailCopies copies;
        ArrivalTimeError errors;
        Intrinsics.checkNotNullParameter(onSaveSuccess, "onSaveSuccess");
        ArrivalTimeRange selectedTimeSlot = ((ArrivalTimeScreenState) this._uiState.getValue()).getSelectedTimeSlot();
        if (selectedTimeSlot != null) {
            this.arrivalTimeRepository.saveSelectedTimeSlot(selectedTimeSlot);
            onSaveSuccess.invoke();
            return;
        }
        d0<ArrivalTimeScreenState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
            arrivalTimeScreenState = (ArrivalTimeScreenState) value;
            ArrivalTimeData staticData = arrivalTimeScreenState.getStaticData();
            invalidTime = (staticData == null || (copies = staticData.getCopies()) == null || (errors = copies.getErrors()) == null) ? null : errors.getInvalidTime();
            if (invalidTime == null) {
                invalidTime = "";
            }
        } while (!d0Var.b(value, ArrivalTimeScreenState.copy$default(arrivalTimeScreenState, false, null, null, true, invalidTime, 7, null)));
    }

    public final void onTimeSlotSelected(@NotNull ArrivalTimeRange timeSlot) {
        Intrinsics.checkNotNullParameter(timeSlot, "timeSlot");
        d0<ArrivalTimeScreenState> d0Var = this._uiState;
        while (true) {
            Object value = d0Var.getValue();
            ArrivalTimeRange arrivalTimeRange = timeSlot;
            if (d0Var.b(value, ArrivalTimeScreenState.copy$default((ArrivalTimeScreenState) value, false, null, arrivalTimeRange, false, null, 19, null))) {
                return;
            } else {
                timeSlot = arrivalTimeRange;
            }
        }
    }
}
