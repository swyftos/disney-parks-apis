package com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicDelegate;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PrivacyLegalActivity extends DclOnBoardActivity implements ArticleTopicDelegate.OnArticleTopicSelectedListener {
    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setLightStatusBarMode();
        addFragment(new PrivacyLegalFragment());
    }

    @Override // com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicDelegate.OnArticleTopicSelectedListener
    public void onArticleSelected(ArticleItem articleItem) {
        showOpenBrowserConfirmationDialog(articleItem.getContents());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showOpenBrowserConfirmationDialog(final String articleUrl) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R$string.misc_openInBrowser);
        builder.setNegativeButton(R$string.dialog_cancel_button, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R$string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.PrivacyLegalActivity.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(articleUrl));
                intent.putExtra(DclBaseActivity.EXTRA_NO_ANIMATION_FLAG, true);
                PrivacyLegalActivity.this.startActivity(intent);
            }
        });
        builder.show();
    }
}
