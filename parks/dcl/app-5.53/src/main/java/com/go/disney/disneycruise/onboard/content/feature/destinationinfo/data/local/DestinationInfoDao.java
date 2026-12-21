package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.data.local;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.vo.DestinationInfo;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface DestinationInfoDao {
    LiveData<List<ArticleItem>> getDestinationInfoArticlesDayLiveData(int dayInt);

    LiveData<List<ArticleItem>> getDestinationInfoArticlesLiveData(String dateStr);

    LiveData<DestinationInfo> getDestinationInfoDayLiveData(int dayInt);

    LiveData<DestinationInfo> getDestinationInfoLiveData(String dateStr);
}
