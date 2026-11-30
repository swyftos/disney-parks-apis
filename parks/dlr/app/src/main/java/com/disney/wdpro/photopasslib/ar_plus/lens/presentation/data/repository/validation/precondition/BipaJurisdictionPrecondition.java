package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractor;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/BipaJurisdictionPrecondition;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/Precondition;", "locationInteractor", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LocationInteractor;", "userInteractor", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "<init>", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LocationInteractor;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;)V", "validatePrecondition", "", "lens", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BipaJurisdictionPrecondition implements Precondition {
    public static final int $stable = 0;

    @NotNull
    private final LocationInteractor locationInteractor;

    @NotNull
    private final UserInteractor userInteractor;

    @Inject
    public BipaJurisdictionPrecondition(@NotNull LocationInteractor locationInteractor, @NotNull UserInteractor userInteractor) {
        Intrinsics.checkNotNullParameter(locationInteractor, "locationInteractor");
        Intrinsics.checkNotNullParameter(userInteractor, "userInteractor");
        this.locationInteractor = locationInteractor;
        this.userInteractor = userInteractor;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.Precondition
    @Nullable
    public Object validatePrecondition(@NotNull ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, @NotNull Continuation<? super Boolean> continuation) {
        boolean zAreEqual;
        if (!aRPlusLensInfoDrawerUI.getUseBiometricData()) {
            zAreEqual = false;
        } else {
            if (this.userInteractor.getUserRestriction().isInBipaJurisdiction() == null) {
                return this.locationInteractor.validateBipaJurisdictionLocationRegions(continuation);
            }
            zAreEqual = Intrinsics.areEqual(this.userInteractor.getUserRestriction().isInBipaJurisdiction(), Boxing.boxBoolean(true));
        }
        return Boxing.boxBoolean(zAreEqual);
    }
}
