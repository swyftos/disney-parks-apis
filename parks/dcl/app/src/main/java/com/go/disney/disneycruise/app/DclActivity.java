package com.go.disney.disneycruise.app;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.R$anim;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.databinding.ActivityDclBinding;
import com.go.disney.disneycruise.widget.HeaderView;

/* JADX INFO: loaded from: classes5.dex */
public class DclActivity extends DclBaseActivity implements DclStackActivityType {
    private ActivityDclBinding binding;
    private HeaderView headerView;

    protected boolean shouldOverrideTheme() {
        return true;
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityDclBinding activityDclBindingInflate = ActivityDclBinding.inflate(getLayoutInflater());
        this.binding = activityDclBindingInflate;
        setContentView(activityDclBindingInflate.getRoot());
        HeaderView headerView = this.binding.headerView;
        this.headerView = headerView;
        setupHeaderView(headerView);
    }

    public void setupHeaderView(HeaderView headerView) {
        this.headerView = headerView;
        if (headerView == null) {
            return;
        }
        headerView.setUpNavigationButtonEnabled(true);
        headerView.setUpNavigationButtonAsCloseButton(true);
        if (headerView.isEnabled() && getIntent().getBooleanExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, false)) {
            headerView.setVisibility(0);
            headerView.setOnUpNavigationButtonClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.app.DclActivity$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$setupHeaderView$0(view);
                }
            });
        } else {
            headerView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupHeaderView$0(View view) {
        onDismissButtonPressed();
    }

    public void onDismissButtonPressed() {
        finish();
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void replaceFragment(Fragment fragment) {
        super.replaceFragment(fragment);
        HeaderView headerView = this.headerView;
        if (headerView != null) {
            headerView.setUpNavigationButtonEnabled(false);
        }
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.p001activity.ComponentActivity, android.app.Activity
    public void startActivityForResult(Intent intent, int i) {
        super.startActivityForResult(intent, i);
        if (intent.getBooleanExtra(DclBaseActivity.EXTRA_NO_ANIMATION_FLAG, false)) {
            return;
        }
        if (intent.getBooleanExtra("foundation", false)) {
            overridePendingTransition(R$anim.do_nothing, R$anim.pull_down_to_bottom);
        } else if (intent.getBooleanExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, false)) {
            overridePendingTransition(R$anim.pull_up_from_bottom, R$anim.do_nothing);
        } else {
            overridePendingTransition(R$anim.slide_in_from_left, R$anim.slide_out_to_right);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        applyCloseTransition();
    }

    protected void applyCloseTransition() {
        if (Build.VERSION.SDK_INT >= 34) {
            if (getIntent().getBooleanExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, false)) {
                overrideActivityTransition(1, R$anim.do_nothing, R$anim.pull_down_to_bottom);
                return;
            } else {
                overrideActivityTransition(1, R$anim.slide_in_from_left, R$anim.slide_out_to_right);
                return;
            }
        }
        if (getIntent().getBooleanExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, false)) {
            overridePendingTransition(R$anim.do_nothing, R$anim.pull_down_to_bottom);
        } else {
            overridePendingTransition(R$anim.slide_in_from_left, R$anim.slide_out_to_right);
        }
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = super.getTheme();
        if (getIntent().getBooleanExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, false) && shouldOverrideTheme()) {
            theme.applyStyle(R$style.AppTheme_Polaris_NoActionBar_SecondLevel, true);
        }
        return theme;
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.p001activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        HeaderView headerView;
        super.onBackPressed();
        if (getSupportFragmentManager().getBackStackEntryCount() != 0 || (headerView = this.headerView) == null) {
            return;
        }
        headerView.setUpNavigationButtonEnabled(true);
    }

    public HeaderView getHeaderView() {
        return this.headerView;
    }

    public void setHeaderView(HeaderView headerView) {
        this.headerView = headerView;
    }

    public void setupHeader(String str) {
        setupHeader(str, "", null);
    }

    public void setupHeader(String str, String str2, View.OnClickListener onClickListener) {
        this.headerView.setRightActionButtonEnable(0);
        this.headerView.setText(str);
        if ("".equals(str2)) {
            updateRightActionButtonVisibility(8);
        } else {
            this.headerView.setRightActionButtonText(str2);
        }
        this.headerView.setRightActionButtonClickListener(onClickListener);
    }

    @Override // com.go.disney.disneycruise.app.navigation.HeaderListener
    public void updateTitle(String str) {
        this.headerView.setText(str);
    }

    @Override // com.go.disney.disneycruise.app.navigation.HeaderListener
    public void updateRightActionButtonVisibility(int i) {
        this.headerView.setRightActionButtonEnable(i);
    }

    public void setupRightActionButton(String str, View.OnClickListener onClickListener) {
        HeaderView headerView = this.headerView;
        if (headerView != null) {
            headerView.setRightActionButtonText(str);
            this.headerView.setRightActionButtonClickListener(onClickListener);
        }
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclStackActivityType
    public void stepToTheRight(Fragment fragment) {
        replaceFragment(fragment);
    }

    public void stepToTheRightWithoutBackStack(Fragment fragment) {
        replaceFragment(fragment, false);
    }

    public void updateRightActionButtonEnable(boolean z) {
        this.headerView.setRightActionButtonEnable(z);
    }

    @Override // com.go.disney.disneycruise.app.navigation.HeaderListener
    public void showHeader(int i) {
        this.headerView.setVisibility(i);
    }

    @Override // com.go.disney.disneycruise.app.navigation.HeaderListener
    public void setTitleAccessibility(String str) {
        this.headerView.getTitleTextView().setContentDescription(str);
    }

    public void setUpNavigationButtonAccessibility(String str) {
        this.headerView.getUpNavigationButton().setContentDescription(str);
    }

    public void setRightActionButtonAccessibility(String str) {
        this.headerView.getRightActionButton().setContentDescription(str);
    }
}
