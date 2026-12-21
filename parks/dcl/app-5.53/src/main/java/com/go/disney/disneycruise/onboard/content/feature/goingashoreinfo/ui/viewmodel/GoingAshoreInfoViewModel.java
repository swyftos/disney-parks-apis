package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.go.disney.disneycruise.articles.ui.viewmodel.ArticleViewModel;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.data.GoingAshoreInfoRepository;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GoingAshoreInfoViewModel extends ArticleViewModel {
    private final GoingAshoreInfoRepository repository;
    private final MutableLiveData<String> voyageDayIdLiveData = new MutableLiveData<>();

    public GoingAshoreInfoViewModel(GoingAshoreInfoRepository repository) {
        this.repository = repository;
    }

    public void setVoyageDayId(String voyageDayId) {
        this.voyageDayIdLiveData.setValue(voyageDayId);
    }

    @Override // com.go.disney.disneycruise.articles.ui.viewmodel.ArticleViewModel
    public LiveData<List<ArticleItem>> getObservableArticleList() {
        return Transformations.switchMap(this.voyageDayIdLiveData, new Function1<String, LiveData<List<ArticleItem>>>() { // from class: com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.viewmodel.GoingAshoreInfoViewModel.1
            public LiveData<List<ArticleItem>> invoke(String voyageDayId) {
                return GoingAshoreInfoViewModel.this.repository.getGoingAshoreInfoLiveData(voyageDayId);
            }
        });
    }
}
