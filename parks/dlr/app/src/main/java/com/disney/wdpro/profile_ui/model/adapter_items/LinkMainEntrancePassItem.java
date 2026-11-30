package com.disney.wdpro.profile_ui.model.adapter_items;

import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.service.model.Affiliations;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMainEntrancePassItem;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkItem;", "isLinked", "", "<init>", "(Z)V", "()Z", "setLinked", "type", "Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "getType", "()Lcom/disney/wdpro/service/model/Affiliations$Affiliation$AffiliationType;", "linkTextRes", "", "getLinkTextRes", "()I", "updateWith", "", AnalyticsConstants.AFFILIATIONS, "Lcom/disney/wdpro/service/model/Affiliations;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LinkMainEntrancePassItem implements LinkItem {
    private boolean isLinked;

    @NotNull
    private final Affiliations.Affiliation.AffiliationType type = Affiliations.Affiliation.AffiliationType.MAIN_ENTRANCE_PASS;
    private final int linkTextRes = R.array.profile_link_main_entrance_pass;

    public LinkMainEntrancePassItem(boolean z) {
        this.isLinked = z;
    }

    @Override // com.disney.wdpro.profile_ui.model.adapter_items.LinkItem
    public int getLinkTextRes() {
        return this.linkTextRes;
    }

    @Override // com.disney.wdpro.profile_ui.model.adapter_items.LinkItem
    @NotNull
    public Affiliations.Affiliation.AffiliationType getType() {
        return this.type;
    }

    @Override // com.disney.wdpro.profile_ui.model.adapter_items.LinkItem
    /* JADX INFO: renamed from: isLinked, reason: from getter */
    public boolean getIsLinked() {
        return this.isLinked;
    }

    @Override // com.disney.wdpro.profile_ui.model.adapter_items.LinkItem
    public void setLinked(boolean z) {
        this.isLinked = z;
    }

    @Override // com.disney.wdpro.profile_ui.model.adapter_items.LinkItem
    public void updateWith(@Nullable Affiliations affiliations) {
        setLinked(hasAffiliation(affiliations));
    }
}
