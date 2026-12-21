package com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.di.DclOnBoardDaySelectorScope;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.vo.DaySelectorItem;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardDaySelectorScope
public class DaySelectorDatabaseSource {
    private final ContentDatabase contentDatabase;

    @Inject
    public DaySelectorDatabaseSource(ContentDatabase contentDatabase) {
        this.contentDatabase = contentDatabase;
    }

    public LiveData<List<DaySelectorItem>> getDaySelectorItemsLiveData() {
        return this.contentDatabase.daySelectorDao().getDaySelectorItemsLiveData();
    }

    public LiveData<DaySelectorItem> getDaySelectorItemLiveData(String dateStr) {
        return this.contentDatabase.daySelectorDao().getDaySelectorItemLiveData(dateStr);
    }

    public List<String> getVoyageDays() {
        return this.contentDatabase.daySelectorDao().getVoyageDays();
    }
}
