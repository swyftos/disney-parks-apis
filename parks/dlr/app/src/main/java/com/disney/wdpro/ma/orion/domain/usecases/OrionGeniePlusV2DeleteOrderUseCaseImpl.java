package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepository;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096B¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2DeleteOrderUseCaseImpl;", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2DeleteOrderUseCase;", "orderRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepository;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepository;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", EADetailsManagerImpl.ORDER_ID, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2DeleteOrderUseCaseImpl implements OrionGeniePlusV2DeleteOrderUseCase {

    @NotNull
    private final OrionGeniePlusOrderRepository orderRepository;

    @Inject
    public OrionGeniePlusV2DeleteOrderUseCaseImpl(@NotNull OrionGeniePlusOrderRepository orionGeniePlusOrderRepository) {
        Intrinsics.checkNotNullParameter(orionGeniePlusOrderRepository, "orderRepository");
        this.orderRepository = orionGeniePlusOrderRepository;
    }

    @Override // com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2DeleteOrderUseCase
    @Nullable
    public Object invoke(@NotNull String str, @NotNull Continuation<? super Result<Unit>> continuation) {
        return this.orderRepository.genieDeleteOrder(str, continuation);
    }
}
