package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R.\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/ValidationModel;", "T", "R", "", "sortOrder", "", "getSortOrder", "()I", "precondition", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "getPrecondition", "()Lkotlin/jvm/functions/Function2;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ValidationModel<T, R> {
    @NotNull
    Function2<T, Continuation<? super R>, Object> getPrecondition();

    int getSortOrder();
}
