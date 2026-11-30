package com.disney.wdpro.ma.orion.domain.repositories.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenContentRepository;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH!¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/di/OrionFlexModsModifyExperienceBindingsModule;", "", "<init>", "()V", "bindsContentRepository", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;", "impl", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContentRepository;", "bindsContentRepository$orion_domain_release", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionFlexModsModifyExperienceBindingsModule {
    @NotNull
    public abstract OrionScreenContentRepository<OrionFlexModsModifyExperienceScreenContent> bindsContentRepository$orion_domain_release(@NotNull OrionFlexModsModifyExperienceScreenContentRepository impl);
}
