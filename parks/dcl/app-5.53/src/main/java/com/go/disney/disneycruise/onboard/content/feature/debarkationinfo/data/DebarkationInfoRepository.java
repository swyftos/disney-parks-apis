package com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.di.DclOnBoardDebarkationInfoScope;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardDebarkationInfoScope
public class DebarkationInfoRepository {
    private final ContentDatabase contentDatabase;

    @Inject
    public DebarkationInfoRepository(ContentDatabase contentDatabase) {
        this.contentDatabase = contentDatabase;
    }

    public LiveData<List<ArticleItem>> getArticlesLiveData() {
        return this.contentDatabase.debarkationInfoDao().getDebarkationInfoArticleItemsLiveData();
    }
}
