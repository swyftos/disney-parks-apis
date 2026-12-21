package com.go.disney.disneycruise.onboard.content.feature.helpcenter.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.ResourceProvider;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class HelpCenterRepository {
    private final ContentDatabase contentDatabase;
    private final RemoteConfig remoteConfig;
    private final ResourceProvider resourceProvider;

    public HelpCenterRepository(ContentDatabase contentDatabase, ResourceProvider resourceProvider, RemoteConfig remoteConfig) {
        this.contentDatabase = contentDatabase;
        this.resourceProvider = resourceProvider;
        this.remoteConfig = remoteConfig;
    }

    public LiveData<List<ArticleItem>> getArticlesLiveData() {
        return Transformations.map(this.contentDatabase.helpCenterDao().getHelpCenterArticleItemsLiveData(), new Function1<List<ArticleItem>, List<ArticleItem>>() { // from class: com.go.disney.disneycruise.onboard.content.feature.helpcenter.data.HelpCenterRepository.1
            public List<ArticleItem> invoke(List<ArticleItem> input) {
                ArticleItem articleItem = new ArticleItem();
                articleItem.setTitle("About This App");
                articleItem.setAboutThisApp(true);
                input.add(0, articleItem);
                if (HelpCenterRepository.this.remoteConfig.isMagicBandToggleEnabledWithMinVersion()) {
                    ArticleItem articleItem2 = new ArticleItem();
                    articleItem2.setTitle(HelpCenterRepository.this.resourceProvider.getString(R.string.magicband_help_magicbandplus_title, new Object[0]));
                    articleItem2.setMagicBand(true);
                    input.add(input.size(), articleItem2);
                }
                return input;
            }
        });
    }
}
