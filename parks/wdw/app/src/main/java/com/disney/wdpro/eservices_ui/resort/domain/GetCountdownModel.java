package com.disney.wdpro.eservices_ui.resort.domain;

import com.disney.wdpro.eservices_ui.resort.data.CountdownRepository;
import com.disney.wdpro.eservices_ui.resort.data.usecase.UseCase;
import com.disney.wdpro.eservices_ui.resort.mvp.model.CountdownModel;
import com.disney.wdpro.eservices_ui.resort.utils.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/domain/GetCountdownModel;", "Lcom/disney/wdpro/eservices_ui/resort/data/usecase/UseCase;", "Lcom/disney/wdpro/eservices_ui/resort/utils/Result;", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/CountdownModel;", "countdownRepository", "Lcom/disney/wdpro/eservices_ui/resort/data/CountdownRepository;", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/data/CountdownRepository;)V", "call", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class GetCountdownModel implements UseCase<Result<? extends CountdownModel>> {

    @NotNull
    private final CountdownRepository countdownRepository;

    @Inject
    public GetCountdownModel(@NotNull CountdownRepository countdownRepository) {
        Intrinsics.checkNotNullParameter(countdownRepository, "countdownRepository");
        this.countdownRepository = countdownRepository;
    }

    static /* synthetic */ Object call$suspendImpl(GetCountdownModel getCountdownModel, Continuation<? super Result<? extends CountdownModel>> continuation) {
        return getCountdownModel.countdownRepository.getCountdownModel(continuation);
    }

    @Override // com.disney.wdpro.eservices_ui.resort.data.usecase.UseCase
    @Nullable
    public Object call(@NotNull Continuation<? super Result<? extends CountdownModel>> continuation) {
        return call$suspendImpl(this, continuation);
    }
}
