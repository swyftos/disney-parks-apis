package com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;

/* JADX INFO: loaded from: classes5.dex */
public class HelpCenterArticleDetailsActivity extends DclOnBoardActivity {
    private static final String EXTRA_ARTICLE = "article";

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static Intent createIntent(Context context, ArticleItem article) {
        Intent intent = new Intent(context, (Class<?>) HelpCenterArticleDetailsActivity.class);
        intent.putExtra("article", article);
        return intent;
    }

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ArticleItem articleItem = (ArticleItem) getIntent().getExtras().getSerializable("article");
        setTitle(articleItem.getTitle());
        addFragment(HelpCenterArticleDetailsFragment.newInstance(articleItem));
    }
}
