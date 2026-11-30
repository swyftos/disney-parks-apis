package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.offer.OrionOfferRepository;
import com.disney.wdpro.ma.support.core.result.Result;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096B¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/usecases/OrionDeleteFlexModsOfferUseCaseImpl;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionDeleteFlexModsOfferUseCase;", "offerRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepository;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/offer/OrionOfferRepository;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "offerSetId", "", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionDeleteFlexModsOfferUseCaseImpl implements OrionDeleteFlexModsOfferUseCase {

    @NotNull
    private final OrionOfferRepository offerRepository;

    @Inject
    public OrionDeleteFlexModsOfferUseCaseImpl(@NotNull OrionOfferRepository orionOfferRepository) {
        Intrinsics.checkNotNullParameter(orionOfferRepository, "offerRepository");
        this.offerRepository = orionOfferRepository;
    }

    @Override // com.disney.wdpro.ma.orion.domain.usecases.OrionDeleteFlexModsOfferUseCase
    @Nullable
    public Object invoke(@NotNull OrionProductType orionProductType, @NotNull String str, @NotNull Continuation<? super Result<Unit>> continuation) {
        return this.offerRepository.deleteOffer(orionProductType, str, continuation);
    }
}
