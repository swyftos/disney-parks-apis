package com.disney.cruise.disneycruise.onboard.dashboard.helpcenter.ui;

import android.content.Intent;
import android.os.Bundle;
import com.disney.cruise.disneycruise.activities.AboutThisAppActivity;
import com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicDelegate;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.HelpCenterArticleDetailsActivity;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.HelpCenterFragment;

/* JADX INFO: loaded from: classes3.dex */
public class HelpCenterActivity extends DclOnBoardActivity implements ArticleTopicDelegate.OnArticleTopicSelectedListener {
    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        addFragment(new HelpCenterFragment());
    }

    @Override // com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicDelegate.OnArticleTopicSelectedListener
    public void onArticleSelected(ArticleItem articleItem) {
        if (articleItem.isAboutThisApp()) {
            startSecondLevelActivity(new Intent(this, (Class<?>) AboutThisAppActivity.class));
        } else {
            startSecondLevelActivity(HelpCenterArticleDetailsActivity.createIntent(this, articleItem));
        }
    }
}
