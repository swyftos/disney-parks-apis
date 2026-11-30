package com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.microblink.blinkcard.fragment.overlay.TooltipManager;
import com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingPagerAdapter;
import com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingPresenter;
import com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingView;
import com.microblink.blinkcard.fragment.overlay.reticle.PageIndicatorView;
import com.microblink.blinkcard.fragment.overlay.reticle.TouchInterceptRelativeLayout;
import com.microblink.blinkcard.library.R;
import com.microblink.blinkcard.resources.Layouts;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public class BlinkCardDialogOnboardingView implements OnboardingView {
    private final boolean IIlIIIllIl;
    private ViewPager IlIllIlIIl;
    private TooltipManager IlIllIlllI;
    private View IllIIIIllI;
    private AlertDialog IllIIIllII;
    private final boolean lIIIIIllll;
    private AppCompatActivity lIlIIIIlIl;
    private BlinkCardReticleOverlayResources llIIIlllll;
    private PageIndicatorView llIIlIIlll;
    private FrameLayout llIIlIlIIl;
    protected BlinkCardReticleOverlayStrings lllIIIlIlI;
    public OnboardingPresenter onboardingPresenter;

    public BlinkCardDialogOnboardingView(boolean z, boolean z2) {
        this.IIlIIIllIl = z;
        this.lIIIIIllll = z2;
    }

    private void IlIllIlIIl(View view, AppCompatActivity appCompatActivity) {
        TextView textView = (TextView) view.findViewById(R.id.onboardingTooltip);
        textView.setText(this.lllIIIlIlI.helpTooltip);
        textView.setTextAppearance(appCompatActivity, this.llIIIlllll.IlIlllllII);
        Drawable drawableMutate = DrawableCompat.wrap(ContextCompat.getDrawable(appCompatActivity, R.drawable.mb_tooltip_background)).mutate();
        DrawableCompat.setTint(drawableMutate, this.llIIIlllll.llIIlIIIll);
        textView.setBackground(drawableMutate);
        this.IlIllIlllI = new TooltipManager(textView, 3000L);
        ((TouchInterceptRelativeLayout) view.findViewById(R.id.touchInterceptView)).setTouchListener(new TouchInterceptRelativeLayout.TouchListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardDialogOnboardingView$$ExternalSyntheticLambda5
            @Override // com.microblink.blinkcard.fragment.overlay.reticle.TouchInterceptRelativeLayout.TouchListener
            public final void onTouch() {
                this.f$0.llIIlIlIIl();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IllIIIllII(View view) {
        this.llIIlIlIIl.setVisibility(8);
        this.onboardingPresenter.overlayWindowClosed();
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingView
    public void attachPresenter(OnboardingPresenter onboardingPresenter) {
        this.onboardingPresenter = (BlinkCardDialogOnboardingPresenter) onboardingPresenter;
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingView
    public void cancelDelayedTooltip() {
        if (this.lIIIIIllll) {
            this.IlIllIlllI.hideTooltip();
            this.IlIllIlllI.cancelDelayedTooltip();
        }
    }

    public void onConfigurationChanged() {
        if (this.IIlIIIllIl && this.IllIIIllII.isShowing()) {
            this.IllIIIllII.hide();
            this.onboardingPresenter.overlayWindowClosed();
            showIntroductionDialog(this.IllIIIllII.getContext());
        }
        if (this.lIIIIIllll) {
            int visibility = this.llIIlIlIIl.getVisibility();
            int currentItem = this.IlIllIlIIl.getCurrentItem();
            this.llIIlIlIIl.removeView(this.IllIIIIllI.findViewById(R.id.onboarding));
            if (visibility == 0) {
                this.onboardingPresenter.overlayWindowClosed();
            }
            llIIlIlIIl(this.IllIIIIllI, this.lIlIIIIlIl);
            if (visibility == 0) {
                showOnboarding();
                this.IlIllIlIIl.setCurrentItem(currentItem);
            }
        }
    }

    public void setupOnboarding(View view, AppCompatActivity appCompatActivity, BlinkCardReticleOverlayResources blinkCardReticleOverlayResources, BlinkCardReticleOverlayStrings blinkCardReticleOverlayStrings) {
        this.lllIIIlIlI = blinkCardReticleOverlayStrings;
        this.llIIIlllll = blinkCardReticleOverlayResources;
        this.IllIIIIllI = view;
        this.lIlIIIIlIl = appCompatActivity;
        if (this.lIIIIIllll) {
            IlIllIlIIl(view, appCompatActivity);
            llIIlIlIIl(view, appCompatActivity);
        }
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingView
    public void showIntroductionDialog(Context context) {
        if (!this.IIlIIIllIl) {
            OnboardingPresenter onboardingPresenter = this.onboardingPresenter;
            if (onboardingPresenter != null) {
                onboardingPresenter.overlayWindowRefused();
                return;
            }
            return;
        }
        View viewInflate = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(Layouts.lllIIIlIlI, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.instructionsTitle);
        textView.setText(this.lllIIIlIlI.introductionDialogTitle);
        textView.setTextAppearance(context, this.llIIIlllll.lllIIlIIlI);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.instructionsMessage);
        textView2.setText(this.lllIIIlIlI.introductionDialogMessage);
        textView2.setTextAppearance(context, this.llIIIlllll.IlIIlIIIII);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.instructionsImage);
        imageView.setImageDrawable(this.llIIIlllll.IIIIIIIIII);
        imageView.setVisibility(0);
        this.IllIIIllII = new AlertDialog.Builder(context, R.style.MBIntroductionDialog).setView(viewInflate).setPositiveButton(this.lllIIIlIlI.introductionDoneButton, new DialogInterface.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardDialogOnboardingView$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.llIIlIlIIl(dialogInterface, i);
            }
        }).setCancelable(false).create();
        OnboardingPresenter onboardingPresenter2 = this.onboardingPresenter;
        if (onboardingPresenter2 != null) {
            onboardingPresenter2.overlayWindowDisplayed();
        }
        this.IllIIIllII.show();
        Button button = this.IllIIIllII.getButton(-1);
        if (button != null) {
            button.setTextAppearance(context, this.llIIIlllll.lIllIIlIIl);
        }
        this.IllIIIllII.getWindow().getDecorView().getBackground().setColorFilter(this.llIIIlllll.IlIlIlIIlI, PorterDuff.Mode.SRC);
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingView
    public void showOnboarding() {
        if (this.lIIIIIllll) {
            this.llIIlIlIIl.setVisibility(0);
            this.IlIllIlIIl.setCurrentItem(0, false);
            OnboardingPresenter onboardingPresenter = this.onboardingPresenter;
            if (onboardingPresenter != null) {
                onboardingPresenter.overlayWindowDisplayed();
            }
        }
    }

    @Override // com.microblink.blinkcard.fragment.overlay.components.onboarding.OnboardingView
    public void showOnboardingTooltipDelayed(long j, boolean z) {
        if (this.lIIIIIllll) {
            this.IlIllIlllI.showTooltipDelayed(j, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void llIIlIlIIl() {
        this.IlIllIlllI.showTooltip();
    }

    private void llIIlIlIIl(View view, AppCompatActivity appCompatActivity) {
        LayoutInflater layoutInflater = (LayoutInflater) appCompatActivity.getSystemService("layout_inflater");
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.onboardingFrame);
        this.llIIlIlIIl = frameLayout;
        frameLayout.addView(layoutInflater.inflate(Layouts.IlIllIlllI, (ViewGroup) view, false), 0);
        ViewPager viewPager = (ViewPager) view.findViewById(R.id.viewPager);
        this.IlIllIlIIl = viewPager;
        final int i = viewPager.getResources().getConfiguration().getLayoutDirection() == 1 ? 180 : 0;
        this.IlIllIlIIl.setRotationY(i);
        this.IlIllIlIIl.setPageTransformer(false, new ViewPager.PageTransformer() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardDialogOnboardingView$$ExternalSyntheticLambda0
            @Override // androidx.viewpager.widget.ViewPager.PageTransformer
            public final void transformPage(View view2, float f) {
                BlinkCardDialogOnboardingView.llIIlIlIIl(i, view2, f);
            }
        });
        PageIndicatorView pageIndicatorView = (PageIndicatorView) view.findViewById(R.id.pageIndicator);
        this.llIIlIIlll = pageIndicatorView;
        pageIndicatorView.setup(this.llIIIlllll.llIllIIlll, this.lllIIIlIlI.onboardingTitles.length);
        final Button button = (Button) view.findViewById(R.id.btnSkip);
        button.setText(this.lllIIIlIlI.onboardingSkipButtonText);
        button.setTextAppearance(appCompatActivity, this.llIIIlllll.lIllIIlIIl);
        final Button button2 = (Button) view.findViewById(R.id.btnBack);
        button2.setText(this.lllIIIlIlI.onboardingBackButtonText);
        button2.setTextAppearance(appCompatActivity, this.llIIIlllll.lIllIIlIIl);
        final Button button3 = (Button) view.findViewById(R.id.btnNext);
        button3.setText(this.lllIIIlIlI.onboardingNextButtonText);
        button3.setTextAppearance(appCompatActivity, this.llIIIlllll.lIllIIlIIl);
        final Button button4 = (Button) view.findViewById(R.id.btnDone);
        button4.setText(this.lllIIIlIlI.onboardingDoneButtonText);
        button4.setTextAppearance(appCompatActivity, this.llIIIlllll.lIllIIlIIl);
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        BlinkCardReticleOverlayStrings blinkCardReticleOverlayStrings = this.lllIIIlIlI;
        String[] strArr = blinkCardReticleOverlayStrings.onboardingTitles;
        String[] strArr2 = blinkCardReticleOverlayStrings.onboardingMessages;
        int[][] iArr = {new int[]{R.drawable.mb_blinkcard_onboarding_card_number}, new int[]{R.drawable.mb_blinkcard_onboarding_card_big}, new int[]{R.drawable.mb_blinkcard_onboarding_card_glare}, new int[]{R.drawable.mb_blinkcard_onboarding_card_blur}};
        BlinkCardReticleOverlayResources blinkCardReticleOverlayResources = this.llIIIlllll;
        final OnboardingPagerAdapter onboardingPagerAdapter = new OnboardingPagerAdapter(supportFragmentManager, strArr, strArr2, iArr, blinkCardReticleOverlayResources.lllllIlIll, blinkCardReticleOverlayResources.lIlllIlIlI, blinkCardReticleOverlayResources.IlllIIIllI);
        this.IlIllIlIIl.setAdapter(onboardingPagerAdapter);
        this.IlIllIlIIl.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardDialogOnboardingView.1
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i2) {
                if (i2 == 0) {
                    button.setVisibility(0);
                    button3.setVisibility(0);
                    button2.setVisibility(8);
                    button4.setVisibility(8);
                } else if (i2 == onboardingPagerAdapter.getCount() - 1) {
                    button.setVisibility(8);
                    button3.setVisibility(8);
                    button2.setVisibility(0);
                    button4.setVisibility(0);
                } else {
                    button.setVisibility(8);
                    button3.setVisibility(0);
                    button4.setVisibility(8);
                    button2.setVisibility(0);
                }
                BlinkCardDialogOnboardingView.this.llIIlIIlll.setActivePage(i2);
                BlinkCardDialogOnboardingView.this.llIIlIIlll.invalidate();
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardDialogOnboardingView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.llIIlIlIIl(view2);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardDialogOnboardingView$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.IlIllIlIIl(view2);
            }
        });
        button3.setOnClickListener(new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardDialogOnboardingView$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.llIIlIlIIl(onboardingPagerAdapter, view2);
            }
        });
        button4.setOnClickListener(new View.OnClickListener() { // from class: com.microblink.blinkcard.fragment.overlay.blinkcard.reticleui.BlinkCardDialogOnboardingView$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.IllIIIllII(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void IlIllIlIIl(View view) {
        ViewPager viewPager = this.IlIllIlIIl;
        viewPager.setCurrentItem(Math.max(0, viewPager.getCurrentItem() - 1), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void llIIlIlIIl(int i, View view, float f) {
        view.setRotationY(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void llIIlIlIIl(PagerAdapter pagerAdapter, View view) {
        ViewPager viewPager = this.IlIllIlIIl;
        viewPager.setCurrentItem((viewPager.getCurrentItem() + 1) % pagerAdapter.getCount(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void llIIlIlIIl(DialogInterface dialogInterface, int i) {
        OnboardingPresenter onboardingPresenter = this.onboardingPresenter;
        if (onboardingPresenter != null) {
            onboardingPresenter.overlayWindowClosed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void llIIlIlIIl(View view) {
        this.llIIlIlIIl.setVisibility(8);
        this.onboardingPresenter.overlayWindowClosed();
    }
}
