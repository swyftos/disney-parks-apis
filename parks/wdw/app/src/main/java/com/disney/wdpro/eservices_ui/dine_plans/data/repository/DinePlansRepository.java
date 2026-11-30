package com.disney.wdpro.eservices_ui.dine_plans.data.repository;

import com.disney.wdpro.eservices_ui.commons.utils.Result;
import com.disney.wdpro.eservices_ui.dine_plans.data.dto.DinePlansDetails;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0002\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/dine_plans/data/repository/DinePlansRepository;", "", "fetchDinePlans", "Lcom/disney/wdpro/eservices_ui/commons/utils/Result;", "Lcom/disney/wdpro/eservices_ui/dine_plans/data/dto/DinePlansDetails;", "reservationNumber", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-dine-plans_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DinePlansRepository {
    @Nullable
    Object fetchDinePlans(@Nullable String str, @NotNull Continuation<? super Result<? extends DinePlansDetails>> continuation);
}
