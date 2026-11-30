package com.go.disney.disneycruise.onboard.content.feature.dayselector.data.local;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.di.DclOnBoardDaySelectorScope;
import com.go.disney.disneycruise.onboard.content.feature.dayselector.vo.DaySelectorItem;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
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
