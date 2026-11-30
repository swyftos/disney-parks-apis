package com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.viewmodel;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.articles.ui.viewmodel.ArticleViewModel;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.data.PrivacyLegalRepository;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class PrivacyLegalViewModel extends ArticleViewModel {
    private LiveData<List<ArticleItem>> articleListLiveData;
    private LiveData<Boolean> isDoNotSellMyPersonalInformation;
    private final PrivacyLegalRepository repository;

    public PrivacyLegalViewModel(PrivacyLegalRepository repository) {
        this.repository = repository;
    }

    @Override // com.go.disney.disneycruise.articles.ui.viewmodel.ArticleViewModel
    public LiveData<List<ArticleItem>> getObservableArticleList() {
        if (this.articleListLiveData == null) {
            this.articleListLiveData = this.repository.getArticlesLiveData();
        }
        return this.articleListLiveData;
    }

    public LiveData<Boolean> isDoNotSellMyPersonalInformation() {
        if (this.isDoNotSellMyPersonalInformation == null) {
            this.isDoNotSellMyPersonalInformation = this.repository.isDoNotSellMyPersonalInformation();
        }
        return this.isDoNotSellMyPersonalInformation;
    }
}
