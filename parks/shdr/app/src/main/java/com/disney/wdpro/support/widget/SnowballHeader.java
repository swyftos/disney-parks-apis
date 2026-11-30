package com.disney.wdpro.support.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import android.widget.ViewSwitcher;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.disney.wdpro.support.util.ViewUtil;
import com.google.android.material.textview.MaterialTextView;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class SnowballHeader extends FrameLayout {
    private View mDivider;
    private MaterialTextView mHeaderScreenTextWithoutAutofit;
    private TextSwitcher mHeaderViewTitle;
    private RelativeLayout mLeftViewContainer;
    private RelativeLayout mRightViewContainer;
    private Toolbar mToolbar;
    private View viewOpacity;

    public SnowballHeader(Context context) {
        super(context);
        initializeHeaderView(context);
    }

    public SnowballHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initializeHeaderView(context);
    }

    public SnowballHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initializeHeaderView(context);
    }

    private void initializeHeaderView(final Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.snowball_header_view, (ViewGroup) this, true);
        this.mToolbar = (Toolbar) viewInflate.findViewById(R.id.snowball_toolbar);
        TextSwitcher textSwitcher = (TextSwitcher) viewInflate.findViewById(R.id.snowball_header_screen_name);
        this.mHeaderViewTitle = textSwitcher;
        textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.support.widget.SnowballHeader.1
            @Override // android.widget.ViewSwitcher.ViewFactory
            public View makeView() {
                AutofitTextView autofitTextView = new AutofitTextView(context);
                autofitTextView.setMaxTextSize(20.0f);
                autofitTextView.setLines(1);
                autofitTextView.setGravity(17);
                autofitTextView.setTextAppearance(context, R.style.Avenir_Black_H2_D_Bold_ExtraBold);
                autofitTextView.setTypeface(DisneyFonts.getAvenirHeavyTypeface(context), 1);
                autofitTextView.setFocusableInTouchMode(false);
                autofitTextView.setFocusable(false);
                autofitTextView.setImportantForAccessibility(2);
                return autofitTextView;
            }
        });
        this.mHeaderViewTitle.setInAnimation(context, android.R.anim.fade_in);
        this.mHeaderViewTitle.setOutAnimation(context, android.R.anim.fade_out);
        this.mHeaderScreenTextWithoutAutofit = (MaterialTextView) viewInflate.findViewById(R.id.headerScreenTextWithoutAutofit);
        this.mRightViewContainer = (RelativeLayout) viewInflate.findViewById(R.id.snowball_header_right_container);
        this.mLeftViewContainer = (RelativeLayout) viewInflate.findViewById(R.id.snowball_header_left_container);
        this.mDivider = viewInflate.findViewById(R.id.snowball_header_hr);
        View view = new View(context);
        this.viewOpacity = view;
        view.setClickable(false);
        this.viewOpacity.setBackgroundColor(context.getResources().getColor(R.color.white));
        ViewUtil.setIdToView(this.viewOpacity);
    }

    private void setDisplayNavigationDrawerIcon(AppCompatActivity appCompatActivity) {
        ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setHomeButtonEnabled(true);
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void setSnowballHeaderTitlePadding() {
        getHeaderViewTitle().setPadding(0, 0, (int) getContext().getResources().getDimension(R.dimen.snowball_navigation_drawer_icon_width), 0);
    }

    private void setSnowballHeaderTitlePadding(boolean z) {
        getHeaderViewTitle().setPadding(0, 0, z ? (int) getContext().getResources().getDimension(R.dimen.snowball_title_padding_right) : 0, 0);
    }

    public void addLeftView(View view) {
        this.mLeftViewContainer.addView(view);
        updateTitleLayout();
    }

    public void addRightView(View view) {
        this.mRightViewContainer.addView(view);
        updateTitleLayout();
    }

    public void announceTitleContentDescription() {
        this.mHeaderViewTitle.post(new Runnable() { // from class: com.disney.wdpro.support.widget.SnowballHeader.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SnowballHeader.this.mHeaderViewTitle.announceForAccessibility(SnowballHeader.this.mHeaderViewTitle.getContentDescription());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void disable(float f) {
        View childAt = getChildAt(0);
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        layoutParams.height = childAt.getHeight();
        this.viewOpacity.setLayoutParams(layoutParams);
        this.viewOpacity.setAlpha(f);
        addView(this.viewOpacity);
    }

    public void enable() {
        removeView(this.viewOpacity);
    }

    public void focusTitleInAccessibilityMode() {
        this.mHeaderViewTitle.post(new Runnable() { // from class: com.disney.wdpro.support.widget.SnowballHeader.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SnowballHeader.this.mHeaderViewTitle.sendAccessibilityEvent(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public View getDividerView() {
        return this.mDivider;
    }

    public TextSwitcher getHeaderViewTitle() {
        return this.mHeaderViewTitle;
    }

    public RelativeLayout getLeftViewContainer() {
        return this.mLeftViewContainer;
    }

    public RelativeLayout getRightViewContainer() {
        return this.mRightViewContainer;
    }

    public Toolbar getToolbar() {
        return this.mToolbar;
    }

    public void hide() {
        setVisibility(8);
    }

    public void setHeaderTitle(CharSequence charSequence) {
        this.mHeaderViewTitle.setText(charSequence);
        updateTitleLayout();
    }

    public void setHeaderViewTitle(TextSwitcher textSwitcher) {
        this.mHeaderViewTitle = textSwitcher;
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(ContextCompat.getDrawable(getContext(), i));
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            drawable.setColorFilter(0, PorterDuff.Mode.DST);
        }
        this.mToolbar.setNavigationIcon(drawable);
        setSnowballHeaderTitlePadding(drawable != null);
    }

    public void setTitleAnimation(int i, int i2) {
        this.mHeaderViewTitle.setInAnimation(getContext(), i);
        this.mHeaderViewTitle.setOutAnimation(getContext(), i2);
    }

    public void setTitleContentDescription(String str) {
        this.mHeaderViewTitle.setContentDescription(str);
    }

    public void setTitleContentDescriptionAndAnnounce(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mHeaderViewTitle.post(new Runnable() { // from class: com.disney.wdpro.support.widget.SnowballHeader.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SnowballHeader.this.setTitleContentDescription(str);
                SnowballHeader.this.mHeaderViewTitle.announceForAccessibility(str);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void setTitleInAnimation(int i) {
        this.mHeaderViewTitle.setInAnimation(getContext(), i);
    }

    public void setTitleOutAnimation(int i) {
        this.mHeaderViewTitle.setOutAnimation(getContext(), i);
    }

    public void setTitleWithMuLanStyle(String str, int i) {
        this.mHeaderScreenTextWithoutAutofit.setVisibility(0);
        this.mHeaderScreenTextWithoutAutofit.setText(str);
        this.mHeaderScreenTextWithoutAutofit.setPadding(i, 0, 0, 0);
        this.mHeaderViewTitle.setVisibility(8);
        if (AccessibilityUtil.getInstance(getContext()).isAccessibilityService()) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            this.mHeaderScreenTextWithoutAutofit.setLayoutParams(layoutParams);
        }
    }

    public void setToolbar(Toolbar toolbar) {
        this.mToolbar = toolbar;
    }

    public void setUpNavigationDrawer(AppCompatActivity appCompatActivity) {
        setUpSnowBallHeaderAsActionBar(appCompatActivity);
        setSnowballHeaderTitlePadding();
        setDisplayNavigationDrawerIcon(appCompatActivity);
    }

    public void setUpSnowBallHeaderAsActionBar(AppCompatActivity appCompatActivity) {
        if (appCompatActivity != null) {
            appCompatActivity.setSupportActionBar(getToolbar());
        }
    }

    public void show() {
        setVisibility(0);
    }

    public void updateTitleLayout() {
        this.mHeaderViewTitle.post(new Runnable() { // from class: com.disney.wdpro.support.widget.SnowballHeader.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                float fMax = SnowballHeader.this.getResources().getDisplayMetrics().widthPixels - (Math.max(SnowballHeader.this.getLeftViewContainer().getWidth() + ((RelativeLayout.LayoutParams) SnowballHeader.this.getLeftViewContainer().getLayoutParams()).leftMargin, SnowballHeader.this.getRightViewContainer().getWidth() + ((RelativeLayout.LayoutParams) SnowballHeader.this.getRightViewContainer().getLayoutParams()).rightMargin) * 2.0f);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) SnowballHeader.this.getHeaderViewTitle().getLayoutParams();
                layoutParams.width = (int) fMax;
                layoutParams.addRule(13);
                SnowballHeader.this.getHeaderViewTitle().setLayoutParams(layoutParams);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }
}
