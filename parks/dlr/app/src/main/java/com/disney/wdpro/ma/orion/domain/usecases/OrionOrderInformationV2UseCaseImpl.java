package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.orion.domain.repositories.payment.v2.OrionOrderInformationV2Repository;
import com.disney.wdpro.ma.orion.domain.repositories.payment.v2.OrionOrderWithItemsInformation;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JH\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096B¢\u0006\u0002\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/usecases/OrionOrderInformationV2UseCaseImpl;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionOrderInformationV2UseCase;", "repository", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/v2/OrionOrderInformationV2Repository;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/payment/v2/OrionOrderInformationV2Repository;)V", "getRepository", "()Lcom/disney/wdpro/ma/orion/domain/repositories/payment/v2/OrionOrderInformationV2Repository;", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/v2/OrionOrderWithItemsInformation;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", EADetailsManagerImpl.ORDER_ID, "", "generalProductId", EADetailsManagerImpl.GUEST_IDS, "", "productDate", "Ljava/time/LocalDate;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionOrderInformationV2UseCaseImpl implements OrionOrderInformationV2UseCase {

    @NotNull
    private final OrionOrderInformationV2Repository repository;

    public OrionOrderInformationV2UseCaseImpl(@NotNull OrionOrderInformationV2Repository orionOrderInformationV2Repository) {
        Intrinsics.checkNotNullParameter(orionOrderInformationV2Repository, "repository");
        this.repository = orionOrderInformationV2Repository;
    }

    @NotNull
    public final OrionOrderInformationV2Repository getRepository() {
        return this.repository;
    }

    @Override // com.disney.wdpro.ma.orion.domain.usecases.OrionOrderInformationV2UseCase
    @Nullable
    public Object invoke(@Nullable String str, @NotNull String str2, @NotNull List<String> list, @Nullable LocalDate localDate, @NotNull Continuation<? super Result<OrionOrderWithItemsInformation>> continuation) {
        return this.repository.createGeniePlusOrder(str, str2, list, localDate, continuation);
    }
}
