package com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.viewmodel;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.articles.ui.viewmodel.ArticleViewModel;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.data.DebarkationInfoRepository;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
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
