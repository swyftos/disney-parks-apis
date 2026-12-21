package com.go.disney.disneycruise.onboard.content.feature.dayselector.data;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.content.data.local.SelectedVoyageDayDataSource;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local.DaySelectorDatabaseSource;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.di.DclOnBoardDaySelectorScope;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.vo.DaySelectorItem;
import com.google.android.gms.common.util.CollectionUtils;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardDaySelectorScope
public class DaySelectorRepository {
    private final DaySelectorDatabaseSource daySelectorDatabaseSource;
    private final SelectedVoyageDayDataSource selectedVoyageDayDataSource;

    @Inject
    public DaySelectorRepository(DaySelectorDatabaseSource daySelectorDatabaseSource, SelectedVoyageDayDataSource selectedVoyageDayDataSource) {
        this.daySelectorDatabaseSource = daySelectorDatabaseSource;
        this.selectedVoyageDayDataSource = selectedVoyageDayDataSource;
    }

    public LiveData<List<DaySelectorItem>> getDaySelectorItemsLiveData() {
        return this.daySelectorDatabaseSource.getDaySelectorItemsLiveData();
    }

    public LiveData<DaySelectorItem> getSelectedDaySelectorItemLiveData() {
        return this.daySelectorDatabaseSource.getDaySelectorItemLiveData(this.selectedVoyageDayDataSource.getVoyageDayDateStr());
    }

    public String getVoyageDays() {
        List<String> voyageDays = this.daySelectorDatabaseSource.getVoyageDays();
        StringBuilder sb = new StringBuilder();
        if (!CollectionUtils.isEmpty(voyageDays)) {
            sb.append(voyageDays.get(0));
            for (int i = 1; i < voyageDays.size(); i++) {
                sb.append(AnalyticsConstants.ANALYTICS_DELIMITER);
                sb.append(voyageDays.get(i));
            }
        }
        return sb.toString();
    }

    public void setSelectedDaySelectorItem(DaySelectorItem daySelectorItem) {
        this.selectedVoyageDayDataSource.setVoyageDayDay(daySelectorItem.getVoyageDayDay());
        this.selectedVoyageDayDataSource.setVoyageDayDateStr(daySelectorItem.getVoyageDayDateStr());
    }

    public void clearSelectedDaySelectorItem() {
        this.selectedVoyageDayDataSource.clearSelection();
    }
}
