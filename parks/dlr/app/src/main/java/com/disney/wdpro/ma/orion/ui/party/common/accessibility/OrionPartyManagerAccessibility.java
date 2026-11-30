package com.disney.wdpro.ma.orion.ui.party.common.accessibility;

import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyManagerAccessibility;", "", "getEntireParty", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "getSelectedParty", "getUnselectedParty", "getSelectedPartyCount", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPartyManagerAccessibility {
    @NotNull
    Set<OrionPartyUIModel> getEntireParty();

    @NotNull
    Set<OrionPartyUIModel> getSelectedParty();

    int getSelectedPartyCount();

    @NotNull
    Set<OrionPartyUIModel> getUnselectedParty();
}
