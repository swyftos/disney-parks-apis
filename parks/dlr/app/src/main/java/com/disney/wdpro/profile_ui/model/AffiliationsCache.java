package com.disney.wdpro.profile_ui.model;

import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.service.model.Affiliations;
import java.util.EnumSet;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/AffiliationsCache;", "", "getFromCache", "Ljava/util/EnumSet;", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "swid", "", "updateCache", "", AnalyticsConstants.AFFILIATIONS, "cleanCache", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface AffiliationsCache {
    void cleanCache(@NotNull String swid);

    @Nullable
    EnumSet<Affiliations.Affiliation.AffiliationType> getFromCache(@NotNull String swid);

    void updateCache(@NotNull String swid, @NotNull EnumSet<Affiliations.Affiliation.AffiliationType> affiliations);
}
