package com.go.disney.disneycruise.articles.ui.adapter;

import android.content.Context;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.util.ResourceUtils;
import com.go.disney.disneycruise.util.StringUtils;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.EmptySpaceDelegate;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ArticleDetailsAdapter extends MultiViewTypeAdapter {
    public ArticleDetailsAdapter(OnHyperlinkClickListener onHyperlinkClickListener, Context context, int i) {
        putDelegate(2, new EmptySpaceDelegate());
        putDelegate(1, new ArticleSectionDelegate(ResourceUtils.getColorFromThemeAttribute(context, i), onHyperlinkClickListener));
    }

    public void setArticle(ArticleItem articleItem) {
        clearItemList();
        addItem(2, EmptySpaceDelegate.Dimension.DIMEN_16dp);
        addItems(1, StringUtils.splitIntoTextSections(articleItem.getContents()));
    }
}
