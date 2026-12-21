package com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.viewmodel;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.articles.ui.viewmodel.ArticleViewModel;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.data.PrivacyLegalRepository;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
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
