package com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui;

import android.os.Bundle;
import android.widget.Toast;
import com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicDelegate;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;

/* JADX INFO: loaded from: classes5.dex */
public class HelpCenterActivity extends DclOnBoardActivity implements ArticleTopicDelegate.OnArticleTopicSelectedListener {
    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        addFragment(new HelpCenterFragment());
    }

    @Override // com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicDelegate.OnArticleTopicSelectedListener
    public void onArticleSelected(ArticleItem articleItem) {
        if (articleItem.isAboutThisApp()) {
            Toast.makeText(this, "About This App screen", 0).show();
        } else {
            startSecondLevelActivity(HelpCenterArticleDetailsActivity.createIntent(this, articleItem));
        }
    }
}
