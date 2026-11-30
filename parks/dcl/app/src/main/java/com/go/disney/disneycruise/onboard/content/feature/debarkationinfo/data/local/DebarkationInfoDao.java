package com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data.local;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface DebarkationInfoDao {
    LiveData<List<ArticleItem>> getDebarkationInfoArticleItemsLiveData();
}
