package com.disney.wdpro.profile_ui.manager;

import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.service.model.Affiliations;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0018\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/AffiliationsAnalyticsManager;", "", "trackAffiliations", "", "swid", "", AnalyticsConstants.AFFILIATIONS, "", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AffiliationsAnalyticsManager {
    @UIEvent
    void trackAffiliations(@NotNull String swid);

    @UIEvent
    void trackAffiliations(@Nullable List<Affiliations.Affiliation> affiliations);
}
