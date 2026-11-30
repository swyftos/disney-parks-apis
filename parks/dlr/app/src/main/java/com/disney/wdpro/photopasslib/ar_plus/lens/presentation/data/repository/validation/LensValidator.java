package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.LensPrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.RestrictionType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001Jj\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u001e\u0010\u0007\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\b2\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LensValidator;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/Validator;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/LensPrecondition;", "executeValidations", "", "lens", "onValidationFailed", "Lkotlin/Function3;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;", "", "onValidationPassed", "fromInfo", "fromDeeplink", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LensValidator extends Validator<ARPlusLensInfoDrawerUI, LensPrecondition> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object executeValidations$default(LensValidator lensValidator, ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, Function3 function3, Function3 function4, boolean z, boolean z2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeValidations");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        return lensValidator.executeValidations(aRPlusLensInfoDrawerUI, function3, function4, z, z2, continuation);
    }

    @Nullable
    Object executeValidations(@NotNull ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, @NotNull Function3<? super ARPlusLensInfoDrawerUI, ? super RestrictionType, ? super Boolean, Unit> function3, @NotNull Function3<? super ARPlusLensInfoDrawerUI, ? super Boolean, ? super Boolean, Unit> function4, boolean z, boolean z2, @NotNull Continuation<? super Unit> continuation);
}
