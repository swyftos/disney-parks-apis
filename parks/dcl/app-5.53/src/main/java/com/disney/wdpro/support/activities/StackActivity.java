package com.disney.wdpro.support.activities;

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
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentManager;
import com.braze.Constants;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.utils.GlueTextUtilKt;
import com.disney.wdpro.support.R$anim;
import com.disney.wdpro.support.R$font;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.R$string;
import com.disney.wdpro.support.accessibility.AccessibilityListener;
import com.disney.wdpro.support.accessibility.ConfirmPanelAccessibilityActions;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelListener;
import com.disney.wdpro.support.drawable.FontDrawable;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.SnowballHeaderActionsListener;
import com.google.android.material.appbar.AppBarLayout;
import com.sothree.slidinguppanel.SlidingUpPanelLayout;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StackActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Deprecated(message = "this class is no longer maintained. Please use {@link FoundationStackActivity} instead")
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000 \u008c\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0002\u008c\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0015¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ\u0019\u0010\u001c\u001a\u00020\f2\b\b\u0001\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001c\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001c\u0010 J#\u0010\u001c\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\u001c\u0010#J#\u0010$\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b$\u0010#J\u0017\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0016H\u0014¢\u0006\u0004\b&\u0010\u0019J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\fH\u0014¢\u0006\u0004\b+\u0010\u000bJ\u000f\u0010,\u001a\u00020\fH\u0014¢\u0006\u0004\b,\u0010\u000bJ\u000f\u0010-\u001a\u00020\fH\u0004¢\u0006\u0004\b-\u0010\u000bJ\u000f\u0010.\u001a\u00020\fH\u0016¢\u0006\u0004\b.\u0010\u000bJ\u0019\u00101\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0016¢\u0006\u0004\b3\u0010\u000bJ\u000f\u00104\u001a\u00020\fH\u0016¢\u0006\u0004\b4\u0010\u000bJ\u0019\u00106\u001a\u00020\f2\b\u00105\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\b6\u0010 J-\u0010;\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u00010\u001e2\b\u00109\u001a\u0004\u0018\u0001082\b\u0010:\u001a\u0004\u0018\u000108H\u0017¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\f2\u0006\u0010=\u001a\u00020\u0013H\u0017¢\u0006\u0004\b>\u0010?J!\u0010B\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u00010\u001e2\u0006\u0010A\u001a\u00020@H\u0017¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\f2\b\u0010E\u001a\u0004\u0018\u00010DH\u0017¢\u0006\u0004\bF\u0010GJ\u0019\u0010I\u001a\u00020\f2\b\u0010H\u001a\u0004\u0018\u00010DH\u0017¢\u0006\u0004\bI\u0010GJ\u0017\u0010K\u001a\u00020\f2\u0006\u0010J\u001a\u00020\u0010H\u0016¢\u0006\u0004\bK\u0010\u001dJ\u0019\u0010K\u001a\u00020\f2\b\u0010E\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bK\u0010MJ\u0017\u0010O\u001a\u00020\f2\b\u0010N\u001a\u0004\u0018\u00010L¢\u0006\u0004\bO\u0010MJ\u0019\u0010P\u001a\u00020\f2\b\u0010E\u001a\u0004\u0018\u00010LH\u0017¢\u0006\u0004\bP\u0010MJ\r\u0010Q\u001a\u00020\f¢\u0006\u0004\bQ\u0010\u000bJ\r\u0010R\u001a\u00020\f¢\u0006\u0004\bR\u0010\u000bJ\u0017\u0010U\u001a\u00020\f2\b\u0010T\u001a\u0004\u0018\u00010S¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\fH\u0016¢\u0006\u0004\bW\u0010\u000bJ\u000f\u0010X\u001a\u00020\fH\u0004¢\u0006\u0004\bX\u0010\u000bR\"\u0010Z\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001c\u0010a\u001a\b\u0012\u0002\b\u0003\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010e\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010dR\u0018\u0010f\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR$\u0010i\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR$\u0010p\u001a\u0004\u0018\u00010o8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR$\u0010v\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010 R\"\u0010{\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b{\u0010d\u001a\u0004\b|\u0010\u0015\"\u0004\b}\u0010?R\u0016\u0010~\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0080\u0001\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u007fR\u0018\u0010\u0081\u0001\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u007fR&\u0010\u0082\u0001\u001a\u00020h8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010j\u001a\u0005\b\u0083\u0001\u0010l\"\u0005\b\u0084\u0001\u0010nR*\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006\u008d\u0001"}, d2 = {"Lcom/disney/wdpro/support/activities/StackActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "", "Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelConfiguration;", "Lcom/disney/wdpro/support/accessibility/ConfirmPanelAccessibilityActions;", "Lcom/sothree/slidinguppanel/SlidingUpPanelLayout$PanelSlideListener;", "Lcom/disney/wdpro/support/activities/TouchSlidingPanelConfig;", "Lcom/disney/wdpro/support/accessibility/AccessibilityListener;", "Lcom/disney/wdpro/support/widget/SnowballHeaderActionsListener;", "Landroidx/fragment/app/FragmentManager$OnBackStackChangedListener;", "<init>", "()V", "", "setThirdLevelEntryExitAnimations", "dismissWithParentActivity", "dismissActivity", "", "getLayoutResourceId", "()I", "", "overlapToolbar", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackStackChanged", "layoutResID", "setContentView", "(I)V", "Landroid/view/View;", "view", "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "addContentView", "outState", "onSaveInstanceState", "Landroid/content/Intent;", "getParentActivityIntent", "()Landroid/content/Intent;", "getSupportParentActivityIntent", "onDismiss", "trackDismiss", "useThirdLevelAnimationsOnExit", "finish", "Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelListener;", "panelActions", "attachActionListener", "(Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelListener;)V", "enableConfirmPanel", "disableConfirmPanel", "host", "focusView", "panel", "Lcom/sothree/slidinguppanel/SlidingUpPanelLayout$PanelState;", "previousState", "newState", "onPanelStateChanged", "(Landroid/view/View;Lcom/sothree/slidinguppanel/SlidingUpPanelLayout$PanelState;Lcom/sothree/slidinguppanel/SlidingUpPanelLayout$PanelState;)V", "disableSlidingPanel", "disableTouchSlidingUpPanel", "(Z)V", "", "slideOffset", "onPanelSlide", "(Landroid/view/View;F)V", "", "title", "setScreenTitleContentDescription", "(Ljava/lang/String;)V", "msg", "announceScreenName", "titleId", "setTitle", "", "(Ljava/lang/CharSequence;)V", "contentDescription", "setContentDescription", "setScreenTitle", "showDismissNavigation", "hideDismissNavigation", "Landroid/graphics/drawable/Drawable;", Constants.BRAZE_PUSH_NOTIFICATION_SOUND_DEFAULT_VALUE, "setNavigationDrawable", "(Landroid/graphics/drawable/Drawable;)V", "onBackPressed", "showConfirmPanel", "Lcom/disney/wdpro/commons/Time;", "time", "Lcom/disney/wdpro/commons/Time;", "getTime", "()Lcom/disney/wdpro/commons/Time;", "setTime", "(Lcom/disney/wdpro/commons/Time;)V", "Ljava/lang/Class;", "parentClass", "Ljava/lang/Class;", "confirmEnabled", "Z", "disableAutoStackNavigation", "actionListener", "Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelListener;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "Landroid/view/ViewGroup;", "snowballHeaderContainer", "Landroid/view/ViewGroup;", "getSnowballHeaderContainer", "()Landroid/view/ViewGroup;", "setSnowballHeaderContainer", "(Landroid/view/ViewGroup;)V", "fragmentContainer", "Landroid/view/View;", "getFragmentContainer", "()Landroid/view/View;", "setFragmentContainer", "thirdLevelNavigationEnabled", "getThirdLevelNavigationEnabled", "setThirdLevelNavigationEnabled", "previousHeaderHeight", "I", "finishExitAnimation", "finishEnterAnimation", "toolbar", "getToolbar", "setToolbar", "Landroid/widget/FrameLayout;", "container", "Landroid/widget/FrameLayout;", "getContainer", "()Landroid/widget/FrameLayout;", "setContainer", "(Landroid/widget/FrameLayout;)V", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class StackActivity extends BaseActivity implements ConfirmPanelConfiguration, ConfirmPanelAccessibilityActions, SlidingUpPanelLayout.PanelSlideListener, TouchSlidingPanelConfig, AccessibilityListener, SnowballHeaderActionsListener, FragmentManager.OnBackStackChangedListener {
    private ConfirmPanelListener actionListener;
    private boolean confirmEnabled;
    public FrameLayout container;
    private boolean disableAutoStackNavigation;
    private View fragmentContainer;
    private Class<?> parentClass;
    private int previousHeaderHeight;
    private SnowballHeader snowballHeader;
    private ViewGroup snowballHeaderContainer;
    private boolean thirdLevelNavigationEnabled;

    @Inject
    public Time time;
    public SnowballHeader toolbar;
    private int finishExitAnimation = R$anim.pull_down_to_bottom;
    private int finishEnterAnimation = R$anim.do_nothing;

    @Override // com.disney.wdpro.support.accessibility.AccessibilityListener
    @Deprecated(message = "Because we use setTitle(), this should be handled by default, but in case it isn't I've left it here")
    public void announceScreenName(String msg) {
    }

    @Override // com.disney.wdpro.support.activities.TouchSlidingPanelConfig
    @Deprecated(message = "This is no longer used")
    public void disableTouchSlidingUpPanel(boolean disableSlidingPanel) {
    }

    @Override // com.disney.wdpro.support.accessibility.ConfirmPanelAccessibilityActions
    @Deprecated(message = "This is no longer used")
    public void focusView(View host) {
    }

    @Deprecated(message = "This is no longer necessary, use setContentView() instead")
    protected int getLayoutResourceId() {
        return 0;
    }

    @Deprecated(message = "This is no longer used")
    public void onPanelSlide(View panel, float slideOffset) {
    }

    @Deprecated(message = "This is no longer used")
    public void onPanelStateChanged(View panel, SlidingUpPanelLayout.PanelState previousState, SlidingUpPanelLayout.PanelState newState) {
    }

    protected boolean overlapToolbar() {
        return false;
    }

    public final void setFragmentContainer(View view) {
        this.fragmentContainer = view;
    }

    public final SnowballHeader getToolbar() {
        SnowballHeader snowballHeader = this.toolbar;
        if (snowballHeader != null) {
            return snowballHeader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("toolbar");
        return null;
    }

    public final void setToolbar(SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<set-?>");
        this.toolbar = snowballHeader;
    }

    public final FrameLayout getContainer() {
        FrameLayout frameLayout = this.container;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("container");
        return null;
    }

    public final void setContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.container = frameLayout;
    }

    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int layoutResourceId = getLayoutResourceId();
        if (layoutResourceId == 0) {
            layoutResourceId = R$layout.activity_stack;
        }
        super.setContentView(layoutResourceId);
        this.fragmentContainer = findViewById(R$id.fragment_container);
        View viewFindViewById = findViewById(R$id.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.toolbar)");
        setToolbar((SnowballHeader) viewFindViewById);
        View viewFindViewById2 = findViewById(R$id.container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.container)");
        setContainer((FrameLayout) viewFindViewById2);
        this.snowballHeader = getToolbar();
        this.snowballHeaderContainer = (ViewGroup) findViewById(R$id.toolbar_container);
        SnowballHeader snowballHeader = this.snowballHeader;
        View dividerView = snowballHeader != null ? snowballHeader.getDividerView() : null;
        if (dividerView != null) {
            dividerView.setVisibility(8);
        }
        if (!overlapToolbar()) {
            ViewGroup.LayoutParams layoutParams = getContainer().getLayoutParams();
            CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setBehavior(new AppBarLayout.ScrollingViewBehavior());
            }
        }
        showDismissNavigation();
        getToolbar().getToolbar().setNavigationContentDescription(R$string.close_button);
        getToolbar().getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.StackActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StackActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
        if (savedInstanceState != null) {
            this.parentClass = (Class) savedInstanceState.getSerializable("parent_class");
            this.confirmEnabled = savedInstanceState.getBoolean("confirm_enabled");
            this.previousHeaderHeight = savedInstanceState.getInt("previous_header_height", 0);
            onBackStackChanged();
        }
        getSupportFragmentManager().addOnBackStackChangedListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(StackActivity stackActivity, View view) {
        Intrinsics.checkNotNullParameter(stackActivity, "this$0");
        stackActivity.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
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

    /* JADX WARN: Multi-variable type inference failed */
    public void setContentView(int layoutResID) {
        getContainer().removeAllViews();
        getLayoutInflater().inflate(layoutResID, (ViewGroup) getContainer(), true);
    }

    public void setContentView(View view) {
        getContainer().removeAllViews();
        getContainer().addView(view);
    }

    public void setContentView(View view, ViewGroup.LayoutParams params) {
        getContainer().removeAllViews();
        getContainer().addView(view, params);
    }

    public void addContentView(View view, ViewGroup.LayoutParams params) {
        if (getContainer().getChildCount() == 1) {
            setContentView(view, params);
        } else {
            super.addContentView(view, params);
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putSerializable("parent_class", this.parentClass);
        outState.putBoolean("confirm_enabled", this.confirmEnabled);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Intent getParentActivityIntent() {
        if (this.parentClass != null) {
            return new Intent((Context) this, this.parentClass).addFlags(603979776);
        }
        return super/*android.app.Activity*/.getParentActivityIntent();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Intent getSupportParentActivityIntent() {
        if (this.parentClass != null) {
            return new Intent((Context) this, this.parentClass).addFlags(603979776);
        }
        return super.getSupportParentActivityIntent();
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
        this.analyticsHelper.trackAction("Dismiss", new Map.Entry[0]);
    }

    protected final void useThirdLevelAnimationsOnExit() {
        setThirdLevelEntryExitAnimations();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        if (getParentActivityIntent() != null) {
            overridePendingTransition(R$anim.do_nothing, R$anim.pull_down_to_bottom);
        } else {
            overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
        }
    }

    private final void setThirdLevelEntryExitAnimations() {
        this.finishExitAnimation = R$anim.slide_out_to_right;
        this.finishEnterAnimation = R$anim.slide_in_from_left;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void dismissWithParentActivity() {
        Intent parentActivityIntent = getParentActivityIntent();
        Intrinsics.checkNotNull(parentActivityIntent);
        parentActivityIntent.setFlags(603979776);
        startActivity(parentActivityIntent);
        finish();
    }

    public void attachActionListener(ConfirmPanelListener panelActions) {
        this.actionListener = panelActions;
    }

    public void enableConfirmPanel() {
        this.confirmEnabled = true;
    }

    @Override // com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelConfiguration
    public void disableConfirmPanel() {
        this.confirmEnabled = false;
    }

    @Override // com.disney.wdpro.support.accessibility.AccessibilityListener
    @Deprecated(message = "Replace with setContentDescription", replaceWith = @ReplaceWith(expression = "setContentDescription(title)", imports = {}))
    public void setScreenTitleContentDescription(String title) {
        setContentDescription(title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitle(int titleId) {
        setTitle(getString(titleId));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitle(CharSequence title) {
        getToolbar().setHeaderTitle(title);
        if (getToolbar().getContentDescription() == null) {
            super/*android.app.Activity*/.setTitle(title);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setContentDescription(CharSequence contentDescription) {
        getToolbar().setContentDescription(contentDescription);
        super/*android.app.Activity*/.setTitle(contentDescription);
    }

    @Override // com.disney.wdpro.support.widget.SnowballHeaderActionsListener
    @Deprecated(message = "Use Activity.setTitle()", replaceWith = @ReplaceWith(expression = "setTitle(x)", imports = {}))
    public void setScreenTitle(CharSequence title) {
        setTitle(title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showDismissNavigation() {
        setNavigationDrawable(new FontDrawable(this, R$font.peptasia, R$string.icon_close, 17.0f, null, 16, null));
    }

    public final void hideDismissNavigation() {
        setNavigationDrawable(null);
    }

    public final void setNavigationDrawable(Drawable d) {
        getToolbar().setNavigationIcon(d);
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
        String string = getString(R$string.are_you_sure);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.are_you_sure)");
        String string2 = getString(R$string.dialog_cancel);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(R.string.dialog_cancel)");
        String string3 = getString(R$string.dialog_leave);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(R.string.dialog_leave)");
        new AlertDialog.Builder(this).setMessage(GlueTextUtilKt.asGlueText(string)).setNegativeButton(GlueTextUtilKt.asGlueText(string2), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.activities.StackActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                StackActivity.showConfirmPanel$lambda$2(this.f$0, dialogInterface, i);
            }
        }).setPositiveButton(GlueTextUtilKt.asGlueText(string3), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.activities.StackActivity$$ExternalSyntheticLambda2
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
}
