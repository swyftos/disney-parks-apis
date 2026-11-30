package com.disney.wdpro.eservices_ui.dine_plans.data.service;

import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansDetails;
import java.io.IOException;
import kotlin.Metadata;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/data/service/DinePlansApiClient;", "", "", "travelPlanId", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;", "fetchDinePlansDetails", "(Ljava/lang/String;)Lkotlinx/coroutines/w0;", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DinePlansApiClient {
    @NotNull
    w0<DinePlansDetails> fetchDinePlansDetails(@Nullable String travelPlanId) throws IOException;
}
