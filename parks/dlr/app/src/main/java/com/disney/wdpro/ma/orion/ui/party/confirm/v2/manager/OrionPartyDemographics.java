package com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyDemographics;", "", "getPartyDemographic", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyDemographics$OrionPartyDemographic;", "OrionPartyDemographic", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPartyDemographics {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyDemographics$OrionPartyDemographic;", "", "<init>", "(Ljava/lang/String;I)V", "SELECTABLE_PARTY", "ALL_NOT_ELIGIBLE", "NO_PARTY_MEMBERS", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OrionPartyDemographic {
        SELECTABLE_PARTY,
        ALL_NOT_ELIGIBLE,
        NO_PARTY_MEMBERS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<OrionPartyDemographic> getEntries() {
            return $ENTRIES;
        }
    }

    @NotNull
    OrionPartyDemographic getPartyDemographic();
}
