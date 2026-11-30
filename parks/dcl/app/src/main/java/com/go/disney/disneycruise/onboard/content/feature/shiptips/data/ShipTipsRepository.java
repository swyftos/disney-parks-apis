package com.go.disney.disneycruise.onboard.content.feature.shiptips.data;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.data.local.ContentDatabase;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class ShipTipsRepository {
    private final ContentDatabase contentDatabase;

    public ShipTipsRepository(ContentDatabase contentDatabase) {
        this.contentDatabase = contentDatabase;
    }

    public LiveData<List<ArticleItem>> getArticlesLiveData() {
        return this.contentDatabase.shipTipsDao().getShipTipsArticleItemsLiveData();
    }
}
