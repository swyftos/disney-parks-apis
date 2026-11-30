package com.disney.wdpro.support.activities;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.accessibility.AccessibilityListener;
import com.disney.wdpro.support.accessibility.ConfirmPanelAccessibilityActions;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelListener;
import com.disney.wdpro.support.drawable.FontDrawable;
import com.disney.wdpro.support.util.AnalyticsConstants;
import com.disney.wdpro.support.util.AnimUtils;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.SnowballHeaderActionsListener;
import com.google.android.material.appbar.AppBarLayout;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StackActivity.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Deprecated(message = "this class is no longer maintained. Please use {@link FoundationStackActivity} instead")
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\b'\u0018\u0000 \u008f\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0002\u008f\u0001B\u0005¢\u0006\u0002\u0010\nJ\u001c\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u001a2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0012\u0010>\u001a\u00020:2\b\u0010?\u001a\u0004\u0018\u00010@H\u0017J\u0012\u0010A\u001a\u00020:2\b\u0010B\u001a\u0004\u0018\u00010\fH\u0016J&\u0010C\u001a\u00020:2\b\b\u0001\u0010D\u001a\u00020\u00172\b\b\u0001\u0010E\u001a\u00020\u00172\b\b\u0001\u0010F\u001a\u00020\u0017H\u0017J\u0006\u0010G\u001a\u00020:J\b\u0010H\u001a\u00020:H\u0016J\u0010\u0010I\u001a\u00020:2\u0006\u0010J\u001a\u00020KH\u0017J\u0010\u0010L\u001a\u00020:2\u0006\u0010J\u001a\u00020KH\u0005J\u0010\u0010M\u001a\u00020:2\u0006\u0010\u0010\u001a\u00020\u000eH\u0017J\b\u0010N\u001a\u00020:H\u0002J\b\u0010O\u001a\u00020:H\u0002J\b\u0010P\u001a\u00020:H\u0016J\b\u0010Q\u001a\u00020:H\u0017J\b\u0010R\u001a\u00020:H\u0005J\b\u0010S\u001a\u00020:H\u0016J\u0012\u0010T\u001a\u00020:2\b\u0010U\u001a\u0004\u0018\u00010\u001aH\u0017J\b\u0010V\u001a\u00020\u0017H\u0015J\n\u0010W\u001a\u0004\u0018\u00010XH\u0016J\n\u0010Y\u001a\u0004\u0018\u00010XH\u0016J\u0006\u0010Z\u001a\u00020:J\b\u0010[\u001a\u00020:H\u0016J\b\u0010\\\u001a\u00020:H\u0017J\b\u0010]\u001a\u00020:H\u0016J\b\u0010^\u001a\u00020:H\u0017J\u0006\u0010_\u001a\u00020:J\b\u0010`\u001a\u00020\u000eH\u0005J\b\u0010a\u001a\u00020:H\u0016J\b\u0010b\u001a\u00020:H\u0016J\u0012\u0010c\u001a\u00020:2\b\u0010d\u001a\u0004\u0018\u00010eH\u0014J\b\u0010f\u001a\u00020:H\u0014J\u001a\u0010g\u001a\u00020:2\b\u0010h\u001a\u0004\u0018\u00010\u001a2\u0006\u0010i\u001a\u00020KH\u0017J&\u0010j\u001a\u00020:2\b\u0010h\u001a\u0004\u0018\u00010\u001a2\b\u0010k\u001a\u0004\u0018\u00010l2\b\u0010m\u001a\u0004\u0018\u00010lH\u0017J\u0010\u0010n\u001a\u00020:2\u0006\u0010o\u001a\u00020eH\u0014J\b\u0010p\u001a\u00020\u000eH\u0014J\u0010\u0010q\u001a\u00020:2\u0006\u0010q\u001a\u00020\u000eH\u0017J\u0010\u0010r\u001a\u00020:2\b\u0010s\u001a\u0004\u0018\u00010tJ\u0012\u0010u\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u001aH\u0016J\u001c\u0010u\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u001a2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0012\u0010u\u001a\u00020:2\b\b\u0001\u0010v\u001a\u00020\u0017H\u0016J\u0010\u0010w\u001a\u00020:2\u0006\u0010J\u001a\u00020KH\u0017J\u0010\u0010x\u001a\u00020:2\b\u0010y\u001a\u0004\u0018\u00010zJ\u0010\u0010{\u001a\u00020:2\b\b\u0001\u0010|\u001a\u00020\u0017J\u0012\u0010}\u001a\u00020:2\b\u0010D\u001a\u0004\u0018\u00010tH\u0017J\u0012\u0010~\u001a\u00020:2\b\u0010D\u001a\u0004\u0018\u00010@H\u0017J\u0012\u0010\u007f\u001a\u00020:2\b\u0010s\u001a\u0004\u0018\u00010@H\u0016J\t\u0010\u0080\u0001\u001a\u00020:H\u0002J\u0013\u0010\u0081\u0001\u001a\u00020:2\b\u0010D\u001a\u0004\u0018\u00010tH\u0016J\u0012\u0010\u0081\u0001\u001a\u00020:2\u0007\u0010\u0082\u0001\u001a\u00020\u0017H\u0016J\u001b\u0010\u0083\u0001\u001a\u00020:2\b\u0010D\u001a\u0004\u0018\u00010t2\b\u0010s\u001a\u0004\u0018\u00010tJ\t\u0010\u0084\u0001\u001a\u00020:H\u0004J\u0007\u0010\u0085\u0001\u001a\u00020:J\t\u0010\u0086\u0001\u001a\u00020:H\u0016J\t\u0010\u0087\u0001\u001a\u00020:H\u0017J\u0014\u0010\u0088\u0001\u001a\u00020:2\t\b\u0002\u0010\u0089\u0001\u001a\u00020\u000eH\u0007J\t\u0010\u008a\u0001\u001a\u00020:H\u0017J\u0016\u0010\u008b\u0001\u001a\u00020:2\u000b\u0010\u008c\u0001\u001a\u0006\u0012\u0002\b\u00030\"H\u0015J\t\u0010\u008d\u0001\u001a\u00020:H\u0014J\t\u0010\u008e\u0001\u001a\u00020:H\u0004R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0010\u001a\u00020\u000e8\u0004@\u0004X\u0085\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0002\b\u0003\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u00020\u000eX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0013\"\u0004\b2\u0010\u0015R\u001e\u00103\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u0006\u0090\u0001"}, d2 = {"Lcom/disney/wdpro/support/activities/StackActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "Lcom/disney/wdpro/support/activities/StackActivityType;", "Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelConfiguration;", "Lcom/disney/wdpro/support/accessibility/ConfirmPanelAccessibilityActions;", "Lcom/sothree/slidinguppanel/SlidingUpPanelLayout$PanelSlideListener;", "Lcom/disney/wdpro/support/activities/TouchSlidingPanelConfig;", "Lcom/disney/wdpro/support/accessibility/AccessibilityListener;", "Lcom/disney/wdpro/support/widget/SnowballHeaderActionsListener;", "Landroidx/fragment/app/FragmentManager$OnBackStackChangedListener;", "()V", "actionListener", "Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelListener;", "confirmEnabled", "", "disableAutoStackNavigation", "disableSlidingPanel", "getDisableSlidingPanel$annotations", "getDisableSlidingPanel", "()Z", "setDisableSlidingPanel", "(Z)V", "finishEnterAnimation", "", "finishExitAnimation", "fragmentContainer", "Landroid/view/View;", "getFragmentContainer", "()Landroid/view/View;", "setFragmentContainer", "(Landroid/view/View;)V", "headerAnimation", "Landroid/animation/AnimatorSet;", "parentClass", "Ljava/lang/Class;", "previousHeaderHeight", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "snowballHeaderContainer", "Landroid/view/ViewGroup;", "getSnowballHeaderContainer", "()Landroid/view/ViewGroup;", "setSnowballHeaderContainer", "(Landroid/view/ViewGroup;)V", "thirdLevelNavigationEnabled", "getThirdLevelNavigationEnabled", "setThirdLevelNavigationEnabled", "time", "Lcom/disney/wdpro/commons/Time;", "getTime", "()Lcom/disney/wdpro/commons/Time;", "setTime", "(Lcom/disney/wdpro/commons/Time;)V", "addContentView", "", "view", "params", "Landroid/view/ViewGroup$LayoutParams;", "announceScreenName", "msg", "", "attachActionListener", "panelActions", "changeConfirmPanelTexts", "title", "yesCancelButtonText", "noButtonText", "disableAutoDismissNavigation", "disableConfirmPanel", "disableHeaderAndSwipe", "opacity", "", "disableSwipe", "disableTouchSlidingUpPanel", "dismissActivity", "dismissWithParentActivity", "enableConfirmPanel", "enableHeaderAndSwipe", "enableSwipe", "finish", "focusView", "host", "getLayoutResourceId", "getParentActivityIntent", "Landroid/content/Intent;", "getSupportParentActivityIntent", "hideDismissNavigation", "hideHeader", "hideHeaderDivider", "hideHeaderNoAnimation", "hideHeaderTitle", "hideToolbarBackground", "isSlidingUpPanelExpanded", "onBackPressed", "onBackStackChanged", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDismiss", "onPanelSlide", "panel", "slideOffset", "onPanelStateChanged", "previousState", "Lcom/sothree/slidinguppanel/SlidingUpPanelLayout$PanelState;", "newState", "onSaveInstanceState", "outState", "overlapToolbar", "preventBackPress", "setContentDescription", "contentDescription", "", "setContentView", "layoutResID", "setHeaderOpacity", "setNavigationDrawable", "d", "Landroid/graphics/drawable/Drawable;", "setNavigationIcon", "icon", "setScreenTitle", "setScreenTitleContentDescription", "setScreenTitleContentDescriptionWithoutHeading", "setThirdLevelEntryExitAnimations", "setTitle", "titleId", "setTitleAndContentDescription", "showConfirmPanel", "showDismissNavigation", "showHeader", "showHeaderDivider", "showHeaderNoAnimation", "focusTitleForAccessibility", "showHeaderTitle", "supportThirdLevelNavigation", "parentActivityClass", "trackDismiss", "useThirdLevelAnimationsOnExit", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class StackActivity extends BaseActivity implements StackActivityType, ConfirmPanelConfiguration, ConfirmPanelAccessibilityActions, SlidingUpPanelLayout.PanelSlideListener, TouchSlidingPanelConfig, AccessibilityListener, SnowballHeaderActionsListener, FragmentManager.OnBackStackChangedListener {
    private static final String STATE_CONFIRM_ENABLED = "confirm_enabled";
    private static final String STATE_PARENT_CLASS = "parent_class";
    private static final String STATE_PREVIOUS_HEADER_HEIGHT = "previous_header_height";
    private ConfirmPanelListener actionListener;
    private boolean confirmEnabled;
    private boolean disableAutoStackNavigation;
    private boolean disableSlidingPanel;
    private View fragmentContainer;
    private AnimatorSet headerAnimation;
    private Class<?> parentClass;
    private int previousHeaderHeight;
    private SnowballHeader snowballHeader;
    private ViewGroup snowballHeaderContainer;
    private boolean thirdLevelNavigationEnabled;

    @Inject
    public Time time;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private int finishExitAnimation = R.anim.pull_down_to_bottom;
    private int finishEnterAnimation = R.anim.do_nothing;

    @Deprecated(message = "We don't have a sliding panel")
    protected static /* synthetic */ void getDisableSlidingPanel$annotations() {
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.disney.wdpro.support.accessibility.AccessibilityListener
    @Deprecated(message = "Because we use setTitle(), this should be handled by default, but in case it isn't I've left it here")
    public void announceScreenName(String msg) {
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    @Deprecated(message = "I was told we don't really support this now and all text will be the same")
    public void changeConfirmPanelTexts(int title, int yesCancelButtonText, int noButtonText) {
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    @Deprecated(message = "This is no longer used")
    public void disableHeaderAndSwipe(float opacity) {
    }

    @Deprecated(message = "There is no longer swiping")
    protected final void disableSwipe(float opacity) {
    }

    @Override // com.disney.wdpro.support.activities.TouchSlidingPanelConfig
    @Deprecated(message = "This is no longer used")
    public void disableTouchSlidingUpPanel(boolean disableSlidingPanel) {
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    @Deprecated(message = "This is no longer used")
    public void enableHeaderAndSwipe() {
    }

    @Deprecated(message = "There is no longer swiping")
    protected final void enableSwipe() {
    }

    @Override // com.disney.wdpro.support.accessibility.ConfirmPanelAccessibilityActions
    @Deprecated(message = "This is no longer used")
    public void focusView(View host) {
    }

    @Deprecated(message = "This is no longer necessary, use setContentView() instead")
    protected int getLayoutResourceId() {
        return 0;
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    @Deprecated(message = "This is no longer used")
    public void hideHeaderDivider() {
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    @Deprecated(message = "This is no longer used")
    public void hideHeaderTitle() {
    }

    @Deprecated(message = "This is no longer needed, defaulting to true")
    protected final boolean isSlidingUpPanelExpanded() {
        return true;
    }

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
    @Deprecated(message = "This is no longer used")
    public void onPanelSlide(View panel, float slideOffset) {
    }

    @Override // com.sothree.slidinguppanel.SlidingUpPanelLayout.PanelSlideListener
    @Deprecated(message = "This is no longer used")
    public void onPanelStateChanged(View panel, SlidingUpPanelLayout.PanelState previousState, SlidingUpPanelLayout.PanelState newState) {
    }

    protected boolean overlapToolbar() {
        return false;
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    @Deprecated(message = "This was used to disable back press while confirm was on, which cannot happen since it is now a dialog")
    public void preventBackPress(boolean preventBackPress) {
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    @Deprecated(message = "This is no longer used")
    public void setHeaderOpacity(float opacity) {
    }

    @Override // com.disney.wdpro.support.accessibility.AccessibilityListener
    public void setScreenTitleContentDescriptionWithoutHeading(String contentDescription) {
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    @Deprecated(message = "This is no longer used")
    public void showHeaderDivider() {
    }

    public final void showHeaderNoAnimation() {
        showHeaderNoAnimation$default(this, false, 1, null);
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    @Deprecated(message = "This is no longer used")
    public void showHeaderTitle() {
    }

    public final Time getTime() {
        Time time = this.time;
        if (time != null) {
            return time;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final void setTime(Time time) {
        Intrinsics.checkNotNullParameter(time, "<set-?>");
        this.time = time;
    }

    protected final SnowballHeader getSnowballHeader() {
        return this.snowballHeader;
    }

    protected final void setSnowballHeader(SnowballHeader snowballHeader) {
        this.snowballHeader = snowballHeader;
    }

    protected final ViewGroup getSnowballHeaderContainer() {
        return this.snowballHeaderContainer;
    }

    protected final void setSnowballHeaderContainer(ViewGroup viewGroup) {
        this.snowballHeaderContainer = viewGroup;
    }

    protected final View getFragmentContainer() {
        return this.fragmentContainer;
    }

    protected final void setFragmentContainer(View view) {
        this.fragmentContainer = view;
    }

    protected final boolean getThirdLevelNavigationEnabled() {
        return this.thirdLevelNavigationEnabled;
    }

    protected final void setThirdLevelNavigationEnabled(boolean z) {
        this.thirdLevelNavigationEnabled = z;
    }

    protected final boolean getDisableSlidingPanel() {
        return this.disableSlidingPanel;
    }

    protected final void setDisableSlidingPanel(boolean z) {
        this.disableSlidingPanel = z;
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int layoutResourceId = getLayoutResourceId();
        if (layoutResourceId == 0) {
            layoutResourceId = R.layout.activity_stack;
        }
        super.setContentView(layoutResourceId);
        this.fragmentContainer = (FrameLayout) _$_findCachedViewById(R.id.fragment_container);
        this.snowballHeader = (SnowballHeader) _$_findCachedViewById(R.id.toolbar);
        this.snowballHeaderContainer = (ViewGroup) _$_findCachedViewById(R.id.toolbar_container);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.snowball_header_hr);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        if (!overlapToolbar()) {
            CoordinatorLayout.LayoutParams layoutParams = ((FrameLayout) _$_findCachedViewById(R.id.container)).getLayoutParams();
            CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setBehavior(new AppBarLayout.ScrollingViewBehavior());
            }
        }
        showDismissNavigation();
        ((SnowballHeader) _$_findCachedViewById(R.id.toolbar)).getToolbar().setNavigationContentDescription(R.string.close_button);
        ((SnowballHeader) _$_findCachedViewById(R.id.toolbar)).getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.StackActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StackActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
        if (savedInstanceState != null) {
            this.parentClass = (Class) savedInstanceState.getSerializable(STATE_PARENT_CLASS);
            this.confirmEnabled = savedInstanceState.getBoolean(STATE_CONFIRM_ENABLED);
            this.previousHeaderHeight = savedInstanceState.getInt(STATE_PREVIOUS_HEADER_HEIGHT, 0);
            onBackStackChanged();
        }
        getSupportFragmentManager().addOnBackStackChangedListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(StackActivity stackActivity, View view) {
        Intrinsics.checkNotNullParameter(stackActivity, "this$0");
        stackActivity.onBackPressed();
    }

    public void onBackStackChanged() {
        if (this.disableAutoStackNavigation) {
            return;
        }
        if (getSupportFragmentManager().getBackStackEntryCount() == 0) {
            showDismissNavigation();
        } else {
            hideDismissNavigation();
        }
        KeyboardUtil.setSoftInputStateHidden(getWindow());
    }

    public void setContentView(int layoutResID) {
        ((FrameLayout) _$_findCachedViewById(R.id.container)).removeAllViews();
        getLayoutInflater().inflate(layoutResID, (ViewGroup) _$_findCachedViewById(R.id.container), true);
    }

    public void setContentView(View view) {
        ((FrameLayout) _$_findCachedViewById(R.id.container)).removeAllViews();
        ((FrameLayout) _$_findCachedViewById(R.id.container)).addView(view);
    }

    public void setContentView(View view, ViewGroup.LayoutParams params) {
        ((FrameLayout) _$_findCachedViewById(R.id.container)).removeAllViews();
        ((FrameLayout) _$_findCachedViewById(R.id.container)).addView(view, params);
    }

    public void addContentView(View view, ViewGroup.LayoutParams params) {
        if (((FrameLayout) _$_findCachedViewById(R.id.container)).getChildCount() == 1) {
            setContentView(view, params);
        } else {
            super.addContentView(view, params);
        }
    }

    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putSerializable(STATE_PARENT_CLASS, this.parentClass);
        outState.putBoolean(STATE_CONFIRM_ENABLED, this.confirmEnabled);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Intent getParentActivityIntent() {
        if (this.parentClass != null) {
            return new Intent((Context) this, this.parentClass).addFlags(603979776);
        }
        return super.getParentActivityIntent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Intent getSupportParentActivityIntent() {
        if (this.parentClass != null) {
            return new Intent((Context) this, this.parentClass).addFlags(603979776);
        }
        return super.getSupportParentActivityIntent();
    }

    @Deprecated(message = "You can safely use Android's parent definitions for up navigation instead")
    protected void supportThirdLevelNavigation(Class<?> parentActivityClass) {
        Intrinsics.checkNotNullParameter(parentActivityClass, "parentActivityClass");
        this.parentClass = parentActivityClass;
        this.thirdLevelNavigationEnabled = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDismiss() {
        trackDismiss();
        KeyboardUtil.hideKeyboard((Activity) this);
        if (getParentActivityIntent() != null) {
            dismissWithParentActivity();
        } else {
            supportFinishAfterTransition();
        }
    }

    protected void trackDismiss() {
        ((BaseActivity) this).analyticsHelper.trackAction(AnalyticsConstants.DISMISS, new Map.Entry[0]);
    }

    protected final void useThirdLevelAnimationsOnExit() {
        setThirdLevelEntryExitAnimations();
    }

    public void finish() {
        super.finish();
        if (getParentActivityIntent() != null) {
            overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
        } else {
            overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
        }
    }

    private final void setThirdLevelEntryExitAnimations() {
        this.finishExitAnimation = R.anim.slide_out_to_right;
        this.finishEnterAnimation = R.anim.slide_in_from_left;
    }

    private final void dismissWithParentActivity() {
        Intent parentActivityIntent = getParentActivityIntent();
        Intrinsics.checkNotNull(parentActivityIntent);
        parentActivityIntent.setFlags(603979776);
        startActivity(parentActivityIntent);
        finish();
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void attachActionListener(ConfirmPanelListener panelActions) {
        this.actionListener = panelActions;
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void enableConfirmPanel() {
        this.confirmEnabled = true;
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void disableConfirmPanel() {
        this.confirmEnabled = false;
    }

    public final void disableAutoDismissNavigation() {
        this.disableAutoStackNavigation = true;
    }

    @Override // com.disney.wdpro.support.accessibility.AccessibilityListener
    @Deprecated(message = "Replace with setContentDescription", replaceWith = @ReplaceWith(expression = "setContentDescription(title)", imports = {}))
    public void setScreenTitleContentDescription(String title) {
        setContentDescription(title);
    }

    public void setTitle(int titleId) {
        setTitle(getString(titleId));
    }

    public void setTitle(CharSequence title) {
        ((SnowballHeader) _$_findCachedViewById(R.id.toolbar)).setHeaderTitle(title);
        if (((SnowballHeader) _$_findCachedViewById(R.id.toolbar)).getContentDescription() == null) {
            super.setTitle(title);
        }
    }

    public final void setTitleAndContentDescription(CharSequence title, CharSequence contentDescription) {
        ((SnowballHeader) _$_findCachedViewById(R.id.toolbar)).setHeaderTitle(title);
        ((SnowballHeader) _$_findCachedViewById(R.id.toolbar)).setContentDescription(contentDescription);
        if (contentDescription != null) {
            title = contentDescription;
        }
        super.setTitle(title);
    }

    public final void setContentDescription(CharSequence contentDescription) {
        ((SnowballHeader) _$_findCachedViewById(R.id.toolbar)).setContentDescription(contentDescription);
        super.setTitle(contentDescription);
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    @Deprecated(message = "Use Activity.setTitle()", replaceWith = @ReplaceWith(expression = "setTitle(x)", imports = {}))
    public void setScreenTitle(CharSequence title) {
        setTitle(title);
    }

    public final void setNavigationIcon(int icon) {
        ((SnowballHeader) _$_findCachedViewById(R.id.toolbar)).setNavigationIcon(icon);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showDismissNavigation() {
        setNavigationDrawable(new FontDrawable((Context) this, R.font.peptasia, R.string.icon_close, 17.0f, (Integer) null, 16, (DefaultConstructorMarker) null));
    }

    public final void hideDismissNavigation() {
        setNavigationDrawable(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hideToolbarBackground() {
        Toolbar toolbar;
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null && (toolbar = snowballHeader.getToolbar()) != null) {
            toolbar.setBackgroundColor(ContextCompat.getColor((Context) this, R.color.transparent));
        }
        ViewGroup viewGroup = this.snowballHeaderContainer;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setStateListAnimator(null);
    }

    public final void setNavigationDrawable(Drawable d) {
        ((SnowballHeader) _$_findCachedViewById(R.id.toolbar)).setNavigationIcon(d);
    }

    public void onBackPressed() {
        if (this.confirmEnabled) {
            showConfirmPanel();
        } else {
            if (getSupportFragmentManager().popBackStackImmediate()) {
                return;
            }
            dismissActivity();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void showConfirmPanel() {
        ConfirmPanelListener confirmPanelListener = this.actionListener;
        if (confirmPanelListener != null) {
            confirmPanelListener.onPanelOpened();
        }
        new AlertDialog.Builder((Context) this).setMessage(R.string.are_you_sure).setNegativeButton(R.string.dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.activities.StackActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                StackActivity.showConfirmPanel$lambda$2(this.f$0, dialogInterface, i);
            }
        }).setPositiveButton(R.string.dialog_leave, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.activities.StackActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                StackActivity.showConfirmPanel$lambda$3(this.f$0, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showConfirmPanel$lambda$2(StackActivity stackActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(stackActivity, "this$0");
        ConfirmPanelListener confirmPanelListener = stackActivity.actionListener;
        if (confirmPanelListener != null) {
            confirmPanelListener.onNoReturn();
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showConfirmPanel$lambda$3(StackActivity stackActivity, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(stackActivity, "this$0");
        ConfirmPanelListener confirmPanelListener = stackActivity.actionListener;
        if (confirmPanelListener != null) {
            confirmPanelListener.onYesCancel();
        }
        ConfirmPanelListener confirmPanelListener2 = stackActivity.actionListener;
        if (confirmPanelListener2 != null) {
            confirmPanelListener2.onPanelClosed();
        }
        stackActivity.dismissActivity();
    }

    private final void dismissActivity() {
        if (getParentActivityIntent() != null || this.thirdLevelNavigationEnabled) {
            useThirdLevelAnimationsOnExit();
            disableConfirmPanel();
        }
        onDismiss();
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void hideHeader() {
        AnimatorSet animatorSet = this.headerAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ViewGroup viewGroup = this.snowballHeaderContainer;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            return;
        }
        AnimatorSet animatorSetAnimateHideUpAnimationWithOthers = AnimUtils.animateHideUpAnimationWithOthers(this.snowballHeaderContainer, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.activities.StackActivity$hideHeader$animation$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.this$0.hideHeaderNoAnimation();
            }
        }, this.fragmentContainer);
        animatorSetAnimateHideUpAnimationWithOthers.start();
        this.headerAnimation = animatorSetAnimateHideUpAnimationWithOthers;
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void hideHeaderNoAnimation() {
        AnimatorSet animatorSet = this.headerAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.headerAnimation = null;
        ViewGroup viewGroup = this.snowballHeaderContainer;
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams);
        this.previousHeaderHeight = layoutParams.height;
        layoutParams.height = 0;
        ViewGroup viewGroup2 = this.snowballHeaderContainer;
        if (viewGroup2 != null) {
            viewGroup2.setLayoutParams(layoutParams);
        }
        ViewGroup viewGroup3 = this.snowballHeaderContainer;
        if (viewGroup3 == null) {
            return;
        }
        viewGroup3.setVisibility(4);
    }

    public static /* synthetic */ void showHeaderNoAnimation$default(StackActivity stackActivity, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showHeaderNoAnimation");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        stackActivity.showHeaderNoAnimation(z);
    }

    public final void showHeaderNoAnimation(boolean focusTitleForAccessibility) {
        SnowballHeader snowballHeader;
        AnimatorSet animatorSet = this.headerAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.headerAnimation = null;
        ViewGroup viewGroup = this.snowballHeaderContainer;
        ViewGroup.LayoutParams layoutParams = viewGroup != null ? viewGroup.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams);
        layoutParams.height = this.previousHeaderHeight;
        this.previousHeaderHeight = 0;
        ViewGroup viewGroup2 = this.snowballHeaderContainer;
        if (viewGroup2 != null) {
            viewGroup2.setLayoutParams(layoutParams);
        }
        ViewGroup viewGroup3 = this.snowballHeaderContainer;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        if (!focusTitleForAccessibility || (snowballHeader = this.snowballHeader) == null) {
            return;
        }
        snowballHeader.focusTitleInAccessibilityMode();
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    public void showHeader() {
        AnimatorSet animatorSet = this.headerAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ViewGroup viewGroup = this.snowballHeaderContainer;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            AnimatorSet animatorSetAnimateRevealDownAnimationWithOthers = AnimUtils.animateRevealDownAnimationWithOthers(this.snowballHeaderContainer, new AnimatorListenerAdapter() { // from class: com.disney.wdpro.support.activities.StackActivity$showHeader$animation$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    StackActivity.showHeaderNoAnimation$default(this.this$0, false, 1, null);
                }
            }, this.fragmentContainer);
            animatorSetAnimateRevealDownAnimationWithOthers.start();
            this.headerAnimation = animatorSetAnimateRevealDownAnimationWithOthers;
        }
    }
}
