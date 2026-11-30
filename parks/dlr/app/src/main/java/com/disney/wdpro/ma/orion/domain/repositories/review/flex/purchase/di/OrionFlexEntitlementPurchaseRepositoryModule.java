package com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.di;

import com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.OrionFlexEntitlementPurchaseRepository;
import com.disney.wdpro.ma.orion.domain.repositories.review.flex.purchase.OrionFlexEntitlementPurchaseRepositoryImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/di/OrionFlexEntitlementPurchaseRepositoryModule;", "", "<init>", "()V", "providesOrionFlexEntitlementPurchaseRepository", "Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionFlexEntitlementPurchaseRepository;", "orionEntitlementRepositoryImpl", "Lcom/disney/wdpro/ma/orion/domain/repositories/review/flex/purchase/OrionFlexEntitlementPurchaseRepositoryImpl;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionFlexEntitlementPurchaseRepositoryModule {
    @NotNull
    public final OrionFlexEntitlementPurchaseRepository providesOrionFlexEntitlementPurchaseRepository(@NotNull OrionFlexEntitlementPurchaseRepositoryImpl orionEntitlementRepositoryImpl) {
        Intrinsics.checkNotNullParameter(orionEntitlementRepositoryImpl, "orionEntitlementRepositoryImpl");
        return orionEntitlementRepositoryImpl;
    }
}
