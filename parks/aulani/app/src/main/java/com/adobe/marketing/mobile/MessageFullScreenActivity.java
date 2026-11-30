package com.adobe.marketing.mobile;

import android.R;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MessageFullScreenActivity extends LegacyAdobeMarketingActivity {
    protected static final String MESSAGE_STATE_MESSAGE_ID = "MessageFullScreenActivity.messageId";
    protected static final String MESSAGE_STATE_REPLACED_HTML = "MessageFullScreenActivity.replacedHtml";
    protected LegacyMessageFullScreen message;

    @Override // com.adobe.marketing.mobile.LegacyAdobeMarketingActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            LegacyMessageFullScreen legacyMessageFullScreenRestoreFromSavedState = restoreFromSavedState(bundle);
            this.message = legacyMessageFullScreenRestoreFromSavedState;
            LegacyMessages.setCurrentMessageFullscreen(legacyMessageFullScreenRestoreFromSavedState);
        } else {
            this.message = LegacyMessages.getCurrentFullscreenMessage();
        }
        if (messageIsValid()) {
            this.message.messageFullScreenActivity = this;
            requestWindowFeature(1);
            setContentView(new RelativeLayout(this));
        }
    }

    @Override // com.adobe.marketing.mobile.LegacyAdobeMarketingActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (messageIsValid()) {
            try {
                final ViewGroup viewGroup = (ViewGroup) findViewById(R.id.content);
                if (viewGroup == null) {
                    LegacyStaticMethods.logErrorFormat("Messages - unable to get root view group from os", new Object[0]);
                    finish();
                    overridePendingTransition(0, 0);
                    return;
                }
                viewGroup.post(new Runnable() { // from class: com.adobe.marketing.mobile.MessageFullScreenActivity.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MessageFullScreenActivity.this.message.rootViewGroup = viewGroup;
                        MessageFullScreenActivity.this.message.showInRootViewGroup();
                    }
                });
            } catch (NullPointerException e) {
                LegacyStaticMethods.logWarningFormat("Messages - content view is in undefined state (%s)", e.getMessage());
                finish();
                overridePendingTransition(0, 0);
            }
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        bundle.putString(MESSAGE_STATE_MESSAGE_ID, this.message.messageId);
        bundle.putString(MESSAGE_STATE_REPLACED_HTML, this.message.replacedHtml);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        LegacyMessageFullScreen legacyMessageFullScreen = this.message;
        if (legacyMessageFullScreen != null) {
            legacyMessageFullScreen.isVisible = false;
            this.message.viewed();
        }
        finish();
        overridePendingTransition(0, 0);
    }

    private boolean messageIsValid() {
        if (this.message != null) {
            return true;
        }
        LegacyStaticMethods.logWarningFormat("Messages - unable to display fullscreen message, message is undefined", new Object[0]);
        LegacyMessages.setCurrentMessage(null);
        finish();
        overridePendingTransition(0, 0);
        return false;
    }

    private LegacyMessageFullScreen restoreFromSavedState(Bundle bundle) {
        LegacyMessageFullScreen fullScreenMessageById = LegacyMessages.getFullScreenMessageById(bundle.getString(MESSAGE_STATE_MESSAGE_ID));
        if (fullScreenMessageById != null) {
            fullScreenMessageById.replacedHtml = bundle.getString(MESSAGE_STATE_REPLACED_HTML);
        }
        return fullScreenMessageById;
    }
}
