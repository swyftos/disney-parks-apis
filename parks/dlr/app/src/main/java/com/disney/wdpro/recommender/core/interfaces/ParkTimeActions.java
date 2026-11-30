package com.disney.wdpro.recommender.core.interfaces;

import com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/interfaces/ParkTimeActions;", "", "launchParkSelectorPeekView", "", "currentParkHeaderData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ParkTimeActions {
    void launchParkSelectorPeekView(@Nullable ParkHeaderData currentParkHeaderData);
}
