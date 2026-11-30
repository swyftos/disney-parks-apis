package com.disney.wdpro.hawkeye.domain.link.repository;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ts.HawkeyeClaimableProduct;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J0\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/link/repository/a;", "", "Lts/b;", PassesResourceConstants.UpgradesLandingConstants.HERO_IMAGE_URL_TYPE, "", "id", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lts/a;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Lts/b;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @Nullable
    Object a(@NotNull ts.b bVar, @NotNull String str, @NotNull Continuation<? super Result<HawkeyeClaimableProduct>> continuation);
}
