package com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class HelpCenterArticleDetailsActivity extends DclOnBoardActivity {
    private static final String EXTRA_ARTICLE = "article";

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static Intent createIntent(Context context, ArticleItem article) {
        Intent intent = new Intent(context, (Class<?>) HelpCenterArticleDetailsActivity.class);
        intent.putExtra("article", article);
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setLightStatusBarMode();
        ArticleItem articleItem = (ArticleItem) getIntent().getExtras().getSerializable("article");
        setTitle(articleItem.getTitle());
        addFragment(HelpCenterArticleDetailsFragment.newInstance(articleItem));
    }
}
