package com.disney.wdpro.profile_ui.model.adapter_items;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.service.model.Affiliations;
import kotlin.Metadata;

/* JADX INFO: compiled from: LinkMembershipItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0005\"\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMainEntrancePassItem;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkItem;", "isLinked", "", "(Z)V", "()Z", "setLinked", "type", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getType", "()Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "updateWith", "", "affiliations", "Lcom/disney/wdpro/service/model/Affiliations;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LinkMainEntrancePassItem implements LinkItem {
    private boolean isLinked;
    private final Affiliations.Affiliation.AffiliationType type = Affiliations.Affiliation.AffiliationType.MAIN_ENTRANCE_PASS;

    public LinkMainEntrancePassItem(boolean z) {
        this.isLinked = z;
    }

    @Override // com.disney.wdpro.profile_ui.model.adapter_items.LinkItem
    /* JADX INFO: renamed from: isLinked, reason: from getter */
    public boolean getIsLinked() {
        return this.isLinked;
    }

    public void setLinked(boolean z) {
        this.isLinked = z;
    }

    @Override // com.disney.wdpro.profile_ui.model.adapter_items.LinkItem
    public Affiliations.Affiliation.AffiliationType getType() {
        return this.type;
    }

    @Override // com.disney.wdpro.profile_ui.model.adapter_items.LinkItem
    public void updateWith(Affiliations affiliations) {
        setLinked(hasAffiliation(affiliations));
    }
}
