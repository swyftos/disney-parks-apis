package com.disney.wdpro.support.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.accessibility.AccessibilityListener;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.SnowballHeaderActionsListener;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class SwipeToDismissWithHeaderActivity extends SwipeToDismissWithConfirmPanelActivity implements AccessibilityListener, SnowballHeaderActionsListener {
    protected View fragmentContainer;
    protected SnowballHeader snowballHeader;
    protected ViewGroup snowballHeaderContainer;

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry) {
        Intent intent = new Intent(context, (Class<?>) SwipeToDismissWithHeaderActivity.class);
        if (navigationEntry != null) {
            intent.putExtra("SwipeToDismissActivity.PendingNavigation", navigationEntry);
        }
        return intent;
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity, com.disney.wdpro.support.activities.SwipeToDismissActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.snowballHeaderContainer = (ViewGroup) findViewById(R$id.snowball_header_container);
        this.snowballHeader = (SnowballHeader) findViewById(R$id.snowball_header);
        this.fragmentContainer = findViewById(R$id.fragment_container);
        setScreenTitle(getIntent().getStringExtra("EXTRA_SCREEN_TITLE"));
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void setScreenTitle(CharSequence title) {
        this.snowballHeader.setHeaderTitle(title);
    }

    @Override // com.disney.wdpro.support.accessibility.AccessibilityListener
    public void setScreenTitleContentDescription(String title) {
        this.snowballHeader.setTitleContentDescription(title);
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity
    protected int getLayoutResourceId() {
        return R$layout.activity_swipe_to_dismiss_with_header;
    }
}
