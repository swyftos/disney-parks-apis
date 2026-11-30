package com.disney.wdpro.ma.orion.domain.repositories.basket;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.client.general.DeleteBasketPayload;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/basket/OrionBasketRepositoryImpl;", "Lcom/disney/wdpro/ma/orion/domain/repositories/basket/OrionBasketRepository;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "apiClient", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;Lcom/disney/wdpro/analytics/o;)V", "", "basketId", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "deleteBasket", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/ma/orion/services/ea/client/OrionVASEaApiClient;", "Lcom/disney/wdpro/analytics/o;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionBasketRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionBasketRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/basket/OrionBasketRepositoryImpl\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n*L\n1#1,34:1\n27#2,5:35\n*S KotlinDebug\n*F\n+ 1 OrionBasketRepository.kt\ncom/disney/wdpro/ma/orion/domain/repositories/basket/OrionBasketRepositoryImpl\n*L\n22#1:35,5\n*E\n"})
public final class OrionBasketRepositoryImpl implements OrionBasketRepository {

    @NotNull
    private final OrionVASEaApiClient apiClient;

    @NotNull
    private final o crashHelper;

    @Inject
    public OrionBasketRepositoryImpl(@NotNull OrionVASEaApiClient orionVASEaApiClient, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(orionVASEaApiClient, "apiClient");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.apiClient = orionVASEaApiClient;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.ma.orion.domain.repositories.basket.OrionBasketRepository
    @Nullable
    public Object deleteBasket(@NotNull String str, @NotNull Continuation<? super Result<Boolean>> continuation) {
        o oVar = this.crashHelper;
        try {
            return new Result.Success(Boxing.boxBoolean(ResultKt.isSuccess2XX(this.apiClient.generalResource().deleteBasket(new DeleteBasketPayload(new DeleteBasketPayload.PathParameters(str))).d())));
        } catch (Exception e) {
            oVar.recordHandledException(e);
            return new Result.Failure(e);
        }
    }
}
