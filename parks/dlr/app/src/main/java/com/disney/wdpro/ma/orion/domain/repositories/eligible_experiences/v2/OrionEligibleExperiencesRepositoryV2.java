package com.disney.wdpro.ma.orion.domain.repositories.eligible_experiences.v2;

import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J8\u0010\u0002\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004`\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H¦@¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/eligible_experiences/v2/OrionEligibleExperiencesRepositoryV2;", "", "getEligibleExperiences", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "parkIds", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionEligibleExperiencesRepositoryV2 {
    @Nullable
    Object getEligibleExperiences(@NotNull List<String> list, @NotNull Continuation<? super Result<? extends List<? extends MAFacility>>> continuation);
}
