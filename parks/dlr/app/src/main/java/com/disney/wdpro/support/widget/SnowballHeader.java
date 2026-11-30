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
import androidx.appcompat.widget.Toolbar;
import com.disney.wdpro.facility.flex.e0;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public class SnowballHeader extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    private final View mDivider;
    private TextSwitcher mHeaderViewTitle;
    private final RelativeLayout mRightViewContainer;
    private Toolbar mToolbar;
    private final View viewOpacity;

    public SnowballHeader(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$announceTitleContentDescription$2() {
        TextSwitcher textSwitcher = this.mHeaderViewTitle;
        textSwitcher.announceForAccessibility(textSwitcher.getContentDescription());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$focusTitleInAccessibilityMode$3() {
        this.mHeaderViewTitle.sendAccessibilityEvent(8);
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setTitleContentDescriptionAndAnnounce$1(String str) {
        setTitleContentDescription(str);
        this.mHeaderViewTitle.announceForAccessibility(str);
    }

    private void setDisplayNavigationDrawerIcon(androidx.appcompat.app.d dVar) {
        androidx.appcompat.app.a supportActionBar = dVar.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.v(true);
            supportActionBar.s(true);
        }
    }

    private void setSnowballHeaderTitlePadding(boolean z) {
        getHeaderViewTitle().setPadding(0, 0, z ? (int) getContext().getResources().getDimension(h70.d.snowball_title_padding_right) : 0, 0);
    }

    public void addRightView(View view) {
        this.mRightViewContainer.addView(view);
        this.mRightViewContainer.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public void announceTitleContentDescription() {
        this.mHeaderViewTitle.post(new Runnable() { // from class: com.disney.wdpro.support.widget.o
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$announceTitleContentDescription$2();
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
        this.mHeaderViewTitle.post(new Runnable() { // from class: com.disney.wdpro.support.widget.p
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$focusTitleInAccessibilityMode$3();
            }
        });
    }

    public View getDividerView() {
        return this.mDivider;
    }

    public TextSwitcher getHeaderViewTitle() {
        return this.mHeaderViewTitle;
    }

    protected int getResourceLayoutId() {
        return h70.i.snowball_header_view;
    }

    public RelativeLayout getRightViewContainer() {
        return this.mRightViewContainer;
    }

    protected int getTitleTextAppearance(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, h70.n.SnowballHeader, i, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(h70.n.SnowballHeader_titleTextAppearance, h70.m.TWDCFont_Roman_H2_D_Bold_ExtraBold);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public Toolbar getToolbar() {
        return this.mToolbar;
    }

    public void hide() {
        setVisibility(8);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.mRightViewContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int width = this.mRightViewContainer.getWidth() + ((int) getContext().getResources().getDimension(h70.d.snowball_horizontal_margin));
        if (this.mToolbar.getNavigationIcon() == null) {
            getHeaderViewTitle().setPadding(width, 0, width, 0);
            return;
        }
        int dimension = (int) getContext().getResources().getDimension(h70.d.snowball_title_padding_right);
        if (dimension < width) {
            getHeaderViewTitle().setPadding(width - dimension, 0, width, 0);
        }
    }

    public void setHeaderTitle(CharSequence charSequence) {
        this.mHeaderViewTitle.setText(charSequence);
        setTitleContentDescription(String.valueOf(charSequence));
        onGlobalLayout();
    }

    public void setHeaderViewTitle(TextSwitcher textSwitcher) {
        this.mHeaderViewTitle = textSwitcher;
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(androidx.core.content.a.getDrawable(getContext(), i));
    }

    public void setNavigationIconColor(int i) {
        if (this.mToolbar.getNavigationIcon() != null) {
            this.mToolbar.getNavigationIcon().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
    }

    public void setScreenTitleContentDescriptionWithoutHeading(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mHeaderViewTitle.setContentDescription(new com.disney.wdpro.support.accessibility.d(getContext()).f(str).p());
    }

    public void setTitleAnimation(int i, int i2) {
        this.mHeaderViewTitle.setInAnimation(getContext(), i);
        this.mHeaderViewTitle.setOutAnimation(getContext(), i2);
    }

    public void setTitleContentDescription(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mHeaderViewTitle.setContentDescription(new com.disney.wdpro.support.accessibility.d(getContext()).f(str).k(h70.l.accessibility_heading_suffix).p());
    }

    public void setTitleContentDescriptionAndAnnounce(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mHeaderViewTitle.post(new Runnable() { // from class: com.disney.wdpro.support.widget.n
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setTitleContentDescriptionAndAnnounce$1(str);
            }
        });
    }

    public void setTitleInAnimation(int i) {
        this.mHeaderViewTitle.setInAnimation(getContext(), i);
    }

    public void setTitleOutAnimation(int i) {
        this.mHeaderViewTitle.setOutAnimation(getContext(), i);
    }

    public void setToolbar(Toolbar toolbar) {
        this.mToolbar = toolbar;
    }

    public void setUpNavigationDrawer(androidx.appcompat.app.d dVar) {
        setUpSnowBallHeaderAsActionBar(dVar);
        setSnowballHeaderTitlePadding(true);
        setDisplayNavigationDrawerIcon(dVar);
    }

    public void setUpSnowBallHeaderAsActionBar(androidx.appcompat.app.d dVar) {
        if (dVar != null) {
            dVar.setSupportActionBar(getToolbar());
        }
    }

    public void show() {
        setVisibility(0);
    }

    public SnowballHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SnowballHeader(final Context context, final AttributeSet attributeSet, final int i) {
        super(context, attributeSet, i);
        View viewInflate = LayoutInflater.from(context).inflate(getResourceLayoutId(), (ViewGroup) this, true);
        this.mToolbar = viewInflate.findViewById(h70.g.snowball_toolbar);
        TextSwitcher textSwitcher = (TextSwitcher) viewInflate.findViewById(h70.g.snowball_header_screen_name);
        this.mHeaderViewTitle = textSwitcher;
        textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.support.widget.m
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                return this.a.lambda$new$0(context, attributeSet, i);
            }
        });
        this.mHeaderViewTitle.setInAnimation(context, R.anim.fade_in);
        this.mHeaderViewTitle.setOutAnimation(context, R.anim.fade_out);
        this.mRightViewContainer = (RelativeLayout) viewInflate.findViewById(h70.g.snowball_header_right_container);
        this.mDivider = viewInflate.findViewById(h70.g.snowball_header_hr);
        View view = new View(context);
        this.viewOpacity = view;
        view.setClickable(false);
        view.setBackgroundColor(androidx.core.content.a.getColor(context, h70.c.white));
        e0.v(view);
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.DST));
        }
        this.mToolbar.setNavigationIcon(drawable);
        setSnowballHeaderTitlePadding(drawable != null);
    }
}
