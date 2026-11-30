package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.custom_views;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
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
import androidx.appcompat.app.d;
import androidx.appcompat.widget.Toolbar;
import com.airbnb.lottie.LottieAnimationView;
import v80.b0;
import zm.b;
import zm.c;
import zm.e;
import zm.f;
import zm.g;
import zm.h;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class SnowballHeader extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    private View mDivider;
    private LottieAnimationView mHeaderViewLogo;
    private TextSwitcher mHeaderViewTitle;
    private RelativeLayout mRightViewContainer;
    private Toolbar mToolbar;
    private View viewOpacity;

    class a implements Runnable {
        final /* synthetic */ String val$description;

        a(String str) {
            this.val$description = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            SnowballHeader.this.setTitleContentDescription(this.val$description);
            SnowballHeader.this.mHeaderViewTitle.announceForAccessibility(this.val$description);
        }
    }

    public SnowballHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ View d(Context context, AttributeSet attributeSet, int i) {
        TextView textView = new TextView(context);
        textView.setTextAppearance(context, c(context, attributeSet, i));
        textView.setGravity(17);
        textView.setFocusableInTouchMode(false);
        textView.setFocusable(false);
        textView.setImportantForAccessibility(2);
        return textView;
    }

    private void setDisplayNavigationDrawerIcon(d dVar) {
        androidx.appcompat.app.a supportActionBar = dVar.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.u(true);
            supportActionBar.s(true);
        }
    }

    private void setSnowballHeaderTitlePadding(boolean z) {
        int dimension = z ? (int) getContext().getResources().getDimension(c.snowball_title_padding_right) : 0;
        getHeaderViewLogo().setPadding(0, 0, dimension, 0);
        getHeaderViewTitle().setPadding(0, 0, dimension, 0);
    }

    protected int c(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, h.SnowballHeader, i, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(h.SnowballHeader_titleTextAppearance, g.TWDCFont_Roman_H2_D_Bold_ExtraBold);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public View getDividerView() {
        return this.mDivider;
    }

    public LottieAnimationView getHeaderViewLogo() {
        return this.mHeaderViewLogo;
    }

    public TextSwitcher getHeaderViewTitle() {
        return this.mHeaderViewTitle;
    }

    protected int getResourceLayoutId() {
        return e.universal_checkout_snowball_header_view;
    }

    public RelativeLayout getRightViewContainer() {
        return this.mRightViewContainer;
    }

    public Toolbar getToolbar() {
        return this.mToolbar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.mRightViewContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int width = this.mRightViewContainer.getWidth() + ((int) getContext().getResources().getDimension(c.snowball_horizontal_margin));
        if (this.mToolbar.getNavigationIcon() == null) {
            getHeaderViewLogo().setPadding(width, 0, width, 0);
            getHeaderViewTitle().setPadding(width, 0, width, 0);
            return;
        }
        int dimension = (int) getContext().getResources().getDimension(c.snowball_title_padding_right);
        if (dimension < width) {
            int i = width - dimension;
            getHeaderViewLogo().setPadding(i, 0, width, 0);
            getHeaderViewTitle().setPadding(i, 0, width, 0);
        }
    }

    public void setHeaderLogoAnim(int i) {
        this.mHeaderViewLogo.setAnimation(i);
        onGlobalLayout();
    }

    public void setHeaderLogoImage(int i) {
        this.mHeaderViewLogo.setImageResource(i);
        onGlobalLayout();
    }

    public void setHeaderTitle(CharSequence charSequence) {
        this.mHeaderViewTitle.setText(charSequence);
        setTitleContentDescription(String.valueOf(charSequence));
        onGlobalLayout();
    }

    public void setHeaderViewLogo(LottieAnimationView lottieAnimationView) {
        this.mHeaderViewLogo = lottieAnimationView;
    }

    public void setHeaderViewTitle(TextSwitcher textSwitcher) {
        this.mHeaderViewTitle = textSwitcher;
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(androidx.core.content.a.getDrawable(getContext(), i));
    }

    public void setNavigationIconColor(int i) {
        if (this.mToolbar.getNavigationIcon() != null) {
            this.mToolbar.getNavigationIcon().setColorFilter(i, PorterDuff.Mode.SRC_IN);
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
        this.mHeaderViewTitle.setContentDescription(new k70.d(getContext()).e(str).j(f.accessibility_heading_suffix).o());
    }

    public void setTitleContentDescriptionAndAnnounce(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mHeaderViewTitle.post(new a(str));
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

    public void setUpNavigationDrawer(d dVar) {
        setUpSnowBallHeaderAsActionBar(dVar);
        setSnowballHeaderTitlePadding(true);
        setDisplayNavigationDrawerIcon(dVar);
    }

    public void setUpSnowBallHeaderAsActionBar(d dVar) {
        if (dVar != null) {
            dVar.setSupportActionBar(getToolbar());
        }
    }

    public SnowballHeader(final Context context, final AttributeSet attributeSet, final int i) {
        super(context, attributeSet, i);
        View viewInflate = LayoutInflater.from(context).inflate(getResourceLayoutId(), (ViewGroup) this, true);
        this.mToolbar = viewInflate.findViewById(zm.d.uc_snowball_toolbar);
        this.mHeaderViewLogo = viewInflate.findViewById(zm.d.uc_snowball_header_screen_logo);
        TextSwitcher textSwitcher = (TextSwitcher) viewInflate.findViewById(zm.d.uc_snowball_header_screen_name);
        this.mHeaderViewTitle = textSwitcher;
        textSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.custom_views.a
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                return this.a.d(context, attributeSet, i);
            }
        });
        this.mHeaderViewTitle.setInAnimation(context, R.anim.fade_in);
        this.mHeaderViewTitle.setOutAnimation(context, R.anim.fade_out);
        this.mRightViewContainer = (RelativeLayout) viewInflate.findViewById(zm.d.uc_snowball_header_right_container);
        this.mDivider = viewInflate.findViewById(zm.d.uc_snowball_header_hr);
        View view = new View(context);
        this.viewOpacity = view;
        view.setClickable(false);
        this.viewOpacity.setBackgroundColor(androidx.core.content.a.getColor(context, b.white));
        b0.v(this.viewOpacity);
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            drawable.setColorFilter(0, PorterDuff.Mode.DST);
        }
        this.mToolbar.setNavigationIcon(drawable);
        setSnowballHeaderTitlePadding(drawable != null);
    }
}
