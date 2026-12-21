package com.go.disney.disneycruise.articles.ui.adapter;

import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ArticleTopicsAdapter extends MultiViewTypeAdapter {
    private ArticleTopicDelegate articleDelegate;

    public ArticleTopicsAdapter() {
        ArticleTopicDelegate articleTopicDelegate = new ArticleTopicDelegate();
        this.articleDelegate = articleTopicDelegate;
        putDelegate(0, articleTopicDelegate);
    }

    public void setOnArticleTopicSelectedListener(ArticleTopicDelegate.OnArticleTopicSelectedListener onArticleTopicSelectedListener) {
        this.articleDelegate.setListener(onArticleTopicSelectedListener);
    }

    public void setArticleTopics(List<ArticleItem> list) {
        clearItemList();
        for (ArticleItem articleItem : list) {
            articleItem.setListIndex(list.indexOf(articleItem) + 1);
            articleItem.setListSize(list.size());
            addItem(0, articleItem);
        }
    }
}
