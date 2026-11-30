package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.domain.repositories.order.OrionGeniePlusOrderRepositoryImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusDeleteOrderItemUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusDeleteOrderItemUseCaseImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusGetOrderDetailsUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusGetOrderDetailsUseCaseImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2DeleteOrderUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2DeleteOrderUseCaseImpl;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2OrderCheckoutUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGeniePlusV2OrderCheckoutUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\u000bJ\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\u000eJ\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/di/OrionGeniePlusV2ReviewDetailsUseCaseModule;", "", "<init>", "()V", "provideOrderDetailsUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusGetOrderDetailsUseCase;", "impl", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepositoryImpl;", "provideOrderDetailsUseCase$orion_ui_release", "provideDeleteOrderItemUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusDeleteOrderItemUseCase;", "provideDeleteOrderItemUseCase$orion_ui_release", "provideOrderCheckoutUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2OrderCheckoutUseCase;", "provideOrderCheckoutUseCase$orion_ui_release", "provideDeleteOrderUseCase", "Lcom/disney/wdpro/ma/orion/domain/usecases/OrionGeniePlusV2DeleteOrderUseCase;", "provideDeleteOrderUseCase$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2ReviewDetailsUseCaseModule {
    public static final int $stable = 0;

    @NotNull
    public final OrionGeniePlusDeleteOrderItemUseCase provideDeleteOrderItemUseCase$orion_ui_release(@NotNull OrionGeniePlusOrderRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new OrionGeniePlusDeleteOrderItemUseCaseImpl(impl);
    }

    @NotNull
    public final OrionGeniePlusV2DeleteOrderUseCase provideDeleteOrderUseCase$orion_ui_release(@NotNull OrionGeniePlusOrderRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new OrionGeniePlusV2DeleteOrderUseCaseImpl(impl);
    }

    @NotNull
    public final OrionGeniePlusV2OrderCheckoutUseCase provideOrderCheckoutUseCase$orion_ui_release(@NotNull OrionGeniePlusOrderRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new OrionGeniePlusV2OrderCheckoutUseCaseImpl(impl);
    }

    @NotNull
    public final OrionGeniePlusGetOrderDetailsUseCase provideOrderDetailsUseCase$orion_ui_release(@NotNull OrionGeniePlusOrderRepositoryImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return new OrionGeniePlusGetOrderDetailsUseCaseImpl(impl);
    }
}
