package com.disney.wdpro.ma.orion.ui.experiences.analytics;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"getAvailableExperienceEventKeys", "", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;", "productStringHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OrionModificationExperienceExtensionsKt {
    @NotNull
    public static final Set<String> getAvailableExperienceEventKeys(@NotNull OrionModificationExperience orionModificationExperience, @NotNull OrionExperienceProductStringHelper orionExperienceProductStringHelper) {
        Intrinsics.checkNotNullParameter(orionModificationExperience, "<this>");
        Intrinsics.checkNotNullParameter(orionExperienceProductStringHelper, "productStringHelper");
        OrionStandbyWait standbyWait = orionModificationExperience.getStandbyWait();
        MAAnalyticsEventString standByEvents = standbyWait != null ? orionExperienceProductStringHelper.getStandByEvents(standbyWait) : null;
        OrionFlex flexProduct = orionModificationExperience.getFlexProduct();
        return orionExperienceProductStringHelper.getUniqueAnalyticEventStringKeys(standByEvents, flexProduct != null ? orionExperienceProductStringHelper.getFlexEvents(flexProduct) : null);
    }
}
