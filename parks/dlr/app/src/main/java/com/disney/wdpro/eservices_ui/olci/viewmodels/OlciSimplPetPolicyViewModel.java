package com.disney.wdpro.eservices_ui.olci.viewmodels;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyContent;
import com.disney.wdpro.eservices_ui.olci.domain.repository.OlciSimplPetPolicyRepository;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.PetPolicyUIState;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/OlciSimplPetPolicyViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciSimplPetPolicyRepository;", "petPolicyRepository", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciSimplPetPolicyRepository;)V", "", "fetchPetPolicyData", "()V", "", "value", "onUpdatePetCounter", "(I)V", "numberOfPets", "Lkotlin/Function0;", "onSaveSuccess", "savePetInformation", "(ILkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/OlciSimplPetPolicyRepository;", "Lzm0/d0;", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/PetPolicyUIState;", "_uiState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOlciSimplPetPolicyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OlciSimplPetPolicyViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/OlciSimplPetPolicyViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,57:1\n230#2,5:58\n230#2,5:63\n230#2,5:68\n*S KotlinDebug\n*F\n+ 1 OlciSimplPetPolicyViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/OlciSimplPetPolicyViewModel\n*L\n25#1:58,5\n34#1:63,5\n43#1:68,5\n*E\n"})
public final class OlciSimplPetPolicyViewModel extends r1 {
    public static final int ONE_DOG = 1;
    public static final int TWO_DOGS = 2;

    @NotNull
    private final d0<PetPolicyUIState> _uiState;

    @NotNull
    private final OlciSimplPetPolicyRepository petPolicyRepository;

    @NotNull
    private final StateFlow<PetPolicyUIState> uiState;
    public static final int $stable = 8;

    @Inject
    public OlciSimplPetPolicyViewModel(@NotNull OlciSimplPetPolicyRepository olciSimplPetPolicyRepository) {
        Intrinsics.checkNotNullParameter(olciSimplPetPolicyRepository, "petPolicyRepository");
        this.petPolicyRepository = olciSimplPetPolicyRepository;
        d0<PetPolicyUIState> d0VarA = s0.a(new PetPolicyUIState(null, false, 0, 7, null));
        this._uiState = d0VarA;
        this.uiState = k.c(d0VarA);
        fetchPetPolicyData();
    }

    private final void fetchPetPolicyData() {
        Object value;
        PetPolicyContent content = this.petPolicyRepository.getContent();
        d0<PetPolicyUIState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, PetPolicyUIState.copy$default((PetPolicyUIState) value, content, false, content != null ? content.getNumberOfPets() : 0, 2, null)));
    }

    @NotNull
    public final StateFlow<PetPolicyUIState> getUiState() {
        return this.uiState;
    }

    public final void onUpdatePetCounter(int value) {
        d0<PetPolicyUIState> d0Var = this._uiState;
        while (true) {
            Object value2 = d0Var.getValue();
            int i = value;
            if (d0Var.b(value2, PetPolicyUIState.copy$default((PetPolicyUIState) value2, null, false, i, 3, null))) {
                return;
            } else {
                value = i;
            }
        }
    }

    public final void savePetInformation(int numberOfPets, @NotNull Function0<Unit> onSaveSuccess) {
        Object value;
        Intrinsics.checkNotNullParameter(onSaveSuccess, "onSaveSuccess");
        if (((PetPolicyUIState) this.uiState.getValue()).isClickEnabled()) {
            d0<PetPolicyUIState> d0Var = this._uiState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.b(value, PetPolicyUIState.copy$default((PetPolicyUIState) value, null, false, 0, 5, null)));
            OlciSimplPetPolicyRepository.savePetInformation$default(this.petPolicyRepository, numberOfPets, null, 2, null);
            onSaveSuccess.invoke();
        }
    }
}
