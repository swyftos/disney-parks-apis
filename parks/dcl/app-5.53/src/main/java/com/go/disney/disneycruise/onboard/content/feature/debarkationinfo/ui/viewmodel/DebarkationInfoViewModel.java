package com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.viewmodel;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.articles.ui.viewmodel.ArticleViewModel;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data.DebarkationInfoRepository;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DebarkationInfoViewModel extends ArticleViewModel {
    private LiveData<List<ArticleItem>> articleListLiveData;
    private final DebarkationInfoRepository repository;

    public DebarkationInfoViewModel(DebarkationInfoRepository repository) {
        this.repository = repository;
    }

    @Override // com.go.disney.disneycruise.articles.ui.viewmodel.ArticleViewModel
    public LiveData<List<ArticleItem>> getObservableArticleList() {
        if (this.articleListLiveData == null) {
            this.articleListLiveData = this.repository.getArticlesLiveData();
        }
        return this.articleListLiveData;
    }
}
