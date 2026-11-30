package com.go.disney.disneycruise.articles.ui.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ArticleViewModel extends ViewModel {
    public abstract LiveData<List<ArticleItem>> getObservableArticleList();
}
