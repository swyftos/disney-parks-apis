package com.disney.wdpro.profile_ui.model.adapter_items;

import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.service.model.Affiliations;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H&J\u0012\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u000bX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkItem;", "", "type", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getType", "()Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "linkTextRes", "", "getLinkTextRes", "()I", "isLinked", "", "()Z", "setLinked", "(Z)V", "updateWith", "", AnalyticsConstants.AFFILIATIONS, "Lcom/disney/wdpro/service/model/Affiliations;", "hasAffiliation", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface LinkItem {
    int getLinkTextRes();

    @NotNull
    Affiliations.Affiliation.AffiliationType getType();

    default boolean hasAffiliation(@Nullable Affiliations affiliations) {
        List affiliationsByType = affiliations != null ? affiliations.getAffiliationsByType(getType()) : null;
        return !(affiliationsByType == null || affiliationsByType.isEmpty());
    }

    boolean isLinked();

    void setLinked(boolean z);

    void updateWith(@Nullable Affiliations affiliations);
}
