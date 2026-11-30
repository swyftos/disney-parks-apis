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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000 <2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u00ad\u0001B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u0019\u0010\u0018\u001a\u00020\f2\b\b\u0001\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0011H\u0016¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\u000eJ\u000f\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010\u000eJ%\u0010)\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010'*\u0004\u0018\u00010\u001a2\u0006\u0010(\u001a\u00020\u0016H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u0016H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00108\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\fH\u0016¢\u0006\u0004\b:\u0010\u000eJ\u0019\u0010;\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b;\u0010\u0014J\u000f\u0010<\u001a\u00020\fH\u0016¢\u0006\u0004\b<\u0010\u000eJ\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\f2\u0006\u0010@\u001a\u00020\u0016H\u0016¢\u0006\u0004\bA\u0010\u0019J\u0019\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bE\u0010FJ\u0011\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\fH\u0016¢\u0006\u0004\bJ\u0010\u000eJ\u000f\u0010K\u001a\u00020\u0007H\u0016¢\u0006\u0004\bK\u0010LJ\u0011\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\fH\u0016¢\u0006\u0004\bP\u0010\u000eJ\u0015\u0010S\u001a\u00020\f2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020\f¢\u0006\u0004\bU\u0010\u000eJ\r\u0010V\u001a\u00020\f¢\u0006\u0004\bV\u0010\u000eJ\u0019\u0010Y\u001a\u00020\f2\b\u0010X\u001a\u0004\u0018\u00010WH\u0016¢\u0006\u0004\bY\u0010ZJ-\u0010]\u001a\u00020\f2\b\b\u0001\u00107\u001a\u00020\u00162\b\b\u0001\u0010[\u001a\u00020\u00162\b\b\u0001\u0010\\\u001a\u00020\u0016H\u0017¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020\f2\u0006\u0010_\u001a\u00020\u0007H\u0017¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\fH\u0016¢\u0006\u0004\ba\u0010\u000eJ\u000f\u0010b\u001a\u00020\fH\u0016¢\u0006\u0004\bb\u0010\u000eJ\u000f\u0010c\u001a\u00020\fH\u0004¢\u0006\u0004\bc\u0010\u000eJ\u000f\u0010d\u001a\u00020\fH\u0014¢\u0006\u0004\bd\u0010\u000eJ\u000f\u0010e\u001a\u00020\fH\u0014¢\u0006\u0004\be\u0010\u000eJ\u000f\u0010f\u001a\u00020\fH\u0004¢\u0006\u0004\bf\u0010\u000eJ#\u0010h\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u0001062\b\u0010g\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\bh\u0010iJ\u0019\u0010k\u001a\u00020\f2\b\b\u0001\u0010j\u001a\u00020\u0016H\u0016¢\u0006\u0004\bk\u0010\u0019J\u000f\u0010l\u001a\u00020\fH\u0016¢\u0006\u0004\bl\u0010\u000eJ\u000f\u0010m\u001a\u00020\fH\u0016¢\u0006\u0004\bm\u0010\u000eJ\u000f\u0010n\u001a\u00020\fH\u0016¢\u0006\u0004\bn\u0010\u000eJ\u0019\u0010q\u001a\u00020\f2\b\u0010p\u001a\u0004\u0018\u00010oH\u0016¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020\fH\u0016¢\u0006\u0004\bs\u0010\u000eJ\u000f\u0010t\u001a\u00020\fH\u0016¢\u0006\u0004\bt\u0010\u000eJ\u0017\u0010v\u001a\u00020\f2\u0006\u0010u\u001a\u00020\u0007H\u0016¢\u0006\u0004\bv\u0010`J\u000f\u0010w\u001a\u00020\fH\u0016¢\u0006\u0004\bw\u0010\u000eJ\u000f\u0010y\u001a\u00020xH\u0016¢\u0006\u0004\by\u0010zJ\u0017\u0010{\u001a\u00020\f2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b{\u00109J\u0017\u0010|\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b|\u0010\u001dR\u0018\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001b\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b|\u0010\u0085\u0001R\u0016\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0085\u0001R\u0019\u0010\u0089\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b)\u0010\u0088\u0001R\u0018\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008d\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0085\u0001R\u0019\u0010\u008f\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u0085\u0001R\u001b\u0010\u0092\u0001\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R)\u0010\u0097\u0001\u001a\u0004\u0018\u00010x8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0005\bN\u0010\u0093\u0001\u001a\u0005\b\u0094\u0001\u0010z\"\u0006\b\u0095\u0001\u0010\u0096\u0001R,\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001c\u0010£\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R)\u0010¨\u0001\u001a\u0004\u0018\u00010\u001a8\u0004@\u0004X\u0084\u000e¢\u0006\u0016\n\u0005\b>\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0005\b§\u0001\u0010\u001dR\u0018\u0010ª\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b©\u0001\u0010&R\u0017\u0010«\u0001\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bH\u0010&R\u0017\u0010¬\u0001\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bJ\u0010&¨\u0006®\u0001"}, d2 = {"Landroidx/appcompat/app/v;", "Lcom/disney/wdpro/support/activities/n;", "Landroidx/appcompat/app/g;", "Lcom/disney/wdpro/support/activities/l;", "Lcom/disney/wdpro/commons/d;", "activity", "delegate", "", "useThirdLevelAnimation", "overlapToolbar", "<init>", "(Lcom/disney/wdpro/commons/d;Landroidx/appcompat/app/g;ZZ)V", "", "b0", "()V", "c0", "i0", "Landroid/os/Bundle;", "savedInstanceState", "C", "(Landroid/os/Bundle;)V", "onBackStackChanged", "", "layoutResID", "M", "(I)V", "Landroid/view/View;", "view", "N", "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "O", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "f", "outState", "G", "F", "I", "T", "id", "n", "(I)Landroid/view/View;", "featureId", "L", "(I)Z", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "S", "(Landroidx/appcompat/widget/Toolbar;)V", "Landroid/content/res/Configuration;", "newConfig", "B", "(Landroid/content/res/Configuration;)V", "", "title", "U", "(Ljava/lang/CharSequence;)V", "H", "E", "z", "Landroid/view/MenuInflater;", "v", "()Landroid/view/MenuInflater;", "mode", "Q", "Landroidx/appcompat/view/b$a;", "callback", "Landroidx/appcompat/view/b;", "V", "(Landroidx/appcompat/view/b$a;)Landroidx/appcompat/view/b;", "Landroidx/appcompat/app/a;", "x", "()Landroidx/appcompat/app/a;", "y", "g", "()Z", "Landroidx/appcompat/app/b;", "s", "()Landroidx/appcompat/app/b;", "D", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "g0", "(Lcom/disney/wdpro/analytics/k;)V", "d0", "e0", "Lj70/b;", "panelActions", "attachActionListener", "(Lj70/b;)V", "yesCancelButtonText", "noButtonText", "changeConfirmPanelTexts", "(III)V", "preventBackPress", "(Z)V", "enableConfirmPanel", "disableConfirmPanel", "j0", "f0", "m0", "n0", "contentDescription", "setTitleAndContentDescription", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "icon", "setNavigationIcon", "showDismissNavigation", "hideDismissNavigation", "hideToolbarBackground", "Landroid/graphics/drawable/Drawable;", "d", "setNavigationDrawable", "(Landroid/graphics/drawable/Drawable;)V", "hideHeader", "hideHeaderNoAnimation", "focusTitleForAccessibility", "showHeaderNoAnimation", "showHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getToolbar", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "c", "l", "j", "Lcom/disney/wdpro/commons/d;", "getActivity", "()Lcom/disney/wdpro/commons/d;", "k", "Landroidx/appcompat/app/g;", "getDelegate", "()Landroidx/appcompat/app/g;", "Z", "m", "Landroid/widget/FrameLayout;", "Landroid/widget/FrameLayout;", "container", "o", "Lcom/disney/wdpro/analytics/k;", "p", "confirmEnabled", "q", "disableAutoStackNavigation", "r", "Lj70/b;", "actionListener", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "snowballHeader", "Landroid/view/ViewGroup;", "t", "Landroid/view/ViewGroup;", "getSnowballHeaderContainer", "()Landroid/view/ViewGroup;", "setSnowballHeaderContainer", "(Landroid/view/ViewGroup;)V", "snowballHeaderContainer", "Landroid/animation/AnimatorSet;", "u", "Landroid/animation/AnimatorSet;", "headerAnimation", "Landroid/view/View;", "getFragmentContainer", "()Landroid/view/View;", "setFragmentContainer", "fragmentContainer", "w", "previousHeaderHeight", "finishExitAnimation", "finishEnterAnimation", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
    private j70.b actionListener;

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
            com.disney.wdpro.support.activities.n.o(v.this, false, 1, (Object) null);
        }
    }

    public v(@NotNull com.disney.wdpro.commons.d dVar, @NotNull g gVar, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(gVar, "delegate");
        this.activity = dVar;
        this.delegate = gVar;
        this.useThirdLevelAnimation = z5;
        this.overlapToolbar = z6;
        this.finishExitAnimation = h70.a.pull_down_to_bottom;
        this.finishEnterAnimation = h70.a.do_nothing;
    }

    private final void b0() {
        if (this.activity.getParentActivityIntent() != null) {
            n0();
            disableConfirmPanel();
        }
        f0();
    }

    private final void c0() {
        Intent parentActivityIntent = this.activity.getParentActivityIntent();
        Intrinsics.checkNotNull(parentActivityIntent);
        parentActivityIntent.setFlags(603979776);
        this.activity.startActivity(parentActivityIntent);
        d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h0(v vVar, View view) {
        vVar.e0();
    }

    private final void i0() {
        this.finishExitAnimation = h70.a.slide_out_to_right;
        this.finishEnterAnimation = h70.a.slide_in_from_left;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(v vVar, DialogInterface dialogInterface, int i6) {
        j70.b bVar = vVar.actionListener;
        if (bVar != null) {
            bVar.onNoReturn();
        }
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(v vVar, DialogInterface dialogInterface, int i6) {
        j70.b bVar = vVar.actionListener;
        if (bVar != null) {
            bVar.onYesCancel();
        }
        j70.b bVar2 = vVar.actionListener;
        if (bVar2 != null) {
            bVar2.onPanelClosed();
        }
        vVar.b0();
    }

    @Override // androidx.appcompat.app.g
    public void B(@Nullable Configuration newConfig) {
        this.delegate.B(newConfig);
    }

    @Override // androidx.appcompat.app.g
    public void C(@Nullable Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            this.confirmEnabled = savedInstanceState.getBoolean("confirm_enabled");
            this.previousHeaderHeight = savedInstanceState.getInt("previous_header_height", 0);
            onBackStackChanged();
        }
        this.activity.getSupportFragmentManager().m(this);
        if (this.useThirdLevelAnimation) {
            n0();
        }
    }

    @Override // androidx.appcompat.app.g
    public void D() {
        this.delegate.D();
    }

    @Override // androidx.appcompat.app.g
    public void E(@Nullable Bundle savedInstanceState) {
        this.delegate.E(savedInstanceState);
    }

    @Override // androidx.appcompat.app.g
    public void F() {
        this.delegate.F();
    }

    @Override // androidx.appcompat.app.g
    public void G(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        this.delegate.G(outState);
        outState.putBoolean("confirm_enabled", this.confirmEnabled);
    }

    @Override // androidx.appcompat.app.g
    public void H() {
        this.delegate.H();
    }

    @Override // androidx.appcompat.app.g
    public void I() {
        this.delegate.I();
    }

    @Override // androidx.appcompat.app.g
    public boolean L(int featureId) {
        return this.delegate.L(featureId);
    }

    @Override // androidx.appcompat.app.g
    public void M(int layoutResID) {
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
        this.delegate.M(layoutResID);
        d dVar3 = this.activity;
        if (dVar3 == null) {
            dVar3 = null;
        }
        if (dVar3 != null) {
            View viewFindViewById = dVar3.findViewById(h70.g.container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.container = (FrameLayout) viewFindViewById;
            this.fragmentContainer = dVar3.findViewById(h70.g.fragment_container);
            this.snowballHeader = dVar3.findViewById(h70.g.toolbar);
            this.snowballHeaderContainer = (ViewGroup) dVar3.findViewById(h70.g.toolbar_container);
        }
        d dVar4 = this.activity;
        if (dVar4 == null) {
            dVar4 = null;
        }
        if (dVar4 != null && (snowballHeaderFindViewById3 = dVar4.findViewById(h70.g.snowball_header)) != null && (dividerView = snowballHeaderFindViewById3.getDividerView()) != null) {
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
        if (this.activity.getSupportFragmentManager().x0() != 0 || this.useThirdLevelAnimation) {
            hideDismissNavigation();
        } else {
            showDismissNavigation();
        }
        d dVar5 = this.activity;
        if (dVar5 == null) {
            dVar5 = null;
        }
        if (dVar5 != null && (snowballHeaderFindViewById2 = dVar5.findViewById(h70.g.toolbar)) != null && (toolbar2 = snowballHeaderFindViewById2.getToolbar()) != null) {
            toolbar2.setNavigationContentDescription(h70.l.close_button);
        }
        com.disney.wdpro.commons.d dVar6 = this.activity;
        dVar = dVar6 != null ? dVar6 : null;
        if (dVar == null || (snowballHeaderFindViewById = dVar.findViewById(h70.g.toolbar)) == null || (toolbar = snowballHeaderFindViewById.getToolbar()) == null) {
            return;
        }
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.app.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v.h0(this.f1010a, view);
            }
        });
    }

    @Override // androidx.appcompat.app.g
    public void N(@Nullable View view) {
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
    public void O(@Nullable View view, @Nullable ViewGroup.LayoutParams params) {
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
    public void Q(int mode) {
        this.delegate.Q(mode);
    }

    @Override // androidx.appcompat.app.g
    public void S(@Nullable Toolbar toolbar) {
        this.delegate.S(toolbar);
    }

    @Override // androidx.appcompat.app.g
    public void U(@Nullable CharSequence title) {
        this.delegate.U(title);
    }

    @Override // androidx.appcompat.app.g
    @Nullable
    public androidx.appcompat.view.b V(@NotNull androidx.appcompat.view.b.a callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return this.delegate.V(callback);
    }

    public void attachActionListener(@Nullable j70.b panelActions) {
        this.actionListener = panelActions;
    }

    public void c(@NotNull CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        getToolbar().setHeaderTitle(title);
    }

    @Deprecated(message = "I was told we don't really support this now and all text will be the same")
    public void changeConfirmPanelTexts(int title, int yesCancelButtonText, int noButtonText) {
    }

    public final void d0() {
        if (this.activity.getParentActivityIntent() != null) {
            this.activity.overridePendingTransition(h70.a.do_nothing, h70.a.pull_down_to_bottom);
        } else {
            this.activity.overridePendingTransition(this.finishEnterAnimation, this.finishExitAnimation);
        }
    }

    public void disableConfirmPanel() {
        this.confirmEnabled = false;
    }

    public final void e0() {
        if (this.confirmEnabled) {
            j0();
        } else {
            if (this.activity.getSupportFragmentManager().l1()) {
                return;
            }
            b0();
        }
    }

    public void enableConfirmPanel() {
        this.confirmEnabled = true;
    }

    @Override // androidx.appcompat.app.g
    public void f(@Nullable View view, @Nullable ViewGroup.LayoutParams params) {
        FrameLayout frameLayout = this.container;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            frameLayout = null;
        }
        if (frameLayout.getChildCount() == 1) {
            O(view, params);
        } else {
            this.delegate.f(view, params);
        }
    }

    protected void f0() {
        m0();
        com.disney.wdpro.support.util.u.b(this.activity);
        if (this.activity.getParentActivityIntent() != null) {
            c0();
        } else {
            this.activity.supportFinishAfterTransition();
        }
    }

    @Override // androidx.appcompat.app.g
    public boolean g() {
        return this.delegate.g();
    }

    public final void g0(@NotNull com.disney.wdpro.analytics.k analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
    }

    @NotNull
    public SnowballHeader getToolbar() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            return snowballHeader;
        }
        throw new UnsupportedOperationException("Unexpected snowballHeader not set!");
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
        AnimatorSet animatorSetA = com.disney.wdpro.support.util.d.a(this.snowballHeaderContainer, new b(), new View[]{this.fragmentContainer});
        animatorSetA.start();
        this.headerAnimation = animatorSetA;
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
            toolbar.setBackgroundColor(androidx.core.content.a.getColor(this.activity, h70.c.transparent));
        }
        ViewGroup viewGroup = this.snowballHeaderContainer;
        if (viewGroup != null) {
            viewGroup.setStateListAnimator(null);
        }
    }

    protected final void j0() {
        j70.b bVar = this.actionListener;
        if (bVar != null) {
            bVar.onPanelOpened();
        }
        FrameLayout frameLayout = this.container;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
            frameLayout = null;
        }
        String string = frameLayout.getContext().getString(h70.l.dialog_leave);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        FrameLayout frameLayout3 = this.container;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("container");
        } else {
            frameLayout2 = frameLayout3;
        }
        String string2 = frameLayout2.getContext().getString(h70.l.are_you_sure);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        new AlertDialog.Builder(this.activity).setMessage(com.disney.wdpro.commons.utils.m.a(string2)).setNegativeButton(h70.l.dialog_cancel, new DialogInterface.OnClickListener() { // from class: androidx.appcompat.app.t
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i6) {
                v.k0(this.f1011a, dialogInterface, i6);
            }
        }).setPositiveButton(com.disney.wdpro.commons.utils.m.a(string), new DialogInterface.OnClickListener() { // from class: androidx.appcompat.app.u
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i6) {
                v.l0(this.f1012a, dialogInterface, i6);
            }
        }).show();
    }

    public void l(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getToolbar().addRightView(view);
    }

    protected void m0() {
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        if (kVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
            kVar = null;
        }
        kVar.e("Dismiss", new Map.Entry[0]);
    }

    @Override // androidx.appcompat.app.g
    @Nullable
    public <T extends View> T n(int id) {
        return (T) this.delegate.n(id);
    }

    protected final void n0() {
        i0();
    }

    public void onBackStackChanged() {
        if (this.disableAutoStackNavigation) {
            return;
        }
        com.disney.wdpro.support.util.u.h(this.activity.getWindow());
    }

    @Deprecated(message = "This was used to disable back press while confirm was on, which cannot happen since it is now a dialog")
    public void preventBackPress(boolean preventBackPress) {
    }

    @Override // androidx.appcompat.app.g
    @Nullable
    public androidx.appcompat.app.b s() {
        return this.delegate.s();
    }

    public void setNavigationDrawable(@Nullable Drawable d6) {
        SnowballHeader snowballHeaderFindViewById;
        d dVar = this.activity;
        if (dVar == null) {
            dVar = null;
        }
        if (dVar == null || (snowballHeaderFindViewById = dVar.findViewById(h70.g.toolbar)) == null) {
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
        if (dVar == null || (snowballHeaderFindViewById = dVar.findViewById(h70.g.toolbar)) == null) {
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
        if (dVar != null && (snowballHeaderFindViewById2 = dVar.findViewById(h70.g.toolbar)) != null) {
            snowballHeaderFindViewById2.setHeaderTitle(title);
        }
        d dVar2 = this.activity;
        d dVar3 = dVar2 != null ? dVar2 : null;
        if (dVar3 != null && (snowballHeaderFindViewById = dVar3.findViewById(h70.g.toolbar)) != null) {
            snowballHeaderFindViewById.setContentDescription(contentDescription);
        }
        g gVar = this.delegate;
        if (contentDescription != null) {
            title = contentDescription;
        }
        gVar.U(title);
    }

    public void showDismissNavigation() {
        setNavigationDrawable(new r70.a(this.activity, h70.f.peptasia, h70.l.icon_close, 17.0f, (Integer) null, 16, (DefaultConstructorMarker) null));
    }

    public void showHeader() {
        AnimatorSet animatorSet = this.headerAnimation;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ViewGroup viewGroup = this.snowballHeaderContainer;
        if (viewGroup == null || viewGroup.getVisibility() != 0) {
            AnimatorSet animatorSetB = com.disney.wdpro.support.util.d.b(this.snowballHeaderContainer, new c(), new View[]{this.fragmentContainer});
            animatorSetB.start();
            this.headerAnimation = animatorSetB;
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
    @NotNull
    public MenuInflater v() {
        MenuInflater menuInflaterV = this.delegate.v();
        Intrinsics.checkNotNullExpressionValue(menuInflaterV, "getMenuInflater(...)");
        return menuInflaterV;
    }

    @Override // androidx.appcompat.app.g
    @Nullable
    public a x() {
        return this.delegate.x();
    }

    @Override // androidx.appcompat.app.g
    public void y() {
        this.delegate.y();
    }

    @Override // androidx.appcompat.app.g
    public void z() {
        this.delegate.z();
    }
}
