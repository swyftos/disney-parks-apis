package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.RestrictionType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.UserPrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusUserRestriction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001JD\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u000bH¦@¢\u0006\u0002\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserValidator;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/Validator;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/UserPrecondition;", "executeValidations", "", "userRestriction", "onValidationFailed", "Lkotlin/Function2;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;", "onValidationPassed", "Lkotlin/Function1;", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UserValidator extends Validator<ARPlusUserRestriction, UserPrecondition> {
    @Nullable
    Object executeValidations(@NotNull ARPlusUserRestriction aRPlusUserRestriction, @NotNull Function2<? super RestrictionType, ? super ARPlusUserRestriction, Unit> function2, @NotNull Function1<? super ARPlusUserRestriction, Unit> function1, @NotNull Continuation<? super Unit> continuation);
}
