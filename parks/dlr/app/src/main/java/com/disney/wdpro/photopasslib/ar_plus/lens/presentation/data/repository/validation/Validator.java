package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.ValidationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u000e\u0010\t\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006H¦@¢\u0006\u0002\u0010\u000eR$\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/Validator;", "T", "R", "", "validations", "", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/ValidationModel;", "getValidations", "()Ljava/util/List;", "initializeValidations", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addValidation", "validation", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/ValidationModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Validator<T, R> {
    @Nullable
    Object addValidation(@NotNull ValidationModel<T, R> validationModel, @NotNull Continuation<? super Unit> continuation);

    @NotNull
    List<ValidationModel<T, R>> getValidations();

    @Nullable
    Object initializeValidations(@NotNull Continuation<? super Unit> continuation);
}
