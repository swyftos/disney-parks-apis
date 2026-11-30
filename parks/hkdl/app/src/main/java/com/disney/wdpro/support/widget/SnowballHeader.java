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
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class SnowballHeader extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    private final View mDivider;
    private TextSwitcher mHeaderViewTitle;
    private final RelativeLayout mRightViewContainer;
    private Toolbar mToolbar;
    private final View viewOpacity;

    public SnowballHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        TextSwitcher textSwitcher = this.mHeaderViewTitle;
        textSwitcher.announceForAccessibility(textSwitcher.getContentDescription());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        this.mHeaderViewTitle.sendAccessibilityEvent(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ View n(Context context, AttributeSet attributeSet, int i) {
        TextView textView = new TextView(context);
        textView.setTextAppearance(j(context, attributeSet, i));
        textView.setGravity(17);
        textView.setFocusableInTouchMode(false);
        textView.setFocusable(false);
        textView.setImportantForAccessibility(2);
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(String str) {
        setTitleContentDescription(str);
        this.mHeaderViewTitle.announceForAccessibility(str);
    }

    private void setDisplayNavigationDrawerIcon(androidx.appcompat.app.d dVar) {
        androidx.appcompat.app.a supportActionBar = dVar.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.u(true);
            supportActionBar.s(true);
        }
    }

    private void setSnowballHeaderTitlePadding(boolean z) {
        getHeaderViewTitle().setPadding(0, 0, z ? (int) getContext().getResources().getDimension(j70.d.snowball_title_padding_right) : 0, 0);
    }

    public void e(View view) {
        this.mRightViewContainer.addView(view);
        this.mRightViewContainer.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public void f() {
        this.mHeaderViewTitle.post(new Runnable() { // from class: com.disney.wdpro.support.widget.o
            @Override // java.lang.Runnable
            public final void run() {
                this.a.l();
            }
        });
    }

    public void g(float f) {
        View childAt = getChildAt(0);
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        layoutParams.height = childAt.getHeight();
        this.viewOpacity.setLayoutParams(layoutParams);
        this.viewOpacity.setAlpha(f);
        addView(this.viewOpacity);
    }

    public View getDividerView() {
        return this.mDivider;
    }

    public TextSwitcher getHeaderViewTitle() {
        return this.mHeaderViewTitle;
    }

    protected int getResourceLayoutId() {
        return j70.i.snowball_header_view;
    }

    public RelativeLayout getRightViewContainer() {
        return this.mRightViewContainer;
    }

    public Toolbar getToolbar() {
        return this.mToolbar;
    }

    public void h() {
        removeView(this.viewOpacity);
    }

    public void i() {
        this.mHeaderViewTitle.post(new Runnable() { // from class: com.disney.wdpro.support.widget.p
            @Override // java.lang.Runnable
            public final void run() {
                this.a.m();
            }
        });
    }

    protected int j(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, j70.n.SnowballHeader, i, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(j70.n.SnowballHeader_titleTextAppearance, j70.m.TWDCFont_Roman_H2_D_Bold_ExtraBold);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public void k() {
        setVisibility(8);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.mRightViewContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int width = this.mRightViewContainer.getWidth() + ((int) getContext().getResources().getDimension(j70.d.snowball_horizontal_margin));
        if (this.mToolbar.getNavigationIcon() == null) {
            getHeaderViewTitle().setPadding(width, 0, width, 0);
            return;
        }
        int dimension = (int) getContext().getResources().getDimension(j70.d.snowball_title_padding_right);
        if (dimension < width) {
            getHeaderViewTitle().setPadding(width - dimension, 0, width, 0);
        }
    }

    public void p() {
        setVisibility(0);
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
        this.mHeaderViewTitle.setContentDescription(new k70.d(getContext()).e(str).o());
    }

    public void setTitleContentDescription(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mHeaderViewTitle.setContentDescription(new k70.d(getContext()).e(str).j(j70.l.accessibility_heading_suffix).o());
    }

    public void setTitleContentDescriptionAndAnnounce(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mHeaderViewTitle.post(new Runnable() { // from class: com.disney.wdpro.support.widget.n
            @Override // java.lang.Runnable
            public final void run() {
                this.a.o(str);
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

    public SnowballHeader(final Context context, final AttributeSet attributeSet, final int i) {
        super(context, attributeSet, i);
        View viewInflate = LayoutInflater.from(context).inflate(getResourceLayoutId(), (ViewGroup) this, true);
        this.mToolbar = viewInflate.findViewById(j70.g.snowball_toolbar);
        TextSwitcher textSwitcher = (TextSwitcher) viewInflate.findViewById(j70.g.snowball_header_screen_name);
        this.mHeaderViewTitle = textSwitcher;
        textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.support.widget.m
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                return this.a.n(context, attributeSet, i);
            }
        });
        this.mHeaderViewTitle.setInAnimation(context, R.anim.fade_in);
        this.mHeaderViewTitle.setOutAnimation(context, R.anim.fade_out);
        this.mRightViewContainer = (RelativeLayout) viewInflate.findViewById(j70.g.snowball_header_right_container);
        this.mDivider = viewInflate.findViewById(j70.g.snowball_header_hr);
        View view = new View(context);
        this.viewOpacity = view;
        view.setClickable(false);
        view.setBackgroundColor(androidx.core.content.a.getColor(context, j70.c.white));
        b0.v(view);
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(0, PorterDuff.Mode.DST));
        }
        this.mToolbar.setNavigationIcon(drawable);
        setSnowballHeaderTitlePadding(drawable != null);
    }
}
