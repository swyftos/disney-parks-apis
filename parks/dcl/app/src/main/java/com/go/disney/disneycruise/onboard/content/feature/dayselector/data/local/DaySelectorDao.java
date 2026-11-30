package com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.vo.DaySelectorItem;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface DaySelectorDao {
    LiveData<DaySelectorItem> getDaySelectorItemLiveData(String dateStr);

    LiveData<List<DaySelectorItem>> getDaySelectorItemsLiveData();

    List<String> getVoyageDays();
}
