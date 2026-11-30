package com.disney.wdpro.ma.orion.domain.repositories.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.eligible_experiences.OrionEligibleExperiencesModalScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.eligible_experiences.OrionEligibleExperiencesModalScreenContentRepository;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH!¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/di/OrionEligibleExperiencesBindingsModule;", "", "<init>", "()V", "bindsEligibleExperiencesContentRepository", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/eligible_experiences/OrionEligibleExperiencesModalScreenContent;", "impl", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/eligible_experiences/OrionEligibleExperiencesModalScreenContentRepository;", "bindsEligibleExperiencesContentRepository$orion_domain_release", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionEligibleExperiencesBindingsModule {
    @NotNull
    public abstract OrionScreenContentRepository<OrionEligibleExperiencesModalScreenContent> bindsEligibleExperiencesContentRepository$orion_domain_release(@NotNull OrionEligibleExperiencesModalScreenContentRepository impl);
}
