package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesV2ScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesV2ScreenContentRepository;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.OrionEligibleExperiencesSortingProvider;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.view_commons.providers.MASortingProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0001¢\u0006\u0002\b\tJ\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/di/OrionEligibleExperiencesModalActivityModule;", "", "<init>", "()V", "provideScreenContentRepository", "Lcom/disney/wdpro/ma/support/couchbase/MAScreenContentSuspendRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContent;", "screenContentRepository", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesV2ScreenContentRepository;", "provideScreenContentRepository$orion_ui_release", "provideExperiencesSortingProvider", "Lcom/disney/wdpro/ma/view_commons/providers/MASortingProvider;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "sortingProvider", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/OrionEligibleExperiencesSortingProvider;", "provideExperiencesSortingProvider$orion_ui_release", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionEligibleExperiencesModalActivityModule {
    public static final int $stable = 0;

    @NotNull
    public final MASortingProvider<MAFacility> provideExperiencesSortingProvider$orion_ui_release(@NotNull OrionEligibleExperiencesSortingProvider sortingProvider) {
        Intrinsics.checkNotNullParameter(sortingProvider, "sortingProvider");
        return sortingProvider;
    }

    @NotNull
    public final MAScreenContentSuspendRepository<OrionEligibleExperiencesV2ScreenContent> provideScreenContentRepository$orion_ui_release(@NotNull OrionEligibleExperiencesV2ScreenContentRepository screenContentRepository) {
        Intrinsics.checkNotNullParameter(screenContentRepository, "screenContentRepository");
        return screenContentRepository;
    }
}
