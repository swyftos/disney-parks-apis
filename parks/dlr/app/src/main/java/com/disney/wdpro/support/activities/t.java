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
import com.disney.wdpro.support.widget.SnowballHeader;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated
public class t extends r implements com.disney.wdpro.support.accessibility.a, com.disney.wdpro.support.widget.q {
    private static final String SCREEN_TITLE = "EXTRA_SCREEN_TITLE";
    protected View fragmentContainer;
    private AnimatorSet headerAnimation;
    protected SnowballHeader snowballHeader;
    protected ViewGroup snowballHeaderContainer;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            t.this.snowballHeaderContainer.setVisibility(8);
            t.this.fragmentContainer.setTranslationY(0.0f);
            t.this.headerAnimation = null;
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            t.this.snowballHeaderContainer.setVisibility(0);
            t.this.snowballHeader.focusTitleInAccessibilityMode();
            t.this.headerAnimation = null;
        }
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry) {
        Intent intent = new Intent(context, (Class<?>) t.class);
        if (fragmentNavigationEntry != null) {
            intent.putExtra("SwipeToDismissActivity.PendingNavigation", (Parcelable) fragmentNavigationEntry);
        }
        return intent;
    }

    public void disableHeaderAndSwipe(float f) {
        disableSwipe(f);
        this.snowballHeader.disable(f);
    }

    public void enableHeaderAndSwipe() {
        enableSwipe();
        this.snowballHeader.enable();
    }

    @Override // com.disney.wdpro.support.activities.p
    protected int getLayoutResourceId() {
        return h70.i.activity_swipe_to_dismiss_with_header;
    }

    @Override // com.disney.wdpro.support.widget.q
    public void hideHeader() {
        if (this.snowballHeaderContainer.getVisibility() == 8 && this.headerAnimation == null) {
            return;
        }
        AnimatorSet animatorSet = this.headerAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetA = com.disney.wdpro.facility.flex.d.a(this.snowballHeaderContainer, new a(), this.fragmentContainer);
        animatorSetA.start();
        this.headerAnimation = animatorSetA;
    }

    @Deprecated
    public void hideHeaderDivider() {
        this.snowballHeader.getDividerView().setVisibility(8);
    }

    public void hideHeaderNoAnimation() {
        if (this.snowballHeaderContainer.getVisibility() != 8) {
            this.snowballHeaderContainer.setVisibility(8);
        }
    }

    public void hideHeaderTitle() {
        this.snowballHeader.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.support.activities.r, com.disney.wdpro.support.activities.p
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.snowballHeaderContainer = (ViewGroup) findViewById(h70.g.snowball_header_container);
        this.snowballHeader = (SnowballHeader) findViewById(h70.g.snowball_header);
        this.fragmentContainer = findViewById(h70.g.fragment_container);
        setScreenTitle(getIntent().getStringExtra(SCREEN_TITLE));
    }

    public void setHeaderOpacity(float f) {
        this.snowballHeader.setAlpha(f);
    }

    @Override // com.disney.wdpro.support.widget.q
    public void setScreenTitle(CharSequence charSequence) {
        this.snowballHeader.setHeaderTitle(charSequence);
    }

    @Override // com.disney.wdpro.support.accessibility.a
    public void setScreenTitleContentDescription(String str) {
        this.snowballHeader.setTitleContentDescription(str);
    }

    public void setScreenTitleContentDescriptionWithoutHeading(String str) {
        this.snowballHeader.setScreenTitleContentDescriptionWithoutHeading(str);
    }

    @Override // com.disney.wdpro.support.widget.q
    public void showHeader() {
        if (this.snowballHeaderContainer.getVisibility() == 0 && this.headerAnimation == null) {
            return;
        }
        AnimatorSet animatorSet = this.headerAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetB = com.disney.wdpro.facility.flex.d.b(this.snowballHeaderContainer, new b(), this.fragmentContainer);
        animatorSetB.start();
        this.headerAnimation = animatorSetB;
    }

    @Deprecated
    public void showHeaderDivider() {
        this.snowballHeader.getDividerView().setVisibility(0);
    }

    public void showHeaderTitle() {
        this.snowballHeader.setVisibility(0);
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, boolean z) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry);
        intentNewIntent.putExtra("SwipeToDismissActivity.DisableDragging", z);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, String str) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry);
        intentNewIntent.putExtra("SwipeToDismissActivity.ActivityTitle", str);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, String str, String str2) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry);
        intentNewIntent.putExtra("SwipeToDismissActivity.ActivityTitle", str2);
        intentNewIntent.putExtra(SCREEN_TITLE, str);
        return intentNewIntent;
    }

    public static Intent newIntent(Context context, FragmentNavigationEntry fragmentNavigationEntry, String str, boolean z) {
        Intent intentNewIntent = newIntent(context, fragmentNavigationEntry, z);
        intentNewIntent.putExtra("SwipeToDismissActivity.ActivityTitle", str);
        return intentNewIntent;
    }
}
