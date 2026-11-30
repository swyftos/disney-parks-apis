package com.disney.wdpro.ma.orion.ui.jam.navigation;

import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.OrionJAMFragment;
import com.disney.wdpro.ma.support.jam.models.MAJamConflictResolution;
import com.disney.wdpro.ma.support.jam.models.MAJamSection;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J*\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\n0\tj\u0002`\u000b2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/jam/navigation/OrionJamNavOutputs;", "", "onConflictsResolved", "", "jamConfig", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJAMFragment$OrionJamConfig;", "onResolutionClicked", "config", "section", "Lcom/disney/wdpro/ma/support/jam/models/MAJamSection;", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "Lcom/disney/wdpro/ma/orion/ui/jam/OrionJamSection;", "resolution", "Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionJamNavOutputs {
    void onConflictsResolved(@NotNull OrionJAMFragment.OrionJamConfig jamConfig);

    void onResolutionClicked(@NotNull OrionJAMFragment.OrionJamConfig config, @NotNull MAJamSection<OrionGuestModel> section, @NotNull MAJamConflictResolution resolution);
}
