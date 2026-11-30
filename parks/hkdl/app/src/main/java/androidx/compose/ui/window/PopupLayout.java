package androidx.compose.ui.window;

import android.R;
import android.annotation.SuppressLint;
import android.graphics.Outline;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.k0;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.k3;
import androidx.p001lifecycle.C0328z1;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.d3;
import p008k1.k2;
import p008k1.n3;
import p008k1.o1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0006\b\u0001\u0018\u0000 @2\u00020\u00012\u00020\u0002:\u0001RBQ\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0004¢\u0006\u0004\b%\u0010\u0017J#\u0010)\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0004H\u0017¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0014¢\u0006\u0004\b-\u0010\u0017J\u000f\u0010.\u001a\u00020\u0004H\u0014¢\u0006\u0004\b.\u0010\u0017J\u001f\u00102\u001a\u00020\u00042\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/H\u0010¢\u0006\u0004\b2\u00103J7\u0010:\u001a\u00020\u00042\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020/2\u0006\u00107\u001a\u00020/2\u0006\u00108\u001a\u00020/2\u0006\u00109\u001a\u00020/H\u0010¢\u0006\u0004\b:\u0010;J\u0017\u0010>\u001a\u0002042\u0006\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b>\u0010?J5\u0010@\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b@\u0010AJ\u0015\u0010D\u001a\u00020\u00042\u0006\u0010C\u001a\u00020B¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u0004¢\u0006\u0004\bF\u0010\u0017J\u000f\u0010G\u001a\u00020\u0004H\u0001¢\u0006\u0004\bG\u0010\u0017J\r\u0010H\u001a\u00020\u0004¢\u0006\u0004\bH\u0010\u0017J\r\u0010I\u001a\u00020\u0004¢\u0006\u0004\bI\u0010\u0017J\u0019\u0010K\u001a\u0002042\b\u0010=\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020/H\u0016¢\u0006\u0004\bM\u0010NR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010OR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R \u0010d\u001a\u00020\u001f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b`\u0010a\u0012\u0004\bc\u0010\u0017\u001a\u0004\bb\u0010!R\"\u0010j\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010o\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010\u001eR/\u0010x\u001a\u0004\u0018\u00010p2\b\u0010q\u001a\u0004\u0018\u00010p8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR/\u0010C\u001a\u0004\u0018\u00010B2\b\u0010q\u001a\u0004\u0018\u00010B8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\by\u0010s\u001a\u0004\bz\u0010{\"\u0004\b|\u0010ER\u0018\u0010\u007f\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001f\u0010\u0083\u0001\u001a\u0002048FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b \u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0017\u0010\u0086\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bI\u0010\u0085\u0001R\u0017\u0010\u0089\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010\u0088\u0001R\u0017\u0010\u008c\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0018\u0010\u008b\u0001R\u001b\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bF\u0010\u008e\u0001R;\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038B@BX\u0082\u008e\u0002¢\u0006\u0016\n\u0004\b)\u0010s\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R)\u0010\u0097\u0001\u001a\u0002042\u0007\u0010\u0094\u0001\u001a\u0002048\u0014@RX\u0094\u000e¢\u0006\u000f\n\u0005\b%\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0082\u0001R\u0017\u0010\u009a\u0001\u001a\u00030\u0098\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001d\u0010\u0099\u0001R\u0017\u0010\u009d\u0001\u001a\u00020\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001¨\u0006\u009e\u0001"}, d2 = {"Landroidx/compose/ui/window/PopupLayout;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/platform/k3;", "Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/window/r;", "properties", "", "testTag", "Landroid/view/View;", "composeView", "Lu3/d;", "density", "Landroidx/compose/ui/window/q;", "initialPositionProvider", "Ljava/util/UUID;", "popupId", "Landroidx/compose/ui/window/n;", "popupLayoutHelper", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/r;Ljava/lang/String;Landroid/view/View;Lu3/d;Landroidx/compose/ui/window/q;Ljava/util/UUID;Landroidx/compose/ui/window/n;)V", "o", "()V", "p", "x", "(Landroidx/compose/ui/window/r;)V", "Lu3/t;", "layoutDirection", "t", "(Lu3/t;)V", "Landroid/view/WindowManager$LayoutParams;", "m", "()Landroid/view/WindowManager$LayoutParams;", "Lu3/p;", "getVisibleDisplayBounds", "()Lu3/p;", "s", "Lk1/t;", "parent", "content", "r", "(Lk1/t;Lkotlin/jvm/functions/Function2;)V", "a", "(Landroidx/compose/runtime/Composer;I)V", "onAttachedToWindow", "onDetachedFromWindow", "", "widthMeasureSpec", "heightMeasureSpec", "i", "(II)V", "", "changed", "left", "top", "right", "bottom", "h", "(ZIIII)V", "Landroid/view/KeyEvent;", "event", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "u", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/r;Ljava/lang/String;Lu3/t;)V", "Lu2/r;", "parentLayoutCoordinates", "w", "(Lu2/r;)V", "q", "v", "y", "n", "Landroid/view/MotionEvent;", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "setLayoutDirection", "(I)V", "Lkotlin/jvm/functions/Function0;", "b", "Landroidx/compose/ui/window/r;", "c", "Ljava/lang/String;", "getTestTag", "()Ljava/lang/String;", "setTestTag", "(Ljava/lang/String;)V", "d", "Landroid/view/View;", "e", "Landroidx/compose/ui/window/n;", "Landroid/view/WindowManager;", "f", "Landroid/view/WindowManager;", "windowManager", "g", "Landroid/view/WindowManager$LayoutParams;", "getParams$ui_release", "getParams$ui_release$annotations", "params", "Landroidx/compose/ui/window/q;", "getPositionProvider", "()Landroidx/compose/ui/window/q;", "setPositionProvider", "(Landroidx/compose/ui/window/q;)V", "positionProvider", "Lu3/t;", "getParentLayoutDirection", "()Lu3/t;", "setParentLayoutDirection", "parentLayoutDirection", "Lu3/r;", "<set-?>", "j", "Lk1/o1;", "getPopupContentSize-bOM6tXw", "()Lu3/r;", "setPopupContentSize-fhxjrPA", "(Lu3/r;)V", "popupContentSize", "k", "getParentLayoutCoordinates", "()Lu2/r;", "setParentLayoutCoordinates", "l", "Lu3/p;", "parentBounds", "Lk1/n3;", "getCanCalculatePosition", "()Z", "canCalculatePosition", "Lu3/h;", "F", "maxSupportedElevation", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "previousWindowVisibleFrame", "Landroidx/compose/runtime/snapshots/k;", "Landroidx/compose/runtime/snapshots/k;", "snapshotStateObserver", "", "Ljava/lang/Object;", "backCallback", "getContent", "()Lkotlin/jvm/functions/Function2;", "setContent", "(Lkotlin/jvm/functions/Function2;)V", "value", "Z", "getShouldCreateCompositionOnAttachedToWindow", "shouldCreateCompositionOnAttachedToWindow", "", "[I", "locationOnScreen", "getSubCompositionView", "()Landroidx/compose/ui/platform/AbstractComposeView;", "subCompositionView", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/PopupLayout\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 9 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,955:1\n113#2:956\n1#3:957\n85#4:958\n117#4,2:959\n85#4:961\n117#4,2:962\n85#4:964\n85#4:965\n117#4,2:966\n65#5:968\n69#5:975\n60#6:969\n70#6:976\n80#6:978\n80#6:980\n85#6:982\n90#6:984\n22#7,5:970\n32#8:977\n30#9:979\n54#10:981\n59#10:983\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/PopupLayout\n*L\n502#1:956\n491#1:958\n491#1:959,2\n492#1:961\n492#1:962,2\n496#1:964\n556#1:965\n556#1:966,2\n729#1:968\n729#1:975\n729#1:969\n729#1:976\n729#1:978\n744#1:980\n763#1:982\n763#1:984\n729#1:970,5\n729#1:977\n744#1:979\n763#1:981\n763#1:983\n*E\n"})
public final class PopupLayout extends AbstractComposeView implements k3 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final c f6173u = new c(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f6174v = 8;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Function1<PopupLayout, Unit> f6175w = b.f6196a;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Function0<Unit> onDismissRequest;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private r properties;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private String testTag;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final View composeView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final n popupLayoutHelper;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final WindowManager windowManager;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final WindowManager.LayoutParams params;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private q positionProvider;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private u3.t parentLayoutDirection;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final o1 popupContentSize;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final o1 parentLayoutCoordinates;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private u3.p parentBounds;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final n3 canCalculatePosition;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final float maxSupportedElevation;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Rect previousWindowVisibleFrame;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final androidx.compose.runtime.snapshots.k snapshotStateObserver;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private Object backCallback;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final o1 content;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean shouldCreateCompositionOnAttachedToWindow;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final int[] locationOnScreen;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/ui/window/PopupLayout$a", "Landroid/view/ViewOutlineProvider;", "Landroid/view/View;", "view", "Landroid/graphics/Outline;", "result", "", "getOutline", "(Landroid/view/View;Landroid/graphics/Outline;)V", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline result) {
            result.setRect(0, 0, view.getWidth(), view.getHeight());
            result.setAlpha(0.0f);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/window/PopupLayout;", "popupLayout", "", "a", "(Landroidx/compose/ui/window/PopupLayout;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<PopupLayout, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f6196a = new b();

        b() {
            super(1);
        }

        public final void a(PopupLayout popupLayout) {
            if (popupLayout.isAttachedToWindow()) {
                popupLayout.y();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((PopupLayout) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/window/PopupLayout$c;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/window/PopupLayout;", "", "onCommitAffectingPopupPosition", "Lkotlin/jvm/functions/Function1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d extends Lambda implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f6198b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(int i6) {
            super(2);
            this.f6198b = i6;
        }

        public final void a(Composer composer, int i6) {
            PopupLayout.this.a(composer, k2.a(this.f6198b | 1));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f6199a;

        static {
            int[] iArr = new int[u3.t.values().length];
            try {
                iArr[u3.t.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u3.t.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f6199a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/PopupLayout$canCalculatePosition$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,955:1\n1#2:956\n*E\n"})
    static final class f extends Lambda implements Function0<Boolean> {
        f() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Boolean m45invoke() {
            u2.r parentLayoutCoordinates = PopupLayout.this.getParentLayoutCoordinates();
            if (parentLayoutCoordinates == null || !parentLayoutCoordinates.t()) {
                parentLayoutCoordinates = null;
            }
            return Boolean.valueOf((parentLayoutCoordinates == null || PopupLayout.this.m43getPopupContentSizebOM6tXw() == null) ? false : true);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlin/Function0;", "", "command", "b", "(Lkotlin/jvm/functions/Function0;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends Lambda implements Function1<Function0<? extends Unit>, Unit> {
        g() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(Function0 function0) {
            function0.invoke();
        }

        public final void b(final Function0<Unit> function0) {
            Handler handler = PopupLayout.this.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                function0.invoke();
                return;
            }
            Handler handler2 = PopupLayout.this.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: androidx.compose.ui.window.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        PopupLayout.g.c(function0);
                    }
                });
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            b((Function0) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f6202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PopupLayout f6203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ u3.p f6204c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f6205d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f6206e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Ref.LongRef longRef, PopupLayout popupLayout, u3.p pVar, long j6, long j7) {
            super(0);
            this.f6202a = longRef;
            this.f6203b = popupLayout;
            this.f6204c = pVar;
            this.f6205d = j6;
            this.f6206e = j7;
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m46invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m46invoke() {
            this.f6202a.element = this.f6203b.getPositionProvider().a(this.f6204c, this.f6205d, this.f6203b.getParentLayoutDirection(), this.f6206e);
        }
    }

    public /* synthetic */ PopupLayout(Function0 function0, r rVar, String str, View view, u3.d dVar, q qVar, UUID uuid, n nVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, rVar, str, view, dVar, qVar, uuid, (i6 & 128) != 0 ? new o() : nVar);
    }

    private final Function2<Composer, Integer, Unit> getContent() {
        return (Function2) this.content.getValue();
    }

    public static /* synthetic */ void getParams$ui_release$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final u2.r getParentLayoutCoordinates() {
        return (u2.r) this.parentLayoutCoordinates.getValue();
    }

    private final u3.p getVisibleDisplayBounds() {
        Rect rect = this.previousWindowVisibleFrame;
        this.popupLayoutHelper.c(this.composeView, rect);
        return androidx.compose.ui.window.b.j(rect);
    }

    private final WindowManager.LayoutParams m() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        layoutParams.flags = androidx.compose.ui.window.b.h(this.properties, androidx.compose.ui.window.b.i(this.composeView));
        layoutParams.type = 1002;
        layoutParams.token = this.composeView.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(this.composeView.getContext().getResources().getString(y1.m.f23801d));
        return layoutParams;
    }

    private final void o() {
        if (!this.properties.getDismissOnBackPress() || Build.VERSION.SDK_INT < 33) {
            return;
        }
        if (this.backCallback == null) {
            this.backCallback = androidx.compose.ui.window.g.b(this.onDismissRequest);
        }
        androidx.compose.ui.window.g.d(this, this.backCallback);
    }

    private final void p() {
        if (Build.VERSION.SDK_INT >= 33) {
            androidx.compose.ui.window.g.e(this, this.backCallback);
        }
        this.backCallback = null;
    }

    private final void setContent(Function2<? super Composer, ? super Integer, Unit> function2) {
        this.content.setValue(function2);
    }

    private final void setParentLayoutCoordinates(u2.r rVar) {
        this.parentLayoutCoordinates.setValue(rVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void t(u3.t layoutDirection) throws NoWhenBranchMatchedException {
        int i6 = e.f6199a[layoutDirection.ordinal()];
        int i7 = 1;
        if (i6 == 1) {
            i7 = 0;
        } else if (i6 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        super.setLayoutDirection(i7);
    }

    private final void x(r properties) {
        if (Intrinsics.areEqual(this.properties, properties)) {
            return;
        }
        if (properties.getUsePlatformDefaultWidth() && !this.properties.getUsePlatformDefaultWidth()) {
            WindowManager.LayoutParams layoutParams = this.params;
            layoutParams.width = -2;
            layoutParams.height = -2;
        }
        this.properties = properties;
        this.params.flags = androidx.compose.ui.window.b.h(properties, androidx.compose.ui.window.b.i(this.composeView));
        this.popupLayoutHelper.a(this.windowManager, this, this.params);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void a(Composer composer, int i6) {
        int i7;
        Composer composerD = composer.D(-857613600);
        if ((i6 & 6) == 0) {
            i7 = (composerD.R(this) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (composerD.g((i7 & 3) != 2, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-857613600, i7, -1, "androidx.compose.ui.window.PopupLayout.Content (AndroidPopup.android.kt:572)");
            }
            getContent().invoke(composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new d(i6));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (!this.properties.getDismissOnBackPress()) {
            return super.dispatchKeyEvent(event);
        }
        if (event.getKeyCode() == 4 || event.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(event);
            }
            if (event.getAction() == 0 && event.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(event, this);
                return true;
            }
            if (event.getAction() == 1 && keyDispatcherState.isTracking(event) && !event.isCanceled()) {
                Function0<Unit> function0 = this.onDismissRequest;
                if (function0 != null) {
                    function0.invoke();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(event);
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.canCalculatePosition.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: getParams$ui_release, reason: from getter */
    public final WindowManager.LayoutParams getParams() {
        return this.params;
    }

    public final u3.t getParentLayoutDirection() {
        return this.parentLayoutDirection;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final u3.r m43getPopupContentSizebOM6tXw() {
        return (u3.r) this.popupContentSize.getValue();
    }

    public final q getPositionProvider() {
        return this.positionProvider;
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }

    @Override // androidx.compose.ui.platform.k3
    public AbstractComposeView getSubCompositionView() {
        return this;
    }

    public final String getTestTag() {
        return this.testTag;
    }

    @Override // androidx.compose.ui.platform.k3
    public /* bridge */ /* synthetic */ View getViewRoot() {
        return super.getViewRoot();
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void h(boolean changed, int left, int top, int right, int bottom) {
        View childAt;
        super.h(changed, left, top, right, bottom);
        if (this.properties.getUsePlatformDefaultWidth() || (childAt = getChildAt(0)) == null) {
            return;
        }
        this.params.width = childAt.getMeasuredWidth();
        this.params.height = childAt.getMeasuredHeight();
        this.popupLayoutHelper.a(this.windowManager, this, this.params);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void i(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.properties.getUsePlatformDefaultWidth()) {
            super.i(widthMeasureSpec, heightMeasureSpec);
        } else {
            u3.p visibleDisplayBounds = getVisibleDisplayBounds();
            super.i(View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.k(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.f(), Integer.MIN_VALUE));
        }
    }

    public final void n() {
        androidx.p001lifecycle.View.b(this, null);
        this.windowManager.removeViewImmediate(this);
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.snapshotStateObserver.q();
        o();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.snapshotStateObserver.r();
        this.snapshotStateObserver.f();
        p();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.properties.getDismissOnClickOutside()) {
            return super.onTouchEvent(event);
        }
        if (event != null && event.getAction() == 0 && (event.getX() < 0.0f || event.getX() >= getWidth() || event.getY() < 0.0f || event.getY() >= getHeight())) {
            Function0<Unit> function0 = this.onDismissRequest;
            if (function0 != null) {
                function0.invoke();
            }
            return true;
        }
        if (event == null || event.getAction() != 4) {
            return super.onTouchEvent(event);
        }
        Function0<Unit> function1 = this.onDismissRequest;
        if (function1 != null) {
            function1.invoke();
        }
        return true;
    }

    public final void q() {
        int[] iArr = this.locationOnScreen;
        int i6 = iArr[0];
        int i7 = iArr[1];
        this.composeView.getLocationOnScreen(iArr);
        int[] iArr2 = this.locationOnScreen;
        if (i6 == iArr2[0] && i7 == iArr2[1]) {
            return;
        }
        v();
    }

    public final void r(p008k1.t parent, Function2<? super Composer, ? super Integer, Unit> content) {
        setParentCompositionContext(parent);
        setContent(content);
        this.shouldCreateCompositionOnAttachedToWindow = true;
    }

    public final void s() {
        this.windowManager.addView(this, this.params);
    }

    @Override // android.view.View
    public void setLayoutDirection(int layoutDirection) {
    }

    public final void setParentLayoutDirection(u3.t tVar) {
        this.parentLayoutDirection = tVar;
    }

    /* JADX INFO: renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m44setPopupContentSizefhxjrPA(u3.r rVar) {
        this.popupContentSize.setValue(rVar);
    }

    public final void setPositionProvider(q qVar) {
        this.positionProvider = qVar;
    }

    public final void setTestTag(String str) {
        this.testTag = str;
    }

    public final void u(Function0<Unit> onDismissRequest, r properties, String testTag, u3.t layoutDirection) {
        this.onDismissRequest = onDismissRequest;
        this.testTag = testTag;
        x(properties);
        t(layoutDirection);
    }

    public final void v() {
        u2.r parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.t()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long jA = parentLayoutCoordinates.a();
            long jF = u2.s.f(parentLayoutCoordinates);
            u3.p pVarA = u3.q.a(u3.n.d((((long) Math.round(Float.intBitsToFloat((int) (jF >> 32)))) << 32) | (4294967295L & ((long) Math.round(Float.intBitsToFloat((int) (jF & 4294967295L)))))), jA);
            if (Intrinsics.areEqual(pVarA, this.parentBounds)) {
                return;
            }
            this.parentBounds = pVarA;
            y();
        }
    }

    public final void w(u2.r parentLayoutCoordinates) {
        setParentLayoutCoordinates(parentLayoutCoordinates);
        v();
    }

    public final void y() {
        u3.r rVarM43getPopupContentSizebOM6tXw;
        u3.p pVar = this.parentBounds;
        if (pVar == null || (rVarM43getPopupContentSizebOM6tXw = m43getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        long packedValue = rVarM43getPopupContentSizebOM6tXw.getPackedValue();
        u3.p visibleDisplayBounds = getVisibleDisplayBounds();
        long jC = u3.r.c((((long) visibleDisplayBounds.k()) << 32) | (((long) visibleDisplayBounds.f()) & 4294967295L));
        Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = u3.n.INSTANCE.b();
        this.snapshotStateObserver.k(this, f6175w, new h(longRef, this, pVar, jC, packedValue));
        this.params.x = u3.n.i(longRef.element);
        this.params.y = u3.n.j(longRef.element);
        if (this.properties.getExcludeFromSystemGesture()) {
            this.popupLayoutHelper.b(this, (int) (jC >> 32), (int) (jC & 4294967295L));
        }
        this.popupLayoutHelper.a(this.windowManager, this, this.params);
    }

    public PopupLayout(Function0<Unit> function0, r rVar, String str, View view, u3.d dVar, q qVar, UUID uuid, n nVar) {
        super(view.getContext(), null, 0, 6, null);
        this.onDismissRequest = function0;
        this.properties = rVar;
        this.testTag = str;
        this.composeView = view;
        this.popupLayoutHelper = nVar;
        Object systemService = view.getContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        this.params = m();
        this.positionProvider = qVar;
        this.parentLayoutDirection = u3.t.Ltr;
        this.popupContentSize = k0.d(null, null, 2, null);
        this.parentLayoutCoordinates = k0.d(null, null, 2, null);
        this.canCalculatePosition = d0.e(new f());
        float fH = u3.h.h(8);
        this.maxSupportedElevation = fH;
        this.previousWindowVisibleFrame = new Rect();
        this.snapshotStateObserver = new androidx.compose.runtime.snapshots.k(new g());
        setId(R.id.content);
        androidx.p001lifecycle.View.b(this, androidx.p001lifecycle.View.a(view));
        C0328z1.b(this, C0328z1.a(view));
        g9.n.b(this, g9.n.a(view));
        setTag(y1.l.H, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(dVar.V1(fH));
        setOutlineProvider(new a());
        this.content = k0.d(i.f6274a.a(), null, 2, null);
        this.locationOnScreen = new int[2];
    }
}
