package com.disney.wdpro.ma.orion.ui.experiences.parkselector.navigation;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/parkselector/navigation/OrionParkSelectorScreenNavigator;", "", "navigateToParkSelection", "", "title", "", "parks", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionParkSelectorScreenNavigator {
    void navigateToParkSelection(@NotNull String title, @NotNull List<OrionParkUiModel> parks);
}
