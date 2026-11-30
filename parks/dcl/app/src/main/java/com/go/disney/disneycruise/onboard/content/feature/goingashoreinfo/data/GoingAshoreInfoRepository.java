package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GoingAshoreInfoRepository {
    private final ContentDatabase contentDatabase;

    public GoingAshoreInfoRepository(ContentDatabase contentDatabase) {
        this.contentDatabase = contentDatabase;
    }

    public LiveData<List<ArticleItem>> getGoingAshoreInfoLiveData(String voyageDayId) {
        return this.contentDatabase.goingAshoreInfoDao().getGoingAshoreInfoLiveData(voyageDayId);
    }
}
