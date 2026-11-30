package com.disney.wdpro.ma.das.api.usecases;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.finder.FdsFinderScreenContentRepository;
import com.disney.wdpro.ma.das.domain.repositories.availability.DasSingleExperienceAvailabilityRepository;
import com.disney.wdpro.ma.das.domain.repositories.availability.FdsExperienceAvailabilityRepository;
import com.disney.wdpro.ma.das.domain.repositories.eligibility.DasUserEligibilityRepository;
import com.disney.wdpro.ma.das.services.format.DasDisplayDateTimeFormatter;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
public final class FdsGetAvailableFacilitiesUseCase_Factory implements e<FdsGetAvailableFacilitiesUseCase> {
    private final j<FdsExperienceAvailabilityRepository> availabilityRepositoryProvider;
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;
    private final j<DasDisplayDateTimeFormatter> dateTimeFormatterProvider;
    private final j<DasUserEligibilityRepository> eligibilityRepositoryProvider;
    private final j<FdsFinderScreenContentRepository> screenContentRepositoryProvider;
    private final j<DasSingleExperienceAvailabilityRepository> singleExperienceAvailabilityRepositoryProvider;

    private FdsGetAvailableFacilitiesUseCase_Factory(j<Context> jVar, j<o> jVar2, j<FdsExperienceAvailabilityRepository> jVar3, j<FdsFinderScreenContentRepository> jVar4, j<DasUserEligibilityRepository> jVar5, j<DasSingleExperienceAvailabilityRepository> jVar6, j<DasDisplayDateTimeFormatter> jVar7) {
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.availabilityRepositoryProvider = jVar3;
        this.screenContentRepositoryProvider = jVar4;
        this.eligibilityRepositoryProvider = jVar5;
        this.singleExperienceAvailabilityRepositoryProvider = jVar6;
        this.dateTimeFormatterProvider = jVar7;
    }

    public static FdsGetAvailableFacilitiesUseCase_Factory create(j<Context> jVar, j<o> jVar2, j<FdsExperienceAvailabilityRepository> jVar3, j<FdsFinderScreenContentRepository> jVar4, j<DasUserEligibilityRepository> jVar5, j<DasSingleExperienceAvailabilityRepository> jVar6, j<DasDisplayDateTimeFormatter> jVar7) {
        return new FdsGetAvailableFacilitiesUseCase_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static FdsGetAvailableFacilitiesUseCase newInstance(Context context, o oVar, FdsExperienceAvailabilityRepository fdsExperienceAvailabilityRepository, FdsFinderScreenContentRepository fdsFinderScreenContentRepository, DasUserEligibilityRepository dasUserEligibilityRepository, DasSingleExperienceAvailabilityRepository dasSingleExperienceAvailabilityRepository, DasDisplayDateTimeFormatter dasDisplayDateTimeFormatter) {
        return new FdsGetAvailableFacilitiesUseCase(context, oVar, fdsExperienceAvailabilityRepository, fdsFinderScreenContentRepository, dasUserEligibilityRepository, dasSingleExperienceAvailabilityRepository, dasDisplayDateTimeFormatter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FdsGetAvailableFacilitiesUseCase m7get() {
        return newInstance((Context) this.contextProvider.get(), (o) this.crashHelperProvider.get(), (FdsExperienceAvailabilityRepository) this.availabilityRepositoryProvider.get(), (FdsFinderScreenContentRepository) this.screenContentRepositoryProvider.get(), (DasUserEligibilityRepository) this.eligibilityRepositoryProvider.get(), (DasSingleExperienceAvailabilityRepository) this.singleExperienceAvailabilityRepositoryProvider.get(), (DasDisplayDateTimeFormatter) this.dateTimeFormatterProvider.get());
    }
}
