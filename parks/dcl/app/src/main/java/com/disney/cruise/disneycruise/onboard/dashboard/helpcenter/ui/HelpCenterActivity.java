package com.disney.cruise.disneycruise.onboard.dashboard.helpcenter.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.cruise.disneycruise.activities.AboutThisAppActivity;
import com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicDelegate;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.HelpCenterArticleDetailsActivity;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.HelpCenterFragment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class HelpCenterActivity extends DclOnBoardActivity implements ArticleTopicDelegate.OnArticleTopicSelectedListener {
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        addFragment(new HelpCenterFragment());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onArticleSelected(ArticleItem articleItem) {
        if (articleItem.isAboutThisApp()) {
            startSecondLevelActivity(new Intent((Context) this, (Class<?>) AboutThisAppActivity.class));
        } else {
            startSecondLevelActivity(HelpCenterArticleDetailsActivity.createIntent(this, articleItem));
        }
    }
}
