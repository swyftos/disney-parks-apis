package com.disney.wdpro.support.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import com.disney.wdpro.support.R$color;
import com.disney.wdpro.support.R$dimen;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.R$style;
import com.disney.wdpro.support.R$styleable;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.util.ViewUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SnowballHeader extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    private final View mDivider;
    private TextSwitcher mHeaderViewTitle;
    private final RelativeLayout mRightViewContainer;
    private Toolbar mToolbar;
    private final View viewOpacity;

    public SnowballHeader(Context context) {
        this(context, null);
    }

    public SnowballHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public SnowballHeader(final Context context, final AttributeSet attrs, final int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        View viewInflate = LayoutInflater.from(context).inflate(getResourceLayoutId(), (ViewGroup) this, true);
        this.mToolbar = viewInflate.findViewById(R$id.snowball_toolbar);
        TextSwitcher textSwitcher = (TextSwitcher) viewInflate.findViewById(R$id.snowball_header_screen_name);
        this.mHeaderViewTitle = textSwitcher;
        textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.support.widget.SnowballHeader$$ExternalSyntheticLambda0
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                return this.f$0.lambda$new$0(context, attrs, defStyleAttr);
            }
        });
        this.mHeaderViewTitle.setInAnimation(context, R.anim.fade_in);
        this.mHeaderViewTitle.setOutAnimation(context, R.anim.fade_out);
        this.mRightViewContainer = (RelativeLayout) viewInflate.findViewById(R$id.snowball_header_right_container);
        this.mDivider = viewInflate.findViewById(R$id.snowball_header_hr);
        View view = new View(context);
        this.viewOpacity = view;
        view.setClickable(false);
        view.setBackgroundColor(ContextCompat.getColor(context, R$color.white));
        ViewUtil.setIdToView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ View lambda$new$0(Context context, AttributeSet attributeSet, int i) {
        TextView textView = new TextView(context);
        textView.setTextAppearance(getTitleTextAppearance(context, attributeSet, i));
        textView.setGravity(17);
        textView.setFocusableInTouchMode(false);
        textView.setFocusable(false);
        textView.setImportantForAccessibility(2);
        return textView;
    }

    protected int getResourceLayoutId() {
        return R$layout.snowball_header_view;
    }

    protected int getTitleTextAppearance(Context context, AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attrs, R$styleable.SnowballHeader, defStyleAttr, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SnowballHeader_titleTextAppearance, R$style.TWDCFont_Roman_H2_D_Bold_ExtraBold);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public Toolbar getToolbar() {
        return this.mToolbar;
    }

    public void setToolbar(Toolbar toolbar) {
        this.mToolbar = toolbar;
    }

    public TextSwitcher getHeaderViewTitle() {
        return this.mHeaderViewTitle;
    }

    public void setHeaderViewTitle(TextSwitcher headerViewTitle) {
        this.mHeaderViewTitle = headerViewTitle;
    }

    public RelativeLayout getRightViewContainer() {
        return this.mRightViewContainer;
    }

    public void setTitleAnimation(int inAnimation, int outAnimation) {
        this.mHeaderViewTitle.setInAnimation(getContext(), inAnimation);
        this.mHeaderViewTitle.setOutAnimation(getContext(), outAnimation);
    }

    public void setTitleInAnimation(int inAnimation) {
        this.mHeaderViewTitle.setInAnimation(getContext(), inAnimation);
    }

    public void setTitleOutAnimation(int outAnimation) {
        this.mHeaderViewTitle.setOutAnimation(getContext(), outAnimation);
    }

    public void show() {
        setVisibility(0);
    }

    public void hide() {
        setVisibility(8);
    }

    public void setHeaderTitle(CharSequence title) {
        this.mHeaderViewTitle.setText(title);
        setTitleContentDescription(String.valueOf(title));
        onGlobalLayout();
    }

    public void addRightView(View view) {
        this.mRightViewContainer.addView(view);
        this.mRightViewContainer.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public View getDividerView() {
        return this.mDivider;
    }

    public void setNavigationIconColor(int colorValue) {
        if (this.mToolbar.getNavigationIcon() != null) {
            this.mToolbar.getNavigationIcon().setColorFilter(new PorterDuffColorFilter(colorValue, PorterDuff.Mode.SRC_IN));
        }
    }

    private void setSnowballHeaderTitlePadding(boolean useRightPadding) {
        getHeaderViewTitle().setPadding(0, 0, useRightPadding ? (int) getContext().getResources().getDimension(R$dimen.snowball_title_padding_right) : 0, 0);
    }

    private void setDisplayNavigationDrawerIcon(AppCompatActivity appCompatActivity) {
        ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setHomeButtonEnabled(true);
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
    }

    public void setNavigationIcon(int id) {
        setNavigationIcon(ContextCompat.getDrawable(getContext(), id));
    }

    public void setNavigationIcon(Drawable icon) {
        if (icon != null) {
            icon.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.DST));
        }
        this.mToolbar.setNavigationIcon(icon);
        setSnowballHeaderTitlePadding(icon != null);
    }

    public void setUpNavigationDrawer(AppCompatActivity appCompatActivity) {
        setUpSnowBallHeaderAsActionBar(appCompatActivity);
        setSnowballHeaderTitlePadding(true);
        setDisplayNavigationDrawerIcon(appCompatActivity);
    }

    public void setUpSnowBallHeaderAsActionBar(AppCompatActivity appCompatActivity) {
        if (appCompatActivity != null) {
            appCompatActivity.setSupportActionBar(getToolbar());
        }
    }

    public void enable() {
        removeView(this.viewOpacity);
    }

    public void disable(float opacity) {
        View childAt = getChildAt(0);
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        layoutParams.height = childAt.getHeight();
        this.viewOpacity.setLayoutParams(layoutParams);
        this.viewOpacity.setAlpha(opacity);
        addView(this.viewOpacity);
    }

    public void setTitleContentDescription(final String description) {
        if (TextUtils.isEmpty(description)) {
            return;
        }
        this.mHeaderViewTitle.setContentDescription(new ContentDescriptionBuilder(getContext()).append(description).appendWithSeparator(R$string.accessibility_heading_suffix).toCharSequence());
    }

    public void setScreenTitleContentDescriptionWithoutHeading(final String description) {
        if (TextUtils.isEmpty(description)) {
            return;
        }
        this.mHeaderViewTitle.setContentDescription(new ContentDescriptionBuilder(getContext()).append(description).toCharSequence());
    }

    public void setTitleContentDescriptionAndAnnounce(final String description) {
        if (TextUtils.isEmpty(description)) {
            return;
        }
        this.mHeaderViewTitle.post(new Runnable() { // from class: com.disney.wdpro.support.widget.SnowballHeader$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setTitleContentDescriptionAndAnnounce$1(description);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setTitleContentDescriptionAndAnnounce$1(String str) {
        setTitleContentDescription(str);
        this.mHeaderViewTitle.announceForAccessibility(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$announceTitleContentDescription$2() {
        TextSwitcher textSwitcher = this.mHeaderViewTitle;
        textSwitcher.announceForAccessibility(textSwitcher.getContentDescription());
    }

    public void announceTitleContentDescription() {
        this.mHeaderViewTitle.post(new Runnable() { // from class: com.disney.wdpro.support.widget.SnowballHeader$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$announceTitleContentDescription$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$focusTitleInAccessibilityMode$3() {
        this.mHeaderViewTitle.sendAccessibilityEvent(8);
    }

    public void focusTitleInAccessibilityMode() {
        this.mHeaderViewTitle.post(new Runnable() { // from class: com.disney.wdpro.support.widget.SnowballHeader$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$focusTitleInAccessibilityMode$3();
            }
        });
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.mRightViewContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int width = this.mRightViewContainer.getWidth() + ((int) getContext().getResources().getDimension(R$dimen.snowball_horizontal_margin));
        if (this.mToolbar.getNavigationIcon() == null) {
            getHeaderViewTitle().setPadding(width, 0, width, 0);
            return;
        }
        int dimension = (int) getContext().getResources().getDimension(R$dimen.snowball_title_padding_right);
        if (dimension < width) {
            getHeaderViewTitle().setPadding(width - dimension, 0, width, 0);
        }
    }
}
