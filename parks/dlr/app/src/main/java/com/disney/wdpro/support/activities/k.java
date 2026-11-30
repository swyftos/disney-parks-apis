package com.disney.wdpro.support.activities;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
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
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.secommerce.analytics.TrackActions;
import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.support.views.DisneySlidingUpPanelLayout;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Deprecated(message = "this class is no longer maintained. Please use {@link FoundationStackActivity} instead")
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000 ²\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0002³\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0015¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ\u0019\u0010\u001c\u001a\u00020\f2\b\b\u0001\u0010\u001b\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001c\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001c\u0010 J#\u0010\u001c\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b\u001c\u0010#J#\u0010$\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b$\u0010#J\u0017\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0016H\u0014¢\u0006\u0004\b&\u0010\u0019J\u0011\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b*\u0010)J\u001b\u0010-\u001a\u00020\f2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030+H\u0015¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\fH\u0005¢\u0006\u0004\b/\u0010\u000bJ\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0005¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\fH\u0014¢\u0006\u0004\b4\u0010\u000bJ\u000f\u00105\u001a\u00020\fH\u0014¢\u0006\u0004\b5\u0010\u000bJ\u000f\u00106\u001a\u00020\fH\u0004¢\u0006\u0004\b6\u0010\u000bJ\u000f\u00107\u001a\u00020\fH\u0016¢\u0006\u0004\b7\u0010\u000bJ\u000f\u00108\u001a\u00020\u0013H\u0005¢\u0006\u0004\b8\u0010\u0015J\u0019\u0010;\u001a\u00020\f2\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\fH\u0016¢\u0006\u0004\b=\u0010\u000bJ\u000f\u0010>\u001a\u00020\fH\u0016¢\u0006\u0004\b>\u0010\u000bJ\r\u0010?\u001a\u00020\f¢\u0006\u0004\b?\u0010\u000bJ\u0017\u0010@\u001a\u00020\f2\u0006\u0010@\u001a\u00020\u0013H\u0017¢\u0006\u0004\b@\u0010AJ-\u0010E\u001a\u00020\f2\b\b\u0001\u0010B\u001a\u00020\u00102\b\b\u0001\u0010C\u001a\u00020\u00102\b\b\u0001\u0010D\u001a\u00020\u0010H\u0017¢\u0006\u0004\bE\u0010FJ\u0019\u0010H\u001a\u00020\f2\b\u0010G\u001a\u0004\u0018\u00010\u001eH\u0017¢\u0006\u0004\bH\u0010 J-\u0010M\u001a\u00020\f2\b\u0010I\u001a\u0004\u0018\u00010\u001e2\b\u0010K\u001a\u0004\u0018\u00010J2\b\u0010L\u001a\u0004\u0018\u00010JH\u0017¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020\f2\u0006\u0010O\u001a\u00020\u0013H\u0017¢\u0006\u0004\bP\u0010AJ!\u0010R\u001a\u00020\f2\b\u0010I\u001a\u0004\u0018\u00010\u001e2\u0006\u0010Q\u001a\u000200H\u0017¢\u0006\u0004\bR\u0010SJ\u0019\u0010U\u001a\u00020\f2\b\u0010B\u001a\u0004\u0018\u00010TH\u0017¢\u0006\u0004\bU\u0010VJ\u0019\u0010X\u001a\u00020\f2\b\u0010W\u001a\u0004\u0018\u00010TH\u0017¢\u0006\u0004\bX\u0010VJ\u0017\u0010Z\u001a\u00020\f2\u0006\u0010Y\u001a\u00020\u0010H\u0016¢\u0006\u0004\bZ\u0010\u001dJ\u0019\u0010Z\u001a\u00020\f2\b\u0010B\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\bZ\u0010\\J!\u0010^\u001a\u00020\f2\b\u0010B\u001a\u0004\u0018\u00010[2\b\u0010]\u001a\u0004\u0018\u00010[¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\f2\b\u0010]\u001a\u0004\u0018\u00010[¢\u0006\u0004\b`\u0010\\J\u0019\u0010a\u001a\u00020\f2\b\u0010]\u001a\u0004\u0018\u00010TH\u0016¢\u0006\u0004\ba\u0010VJ\u0019\u0010b\u001a\u00020\f2\b\u0010B\u001a\u0004\u0018\u00010[H\u0017¢\u0006\u0004\bb\u0010\\J\u0017\u0010d\u001a\u00020\f2\b\b\u0001\u0010c\u001a\u00020\u0010¢\u0006\u0004\bd\u0010\u001dJ\r\u0010e\u001a\u00020\f¢\u0006\u0004\be\u0010\u000bJ\r\u0010f\u001a\u00020\f¢\u0006\u0004\bf\u0010\u000bJ\r\u0010g\u001a\u00020\f¢\u0006\u0004\bg\u0010\u000bJ\u0017\u0010j\u001a\u00020\f2\b\u0010i\u001a\u0004\u0018\u00010h¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020\fH\u0016¢\u0006\u0004\bl\u0010\u000bJ\u000f\u0010m\u001a\u00020\fH\u0004¢\u0006\u0004\bm\u0010\u000bJ\u000f\u0010n\u001a\u00020\fH\u0016¢\u0006\u0004\bn\u0010\u000bJ\u000f\u0010o\u001a\u00020\fH\u0016¢\u0006\u0004\bo\u0010\u000bJ\u0019\u0010q\u001a\u00020\f2\b\b\u0002\u0010p\u001a\u00020\u0013H\u0007¢\u0006\u0004\bq\u0010AJ\u000f\u0010r\u001a\u00020\fH\u0016¢\u0006\u0004\br\u0010\u000bJ\u000f\u0010s\u001a\u00020\fH\u0017¢\u0006\u0004\bs\u0010\u000bJ\u000f\u0010t\u001a\u00020\fH\u0017¢\u0006\u0004\bt\u0010\u000bJ\u000f\u0010u\u001a\u00020\fH\u0017¢\u0006\u0004\bu\u0010\u000bJ\u000f\u0010v\u001a\u00020\fH\u0017¢\u0006\u0004\bv\u0010\u000bJ\u0017\u0010w\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0017¢\u0006\u0004\bw\u00103J\u000f\u0010x\u001a\u00020\fH\u0017¢\u0006\u0004\bx\u0010\u000bJ\u0017\u0010y\u001a\u00020\f2\u0006\u00101\u001a\u000200H\u0017¢\u0006\u0004\by\u00103R#\u0010{\u001a\u00020z8\u0006@\u0006X\u0087.¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R\u001f\u0010\u0081\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u0083\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0019\u0010\u0085\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0084\u0001R\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R,\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R,\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0005\b\u009d\u0001\u0010 R'\u0010\u009e\u0001\u001a\u00020\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0006\b\u009e\u0001\u0010\u0084\u0001\u001a\u0005\b\u009f\u0001\u0010\u0015\"\u0005\b \u0001\u0010AR,\u0010O\u001a\u00020\u00138\u0004@\u0004X\u0085\u000e¢\u0006\u001c\n\u0005\bO\u0010\u0084\u0001\u0012\u0005\b£\u0001\u0010\u000b\u001a\u0005\b¡\u0001\u0010\u0015\"\u0005\b¢\u0001\u0010AR\u0019\u0010¤\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0019\u0010¦\u0001\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010¥\u0001R\u0019\u0010§\u0001\u001a\u00020\u00108\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¥\u0001R*\u0010¨\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¨\u0001\u0010\u008a\u0001\u001a\u0006\b©\u0001\u0010\u008c\u0001\"\u0006\bª\u0001\u0010\u008e\u0001R*\u0010¬\u0001\u001a\u00030«\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001¨\u0006´\u0001"}, d2 = {"Lcom/disney/wdpro/support/activities/k;", "Lcom/disney/wdpro/commons/d;", "Lcom/disney/wdpro/support/activities/l;", "Lj70/a;", "Lcom/disney/wdpro/support/accessibility/b;", "Lcom/disney/wdpro/support/views/DisneySlidingUpPanelLayout$d;", "Lcom/disney/wdpro/support/activities/u;", "Lcom/disney/wdpro/support/accessibility/a;", "Lcom/disney/wdpro/support/widget/q;", "Landroidx/fragment/app/FragmentManager$o;", "<init>", "()V", "", "setThirdLevelEntryExitAnimations", "dismissWithParentActivity", "dismissActivity", "", "getLayoutResourceId", "()I", "", "overlapToolbar", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackStackChanged", "layoutResID", "setContentView", "(I)V", "Landroid/view/View;", "view", "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "addContentView", "outState", "onSaveInstanceState", "Landroid/content/Intent;", "getParentActivityIntent", "()Landroid/content/Intent;", "getSupportParentActivityIntent", "Ljava/lang/Class;", "parentActivityClass", "supportThirdLevelNavigation", "(Ljava/lang/Class;)V", "enableSwipe", "", "opacity", "disableSwipe", "(F)V", "onDismiss", "trackDismiss", "useThirdLevelAnimationsOnExit", "finish", "isSlidingUpPanelExpanded", "Lj70/b;", "panelActions", "attachActionListener", "(Lj70/b;)V", "enableConfirmPanel", "disableConfirmPanel", "disableAutoDismissNavigation", "preventBackPress", "(Z)V", CBSpecialEventsConstants.TITLE, "yesCancelButtonText", "noButtonText", "changeConfirmPanelTexts", "(III)V", "host", "focusView", "panel", "Lcom/disney/wdpro/support/views/DisneySlidingUpPanelLayout$e;", "previousState", "newState", "onPanelStateChanged", "(Landroid/view/View;Lcom/disney/wdpro/support/views/DisneySlidingUpPanelLayout$e;Lcom/disney/wdpro/support/views/DisneySlidingUpPanelLayout$e;)V", "disableSlidingPanel", "disableTouchSlidingUpPanel", "slideOffset", "onPanelSlide", "(Landroid/view/View;F)V", "", "setScreenTitleContentDescription", "(Ljava/lang/String;)V", "msg", "announceScreenName", "titleId", "setTitle", "", "(Ljava/lang/CharSequence;)V", "contentDescription", "setTitleAndContentDescription", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "setContentDescription", "setScreenTitleContentDescriptionWithoutHeading", "setScreenTitle", CBSpecialEventsConstants.ICON, "setNavigationIcon", "showDismissNavigation", "hideDismissNavigation", "hideToolbarBackground", "Landroid/graphics/drawable/Drawable;", "d", "setNavigationDrawable", "(Landroid/graphics/drawable/Drawable;)V", "onBackPressed", "showConfirmPanel", "hideHeader", "hideHeaderNoAnimation", "focusTitleForAccessibility", "showHeaderNoAnimation", "showHeader", "hideHeaderTitle", "showHeaderTitle", "showHeaderDivider", "hideHeaderDivider", "setHeaderOpacity", "enableHeaderAndSwipe", "disableHeaderAndSwipe", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "parentClass", "Ljava/lang/Class;", "confirmEnabled", "Z", "disableAutoStackNavigation", "actionListener", "Lj70/b;", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "Landroid/view/ViewGroup;", "snowballHeaderContainer", "Landroid/view/ViewGroup;", "getSnowballHeaderContainer", "()Landroid/view/ViewGroup;", "setSnowballHeaderContainer", "(Landroid/view/ViewGroup;)V", "Landroid/animation/AnimatorSet;", "headerAnimation", "Landroid/animation/AnimatorSet;", "fragmentContainer", "Landroid/view/View;", "getFragmentContainer", "()Landroid/view/View;", "setFragmentContainer", "thirdLevelNavigationEnabled", "getThirdLevelNavigationEnabled", "setThirdLevelNavigationEnabled", "getDisableSlidingPanel", "setDisableSlidingPanel", "getDisableSlidingPanel$annotations", "previousHeaderHeight", "I", "finishExitAnimation", "finishEnterAnimation", "toolbar", "getToolbar", "setToolbar", "Landroid/widget/FrameLayout;", "container", "Landroid/widget/FrameLayout;", "getContainer", "()Landroid/widget/FrameLayout;", "setContainer", "(Landroid/widget/FrameLayout;)V", "Companion", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class k extends com.disney.wdpro.commons.d implements l, j70.a, com.disney.wdpro.support.accessibility.b, DisneySlidingUpPanelLayout.d, u, com.disney.wdpro.support.accessibility.a, com.disney.wdpro.support.widget.q, FragmentManager.o {

    @NotNull
    private static final String STATE_CONFIRM_ENABLED = "confirm_enabled";

    @NotNull
    private static final String STATE_PARENT_CLASS = "parent_class";

    @NotNull
    private static final String STATE_PREVIOUS_HEADER_HEIGHT = "previous_header_height";

    @Nullable
    private j70.b actionListener;
    private boolean confirmEnabled;
    public FrameLayout container;
    private boolean disableAutoStackNavigation;
    private boolean disableSlidingPanel;

    @Nullable
    private View fragmentContainer;

    @Nullable
    private AnimatorSet headerAnimation;

    @Nullable
    private Class<?> parentClass;
    private int previousHeaderHeight;

    @Nullable
    private SnowballHeader snowballHeader;

    @Nullable
    private ViewGroup snowballHeaderContainer;
    private boolean thirdLevelNavigationEnabled;

    @Inject
    public x time;
    public SnowballHeader toolbar;
    public static final int $stable = 8;
    private int finishExitAnimation = h70.a.pull_down_to_bottom;
    private int finishEnterAnimation = h70.a.do_nothing;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/activities/k$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            k.this.hideHeaderNoAnimation();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/activities/k$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            k.showHeaderNoAnimation$default(k.this, false, 1, null);
        }
    }

    private final void dismissActivity() {
        if (getParentActivityIntent() != null || this.thirdLevelNavigationEnabled) {
            useThirdLevelAnimationsOnExit();
            disableConfirmPanel();
        }
        onDismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void dismissWithParentActivity() {
        Intent parentActivityIntent = getParentActivityIntent();
        Intrinsics.checkNotNull(parentActivityIntent);
        parentActivityIntent.setFlags(603979776);
        startActivity(parentActivityIntent);
        finish();
    }

    @Deprecated(message = "We don't have a sliding panel")
    protected static /* synthetic */ void getDisableSlidingPanel$annotations() {
    }

    private final void setThirdLevelEntryExitAnimations() {
        this.finishExitAnimation = h70.a.slide_out_to_right;
        this.finishEnterAnimation = h70.a.slide_in_from_left;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showConfirmPanel$lambda$0(k kVar, DialogInterface dialogInterface, int i) {
        j70.b bVar = kVar.actionListener;
        if (bVar != null) {
            bVar.onNoReturn();
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showConfirmPanel$lambda$1(k kVar, DialogInterface dialogInterface, int i) {
        j70.b bVar = kVar.actionListener;
        if (bVar != null) {
            bVar.onYesCancel();
        }
        j70.b bVar2 = kVar.actionListener;
        if (bVar2 != null) {
            bVar2.onPanelClosed();
        }
        kVar.dismissActivity();
    }

    public static /* synthetic */ void showHeaderNoAnimation$default(k kVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showHeaderNoAnimation");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        kVar.showHeaderNoAnimation(z);
    }

    public void addContentView(@Nullable View view, @Nullable ViewGroup.LayoutParams params) {
        if (getContainer().getChildCount() == 1) {
            setContentView(view, params);
        } else {
            super/*androidx.appcompat.app.d*/.addContentView(view, params);
        }
    }

    @Override // com.disney.wdpro.support.accessibility.a
    @Deprecated(message = "Because we use setTitle(), this should be handled by default, but in case it isn't I've left it here")
    public void announceScreenName(@Nullable String msg) {
    }

    @Override // j70.a
    public void attachActionListener(@Nullable j70.b panelActions) {
        this.actionListener = panelActions;
    }

    @Override // j70.a
    @Deprecated(message = "I was told we don't really support this now and all text will be the same")
    public void changeConfirmPanelTexts(int title, int yesCancelButtonText, int noButtonText) {
    }

    public final void disableAutoDismissNavigation() {
        this.disableAutoStackNavigation = true;
    }

    @Override // j70.a
    public void disableConfirmPanel() {
        this.confirmEnabled = false;
    }

    @Deprecated(message = "This is no longer used")
    public void disableHeaderAndSwipe(float opacity) {
    }

    @Deprecated(message = "There is no longer swiping")
    protected final void disableSwipe(float opacity) {
    }

    @Override // com.disney.wdpro.support.activities.u
    @Deprecated(message = "This is no longer used")
    public void disableTouchSlidingUpPanel(boolean disableSlidingPanel) {
    }

    @Override // j70.a
    public void enableConfirmPanel() {
        this.confirmEnabled = true;
    }

    @Deprecated(message = "This is no longer used")
    public void enableHeaderAndSwipe() {
    }

    @Deprecated(message = "There is no longer swiping")
    protected final void enableSwipe() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        if (getParentActivityIntent() != null) {
            overridePendingTransition(h70.a.do_nothing, h70.a.pull_down_to_bottom);
        } else {
            overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
        }
    }

    @Override // com.disney.wdpro.support.accessibility.b
    @Deprecated(message = "This is no longer used")
    public void focusView(@Nullable View host) {
    }

    @NotNull
    public final FrameLayout getContainer() {
        FrameLayout frameLayout = this.container;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("container");
        return null;
    }

    protected final boolean getDisableSlidingPanel() {
        return this.disableSlidingPanel;
    }

    @Nullable
    public final View getFragmentContainer() {
        return this.fragmentContainer;
    }

    @Deprecated(message = "This is no longer necessary, use setContentView() instead")
    protected int getLayoutResourceId() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public Intent getParentActivityIntent() {
        return this.parentClass != null ? new Intent((Context) this, this.parentClass).addFlags(603979776) : super/*android.app.Activity*/.getParentActivityIntent();
    }

    @Nullable
    public final SnowballHeader getSnowballHeader() {
        return this.snowballHeader;
    }

    @Nullable
    public final ViewGroup getSnowballHeaderContainer() {
        return this.snowballHeaderContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public Intent getSupportParentActivityIntent() {
        return this.parentClass != null ? new Intent((Context) this, this.parentClass).addFlags(603979776) : super/*androidx.appcompat.app.d*/.getSupportParentActivityIntent();
    }

    protected final boolean getThirdLevelNavigationEnabled() {
        return this.thirdLevelNavigationEnabled;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final SnowballHeader getToolbar() {
        SnowballHeader snowballHeader = this.toolbar;
        if (snowballHeader != null) {
            return snowballHeader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("toolbar");
        return null;
    }

    public final void hideDismissNavigation() {
        setNavigationDrawable(null);
    }

    @Override // com.disney.wdpro.support.widget.q
    public void hideHeader() {
        AnimatorSet animatorSet = this.headerAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ViewGroup viewGroup = this.snowballHeaderContainer;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            return;
        }
        AnimatorSet animatorSetA = com.disney.wdpro.facility.flex.d.a(this.snowballHeaderContainer, new b(), this.fragmentContainer);
        animatorSetA.start();
        this.headerAnimation = animatorSetA;
    }

    @Deprecated(message = "This is no longer used")
    public void hideHeaderDivider() {
    }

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
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(4);
        }
    }

    @Deprecated(message = "This is no longer used")
    public void hideHeaderTitle() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hideToolbarBackground() {
        Toolbar toolbar;
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null && (toolbar = snowballHeader.getToolbar()) != null) {
            toolbar.setBackgroundColor(androidx.core.content.a.getColor(this, h70.c.transparent));
        }
        ViewGroup viewGroup = this.snowballHeaderContainer;
        if (viewGroup != null) {
            viewGroup.setStateListAnimator(null);
        }
    }

    @Deprecated(message = "This is no longer needed, defaulting to true")
    protected final boolean isSlidingUpPanelExpanded() {
        return true;
    }

    public void onBackPressed() {
        if (this.confirmEnabled) {
            showConfirmPanel();
        } else {
            if (getSupportFragmentManager().l1()) {
                return;
            }
            dismissActivity();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackStackChanged() {
        if (this.disableAutoStackNavigation) {
            return;
        }
        if (getSupportFragmentManager().x0() == 0) {
            showDismissNavigation();
        } else {
            hideDismissNavigation();
        }
        com.disney.wdpro.facility.flex.u.h(getWindow());
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        View dividerView;
        super.onCreate(savedInstanceState);
        int layoutResourceId = getLayoutResourceId();
        if (layoutResourceId == 0) {
            layoutResourceId = h70.i.activity_stack;
        }
        super/*androidx.appcompat.app.d*/.setContentView(layoutResourceId);
        this.fragmentContainer = findViewById(h70.g.fragment_container);
        View viewFindViewById = findViewById(h70.g.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setToolbar((SnowballHeader) viewFindViewById);
        View viewFindViewById2 = findViewById(h70.g.container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setContainer((FrameLayout) viewFindViewById2);
        this.snowballHeader = getToolbar();
        this.snowballHeaderContainer = (ViewGroup) findViewById(h70.g.toolbar_container);
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null && (dividerView = snowballHeader.getDividerView()) != null) {
            dividerView.setVisibility(8);
        }
        if (!overlapToolbar()) {
            CoordinatorLayout.f layoutParams = getContainer().getLayoutParams();
            CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? layoutParams : null;
            if (fVar != null) {
                fVar.o(new AppBarLayout.ScrollingViewBehavior());
            }
        }
        showDismissNavigation();
        getToolbar().getToolbar().setNavigationContentDescription(h70.l.close_button);
        getToolbar().getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.activities.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.onBackPressed();
            }
        });
        if (savedInstanceState != null) {
            this.parentClass = (Class) savedInstanceState.getSerializable(STATE_PARENT_CLASS);
            this.confirmEnabled = savedInstanceState.getBoolean(STATE_CONFIRM_ENABLED);
            this.previousHeaderHeight = savedInstanceState.getInt(STATE_PREVIOUS_HEADER_HEIGHT, 0);
            onBackStackChanged();
        }
        getSupportFragmentManager().m(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDismiss() {
        trackDismiss();
        com.disney.wdpro.facility.flex.u.b(this);
        if (getParentActivityIntent() != null) {
            dismissWithParentActivity();
        } else {
            supportFinishAfterTransition();
        }
    }

    @Override // com.disney.wdpro.support.views.DisneySlidingUpPanelLayout.d
    @Deprecated(message = "This is no longer used")
    public void onPanelSlide(@Nullable View panel, float slideOffset) {
    }

    @Override // com.disney.wdpro.support.views.DisneySlidingUpPanelLayout.d
    @Deprecated(message = "This is no longer used")
    public void onPanelStateChanged(@Nullable View panel, @Nullable DisneySlidingUpPanelLayout.e previousState, @Nullable DisneySlidingUpPanelLayout.e newState) {
    }

    protected void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putSerializable(STATE_PARENT_CLASS, this.parentClass);
        outState.putBoolean(STATE_CONFIRM_ENABLED, this.confirmEnabled);
    }

    protected boolean overlapToolbar() {
        return false;
    }

    @Override // j70.a
    @Deprecated(message = "This was used to disable back press while confirm was on, which cannot happen since it is now a dialog")
    public void preventBackPress(boolean preventBackPress) {
    }

    public final void setContainer(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.container = frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setContentDescription(@Nullable CharSequence contentDescription) {
        getToolbar().setContentDescription(contentDescription);
        super/*android.app.Activity*/.setTitle(contentDescription);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setContentView(int layoutResID) {
        getContainer().removeAllViews();
        getLayoutInflater().inflate(layoutResID, (ViewGroup) getContainer(), true);
    }

    protected final void setDisableSlidingPanel(boolean z) {
        this.disableSlidingPanel = z;
    }

    public final void setFragmentContainer(@Nullable View view) {
        this.fragmentContainer = view;
    }

    @Deprecated(message = "This is no longer used")
    public void setHeaderOpacity(float opacity) {
    }

    public final void setNavigationDrawable(@Nullable Drawable d) {
        getToolbar().setNavigationIcon(d);
    }

    public final void setNavigationIcon(int icon) {
        getToolbar().setNavigationIcon(icon);
    }

    @Override // com.disney.wdpro.support.widget.q
    @Deprecated(message = "Use Activity.setTitle()", replaceWith = @ReplaceWith(expression = "setTitle(x)", imports = {}))
    public void setScreenTitle(@Nullable CharSequence title) {
        setTitle(title);
    }

    @Override // com.disney.wdpro.support.accessibility.a
    @Deprecated(message = "Replace with setContentDescription", replaceWith = @ReplaceWith(expression = "setContentDescription(title)", imports = {}))
    public void setScreenTitleContentDescription(@Nullable String title) {
        setContentDescription(title);
    }

    public void setScreenTitleContentDescriptionWithoutHeading(@Nullable String contentDescription) {
    }

    public final void setSnowballHeader(@Nullable SnowballHeader snowballHeader) {
        this.snowballHeader = snowballHeader;
    }

    public final void setSnowballHeaderContainer(@Nullable ViewGroup viewGroup) {
        this.snowballHeaderContainer = viewGroup;
    }

    protected final void setThirdLevelNavigationEnabled(boolean z) {
        this.thirdLevelNavigationEnabled = z;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitle(int titleId) {
        setTitle(getString(titleId));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTitleAndContentDescription(@Nullable CharSequence title, @Nullable CharSequence contentDescription) {
        getToolbar().setHeaderTitle(title);
        getToolbar().setContentDescription(contentDescription);
        if (contentDescription != null) {
            title = contentDescription;
        }
        super/*android.app.Activity*/.setTitle(title);
    }

    public final void setToolbar(@NotNull SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<set-?>");
        this.toolbar = snowballHeader;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void showConfirmPanel() {
        j70.b bVar = this.actionListener;
        if (bVar != null) {
            bVar.onPanelOpened();
        }
        String string = getString(h70.l.are_you_sure);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(h70.l.dialog_cancel);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(h70.l.dialog_leave);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        new AlertDialog.Builder(this).setMessage(com.disney.wdpro.commons.utils.m.a(string)).setNegativeButton(com.disney.wdpro.commons.utils.m.a(string2), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.activities.i
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                k.showConfirmPanel$lambda$0(this.a, dialogInterface, i);
            }
        }).setPositiveButton(com.disney.wdpro.commons.utils.m.a(string3), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.support.activities.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                k.showConfirmPanel$lambda$1(this.a, dialogInterface, i);
            }
        }).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showDismissNavigation() {
        setNavigationDrawable(new r70.a((Context) this, h70.f.peptasia, h70.l.icon_close, 17.0f, (Integer) null, 16, (DefaultConstructorMarker) null));
    }

    @Override // com.disney.wdpro.support.widget.q
    public void showHeader() {
        AnimatorSet animatorSet = this.headerAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ViewGroup viewGroup = this.snowballHeaderContainer;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            AnimatorSet animatorSetB = com.disney.wdpro.facility.flex.d.b(this.snowballHeaderContainer, new c(), this.fragmentContainer);
            animatorSetB.start();
            this.headerAnimation = animatorSetB;
        }
    }

    @Deprecated(message = "This is no longer used")
    public void showHeaderDivider() {
    }

    @JvmOverloads
    public final void showHeaderNoAnimation() {
        showHeaderNoAnimation$default(this, false, 1, null);
    }

    @Deprecated(message = "This is no longer used")
    public void showHeaderTitle() {
    }

    @Deprecated(message = "You can safely use Android's parent definitions for up navigation instead")
    protected void supportThirdLevelNavigation(@NotNull Class<?> parentActivityClass) {
        Intrinsics.checkNotNullParameter(parentActivityClass, "parentActivityClass");
        this.parentClass = parentActivityClass;
        this.thirdLevelNavigationEnabled = true;
    }

    protected void trackDismiss() {
        ((com.disney.wdpro.commons.d) this).analyticsHelper.e(TrackActions.DISMISS_ACTION, new Map.Entry[0]);
    }

    protected final void useThirdLevelAnimationsOnExit() {
        setThirdLevelEntryExitAnimations();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitle(@Nullable CharSequence title) {
        getToolbar().setHeaderTitle(title);
        if (getToolbar().getContentDescription() == null) {
            super/*android.app.Activity*/.setTitle(title);
        }
    }

    @JvmOverloads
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

    public void setContentView(@Nullable View view) {
        getContainer().removeAllViews();
        getContainer().addView(view);
    }

    public void setContentView(@Nullable View view, @Nullable ViewGroup.LayoutParams params) {
        getContainer().removeAllViews();
        getContainer().addView(view, params);
    }
}
