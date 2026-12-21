package com.disney.cruise.disneycruise.db.dao;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.db.dao.BaseDao;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.onboard.data.content.model.SpotlightTopic;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public interface VoyageDaySpotlightDao extends BaseDao<SpotlightTopic> {
    LiveData<List<SpotlightItem>> getObservableSpotlightItems(String voyageDayDateStr);
}
