package com.go.disney.disneycruise.onboard.content.feature.shiptips.ui.viewmodel;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.articles.ui.viewmodel.ArticleViewModel;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.data.ShipTipsRepository;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ShipTipsViewModel extends ArticleViewModel {
    private LiveData<List<ArticleItem>> articleListLiveData;
    private final ShipTipsRepository repository;

    public ShipTipsViewModel(ShipTipsRepository repository) {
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
