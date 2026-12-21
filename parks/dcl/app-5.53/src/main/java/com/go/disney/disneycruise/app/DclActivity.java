package com.go.disney.disneycruise.app;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.databinding.ActivityDclBinding;
import com.go.disney.disneycruise.widget.HeaderView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DclActivity extends DclBaseActivity implements DclStackActivityType {
    private ActivityDclBinding binding;
    private HeaderView headerView;

    protected boolean shouldOverrideTheme() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityDclBinding activityDclBindingInflate = ActivityDclBinding.inflate(getLayoutInflater());
        this.binding = activityDclBindingInflate;
        setContentView(activityDclBindingInflate.getRoot());
        if (Build.VERSION.SDK_INT >= 36) {
            applyTopSystemBarInset();
        }
        HeaderView headerView = this.binding.headerView;
        this.headerView = headerView;
        setupHeaderView(headerView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setupHeaderView(HeaderView headerView) {
        this.headerView = headerView;
        if (headerView == 0) {
            return;
        }
        headerView.setUpNavigationButtonEnabled(true);
        headerView.setUpNavigationButtonAsCloseButton(true);
        if (headerView.isEnabled() && getIntent().getBooleanExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, false)) {
            headerView.setVisibility(0);
            headerView.setOnUpNavigationButtonClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.app.DclActivity$$ExternalSyntheticLambda0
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void startActivityForResult(Intent intent, int i) {
        super.startActivityForResult(intent, i);
        if (intent.getBooleanExtra(DclBaseActivity.EXTRA_NO_ANIMATION_FLAG, false)) {
            return;
        }
        if (intent.getBooleanExtra("foundation", false)) {
            overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
        } else if (intent.getBooleanExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, false)) {
            overridePendingTransition(R.anim.pull_up_from_bottom, R.anim.do_nothing);
        } else {
            overridePendingTransition(R.anim.slide_in_from_left, R.anim.slide_out_to_right);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        applyCloseTransition();
        super/*android.app.Activity*/.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void applyCloseTransition() {
        if (getIntent().getBooleanExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, false)) {
            overrideActivityTransition(1, R.anim.do_nothing, R.anim.pull_down_to_bottom);
        } else {
            overrideActivityTransition(1, R.anim.slide_in_from_left, R.anim.slide_out_to_right);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Resources.Theme getTheme() {
        Resources.Theme theme = super/*android.content.Context*/.getTheme();
        if (getIntent().getBooleanExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, false) && shouldOverrideTheme()) {
            theme.applyStyle(R$style.AppTheme_Polaris_NoActionBar_SecondLevel, true);
        }
        return theme;
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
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

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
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
