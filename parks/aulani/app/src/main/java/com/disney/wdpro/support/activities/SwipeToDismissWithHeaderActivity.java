package com.disney.wdpro.support.activities;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.AccessibilityListener;
import com.disney.wdpro.support.util.AnimUtils;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.SnowballHeaderActionsListener;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated
public class SwipeToDismissWithHeaderActivity extends SwipeToDismissWithConfirmPanelActivity implements AccessibilityListener, SnowballHeaderActionsListener {
    private static final String SCREEN_TITLE = "EXTRA_SCREEN_TITLE";
    protected View fragmentContainer;
    private AnimatorSet headerAnimation;
    protected SnowballHeader snowballHeader;
    protected ViewGroup snowballHeaderContainer;

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry) {
        Intent intent = new Intent(context, (Class<?>) SwipeToDismissWithHeaderActivity.class);
        if (navigationEntry != null) {
            intent.putExtra("SwipeToDismissActivity.PendingNavigation", (Parcelable) navigationEntry);
        }
        return intent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry, boolean disableDragging) {
        Intent intentNewIntent = newIntent(context, navigationEntry);
        intentNewIntent.putExtra("SwipeToDismissActivity.DisableDragging", disableDragging);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry, String activityTitle) {
        Intent intentNewIntent = newIntent(context, navigationEntry);
        intentNewIntent.putExtra("SwipeToDismissActivity.ActivityTitle", activityTitle);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry, String screenTitle, String activityTitle) {
        Intent intentNewIntent = newIntent(context, navigationEntry);
        intentNewIntent.putExtra("SwipeToDismissActivity.ActivityTitle", activityTitle);
        intentNewIntent.putExtra(SCREEN_TITLE, screenTitle);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry navigationEntry, String activityTitle, boolean disableDragging) {
        Intent intentNewIntent = newIntent(context, navigationEntry, disableDragging);
        intentNewIntent.putExtra("SwipeToDismissActivity.ActivityTitle", activityTitle);
        return intentNewIntent;
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity, com.disney.wdpro.support.activities.SwipeToDismissActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.snowballHeaderContainer = (ViewGroup) findViewById(R.id.snowball_header_container);
        this.snowballHeader = (SnowballHeader) findViewById(R.id.snowball_header);
        this.fragmentContainer = findViewById(R.id.fragment_container);
        setScreenTitle(getIntent().getStringExtra(SCREEN_TITLE));
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void setScreenTitle(CharSequence title) {
        this.snowballHeader.setHeaderTitle(title);
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void hideHeader() {
        if (this.snowballHeaderContainer.getVisibility() == 8 && this.headerAnimation == null) {
            return;
        }
        AnimatorSet animatorSet = this.headerAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetAnimateHideUpAnimationWithOthers = AnimUtils.animateHideUpAnimationWithOthers(this.snowballHeaderContainer, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.activities.SwipeToDismissWithHeaderActivity.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                SwipeToDismissWithHeaderActivity.this.snowballHeaderContainer.setVisibility(8);
                SwipeToDismissWithHeaderActivity.this.fragmentContainer.setTranslationY(0.0f);
                SwipeToDismissWithHeaderActivity.this.headerAnimation = null;
            }
        }, this.fragmentContainer);
        animatorSetAnimateHideUpAnimationWithOthers.start();
        this.headerAnimation = animatorSetAnimateHideUpAnimationWithOthers;
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void hideHeaderNoAnimation() {
        if (this.snowballHeaderContainer.getVisibility() != 8) {
            this.snowballHeaderContainer.setVisibility(8);
        }
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void showHeader() {
        if (this.snowballHeaderContainer.getVisibility() == 0 && this.headerAnimation == null) {
            return;
        }
        AnimatorSet animatorSet = this.headerAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetAnimateRevealDownAnimationWithOthers = AnimUtils.animateRevealDownAnimationWithOthers(this.snowballHeaderContainer, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.activities.SwipeToDismissWithHeaderActivity.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                super.onAnimationEnd(animation);
                SwipeToDismissWithHeaderActivity.this.snowballHeaderContainer.setVisibility(0);
                SwipeToDismissWithHeaderActivity.this.snowballHeader.focusTitleInAccessibilityMode();
                SwipeToDismissWithHeaderActivity.this.headerAnimation = null;
            }
        }, this.fragmentContainer);
        animatorSetAnimateRevealDownAnimationWithOthers.start();
        this.headerAnimation = animatorSetAnimateRevealDownAnimationWithOthers;
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void showHeaderTitle() {
        this.snowballHeader.setVisibility(0);
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    @Deprecated
    public void showHeaderDivider() {
        this.snowballHeader.getDividerView().setVisibility(0);
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    @Deprecated
    public void hideHeaderDivider() {
        this.snowballHeader.getDividerView().setVisibility(8);
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void hideHeaderTitle() {
        this.snowballHeader.setVisibility(8);
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void setHeaderOpacity(float opacity) {
        this.snowballHeader.setAlpha(opacity);
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void enableHeaderAndSwipe() {
        enableSwipe();
        this.snowballHeader.enable();
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void disableHeaderAndSwipe(float opacity) {
        disableSwipe(opacity);
        this.snowballHeader.disable(opacity);
    }

    @Override // com.disney.wdpro.support.accessibility.AccessibilityListener
    public void setScreenTitleContentDescription(String title) {
        this.snowballHeader.setTitleContentDescription(title);
    }

    @Override // com.disney.wdpro.support.accessibility.AccessibilityListener
    public void setScreenTitleContentDescriptionWithoutHeading(String title) {
        this.snowballHeader.setScreenTitleContentDescriptionWithoutHeading(title);
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity
    protected int getLayoutResourceId() {
        return R.layout.activity_swipe_to_dismiss_with_header;
    }
}
