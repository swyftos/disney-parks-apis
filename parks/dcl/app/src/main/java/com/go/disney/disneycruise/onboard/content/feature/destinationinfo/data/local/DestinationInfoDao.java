package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.local;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.vo.DestinationInfo;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface DestinationInfoDao {
    LiveData<List<ArticleItem>> getDestinationInfoArticlesDayLiveData(int dayInt);

    LiveData<List<ArticleItem>> getDestinationInfoArticlesLiveData(String dateStr);

    LiveData<DestinationInfo> getDestinationInfoDayLiveData(int dayInt);

    LiveData<DestinationInfo> getDestinationInfoLiveData(String dateStr);
}
