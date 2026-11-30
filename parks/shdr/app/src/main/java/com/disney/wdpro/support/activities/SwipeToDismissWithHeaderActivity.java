package com.disney.wdpro.support.activities;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.hybrid_framework.bridge.HybridConstant;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.AccessibilityListener;
import com.disney.wdpro.support.util.AnimUtils;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.SnowballHeaderActionsListener;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class SwipeToDismissWithHeaderActivity extends SwipeToDismissWithConfirmPanelActivity implements AccessibilityListener, SnowballHeaderActionsListener {
    protected View fragmentContainer;
    private AnimatorSet headerAnimation;
    protected SnowballHeader snowballHeader;
    protected ViewGroup snowballHeaderContainer;

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry) {
        Intent intent = new Intent(context, (Class<?>) SwipeToDismissWithHeaderActivity.class);
        if (fragmentNavigationEntry != null) {
            intent.putExtra(HybridConstant.HYBRID_PANEL_KEY, fragmentNavigationEntry);
        }
        return intent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, String str) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry);
        intentNewIntent.putExtra("SwipeToDismissActivity.ActivityTitle", str);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, String str, boolean z) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry, z);
        intentNewIntent.putExtra("SwipeToDismissActivity.ActivityTitle", str);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, boolean z) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry);
        intentNewIntent.putExtra("SwipeToDismissActivity.DisableDragging", z);
        return intentNewIntent;
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void disableHeaderAndSwipe(float f) {
        disableSwipe(f);
        this.snowballHeader.disable(f);
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void enableHeaderAndSwipe() {
        enableSwipe();
        this.snowballHeader.enable();
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity
    protected int getLayoutResourceId() {
        return R.layout.activity_swipe_to_dismiss_with_header;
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
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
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

    @Override // com.disney.wdpro.support.activities.SwipeToDismissWithConfirmPanelActivity, com.disney.wdpro.support.activities.SwipeToDismissActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.snowballHeaderContainer = (ViewGroup) findViewById(R.id.snowball_header_container);
        this.snowballHeader = (SnowballHeader) findViewById(R.id.snowball_header);
        this.fragmentContainer = findViewById(R.id.fragment_container);
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void setHeaderOpacity(float f) {
        this.snowballHeader.setAlpha(f);
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void setScreenTitle(CharSequence charSequence) {
        this.snowballHeader.setHeaderTitle(charSequence);
    }

    @Override // com.disney.wdpro.support.accessibility.AccessibilityListener
    public void setScreenTitleContentDescription(String str) {
        this.snowballHeader.setTitleContentDescription(str);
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
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                SwipeToDismissWithHeaderActivity.this.snowballHeaderContainer.setVisibility(0);
                SwipeToDismissWithHeaderActivity.this.headerAnimation = null;
            }
        }, this.fragmentContainer);
        animatorSetAnimateRevealDownAnimationWithOthers.start();
        this.headerAnimation = animatorSetAnimateRevealDownAnimationWithOthers;
    }
}
