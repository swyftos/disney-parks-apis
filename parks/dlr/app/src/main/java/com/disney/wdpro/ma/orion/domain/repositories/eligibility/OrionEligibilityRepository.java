package com.disney.wdpro.ma.orion.domain.repositories.eligibility;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.model.OrionYourGuestsModel;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionConflict;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.services.ea.models.response.GuestEligibilityResponse;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\\\u0010\u0002\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004`\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000eH¦@¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0003j\b\u0012\u0004\u0012\u00020\u0011`\u0006H¦@¢\u0006\u0002\u0010\u0012J&\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0003j\b\u0012\u0004\u0012\u00020\u0014`\u00062\u0006\u0010\u0015\u001a\u00020\u0016H¦@¢\u0006\u0002\u0010\u0017JD\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00190\u0003j\b\u0012\u0004\u0012\u00020\u0019`\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001bH¦@¢\u0006\u0002\u0010\u001c¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/OrionEligibilityRepository;", "", "getGroupAndProductEligibility", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionConflict;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "activeGuestId", "", EADetailsManagerImpl.GUEST_IDS, "", "productId", "parkId", "date", "Ljava/time/LocalDate;", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveUserEligibility", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGuestsEligibility", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/model/OrionYourGuestsModel;", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "(Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTimeSelectionEligibilityForAProduct", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestEligibilityResponse;", "selectedDateTime", "Ljava/time/LocalDateTime;", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDateTime;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionEligibilityRepository {
    @Nullable
    Object getActiveUserEligibility(@NotNull Continuation<? super Result<OrionUserEligibility>> continuation);

    @Nullable
    Object getGroupAndProductEligibility(@NotNull String str, @NotNull List<String> list, @Nullable String str2, @Nullable String str3, @NotNull LocalDate localDate, @NotNull Continuation<? super Result<? extends Set<OrionConflict>>> continuation);

    @Nullable
    Object getGuestsEligibility(@NotNull OrionProductType orionProductType, @NotNull Continuation<? super Result<OrionYourGuestsModel>> continuation);

    @Nullable
    Object getTimeSelectionEligibilityForAProduct(@NotNull List<String> list, @NotNull String str, @NotNull String str2, @NotNull LocalDateTime localDateTime, @NotNull Continuation<? super Result<GuestEligibilityResponse>> continuation);
}
