package com.disney.wdpro.profile_ui.model.adapter_items;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.model.Affiliations;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LinkMembershipItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u000e\u001a\u00020\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkItem;", "", "Lcom/disney/wdpro/service/model/Affiliations;", "affiliations", "", "updateWith", "(Lcom/disney/wdpro/service/model/Affiliations;)V", "", "hasAffiliation", "(Lcom/disney/wdpro/service/model/Affiliations;)Z", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getType", "()Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "type", "isLinked", "()Z", "setLinked", "(Z)V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface LinkItem {
    Affiliations.Affiliation.AffiliationType getType();

    boolean isLinked();

    void updateWith(Affiliations affiliations);

    default boolean hasAffiliation(Affiliations affiliations) {
        List<Affiliations.Affiliation> affiliationsByType = affiliations != null ? affiliations.getAffiliationsByType(getType()) : null;
        return !(affiliationsByType == null || affiliationsByType.isEmpty());
    }
}
