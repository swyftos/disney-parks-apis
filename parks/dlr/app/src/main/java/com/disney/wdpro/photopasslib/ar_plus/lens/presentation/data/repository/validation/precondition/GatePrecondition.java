package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition;

import com.disney.wdpro.photopass.services.dto.CBGate;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.GateRestrictionType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/GatePrecondition;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/Precondition;", "userInteractor", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "<init>", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;)V", "validatePrecondition", "", "lens", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GatePrecondition implements Precondition {
    public static final int $stable = 8;

    @NotNull
    private final UserInteractor userInteractor;

    @Inject
    public GatePrecondition(@NotNull UserInteractor userInteractor) {
        Intrinsics.checkNotNullParameter(userInteractor, "userInteractor");
        this.userInteractor = userInteractor;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.Precondition
    @Nullable
    public Object validatePrecondition(@NotNull ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, @NotNull Continuation<? super Boolean> continuation) {
        CBGate cBGate = (CBGate) CollectionsKt.firstOrNull(aRPlusLensInfoDrawerUI.getGates());
        boolean z = false;
        if (Intrinsics.areEqual(cBGate != null ? cBGate.getId() : null, GateRestrictionType.GENIE_PLUS.getTypeName()) && Intrinsics.areEqual(this.userInteractor.getUserRestriction().getHasEntitlement(), Boxing.boxBoolean(false))) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }
}
