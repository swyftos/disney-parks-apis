package com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.di.DclOnBoardDebarkationInfoScope;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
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
