package com.disney.cruise.disneycruise.db.dao;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.db.dao.BaseDao;
import com.go.disney.disneycruise.onboard.content.feature.spotlight.vo.SpotlightItem;
import com.go.disney.disneycruise.onboard.data.content.model.SpotlightTopic;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface VoyageDaySpotlightDao extends BaseDao<SpotlightTopic> {
    LiveData<List<SpotlightItem>> getObservableSpotlightItems(String voyageDayDateStr);
}
