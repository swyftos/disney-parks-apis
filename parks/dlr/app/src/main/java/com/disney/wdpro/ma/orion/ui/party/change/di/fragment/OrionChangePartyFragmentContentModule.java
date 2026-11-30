package com.disney.wdpro.ma.orion.ui.party.change.di.fragment;

import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.party.OrionPartySelectionScreenContentRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MAScreenContentRepository;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH'¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/di/fragment/OrionChangePartyFragmentContentModule;", "", "<init>", "()V", "bindPartySelectionScreenContent", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MAScreenContentRepository;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContent;", "partySelectionContentRepo", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/party/OrionPartySelectionScreenContentRepository;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class OrionChangePartyFragmentContentModule {
    public static final int $stable = 0;

    @NotNull
    public abstract MAScreenContentRepository<OrionPartySelectionScreenContent> bindPartySelectionScreenContent(@NotNull OrionPartySelectionScreenContentRepository partySelectionContentRepo);
}
