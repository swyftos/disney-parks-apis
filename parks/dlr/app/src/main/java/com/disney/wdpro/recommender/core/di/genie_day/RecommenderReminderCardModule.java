package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.cms.commons.validation.RecommenderValidateReminderTypeUseCase;
import com.disney.wdpro.recommender.cms.commons.validation.RecommenderValidateReminderTypeUseCaseImpl;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/genie_day/RecommenderReminderCardModule;", "", "<init>", "()V", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfiguration;", "config", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/cms/commons/validation/RecommenderValidateReminderTypeUseCase;", "providesValidateReminderTypeUseCase", "(Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfiguration;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/recommender/cms/commons/validation/RecommenderValidateReminderTypeUseCase;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderReminderCardModule {
    public static final int $stable = 0;

    @NotNull
    public final RecommenderValidateReminderTypeUseCase providesValidateReminderTypeUseCase(@NotNull GenieRecommenderConfiguration config, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new RecommenderValidateReminderTypeUseCaseImpl(config, crashHelper);
    }
}
