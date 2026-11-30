package com.disney.wdpro.ma.detail.domain.repositories.redeem.di;

import com.disney.wdpro.ma.detail.domain.repositories.content.MARedemptionContentRepository;
import com.disney.wdpro.ma.detail.domain.repositories.content.MARedemptionContentRepositoryImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/repositories/redeem/di/MARedeemBindingsModule;", "", "<init>", "()V", "bindsRedeemContentRepository", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionContentRepository;", "redeemContentRepositoryImpl", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/MARedemptionContentRepositoryImpl;", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public abstract class MARedeemBindingsModule {
    @NotNull
    public abstract MARedemptionContentRepository bindsRedeemContentRepository(@NotNull MARedemptionContentRepositoryImpl redeemContentRepositoryImpl);
}
