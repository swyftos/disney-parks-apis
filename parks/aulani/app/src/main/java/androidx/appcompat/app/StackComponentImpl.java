package androidx.appcompat.app;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import androidx.autofill.HintConstants;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.activities.StackActivityType;
import com.disney.wdpro.support.activities.StackComponent;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelListener;
import com.disney.wdpro.support.drawable.FontDrawable;
import com.disney.wdpro.support.util.AnimUtils;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StackComponentImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u0091\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0091\u0001B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\u001c\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u001b2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u0010\u00104\u001a\u0002002\u0006\u00101\u001a\u00020\u001bH\u0016J\b\u00105\u001a\u00020\bH\u0016J\u0012\u00106\u001a\u0002002\b\u00107\u001a\u0004\u0018\u00010\fH\u0016J&\u00108\u001a\u0002002\b\b\u0001\u00109\u001a\u00020\u00182\b\b\u0001\u0010:\u001a\u00020\u00182\b\b\u0001\u0010;\u001a\u00020\u0018H\u0017J,\u0010<\u001a\u00020\u001b2\b\u0010=\u001a\u0004\u0018\u00010\u001b2\b\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0016J\b\u0010D\u001a\u000200H\u0016J\b\u0010E\u001a\u000200H\u0016J\b\u0010F\u001a\u000200H\u0002J\b\u0010G\u001a\u000200H\u0002J\b\u0010H\u001a\u000200H\u0016J#\u0010I\u001a\u0004\u0018\u0001HJ\"\n\b\u0000\u0010J*\u0004\u0018\u00010\u001b2\u0006\u0010K\u001a\u00020\u0018H\u0016¢\u0006\u0002\u0010LJ\u0006\u0010M\u001a\u000200J\n\u0010N\u001a\u0004\u0018\u00010OH\u0016J\b\u0010P\u001a\u00020QH\u0016J\n\u0010R\u001a\u0004\u0018\u00010SH\u0016J\b\u0010T\u001a\u00020$H\u0016J\u0010\u0010U\u001a\u00020\b2\u0006\u0010V\u001a\u00020\u0018H\u0016J\b\u0010W\u001a\u000200H\u0016J\b\u0010X\u001a\u000200H\u0016J\b\u0010Y\u001a\u000200H\u0016J\b\u0010Z\u001a\u000200H\u0016J\b\u0010[\u001a\u000200H\u0016J\b\u0010\\\u001a\u000200H\u0016J\b\u0010]\u001a\u00020\bH\u0016J\u0006\u0010^\u001a\u000200J\b\u0010_\u001a\u000200H\u0016J\u0012\u0010`\u001a\u0002002\b\u0010a\u001a\u0004\u0018\u00010bH\u0016J\u0012\u0010c\u001a\u0002002\b\u0010d\u001a\u0004\u0018\u00010eH\u0016J\b\u0010f\u001a\u000200H\u0016J\b\u0010g\u001a\u000200H\u0014J\u0012\u0010h\u001a\u0002002\b\u0010d\u001a\u0004\u0018\u00010eH\u0016J\b\u0010i\u001a\u000200H\u0016J\u0010\u0010j\u001a\u0002002\u0006\u0010k\u001a\u00020eH\u0016J\b\u0010l\u001a\u000200H\u0016J\b\u0010m\u001a\u000200H\u0016J\u0010\u0010n\u001a\u0002002\u0006\u0010n\u001a\u00020\bH\u0017J\u0010\u0010o\u001a\u00020\b2\u0006\u0010V\u001a\u00020\u0018H\u0016J\u000e\u0010p\u001a\u0002002\u0006\u0010\u000f\u001a\u00020\u0010J\u0012\u0010q\u001a\u0002002\b\u0010r\u001a\u0004\u0018\u00010sH\u0016J\u0012\u0010t\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u001bH\u0016J\u001c\u0010t\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u001b2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u0012\u0010t\u001a\u0002002\b\b\u0001\u0010u\u001a\u00020\u0018H\u0016J\u0010\u0010v\u001a\u0002002\u0006\u0010w\u001a\u00020\bH\u0016J\u0010\u0010x\u001a\u0002002\u0006\u0010y\u001a\u00020\u0018H\u0016J\u0012\u0010z\u001a\u0002002\b\u0010{\u001a\u0004\u0018\u00010|H\u0016J\u0012\u0010}\u001a\u0002002\b\b\u0001\u0010~\u001a\u00020\u0018H\u0016J\u0014\u0010\u007f\u001a\u0002002\n\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0016J\t\u0010\u0082\u0001\u001a\u000200H\u0002J\u0013\u0010\u0083\u0001\u001a\u0002002\b\u00109\u001a\u0004\u0018\u00010sH\u0016J\u001d\u0010\u0084\u0001\u001a\u0002002\b\u00109\u001a\u0004\u0018\u00010s2\b\u0010r\u001a\u0004\u0018\u00010sH\u0016J\u0011\u0010\u0085\u0001\u001a\u0002002\u0006\u00109\u001a\u00020sH\u0016J\t\u0010\u0086\u0001\u001a\u000200H\u0004J\t\u0010\u0087\u0001\u001a\u000200H\u0016J\t\u0010\u0088\u0001\u001a\u000200H\u0016J\u0012\u0010\u0089\u0001\u001a\u0002002\u0007\u0010\u008a\u0001\u001a\u00020\bH\u0016J\u0016\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00012\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0016J\t\u0010\u008f\u0001\u001a\u000200H\u0014J\t\u0010\u0090\u0001\u001a\u000200H\u0004R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0092\u0001"}, d2 = {"Landroidx/appcompat/app/StackComponentImpl;", "Lcom/disney/wdpro/support/activities/StackComponent;", "Landroidx/appcompat/app/AppCompatDelegate;", "Lcom/disney/wdpro/support/activities/StackActivityType;", "activity", "Lcom/disney/wdpro/commons/BaseActivity;", "delegate", "useThirdLevelAnimation", "", "overlapToolbar", "(Lcom/disney/wdpro/commons/BaseActivity;Landroidx/appcompat/app/AppCompatDelegate;ZZ)V", "actionListener", "Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelListener;", "getActivity", "()Lcom/disney/wdpro/commons/BaseActivity;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "confirmEnabled", "container", "Landroid/widget/FrameLayout;", "getDelegate", "()Landroidx/appcompat/app/AppCompatDelegate;", "disableAutoStackNavigation", "finishEnterAnimation", "", "finishExitAnimation", "fragmentContainer", "Landroid/view/View;", "getFragmentContainer", "()Landroid/view/View;", "setFragmentContainer", "(Landroid/view/View;)V", "headerAnimation", "Landroid/animation/AnimatorSet;", "previousHeaderHeight", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "snowballHeaderContainer", "Landroid/view/ViewGroup;", "getSnowballHeaderContainer", "()Landroid/view/ViewGroup;", "setSnowballHeaderContainer", "(Landroid/view/ViewGroup;)V", "addContentView", "", "view", "params", "Landroid/view/ViewGroup$LayoutParams;", "addToolbarRightView", "applyDayNight", "attachActionListener", "panelActions", "changeConfirmPanelTexts", "title", "yesCancelButtonText", "noButtonText", "createView", "parent", HintConstants.AUTOFILL_HINT_NAME, "", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "disableAutoDismissNavigation", "disableConfirmPanel", "dismissActivity", "dismissWithParentActivity", "enableConfirmPanel", "findViewById", "T", "id", "(I)Landroid/view/View;", "finish", "getDrawerToggleDelegate", "Landroidx/appcompat/app/ActionBarDrawerToggle$Delegate;", "getMenuInflater", "Landroid/view/MenuInflater;", "getSupportActionBar", "Landroidx/appcompat/app/ActionBar;", "getToolbar", "hasWindowFeature", "featureId", "hideDismissNavigation", "hideHeader", "hideHeaderNoAnimation", "hideToolbarBackground", "installViewFactory", "invalidateOptionsMenu", "isHandleNativeActionModesEnabled", "onBackPressed", "onBackStackChanged", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onDismiss", "onPostCreate", "onPostResume", "onSaveInstanceState", "outState", "onStart", "onStop", "preventBackPress", "requestWindowFeature", "setAnalyticsHelper", "setContentDescription", "contentDescription", "", "setContentView", "layoutResID", "setHandleNativeActionModesEnabled", "enabled", "setLocalNightMode", "mode", "setNavigationDrawable", "d", "Landroid/graphics/drawable/Drawable;", "setNavigationIcon", "icon", "setSupportActionBar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "setThirdLevelEntryExitAnimations", "setTitle", "setTitleAndContentDescription", "setToolbarTitle", "showConfirmPanel", "showDismissNavigation", "showHeader", "showHeaderNoAnimation", "focusTitleForAccessibility", "startSupportActionMode", "Landroidx/appcompat/view/ActionMode;", "callback", "Landroidx/appcompat/view/ActionMode$Callback;", "trackDismiss", "useThirdLevelAnimationsOnExit", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StackComponentImpl extends AppCompatDelegate implements StackComponent, StackActivityType {
    public static final Companion Companion = null;
    private static final String STATE_CONFIRM_ENABLED = "confirm_enabled";
    private static final String STATE_PREVIOUS_HEADER_HEIGHT = "previous_header_height";
    private ConfirmPanelListener actionListener;
    private final BaseActivity activity;
    private AnalyticsHelper analyticsHelper;
    private boolean confirmEnabled;
    private FrameLayout container;
    private final AppCompatDelegate delegate;
    private boolean disableAutoStackNavigation;
    private int finishEnterAnimation;
    private int finishExitAnimation;
    private View fragmentContainer;
    private AnimatorSet headerAnimation;
    private final boolean overlapToolbar;
    private int previousHeaderHeight;
    private SnowballHeader snowballHeader;
    private ViewGroup snowballHeaderContainer;
    private final boolean useThirdLevelAnimation;

    /* JADX INFO: compiled from: StackComponentImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/appcompat/app/StackComponentImpl$Companion;", "", "()V", "STATE_CONFIRM_ENABLED", "", "STATE_PREVIOUS_HEADER_HEIGHT", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private Companion() {
        }
    }

    public static /* synthetic */ void $r8$lambda$1pupPPOBZBXKrCv71uxWZMGjPNY(StackComponentImpl r0, View r1) {
        setContentView$lambda$1(r0, r1);
    }

    /* JADX INFO: renamed from: $r8$lambda$akCn3VYjNshdX-FcGsiV9G3FaeE, reason: not valid java name */
    public static /* synthetic */ void m50$r8$lambda$akCn3VYjNshdXFcGsiV9G3FaeE(StackComponentImpl r0, DialogInterface r1, int r2) {
        showConfirmPanel$lambda$3(r0, r1, r2);
    }

    /* JADX INFO: renamed from: $r8$lambda$uQVMDI3oARUS0tB0GvqGH-wCzBI, reason: not valid java name */
    public static /* synthetic */ void m51$r8$lambda$uQVMDI3oARUS0tB0GvqGHwCzBI(StackComponentImpl r0, DialogInterface r1, int r2) {
        showConfirmPanel$lambda$2(r0, r1, r2);
    }

    static {
        Companion = new Companion(null);
    }

    @Deprecated(message = "I was told we don't really support this now and all text will be the same")
    public void changeConfirmPanelTexts(int r1, int r2, int r3) {
    }

    @Deprecated(message = "This was used to disable back press while confirm was on, which cannot happen since it is now a dialog")
    public void preventBackPress(boolean r1) {
    }

    public final BaseActivity getActivity() {
        return this.activity;
    }

    public final AppCompatDelegate getDelegate() {
        return this.delegate;
    }

    public StackComponentImpl(BaseActivity r2, AppCompatDelegate r3, boolean r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "delegate");
        this.activity = r2;
        this.delegate = r3;
        this.useThirdLevelAnimation = r4;
        this.overlapToolbar = r5;
        this.finishExitAnimation = R.anim.pull_down_to_bottom;
        this.finishEnterAnimation = R.anim.do_nothing;
    }

    protected final SnowballHeader getSnowballHeader() {
        return this.snowballHeader;
    }

    protected final void setSnowballHeader(SnowballHeader r1) {
        this.snowballHeader = r1;
    }

    protected final ViewGroup getSnowballHeaderContainer() {
        return this.snowballHeaderContainer;
    }

    protected final void setSnowballHeaderContainer(ViewGroup r1) {
        this.snowballHeaderContainer = r1;
    }

    protected final View getFragmentContainer() {
        return this.fragmentContainer;
    }

    protected final void setFragmentContainer(View r1) {
        this.fragmentContainer = r1;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onCreate(Bundle r3) {
        if (r3 == null) goto L4;
        this.confirmEnabled = r3.getBoolean(STATE_CONFIRM_ENABLED);
        this.previousHeaderHeight = r3.getInt(STATE_PREVIOUS_HEADER_HEIGHT, 0);
        onBackStackChanged();
    L4:
        this.activity.getSupportFragmentManager().addOnBackStackChangedListener((FragmentManager.OnBackStackChangedListener) this);
        if (this.useThirdLevelAnimation == false) goto L8;
        useThirdLevelAnimationsOnExit();
        return;
    }

    public void onBackStackChanged() {
        if (this.disableAutoStackNavigation == false) goto L5;
        return;
    L5:
        KeyboardUtil.setSoftInputStateHidden(this.activity.getWindow());
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setContentView(int r4) {
        FrameLayout r0 = this.container;
        CoordinatorLayout.LayoutParams r2 = null;
        if (r0 == null) goto L12;
        if (r0 != null) goto L6;
        Intrinsics.throwUninitializedPropertyAccessException("container");
        r0 = null;
    L6:
        r0.removeAllViews();
        LayoutInflater r1 = this.activity.getLayoutInflater();
        CoordinatorLayout.LayoutParams r3 = this.container;
        if (r3 != null) goto L9;
        Intrinsics.throwUninitializedPropertyAccessException("container");
    L10:
        r1.inflate(r4, (ViewGroup) r2, true);
        return;
    L9:
        r2 = r3;
        goto L10
    L12:
        this.delegate.setContentView(r4);
        FrameLayout r5 = (FrameLayout) this.activity.findViewById(R.id.container);
        Intrinsics.checkNotNullExpressionValue(r5, "activity.container");
        this.container = r5;
        this.fragmentContainer = (FrameLayout) this.activity.findViewById(R.id.fragment_container);
        this.snowballHeader = this.activity.findViewById(R.id.toolbar);
        this.snowballHeaderContainer = (ViewGroup) this.activity.findViewById(R.id.toolbar_container);
        View r6 = this.activity.findViewById(R.id.snowball_header_hr);
        if (r6 == null) goto L17;
        r6.setVisibility(8);
    L17:
        if (this.overlapToolbar == true) goto L28;
        FrameLayout r7 = this.container;
        if (r7 != null) goto L21;
        Intrinsics.throwUninitializedPropertyAccessException("container");
        r7 = null;
    L21:
        CoordinatorLayout.LayoutParams r8 = r7.getLayoutParams();
        if ((r8 instanceof CoordinatorLayout.LayoutParams) == false) goto L24;
        r2 = r8;
    L24:
        if (r2 == null) goto L28;
        r2.setBehavior(new AppBarLayout.ScrollingViewBehavior());
    L28:
        if (this.activity.getSupportFragmentManager().getBackStackEntryCount() == 0) goto L30;
    L32:
        hideDismissNavigation();
    L33:
        this.activity.findViewById(R.id.toolbar).getToolbar().setNavigationContentDescription(R.string.close_button);
        this.activity.findViewById(R.id.toolbar).getToolbar().setNavigationOnClickListener(new StackComponentImpl$$ExternalSyntheticLambda0(this));
        return;
    L30:
        if (this.useThirdLevelAnimation == true) goto L32;
        showDismissNavigation();
        goto L33
    }

    private static final void setContentView$lambda$1(StackComponentImpl r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setContentView(View r4) {
        FrameLayout r0 = this.container;
        FrameLayout r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.throwUninitializedPropertyAccessException("container");
        r0 = null;
    L5:
        r0.removeAllViews();
        FrameLayout r3 = this.container;
        if (r3 != null) goto L8;
        Intrinsics.throwUninitializedPropertyAccessException("container");
    L9:
        r1.addView(r4);
        return;
    L8:
        r1 = r3;
        goto L9
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setContentView(View r4, ViewGroup.LayoutParams r5) {
        FrameLayout r0 = this.container;
        FrameLayout r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.throwUninitializedPropertyAccessException("container");
        r0 = null;
    L5:
        r0.removeAllViews();
        FrameLayout r3 = this.container;
        if (r3 != null) goto L8;
        Intrinsics.throwUninitializedPropertyAccessException("container");
    L9:
        r1.addView(r4, r5);
        return;
    L8:
        r1 = r3;
        goto L9
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void addContentView(View r3, ViewGroup.LayoutParams r4) {
        FrameLayout r0 = this.container;
        if (r0 != null) goto L6;
        Intrinsics.throwUninitializedPropertyAccessException("container");
        r0 = null;
    L6:
        if (r0.getChildCount() != 1) goto L9;
        setContentView(r3, r4);
        return;
    L9:
        this.delegate.addContentView(r3, r4);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onSaveInstanceState(Bundle r2) {
        Intrinsics.checkNotNullParameter(r2, "outState");
        this.delegate.onSaveInstanceState(r2);
        r2.putBoolean(STATE_CONFIRM_ENABLED, this.confirmEnabled);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onPostResume() {
        this.delegate.onPostResume();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onStop() {
        this.delegate.onStop();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public <T extends View> T findViewById(int r1) {
        return (T) this.delegate.findViewById(r1);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean requestWindowFeature(int r1) {
        return this.delegate.requestWindowFeature(r1);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public View createView(View r2, String r3, Context r4, AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        View r1 = this.delegate.createView(r2, r3, r4, r5);
        Intrinsics.checkNotNullExpressionValue(r1, "delegate.createView(parent, name, context, attrs)");
        return r1;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setSupportActionBar(Toolbar r1) {
        this.delegate.setSupportActionBar(r1);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onConfigurationChanged(Configuration r1) {
        this.delegate.onConfigurationChanged(r1);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setTitle(CharSequence r1) {
        this.delegate.setTitle(r1);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setHandleNativeActionModesEnabled(boolean r1) {
        this.delegate.setHandleNativeActionModesEnabled(r1);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean hasWindowFeature(int r1) {
        return this.delegate.hasWindowFeature(r1);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onStart() {
        this.delegate.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onPostCreate(Bundle r1) {
        this.delegate.onPostCreate(r1);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean isHandleNativeActionModesEnabled() {
        return this.delegate.isHandleNativeActionModesEnabled();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void invalidateOptionsMenu() {
        this.delegate.invalidateOptionsMenu();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public MenuInflater getMenuInflater() {
        MenuInflater r1 = this.delegate.getMenuInflater();
        Intrinsics.checkNotNullExpressionValue(r1, "delegate.menuInflater");
        return r1;
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void setLocalNightMode(int r1) {
        this.delegate.setLocalNightMode(r1);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public ActionMode startSupportActionMode(ActionMode.Callback r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        return this.delegate.startSupportActionMode(r2);
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public ActionBar getSupportActionBar() {
        return this.delegate.getSupportActionBar();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void installViewFactory() {
        this.delegate.installViewFactory();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public boolean applyDayNight() {
        return this.delegate.applyDayNight();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public ActionBarDrawerToggle.Delegate getDrawerToggleDelegate() {
        return this.delegate.getDrawerToggleDelegate();
    }

    @Override // androidx.appcompat.app.AppCompatDelegate
    public void onDestroy() {
        this.delegate.onDestroy();
    }

    public final void setAnalyticsHelper(AnalyticsHelper r2) {
        Intrinsics.checkNotNullParameter(r2, "analyticsHelper");
        this.analyticsHelper = r2;
    }

    public final void finish() {
        if (this.activity.getParentActivityIntent() == null) goto L6;
        this.activity.overridePendingTransition(R.anim.do_nothing, R.anim.pull_down_to_bottom);
        return;
    L6:
        this.activity.overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
    }

    public final void onBackPressed() {
        if (this.confirmEnabled == false) goto L7;
        showConfirmPanel();
        return;
    L7:
        if (this.activity.getSupportFragmentManager().popBackStackImmediate() == true) goto L10;
        dismissActivity();
        return;
    }

    public void disableAutoDismissNavigation() {
        this.disableAutoStackNavigation = true;
    }

    public void attachActionListener(ConfirmPanelListener r1) {
        this.actionListener = r1;
    }

    public void enableConfirmPanel() {
        this.confirmEnabled = true;
    }

    public void disableConfirmPanel() {
        this.confirmEnabled = false;
    }

    protected final void showConfirmPanel() {
        ConfirmPanelListener r0 = this.actionListener;
        if (r0 == null) goto L5;
        r0.onPanelOpened();
    L5:
        new android.app.AlertDialog.Builder(this.activity).setMessage(R.string.are_you_sure).setNegativeButton(R.string.dialog_cancel, new StackComponentImpl$$ExternalSyntheticLambda1(this)).setPositiveButton(R.string.dialog_leave, new StackComponentImpl$$ExternalSyntheticLambda2(this)).show();
    }

    private static final void showConfirmPanel$lambda$2(StackComponentImpl r0, DialogInterface r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ConfirmPanelListener r3 = r0.actionListener;
        if (r3 == null) goto L5;
        r3.onNoReturn();
    L5:
        r1.dismiss();
    }

    private static final void showConfirmPanel$lambda$3(StackComponentImpl r0, DialogInterface r1, int r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ConfirmPanelListener r3 = r0.actionListener;
        if (r3 == null) goto L5;
        r3.onYesCancel();
    L5:
        ConfirmPanelListener r4 = r0.actionListener;
        if (r4 == null) goto L8;
        r4.onPanelClosed();
    L8:
        r0.dismissActivity();
    }

    private final void dismissActivity() {
        if (this.activity.getParentActivityIntent() == null) goto L5;
        useThirdLevelAnimationsOnExit();
        disableConfirmPanel();
    L5:
        onDismiss();
    }

    protected void onDismiss() {
        trackDismiss();
        KeyboardUtil.hideKeyboard(this.activity);
        if (this.activity.getParentActivityIntent() == null) goto L6;
        dismissWithParentActivity();
        return;
    L6:
        this.activity.supportFinishAfterTransition();
    }

    private final void dismissWithParentActivity() {
        Intent r0 = this.activity.getParentActivityIntent();
        Intrinsics.checkNotNull(r0);
        r0.setFlags(603979776);
        this.activity.startActivity(r0);
        finish();
    }

    protected void trackDismiss() {
        AnalyticsHelper r2 = this.analyticsHelper;
        if (r2 != null) goto L5;
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        r2 = null;
    L5:
        r2.trackAction("Dismiss", new Map.Entry[0]);
    }

    protected final void useThirdLevelAnimationsOnExit() {
        setThirdLevelEntryExitAnimations();
    }

    private final void setThirdLevelEntryExitAnimations() {
        this.finishExitAnimation = R.anim.slide_out_to_right;
        this.finishEnterAnimation = R.anim.slide_in_from_left;
    }

    public void setTitleAndContentDescription(CharSequence r3, CharSequence r4) {
        this.activity.findViewById(R.id.toolbar).setHeaderTitle(r3);
        this.activity.findViewById(R.id.toolbar).setContentDescription(r4);
        AppCompatDelegate r2 = this.delegate;
        if (r4 == null) goto L6;
        r3 = r4;
    L6:
        r2.setTitle(r3);
    }

    public void setContentDescription(CharSequence r3) {
        this.activity.findViewById(R.id.toolbar).setContentDescription(r3);
        this.delegate.setTitle(r3);
    }

    public void setNavigationIcon(int r2) {
        this.activity.findViewById(R.id.toolbar).setNavigationIcon(r2);
    }

    public void showDismissNavigation() {
        setNavigationDrawable((Drawable) new FontDrawable(this.activity, R.font.peptasia, R.string.icon_close, 17.0f, null, 16, null));
    }

    public void hideDismissNavigation() {
        setNavigationDrawable(null);
    }

    public void hideToolbarBackground() {
        SnowballHeader r0 = this.snowballHeader;
        if (r0 == null) goto L7;
        Toolbar r1 = r0.getToolbar();
        if (r1 == null) goto L7;
        r1.setBackgroundColor(ContextCompat.getColor(this.activity, R.color.transparent));
    L7:
        ViewGroup r3 = this.snowballHeaderContainer;
        if (r3 != null) goto L10;
        return;
    L10:
        r3.setStateListAnimator(null);
    }

    public void setNavigationDrawable(Drawable r2) {
        this.activity.findViewById(R.id.toolbar).setNavigationIcon(r2);
    }

    public void hideHeader() {
        AnimatorSet r0 = this.headerAnimation;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        ViewGroup r1 = this.snowballHeaderContainer;
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.getVisibility() != 0) goto L12;
        AnimatorSet r2 = AnimUtils.animateHideUpAnimationWithOthers(this.snowballHeaderContainer, new StackComponentImpl$hideHeader$animation$1(this), new View[]{this.fragmentContainer});
        r2.start();
        this.headerAnimation = r2;
        return;
    }

    public void hideHeaderNoAnimation() {
        AnimatorSet r0 = this.headerAnimation;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        ViewGroup.LayoutParams r1 = null;
        this.headerAnimation = null;
        ViewGroup r2 = this.snowballHeaderContainer;
        if (r2 == null) goto L8;
        r1 = r2.getLayoutParams();
    L8:
        Intrinsics.checkNotNull(r1);
        this.previousHeaderHeight = r1.height;
        r1.height = 0;
        ViewGroup r3 = this.snowballHeaderContainer;
        if (r3 == null) goto L12;
        r3.setLayoutParams(r1);
    L12:
        ViewGroup r4 = this.snowballHeaderContainer;
        if (r4 != null) goto L15;
        return;
    L15:
        r4.setVisibility(4);
    }

    public void showHeaderNoAnimation(boolean r4) {
        AnimatorSet r0 = this.headerAnimation;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        ViewGroup.LayoutParams r1 = null;
        this.headerAnimation = null;
        ViewGroup r2 = this.snowballHeaderContainer;
        if (r2 == null) goto L8;
        r1 = r2.getLayoutParams();
    L8:
        Intrinsics.checkNotNull(r1);
        r1.height = this.previousHeaderHeight;
        this.previousHeaderHeight = 0;
        ViewGroup r3 = this.snowballHeaderContainer;
        if (r3 == null) goto L12;
        r3.setLayoutParams(r1);
    L12:
        ViewGroup r5 = this.snowballHeaderContainer;
        if (r5 == null) goto L16;
        r5.setVisibility(0);
    L16:
        if (r4 == false) goto L21;
        SnowballHeader r6 = this.snowballHeader;
        if (r6 == null) goto L22;
        r6.focusTitleInAccessibilityMode();
        return;
    L22:
        return;
    }

    public void showHeader() {
        AnimatorSet r0 = this.headerAnimation;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        ViewGroup r1 = this.snowballHeaderContainer;
        if (r1 != null) goto L8;
    L10:
        AnimatorSet r2 = AnimUtils.animateRevealDownAnimationWithOthers(this.snowballHeaderContainer, new StackComponentImpl$showHeader$animation$1(this), new View[]{this.fragmentContainer});
        r2.start();
        this.headerAnimation = r2;
        return;
    L8:
        if (r1.getVisibility() != 0) goto L10;
    }

    public SnowballHeader getToolbar() {
        SnowballHeader r1 = this.snowballHeader;
        if (r1 == null) goto L6;
        return r1;
    L6:
        throw new UnsupportedOperationException("Unexpected snowballHeader not set!");
    }

    public void setToolbarTitle(CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "title");
        getToolbar().setHeaderTitle(r2);
    }

    public void addToolbarRightView(View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        getToolbar().addRightView(r2);
    }
}
