package com.disney.wdpro.eservices_ui.commons.utils.adapters;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.service.model.resort.OlciEligibility;
import com.disney.wdpro.service.model.resort_dlr.DlrOlciEligibility;
import com.disney.wdpro.service.model.resort_dlr.OlciEligibilityStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0003\u001a\f\u0010\u0004\u001a\u00020\u0005*\u0004\u0018\u00010\u0001¨\u0006\u0006"}, d2 = {"toDisneyOlciEligibility", "Lcom/disney/wdpro/eservices_ui/commons/utils/adapters/DisneyOlciEligibility;", "Lcom/disney/wdpro/service/model/resort/OlciEligibility;", "Lcom/disney/wdpro/service/model/resort_dlr/DlrOlciEligibility;", "isOlciFlowCompleted", "", "resort-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DisneyOlciEligibilityKt {
    public static final boolean isOlciFlowCompleted(@Nullable DisneyOlciEligibility disneyOlciEligibility) {
        if (disneyOlciEligibility != null) {
            return StringsKt.equals(AccessManager.OLCI_STATUS_COMPLETED, disneyOlciEligibility.getStatus(), true) || StringsKt.equals(AccessManager.OLCI_STATUS_NOT_APPLICABLE, disneyOlciEligibility.getStatus(), true) || StringsKt.equals(OlciEligibilityStatus.COMPLETED.getStatus(), disneyOlciEligibility.getStatus(), true) || StringsKt.equals(OlciEligibilityStatus.NOT_APPLICABLE.getStatus(), disneyOlciEligibility.getStatus(), true);
        }
        return false;
    }

    @NotNull
    public static final DisneyOlciEligibility toDisneyOlciEligibility(@NotNull OlciEligibility olciEligibility) {
        Intrinsics.checkNotNullParameter(olciEligibility, "<this>");
        String status = olciEligibility.getStatus();
        Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
        return new DisneyOlciEligibility(status, Integer.valueOf(olciEligibility.getLeadTime()), olciEligibility.getStartTime(), olciEligibility.getStartDate());
    }

    @NotNull
    public static final DisneyOlciEligibility toDisneyOlciEligibility(@NotNull DlrOlciEligibility dlrOlciEligibility) {
        Intrinsics.checkNotNullParameter(dlrOlciEligibility, "<this>");
        String status = dlrOlciEligibility.getStatus().getStatus();
        Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
        return new DisneyOlciEligibility(status, null, null, null, 14, null);
    }
}
