package com.disney.wdpro.ma.orion.ui.genie;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie/OrionOnboardingParkList;", "", "setOrionParks", "", "parks", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "getOrionParkList", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionOnboardingParkList {
    @NotNull
    List<OrionParkUiModel> getOrionParkList();

    void setOrionParks(@NotNull List<OrionParkUiModel> parks);
}
