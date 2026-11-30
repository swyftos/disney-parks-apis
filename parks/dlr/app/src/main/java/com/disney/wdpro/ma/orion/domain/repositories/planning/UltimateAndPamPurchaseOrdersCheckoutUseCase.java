package com.disney.wdpro.ma.orion.domain.repositories.planning;

import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningCheckoutResponseDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderFulfillmentResponseDomainModel;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J8\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u000b\u0010\fJH\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\bj\b\u0012\u0004\u0012\u00020\u000f`\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H¦@¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/UltimateAndPamPurchaseOrdersCheckoutUseCase;", "", "", EADetailsManagerImpl.ORDER_ID, "Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter$ReportData;", "reportData", "Lkotlinx/coroutines/p0;", "scope", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningCheckoutResponseDomainModel;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "initialize", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter$ReportData;Lkotlinx/coroutines/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paymentClientId", "paymentSessionToken", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderFulfillmentResponseDomainModel;", "fulfill", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/new_relic/OrionPamNewRelicReporter$ReportData;Lkotlinx/coroutines/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UltimateAndPamPurchaseOrdersCheckoutUseCase {
    @Nullable
    Object fulfill(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull OrionPamNewRelicReporter.ReportData reportData, @NotNull p0 p0Var, @NotNull Continuation<? super Result<PlanningOrderFulfillmentResponseDomainModel>> continuation);

    @Nullable
    Object initialize(@NotNull String str, @NotNull OrionPamNewRelicReporter.ReportData reportData, @NotNull p0 p0Var, @NotNull Continuation<? super Result<PlanningCheckoutResponseDomainModel>> continuation);
}
