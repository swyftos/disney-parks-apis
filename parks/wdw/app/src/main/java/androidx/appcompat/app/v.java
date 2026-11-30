package androidx.appcompat.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.android.material.appbar.AppBarLayout;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000 42\u00020\u00012\u00020\u00022\u00020\u0003:\u0002«\u0001B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u0019\u0010\u0018\u001a\u00020\f2\b\b\u0001\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\u000eJ\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010\u000eJ%\u0010)\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010'*\u0004\u0018\u00010\u001a2\u0006\u0010(\u001a\u00020\u0016H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u0016H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00108\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\fH\u0016¢\u0006\u0004\b:\u0010\u000eJ\u0019\u0010;\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b;\u0010\u0014J\u000f\u0010<\u001a\u00020\fH\u0016¢\u0006\u0004\b<\u0010\u000eJ\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\f2\u0006\u0010@\u001a\u00020\u0016H\u0016¢\u0006\u0004\bA\u0010\u0019J\u0019\u0010'\u001a\u0004\u0018\u00010D2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\b'\u0010EJ\u0011\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\fH\u0016¢\u0006\u0004\bI\u0010\u000eJ\u000f\u0010J\u001a\u00020\u0007H\u0016¢\u0006\u0004\bJ\u0010KJ\u0011\u0010M\u001a\u0004\u0018\u00010LH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\fH\u0016¢\u0006\u0004\bO\u0010\u000eJ\u0015\u0010R\u001a\u00020\f2\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bR\u0010SJ\r\u0010T\u001a\u00020\f¢\u0006\u0004\bT\u0010\u000eJ\r\u0010U\u001a\u00020\f¢\u0006\u0004\bU\u0010\u000eJ\u0019\u0010X\u001a\u00020\f2\b\u0010W\u001a\u0004\u0018\u00010VH\u0016¢\u0006\u0004\bX\u0010YJ-\u0010\\\u001a\u00020\f2\b\b\u0001\u00107\u001a\u00020\u00162\b\b\u0001\u0010Z\u001a\u00020\u00162\b\b\u0001\u0010[\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\\\u0010]J\u0017\u0010^\u001a\u00020\f2\u0006\u0010^\u001a\u00020\u0007H\u0017¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020\fH\u0016¢\u0006\u0004\b`\u0010\u000eJ\u000f\u0010a\u001a\u00020\fH\u0016¢\u0006\u0004\ba\u0010\u000eJ\u000f\u0010b\u001a\u00020\fH\u0004¢\u0006\u0004\bb\u0010\u000eJ\u000f\u0010c\u001a\u00020\fH\u0014¢\u0006\u0004\bc\u0010\u000eJ\u000f\u0010d\u001a\u00020\fH\u0014¢\u0006\u0004\bd\u0010\u000eJ\u000f\u0010e\u001a\u00020\fH\u0004¢\u0006\u0004\be\u0010\u000eJ#\u0010g\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u0001062\b\u0010f\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\bg\u0010hJ\u0019\u0010j\u001a\u00020\f2\b\b\u0001\u0010i\u001a\u00020\u0016H\u0016¢\u0006\u0004\bj\u0010\u0019J\u000f\u0010k\u001a\u00020\fH\u0016¢\u0006\u0004\bk\u0010\u000eJ\u000f\u0010l\u001a\u00020\fH\u0016¢\u0006\u0004\bl\u0010\u000eJ\u000f\u0010m\u001a\u00020\fH\u0016¢\u0006\u0004\bm\u0010\u000eJ\u0019\u0010p\u001a\u00020\f2\b\u0010o\u001a\u0004\u0018\u00010nH\u0016¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020\fH\u0016¢\u0006\u0004\br\u0010\u000eJ\u000f\u0010s\u001a\u00020\fH\u0016¢\u0006\u0004\bs\u0010\u000eJ\u0017\u0010u\u001a\u00020\f2\u0006\u0010t\u001a\u00020\u0007H\u0016¢\u0006\u0004\bu\u0010_J\u000f\u0010v\u001a\u00020\fH\u0016¢\u0006\u0004\bv\u0010\u000eJ\u000f\u0010x\u001a\u00020wH\u0016¢\u0006\u0004\bx\u0010yJ\u0017\u0010z\u001a\u00020\f2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\bz\u00109J\u0017\u0010{\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b{\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001b\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\rR\u0015\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010\rR\u001a\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0017\u0010\u008b\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010\rR\u0018\u0010\u008d\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010\rR\u001b\u0010\u0090\u0001\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R)\u0010\u0095\u0001\u001a\u0004\u0018\u00010w8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0005\b>\u0010\u0091\u0001\u001a\u0005\b\u0092\u0001\u0010y\"\u0006\b\u0093\u0001\u0010\u0094\u0001R,\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001b\u0010 \u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bG\u0010\u009f\u0001R)\u0010¥\u0001\u001a\u0004\u0018\u00010\u001a8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0005\bz\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0005\b¤\u0001\u0010\u001dR\u0018\u0010§\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bI\u0010¦\u0001R\u0018\u0010¨\u0001\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\b<\u0010¦\u0001R\u0019\u0010ª\u0001\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b©\u0001\u0010¦\u0001¨\u0006¬\u0001"}, d2 = {"Landroidx/appcompat/app/v;", "Lcom/disney/wdpro/support/activities/n;", "Landroidx/appcompat/app/g;", "Lcom/disney/wdpro/support/activities/l;", "Lcom/disney/wdpro/commons/d;", "activity", "delegate", "", "useThirdLevelAnimation", "overlapToolbar", "<init>", "(Lcom/disney/wdpro/commons/d;Landroidx/appcompat/app/g;ZZ)V", "", "Z", "()V", "a0", "g0", "Landroid/os/Bundle;", "savedInstanceState", "A", "(Landroid/os/Bundle;)V", "onBackStackChanged", "", "layoutResID", "K", "(I)V", "Landroid/view/View;", "view", "L", "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "M", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "e", "outState", "E", "D", "G", "T", "id", "l", "(I)Landroid/view/View;", "featureId", "J", "(I)Z", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Q", "(Landroidx/appcompat/widget/Toolbar;)V", "Landroid/content/res/Configuration;", "newConfig", "z", "(Landroid/content/res/Configuration;)V", "", "title", "S", "(Ljava/lang/CharSequence;)V", "F", "C", "x", "Landroid/view/MenuInflater;", "s", "()Landroid/view/MenuInflater;", "mode", "O", "Landroidx/appcompat/view/b$a;", "callback", "Landroidx/appcompat/view/b;", "(Landroidx/appcompat/view/b$a;)Landroidx/appcompat/view/b;", "Landroidx/appcompat/app/a;", "u", "()Landroidx/appcompat/app/a;", "w", "f", "()Z", "Landroidx/appcompat/app/b;", "p", "()Landroidx/appcompat/app/b;", "B", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "e0", "(Lcom/disney/wdpro/analytics/k;)V", "b0", "c0", "Lj80/b;", "panelActions", "attachActionListener", "(Lj80/b;)V", "yesCancelButtonText", "noButtonText", "changeConfirmPanelTexts", "(III)V", "preventBackPress", "(Z)V", "enableConfirmPanel", "disableConfirmPanel", "i0", "d0", "l0", "m0", "contentDescription", "setTitleAndContentDescription", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "icon", "setNavigationIcon", "showDismissNavigation", "hideDismissNavigation", "hideToolbarBackground", "Landroid/graphics/drawable/Drawable;", "d", "setNavigationDrawable", "(Landroid/graphics/drawable/Drawable;)V", "hideHeader", "hideHeaderNoAnimation", "focusTitleForAccessibility", "showHeaderNoAnimation", "showHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getToolbar", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "v", "h0", "j", "Lcom/disney/wdpro/commons/d;", "getActivity", "()Lcom/disney/wdpro/commons/d;", "k", "Landroidx/appcompat/app/g;", "getDelegate", "()Landroidx/appcompat/app/g;", "m", "Landroid/widget/FrameLayout;", "n", "Landroid/widget/FrameLayout;", "container", "o", "Lcom/disney/wdpro/analytics/k;", "confirmEnabled", "q", "disableAutoStackNavigation", "r", "Lj80/b;", "actionListener", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "snowballHeader", "Landroid/view/ViewGroup;", "t", "Landroid/view/ViewGroup;", "getSnowballHeaderContainer", "()Landroid/view/ViewGroup;", "setSnowballHeaderContainer", "(Landroid/view/ViewGroup;)V", "snowballHeaderContainer", "Landroid/animation/AnimatorSet;", "Landroid/animation/AnimatorSet;", "headerAnimation", "Landroid/view/View;", "getFragmentContainer", "()Landroid/view/View;", "setFragmentContainer", "fragmentContainer", "I", "previousHeaderHeight", "finishExitAnimation", "y", "finishEnterAnimation", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class v extends g implements com.disney.wdpro.support.activities.n, com.disney.wdpro.support.activities.l {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final com.disney.wdpro.commons.d activity;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final g delegate;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final boolean useThirdLevelAnimation;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final boolean overlapToolbar;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private FrameLayout container;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private com.disney.wdpro.analytics.k analyticsHelper;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean confirmEnabled;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean disableAutoStackNavigation;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j80.b actionListener;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private SnowballHeader snowballHeader;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ViewGroup snowballHeaderContainer;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private AnimatorSet headerAnimation;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private View fragmentContainer;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int previousHeaderHeight;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int finishExitAnimation;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int finishEnterAnimation;
    public static final int A = 8;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/appcompat/app/v$b", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            v.this.hideHeaderNoAnimation();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/appcompat/app/v$c", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            com.disney.wdpro.support.activities.n.o0(v.this, false, 1, (Object) null);
        }
    }

    public v(@NotNull com.disney.wdpro.commons.d dVar, @NotNull g gVar, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(gVar, "delegate");
        this.activity = dVar;
        this.delegate = gVar;
        this.useThirdLevelAnimation = z5;
        this.overlapToolbar = z6;
        this.finishExitAnimation = h80.a.pull_down_to_bottom;
        this.finishEnterAnimation = h80.a.do_nothing;
    }

    private final void Z() {
        if (this.activity.getParentActivityIntent() != null) {
            m0();
            disableConfirmPanel();
        }
        d0();
    }

    private final void a0() {
        Intent parentActivityIntent = this.activity.getParentActivityIntent();
        Intrinsics.checkNotNull(parentActivityIntent);
        parentActivityIntent.setFlags(603979776);
        this.activity.startActivity(parentActivityIntent);
        b0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(v vVar, View view) {
        vVar.c0();
    }

    private final void g0() {
        this.finishExitAnimation = h80.a.slide_out_to_right;
        this.finishEnterAnimation = h80.a.slide_in_from_left;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(v vVar, DialogInterface dialogInterface, int i6) {
        j80.b bVar = vVar.actionListener;
        if (bVar != null) {
            bVar.onNoReturn();
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(v vVar, DialogInterface dialogInterface, int i6) {
        j80.b bVar = vVar.actionListener;
        if (bVar != null) {
            bVar.onYesCancel();
        }
        j80.b bVar2 = vVar.actionListener;
        if (bVar2 != null) {
            bVar2.onPanelClosed();
        }
        vVar.Z();
    }

    @Override // androidx.appcompat.app.g
    public void A(@Nullable Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            this.confirmEnabled = savedInstanceState.getBoolean("confirm_enabled");
            this.previousHeaderHeight = savedInstanceState.getInt("previous_header_height", 0);
            onBackStackChanged();
        }
        this.activity.getSupportFragmentManager().m(this);
        if (this.useThirdLevelAnimation) {
            m0();
        }
    }

    @Override // androidx.appcompat.app.g
    public void B() {
        this.delegate.B();
    }

    @Override // androidx.appcompat.app.g
    public void C(@Nullable Bundle savedInstanceState) {
        this.delegate.C(savedInstanceState);
    }

    @Override // androidx.appcompat.app.g
    public void D() {
        this.delegate.D();
    }

    @Override // androidx.appcompat.app.g
    public void E(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        this.delegate.E(outState);
        outState.putBoolean("confirm_enabled", this.confirmEnabled);
    }

    @Override // androidx.appcompat.app.g
    public void F() {
        this.delegate.F();
    }

    @Override // androidx.appcompat.app.g
    public void G() {
        this.delegate.G();
    }

    @Override // androidx.appcompat.app.g
    public boolean J(int featureId) {
        return this.delegate.J(featureId);
    }

    @Override // androidx.appcompat.app.g
    public void K(int layoutResID) {
        SnowballHeader snowballHeaderFindViewById;
        Toolbar toolbar;
        SnowballHeader snowballHeaderFindViewById2;
        Toolbar toolbar2;
        SnowballHeader snowballHeaderFindViewById3;
        View dividerView;
        FrameLayout frameLayout = this.container;
        com.disney.wdpro.commons.d dVar = null;
        if (frameLayout != null) {
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                frameLayout = null;
            }
            frameLayout.removeAllViews();
            LayoutInflater layoutInflater = this.activity.getLayoutInflater();
            com.disney.wdpro.commons.d dVar2 = this.container;
            if (dVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
            } else {
                dVar = dVar2;
            }
            layoutInflater.inflate(layoutResID, (ViewGroup) dVar, true);
            return;
        }
        this.delegate.K(layoutResID);
        d dVar3 = this.activity;
        if (dVar3 == null) {
            dVar3 = null;
        }
        if (dVar3 != null) {
            View viewFindViewById = dVar3.findViewById(h80.g.container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.container = (FrameLayout) viewFindViewById;
            this.fragmentContainer = dVar3.findViewById(h80.g.fragment_container);
            this.snowballHeader = dVar3.findViewById(h80.g.toolbar);
            this.snowballHeaderContainer = (ViewGroup) dVar3.findViewById(h80.g.toolbar_container);
        }
        d dVar4 = this.activity;
        if (dVar4 == null) {
            dVar4 = null;
        }
        if (dVar4 != null && (snowballHeaderFindViewById3 = dVar4.findViewById(h80.g.snowball_header)) != null && (dividerView = snowballHeaderFindViewById3.getDividerView()) != null) {
            dividerView.setVisibility(8);
        }
        if (!this.overlapToolbar) {
            FrameLayout frameLayout2 = this.container;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("container");
                frameLayout2 = null;
            }
            ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
            CoordinatorLayout.f fVar = layoutParams instanceof CoordinatorLayout.f ? (CoordinatorLayout.f) layoutParams : null;
            if (fVar != null) {
                fVar.o(new AppBarLayout.ScrollingViewBehavior());
            }
        }
        if (this.activity.getSupportFragmentManager().y0() != 0 || this.useThirdLevelAnimation) {
            hideDismissNavigation();
        } else {
            showDismissNavigation();
        }
        d dVar5 = this.activity;
        if (dVar5 == null) {
            dVar5 = null;
        }
        if (dVar5 != null && (snowballHeaderFindViewById2 = dVar5.findViewById(h80.g.toolbar)) != null && (toolbar2 = snowballHeaderFindViewById2.getToolbar()) != null) {
            toolbar2.setNavigationContentDescription(h80.l.close_button);
        }
        com.disney.wdpro.commons.d dVar6 = this.activity;
        dVar = dVar6 != null ? dVar6 : null;
        if (dVar == null || (snowballHeaderFindViewById = dVar.findViewById(h80.g.toolbar)) == null || (toolbar = snowballHeaderFindViewById.getToolbar()) == null) {
            return;
        }
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.app.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v.f0(this.f1007a, view);
            }
        });
    }

    @Override // androidx.appcompat.app.g
    public void L(@Nullable View view) {
        FrameLayout frameLayout = this.container;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            frameLayout = null;
        }
        frameLayout.removeAllViews();
        FrameLayout frameLayout3 = this.container;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            frameLayout2 = frameLayout3;
        }
        frameLayout2.addView(view);
    }

    @Override // androidx.appcompat.app.g
    public void M(@Nullable View view, @Nullable ViewGroup.LayoutParams params) {
        FrameLayout frameLayout = this.container;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            frameLayout = null;
        }
        frameLayout.removeAllViews();
        FrameLayout frameLayout3 = this.container;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            frameLayout2 = frameLayout3;
        }
        frameLayout2.addView(view, params);
    }

    @Override // androidx.appcompat.app.g
    public void O(int mode) {
        this.delegate.O(mode);
    }

    @Override // androidx.appcompat.app.g
    public void Q(@Nullable Toolbar toolbar) {
        this.delegate.Q(toolbar);
    }

    @Override // androidx.appcompat.app.g
    public void S(@Nullable CharSequence title) {
        this.delegate.S(title);
    }

    @Override // androidx.appcompat.app.g
    @Nullable
    public androidx.appcompat.view.b T(@NotNull androidx.appcompat.view.b.a callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return this.delegate.T(callback);
    }

    public void attachActionListener(@Nullable j80.b panelActions) {
        this.actionListener = panelActions;
    }

    public final void b0() {
        if (this.activity.getParentActivityIntent() != null) {
            this.activity.overridePendingTransition(h80.a.do_nothing, h80.a.pull_down_to_bottom);
        } else {
            this.activity.overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
        }
    }

    public final void c0() {
        if (this.confirmEnabled) {
            i0();
        } else {
            if (this.activity.getSupportFragmentManager().m1()) {
                return;
            }
            Z();
        }
    }

    @Deprecated(message = "I was told we don't really support this now and all text will be the same")
    public void changeConfirmPanelTexts(int title, int yesCancelButtonText, int noButtonText) {
    }

    protected void d0() {
        l0();
        com.disney.wdpro.support.util.v.b(this.activity);
        if (this.activity.getParentActivityIntent() != null) {
            a0();
        } else {
            this.activity.supportFinishAfterTransition();
        }
    }

    public void disableConfirmPanel() {
        this.confirmEnabled = false;
    }

    @Override // androidx.appcompat.app.g
    public void e(@Nullable View view, @Nullable ViewGroup.LayoutParams params) {
        FrameLayout frameLayout = this.container;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            frameLayout = null;
        }
        if (frameLayout.getChildCount() == 1) {
            M(view, params);
        } else {
            this.delegate.e(view, params);
        }
    }

    public final void e0(@NotNull com.disney.wdpro.analytics.k analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
    }

    public void enableConfirmPanel() {
        this.confirmEnabled = true;
    }

    @Override // androidx.appcompat.app.g
    public boolean f() {
        return this.delegate.f();
    }

    @NotNull
    public SnowballHeader getToolbar() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            return snowballHeader;
        }
        throw new UnsupportedOperationException("Unexpected snowballHeader not set!");
    }

    public void h0(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getToolbar().addRightView(view);
    }

    public void hideDismissNavigation() {
        setNavigationDrawable(null);
    }

    public void hideHeader() {
        AnimatorSet animatorSet = this.headerAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ViewGroup viewGroup = this.snowballHeaderContainer;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            return;
        }
        AnimatorSet animatorSetC = com.disney.wdpro.support.util.e.c(this.snowballHeaderContainer, new b(), new View[]{this.fragmentContainer});
        animatorSetC.start();
        this.headerAnimation = animatorSetC;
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

    public void hideToolbarBackground() {
        Toolbar toolbar;
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null && (toolbar = snowballHeader.getToolbar()) != null) {
            toolbar.setBackgroundColor(androidx.core.content.a.getColor(this.activity, h80.c.transparent));
        }
        ViewGroup viewGroup = this.snowballHeaderContainer;
        if (viewGroup != null) {
            viewGroup.setStateListAnimator(null);
        }
    }

    protected final void i0() {
        j80.b bVar = this.actionListener;
        if (bVar != null) {
            bVar.onPanelOpened();
        }
        FrameLayout frameLayout = this.container;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            frameLayout = null;
        }
        String string = frameLayout.getContext().getString(h80.l.dialog_leave);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        FrameLayout frameLayout3 = this.container;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            frameLayout2 = frameLayout3;
        }
        String string2 = frameLayout2.getContext().getString(h80.l.are_you_sure);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        new AlertDialog.Builder(this.activity).setMessage(com.disney.wdpro.commons.utils.m.a(string2)).setNegativeButton(h80.l.dialog_cancel, new DialogInterface.OnClickListener() { // from class: androidx.appcompat.app.t
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i6) {
                v.j0(this.f1008a, dialogInterface, i6);
            }
        }).setPositiveButton(com.disney.wdpro.commons.utils.m.a(string), new DialogInterface.OnClickListener() { // from class: androidx.appcompat.app.u
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i6) {
                v.k0(this.f1009a, dialogInterface, i6);
            }
        }).show();
    }

    @Override // androidx.appcompat.app.g
    @Nullable
    public <T extends View> T l(int id) {
        return (T) this.delegate.l(id);
    }

    protected void l0() {
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        if (kVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
            kVar = null;
        }
        kVar.e("Dismiss", new Map.Entry[0]);
    }

    protected final void m0() {
        g0();
    }

    public void onBackStackChanged() {
        if (this.disableAutoStackNavigation) {
            return;
        }
        com.disney.wdpro.support.util.v.h(this.activity.getWindow());
    }

    @Override // androidx.appcompat.app.g
    @Nullable
    public androidx.appcompat.app.b p() {
        return this.delegate.p();
    }

    @Deprecated(message = "This was used to disable back press while confirm was on, which cannot happen since it is now a dialog")
    public void preventBackPress(boolean preventBackPress) {
    }

    @Override // androidx.appcompat.app.g
    @NotNull
    public MenuInflater s() {
        MenuInflater menuInflaterS = this.delegate.s();
        Intrinsics.checkNotNullExpressionValue(menuInflaterS, "getMenuInflater(...)");
        return menuInflaterS;
    }

    public void setNavigationDrawable(@Nullable Drawable d6) {
        SnowballHeader snowballHeaderFindViewById;
        d dVar = this.activity;
        if (dVar == null) {
            dVar = null;
        }
        if (dVar == null || (snowballHeaderFindViewById = dVar.findViewById(h80.g.toolbar)) == null) {
            return;
        }
        snowballHeaderFindViewById.setNavigationIcon(d6);
    }

    public void setNavigationIcon(int icon) {
        SnowballHeader snowballHeaderFindViewById;
        d dVar = this.activity;
        if (dVar == null) {
            dVar = null;
        }
        if (dVar == null || (snowballHeaderFindViewById = dVar.findViewById(h80.g.toolbar)) == null) {
            return;
        }
        snowballHeaderFindViewById.setNavigationIcon(icon);
    }

    public void setTitleAndContentDescription(@Nullable CharSequence title, @Nullable CharSequence contentDescription) {
        SnowballHeader snowballHeaderFindViewById;
        SnowballHeader snowballHeaderFindViewById2;
        d dVar = this.activity;
        if (dVar == null) {
            dVar = null;
        }
        if (dVar != null && (snowballHeaderFindViewById2 = dVar.findViewById(h80.g.toolbar)) != null) {
            snowballHeaderFindViewById2.setHeaderTitle(title);
        }
        d dVar2 = this.activity;
        d dVar3 = dVar2 != null ? dVar2 : null;
        if (dVar3 != null && (snowballHeaderFindViewById = dVar3.findViewById(h80.g.toolbar)) != null) {
            snowballHeaderFindViewById.setContentDescription(contentDescription);
        }
        g gVar = this.delegate;
        if (contentDescription != null) {
            title = contentDescription;
        }
        gVar.S(title);
    }

    public void showDismissNavigation() {
        setNavigationDrawable(new r80.a(this.activity, h80.f.peptasia, h80.l.icon_close, 17.0f, (Integer) null, 16, (DefaultConstructorMarker) null));
    }

    public void showHeader() {
        AnimatorSet animatorSet = this.headerAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ViewGroup viewGroup = this.snowballHeaderContainer;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            AnimatorSet animatorSetD = com.disney.wdpro.support.util.e.d(this.snowballHeaderContainer, new c(), new View[]{this.fragmentContainer});
            animatorSetD.start();
            this.headerAnimation = animatorSetD;
        }
    }

    public void showHeaderNoAnimation(boolean focusTitleForAccessibility) {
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

    @Override // androidx.appcompat.app.g
    @Nullable
    public a u() {
        return this.delegate.u();
    }

    public void v(@NotNull CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        getToolbar().setHeaderTitle(title);
    }

    @Override // androidx.appcompat.app.g
    public void w() {
        this.delegate.w();
    }

    @Override // androidx.appcompat.app.g
    public void x() {
        this.delegate.x();
    }

    @Override // androidx.appcompat.app.g
    public void z(@Nullable Configuration newConfig) {
        this.delegate.z(newConfig);
    }
}
