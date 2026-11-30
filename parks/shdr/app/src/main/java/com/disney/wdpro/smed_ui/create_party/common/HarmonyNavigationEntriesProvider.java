package com.disney.wdpro.smed_ui.create_party.common;

import com.disney.wdpro.aligator.IntentNavigationEntry;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H&J$\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/smed_ui/create_party/common/HarmonyNavigationEntriesProvider;", "", "getHybridLoginNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getSmedToHybridPartyNavigationEntry", "getSmedToMyPlanDetailNavigationEntry", "facilityId", "", "visualIds", "", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface HarmonyNavigationEntriesProvider {
    IntentNavigationEntry getHybridLoginNavigationEntry();

    IntentNavigationEntry getSmedToHybridPartyNavigationEntry();

    IntentNavigationEntry getSmedToMyPlanDetailNavigationEntry(String facilityId, List<String> visualIds);
}
