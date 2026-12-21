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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity, com.disney.wdpro.support.activities.SwipeToDismissActivity, com.disney.wdpro.commons.BaseActivity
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
