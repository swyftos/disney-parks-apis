package jp.tokyodisneyresort.portalapp.ui.behaviors;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import java.lang.ref.WeakReference;
import jp.tokyodisneyresort.portalapp.R$styleable;
import jp.tokyodisneyresort.portalapp.ui.behaviors.CustomBottomSheetBehavior;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p159m0.B;
import p159m0.Q;
import p311xa.N;
import p311xa.u1;

/* JADX INFO: compiled from: CustomBottomSheetBehavior.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 §\u0001*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0006ZTbn^hB\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020#2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0004\b)\u0010*J'\u0010+\u001a\u00020\u00162\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020(H\u0016¢\u0006\u0004\b+\u0010,J'\u0010.\u001a\u00020#2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u0010-\u001a\u00020\u0010H\u0016¢\u0006\u0004\b.\u0010/J'\u00102\u001a\u00020#2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J'\u00104\u001a\u00020#2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b4\u00103J?\u0010:\u001a\u00020#2\u0006\u00105\u001a\u00020&2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u00106\u001a\u00020\u00012\u0006\u00107\u001a\u00020\u00012\u0006\u00108\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u0010H\u0016¢\u0006\u0004\b:\u0010;JG\u0010@\u001a\u00020\u00162\u0006\u00105\u001a\u00020&2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u00107\u001a\u00020\u00012\u0006\u0010<\u001a\u00020\u00102\u0006\u0010=\u001a\u00020\u00102\u0006\u0010?\u001a\u00020>2\u0006\u00109\u001a\u00020\u0010H\u0016¢\u0006\u0004\b@\u0010AJW\u0010F\u001a\u00020\u00162\u0006\u00105\u001a\u00020&2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u00107\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\u00102\u0006\u0010C\u001a\u00020\u00102\u0006\u0010D\u001a\u00020\u00102\u0006\u0010E\u001a\u00020\u00102\u0006\u00109\u001a\u00020\u00102\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bF\u0010GJ/\u0010H\u001a\u00020\u00162\u0006\u00105\u001a\u00020&2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u00107\u001a\u00020\u00012\u0006\u00109\u001a\u00020\u0010H\u0016¢\u0006\u0004\bH\u0010IJ7\u0010L\u001a\u00020#2\u0006\u00105\u001a\u00020&2\u0006\u0010\u0014\u001a\u00028\u00002\u0006\u00107\u001a\u00020\u00012\u0006\u0010J\u001a\u00020\n2\u0006\u0010K\u001a\u00020\nH\u0016¢\u0006\u0004\bL\u0010MJ\u0015\u0010O\u001a\u00020\u00162\u0006\u0010N\u001a\u00020\u0019¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\bQ\u0010\u001fJ\u0017\u0010R\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\bR\u0010PR*\u0010Y\u001a\u00020\u00102\u0006\u0010S\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010\u001fR\"\u0010]\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010U\u001a\u0004\b[\u0010W\"\u0004\b\\\u0010\u001fR\"\u0010a\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010U\u001a\u0004\b_\u0010W\"\u0004\b`\u0010\u001fR\"\u0010g\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010 \u001a\u0004\bc\u0010d\"\u0004\be\u0010fR*\u0010\u001a\u001a\u00020\u00192\u0006\u0010S\u001a\u00020\u00198\u0006@BX\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u0012\u0004\bl\u0010!\u001a\u0004\bj\u0010kR$\u0010t\u001a\u0004\u0018\u00010m8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u0016\u0010v\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010 R\u0016\u0010x\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010UR\u0016\u0010z\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010 R\u0016\u0010|\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010UR\u0016\u0010}\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010UR6\u0010\u0081\u0001\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010~2\u000e\u0010S\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010~8\u0004@BX\u0084\u000e¢\u0006\r\n\u0004\b.\u0010\u007f\u001a\u0005\b\u0002\u0010\u0080\u0001R \u0010\u0083\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010~8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010\u007fR,\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u0084\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bL\u0010\u008d\u0001R&\u0010\u0092\u0001\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008f\u0001\u0010U\u001a\u0005\b\u0090\u0001\u0010W\"\u0005\b\u0091\u0001\u0010\u001fR\u0017\u0010\u0093\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010UR&\u0010\u0097\u0001\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010 \u001a\u0005\b\u0095\u0001\u0010d\"\u0005\b\u0096\u0001\u0010fR&\u0010\u009b\u0001\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0098\u0001\u0010U\u001a\u0005\b\u0099\u0001\u0010W\"\u0005\b\u009a\u0001\u0010\u001fR%\u0010\u009e\u0001\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\bF\u0010U\u001a\u0005\b\u009c\u0001\u0010W\"\u0005\b\u009d\u0001\u0010\u001fR&\u0010¢\u0001\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009f\u0001\u0010 \u001a\u0005\b \u0001\u0010d\"\u0005\b¡\u0001\u0010fR\"\u0010¦\u0001\u001a\r0£\u0001R\b\u0012\u0004\u0012\u00028\u00000\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001¨\u0006¨\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior;", "Landroid/view/View;", "V", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$c;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "W", "()F", "view", "L", "(Landroid/view/View;)Landroid/view/View;", "", "peek", "Y", "(I)I", "child", "newPeekHeight", "Lza/G;", "f0", "(Landroid/view/View;I)V", "", "state", "g0", "(Landroid/view/View;J)V", "top", "K", "(I)V", "Z", "()V", "yvel", "", "e0", "(Landroid/view/View;F)Z", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "parent", "Landroid/os/Parcelable;", "y", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;)Landroid/os/Parcelable;", "x", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/os/Parcelable;)V", "layoutDirection", "l", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;I)Z", "Landroid/view/MotionEvent;", "ev", "k", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/MotionEvent;)Z", "D", "coordinatorLayout", "directTargetChild", "target", "axes", "type", "A", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;II)Z", "dx", "dy", "", "consumed", "q", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;II[II)V", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "t", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;IIIII[I)V", "C", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;I)V", "velocityX", "velocityY", "o", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;Landroid/view/View;Landroid/view/View;FF)Z", "newState", "i0", "(J)V", "h0", "d0", "value", "a", "I", "S", "()I", "b0", "peekHeight", "b", "R", "setMinOffset", "minOffset", "c", "Q", "setMaxOffset", "maxOffset", "d", "P", "()Z", "setHideable", "(Z)V", "hideable", "e", "J", "T", "()J", "getState$annotations", "Lt0/c;", "f", "Lt0/c;", "O", "()Lt0/c;", "setDragHelper", "(Lt0/c;)V", "dragHelper", "g", "ignoreEvents", "h", "lastNestedScrollDy", "i", "nestedScrolled", "j", "parentHeight", "navigationBarInsetBottom", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "()Ljava/lang/ref/WeakReference;", "viewRef", "m", "nestedScrollingChildRef", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$b;", "n", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$b;", "getCallback", "()Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$b;", "a0", "(Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$b;)V", "callback", "Landroid/view/VelocityTracker;", "Landroid/view/VelocityTracker;", "velocityTracker", "p", "M", "setActivePointerId", "activePointerId", "initialY", "r", "U", "setTouchingScrollingChild", "touchingScrollingChild", "s", "N", "setAnchorPosition", "anchorPosition", "getAnchorTopMargin", "setAnchorTopMargin", "anchorTopMargin", "u", "X", "c0", "isShowReloadButtonByAnchorPosition", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$c;", "v", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$c;", "dragCallback", "w", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class CustomBottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int peekHeight;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int minOffset;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int maxOffset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean hideable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private p249t0.c dragHelper;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean ignoreEvents;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int lastNestedScrollDy;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean nestedScrolled;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int parentHeight;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int navigationBarInsetBottom;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private WeakReference<View> viewRef;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private WeakReference<View> nestedScrollingChildRef;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private b callback;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private VelocityTracker velocityTracker;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int activePointerId;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int initialY;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean touchingScrollingChild;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int anchorPosition;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private int anchorTopMargin;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean isShowReloadButtonByAnchorPosition;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final CustomBottomSheetBehavior<V>.c dragCallback;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.behaviors.CustomBottomSheetBehavior$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CustomBottomSheetBehavior.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\b\b\u0001\u0010\u0005*\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0001¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$a;", "", "<init>", "()V", "Landroid/view/View;", "V", "view", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior;", "a", "(Landroid/view/View;)Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior;", "", "STATE_DRAGGING", "J", "STATE_SETTLING", "STATE_ANCHOR_POINT", "STATE_EXPANDED", "STATE_COLLAPSED", "STATE_HIDDEN", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final <V extends View> CustomBottomSheetBehavior<V> a(V view) {
            C4448t.f(view, "view");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (!(layoutParams instanceof CoordinatorLayout.f)) {
                throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
            }
            CoordinatorLayout.c cVarF = ((CoordinatorLayout.f) layoutParams).f();
            if (cVarF instanceof CustomBottomSheetBehavior) {
                return (CustomBottomSheetBehavior) cVarF;
            }
            throw new IllegalArgumentException("The view is not associated with CustomBottomSheetBehavior");
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CustomBottomSheetBehavior.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$b;", "", "", "newState", "Lza/G;", "a", "(J)V", "", "slideOffset", "b", "(F)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {
        void a(long newState);

        void b(float slideOffset);
    }

    /* JADX INFO: compiled from: CustomBottomSheetBehavior.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010!\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J'\u0010#\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$c;", "Lt0/c$c;", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior;)V", "", "amount", "low", "high", "n", "(III)I", "Landroid/view/View;", "child", "pointerId", "", "m", "(Landroid/view/View;I)Z", "changedView", "left", "top", "dx", "dy", "Lza/G;", "k", "(Landroid/view/View;IIII)V", "state", "j", "(I)V", "releasedChild", "", "xvel", "yvel", "l", "(Landroid/view/View;FF)V", "b", "(Landroid/view/View;II)I", "a", "e", "(Landroid/view/View;)I", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class c extends p249t0.c.AbstractC0493c {
        public c() {
        }

        private final int n(int amount, int low, int high) {
            if (amount < low) {
                return low;
            }
            return amount > high ? high : amount;
        }

        @Override // p249t0.c.AbstractC0493c
        public int a(View child, int left, int dx) {
            C4448t.f(child, "child");
            return child.getLeft();
        }

        @Override // p249t0.c.AbstractC0493c
        public int b(View child, int top, int dy) {
            C4448t.f(child, "child");
            return n(top, CustomBottomSheetBehavior.this.getMinOffset(), CustomBottomSheetBehavior.this.getHideable() ? ((CustomBottomSheetBehavior) CustomBottomSheetBehavior.this).parentHeight : CustomBottomSheetBehavior.this.getMaxOffset());
        }

        @Override // p249t0.c.AbstractC0493c
        public int e(View child) {
            int maxOffset;
            int minOffset;
            C4448t.f(child, "child");
            if (CustomBottomSheetBehavior.this.getHideable()) {
                maxOffset = ((CustomBottomSheetBehavior) CustomBottomSheetBehavior.this).parentHeight;
                minOffset = CustomBottomSheetBehavior.this.getMinOffset();
            } else {
                maxOffset = CustomBottomSheetBehavior.this.getMaxOffset();
                minOffset = CustomBottomSheetBehavior.this.getMinOffset();
            }
            return maxOffset - minOffset;
        }

        @Override // p249t0.c.AbstractC0493c
        public void j(int state) {
            if (state == 1) {
                CustomBottomSheetBehavior.this.d0(1L);
            }
        }

        @Override // p249t0.c.AbstractC0493c
        public void k(View changedView, int left, int top, int dx, int dy) {
            C4448t.f(changedView, "changedView");
            CustomBottomSheetBehavior.this.K(top);
        }

        @Override // p249t0.c.AbstractC0493c
        public void l(View releasedChild, float xvel, float yvel) {
            int maxOffset;
            C4448t.f(releasedChild, "releasedChild");
            long j10 = 4;
            if (yvel < 0.0f) {
                int top = releasedChild.getTop();
                if (Math.abs(top - CustomBottomSheetBehavior.this.getMinOffset()) < Math.abs((top - ((CustomBottomSheetBehavior) CustomBottomSheetBehavior.this).parentHeight) + CustomBottomSheetBehavior.this.getAnchorPosition())) {
                    maxOffset = CustomBottomSheetBehavior.this.getMinOffset();
                } else {
                    maxOffset = ((CustomBottomSheetBehavior) CustomBottomSheetBehavior.this).parentHeight - CustomBottomSheetBehavior.this.getAnchorPosition();
                    CustomBottomSheetBehavior.this.c0(true);
                    j10 = 3;
                }
            } else if (CustomBottomSheetBehavior.this.getHideable() && CustomBottomSheetBehavior.this.e0(releasedChild, yvel)) {
                maxOffset = ((CustomBottomSheetBehavior) CustomBottomSheetBehavior.this).parentHeight;
                j10 = 6;
            } else if (yvel == 0.0f) {
                int top2 = releasedChild.getTop();
                if (Math.abs(top2 - CustomBottomSheetBehavior.this.getMinOffset()) < Math.abs((top2 - ((CustomBottomSheetBehavior) CustomBottomSheetBehavior.this).parentHeight) + CustomBottomSheetBehavior.this.getAnchorPosition())) {
                    maxOffset = CustomBottomSheetBehavior.this.getMinOffset();
                } else if (Math.abs((top2 - ((CustomBottomSheetBehavior) CustomBottomSheetBehavior.this).parentHeight) + CustomBottomSheetBehavior.this.getAnchorPosition()) < Math.abs(top2 - CustomBottomSheetBehavior.this.getMaxOffset())) {
                    maxOffset = ((CustomBottomSheetBehavior) CustomBottomSheetBehavior.this).parentHeight - CustomBottomSheetBehavior.this.getAnchorPosition();
                    CustomBottomSheetBehavior.this.c0(true);
                    j10 = 3;
                } else {
                    maxOffset = CustomBottomSheetBehavior.this.getMaxOffset();
                    j10 = 5;
                }
            } else {
                int top3 = releasedChild.getTop();
                if (Math.abs((top3 - ((CustomBottomSheetBehavior) CustomBottomSheetBehavior.this).parentHeight) + CustomBottomSheetBehavior.this.getAnchorPosition()) < Math.abs(top3 - CustomBottomSheetBehavior.this.getMaxOffset())) {
                    maxOffset = ((CustomBottomSheetBehavior) CustomBottomSheetBehavior.this).parentHeight - CustomBottomSheetBehavior.this.getAnchorPosition();
                    CustomBottomSheetBehavior.this.c0(true);
                    j10 = 3;
                } else {
                    maxOffset = CustomBottomSheetBehavior.this.getMaxOffset();
                    j10 = 5;
                }
            }
            p249t0.c dragHelper = CustomBottomSheetBehavior.this.getDragHelper();
            C4448t.c(dragHelper);
            if (!dragHelper.F(releasedChild.getLeft(), maxOffset)) {
                CustomBottomSheetBehavior.this.d0(j10);
            } else {
                CustomBottomSheetBehavior.this.d0(2L);
                Q.c0(releasedChild, new f(CustomBottomSheetBehavior.this, releasedChild, j10));
            }
        }

        @Override // p249t0.c.AbstractC0493c
        public boolean m(View child, int pointerId) {
            C4448t.f(child, "child");
            if (CustomBottomSheetBehavior.this.getState() == 1 || CustomBottomSheetBehavior.this.getTouchingScrollingChild()) {
                return false;
            }
            if (CustomBottomSheetBehavior.this.getState() == 4 && CustomBottomSheetBehavior.this.getActivePointerId() == pointerId) {
                WeakReference weakReference = ((CustomBottomSheetBehavior) CustomBottomSheetBehavior.this).nestedScrollingChildRef;
                if (weakReference == null) {
                    C4448t.w("nestedScrollingChildRef");
                    weakReference = null;
                }
                View view = (View) weakReference.get();
                if (view != null && view.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<View> weakReferenceV = CustomBottomSheetBehavior.this.V();
            return C4448t.a(weakReferenceV != null ? weakReferenceV.get() : null, child);
        }
    }

    /* JADX INFO: compiled from: CustomBottomSheetBehavior.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$d;", "Ljava/lang/Runnable;", "Landroid/view/View;", "view", "", "newPeekHeight", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior;Landroid/view/View;I)V", "Lza/G;", "run", "()V", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "b", "I", "getNewPeekHeight", "()I", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final View view;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int newPeekHeight;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CustomBottomSheetBehavior<V> f43212c;

        public d(CustomBottomSheetBehavior customBottomSheetBehavior, View view, int i10) {
            C4448t.f(view, "view");
            this.f43212c = customBottomSheetBehavior;
            this.view = view;
            this.newPeekHeight = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            p249t0.c dragHelper = this.f43212c.getDragHelper();
            if (dragHelper == null || !dragHelper.k(true)) {
                this.f43212c.b0(this.newPeekHeight);
            } else {
                Q.c0(this.view, this);
            }
        }
    }

    /* JADX INFO: compiled from: CustomBottomSheetBehavior.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$f;", "Ljava/lang/Runnable;", "Landroid/view/View;", "view", "", "state", "<init>", "(Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior;Landroid/view/View;J)V", "Lza/G;", "run", "()V", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "b", "J", "getState", "()J", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final View view;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final long state;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ CustomBottomSheetBehavior<V> f43217c;

        public f(CustomBottomSheetBehavior customBottomSheetBehavior, View view, long j10) {
            C4448t.f(view, "view");
            this.f43217c = customBottomSheetBehavior;
            this.view = view;
            this.state = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            p249t0.c dragHelper = this.f43217c.getDragHelper();
            if (dragHelper == null || !dragHelper.k(true)) {
                this.f43217c.d0(this.state);
            } else {
                Q.c0(this.view, this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
        this.state = 5L;
        this.activePointerId = -1;
        this.isShowReloadButtonByAnchorPosition = true;
        this.dragCallback = new c();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CustomBottomSheetBehavior);
            C4448t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            b0(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CustomBottomSheetBehavior_peekHeight, 0));
            this.anchorTopMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CustomBottomSheetBehavior_anchorPoint, 0);
            this.hideable = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CustomBottomSheetBehavior_hideable, false);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(int top) {
        WeakReference<View> weakReference = this.viewRef;
        if ((weakReference != null ? weakReference.get() : null) != null) {
            int i10 = this.maxOffset;
            if (top <= i10) {
                float f10 = (i10 - top) / (i10 - this.minOffset);
                b bVar = this.callback;
                if (bVar != null) {
                    bVar.b(f10);
                    return;
                }
                return;
            }
            int iY = Y(this.peekHeight);
            int i11 = this.maxOffset;
            float f11 = (i11 - top) / (iY - i11);
            b bVar2 = this.callback;
            if (bVar2 != null) {
                bVar2.b(f11);
            }
        }
    }

    private final View L(View view) {
        if (view instanceof B) {
            return view;
        }
        if (!(view instanceof ViewPager)) {
            if (view instanceof ViewGroup) {
                int i10 = 0;
                while (true) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    if (i10 >= viewGroup.getChildCount()) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i10);
                    C4448t.e(childAt, "getChildAt(...)");
                    View viewL = L(childAt);
                    if (viewL != null) {
                        return viewL;
                    }
                    i10++;
                }
            }
        } else {
            View viewA = u1.a((ViewPager) view);
            View viewL2 = viewA != null ? L(viewA) : null;
            if (viewL2 != null) {
                return viewL2;
            }
        }
        return null;
    }

    private final float W() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000, 2000.0f);
        }
        VelocityTracker velocityTracker2 = this.velocityTracker;
        C4448t.c(velocityTracker2);
        return velocityTracker2.getYVelocity(this.activePointerId);
    }

    private final int Y(int peek) {
        return peek + (peek == 0 ? 0 : this.navigationBarInsetBottom);
    }

    private final void Z() {
        this.activePointerId = -1;
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0(int i10) {
        if (this.peekHeight == i10) {
            return;
        }
        this.peekHeight = i10;
        this.maxOffset = this.parentHeight - i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e0(View view, float yvel) {
        return false;
    }

    private final void f0(View child, int newPeekHeight) {
        int i10 = this.maxOffset;
        p249t0.c cVar = this.dragHelper;
        C4448t.c(cVar);
        if (cVar.H(child, child.getLeft(), i10)) {
            Q.c0(child, new d(this, child, newPeekHeight));
        } else {
            b0(newPeekHeight);
        }
    }

    private final void g0(View child, long state) {
        int i10;
        if (state == 5) {
            i10 = this.maxOffset;
        } else if (state == 4) {
            i10 = this.minOffset;
        } else if (state == 6) {
            i10 = this.parentHeight;
        } else {
            if (state != 3) {
                throw new IllegalArgumentException("Illegal state argument: " + state);
            }
            i10 = this.parentHeight - this.anchorPosition;
        }
        p249t0.c cVar = this.dragHelper;
        C4448t.c(cVar);
        if (!cVar.H(child, child.getLeft(), i10)) {
            d0(state);
        } else {
            d0(2L);
            Q.c0(child, new f(this, child, state));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j0(CustomBottomSheetBehavior customBottomSheetBehavior, View view, long j10) {
        customBottomSheetBehavior.g0(view, j10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean A(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int axes, int type) {
        C4448t.f(coordinatorLayout, "coordinatorLayout");
        C4448t.f(child, "child");
        C4448t.f(directTargetChild, "directTargetChild");
        C4448t.f(target, "target");
        this.lastNestedScrollDy = 0;
        this.nestedScrolled = false;
        return (axes & 2) != 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void C(CoordinatorLayout coordinatorLayout, V child, View target, int type) {
        int i10;
        C4448t.f(coordinatorLayout, "coordinatorLayout");
        C4448t.f(child, "child");
        C4448t.f(target, "target");
        long j10 = 4;
        if (child.getTop() == this.minOffset) {
            d0(4L);
            return;
        }
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        if (weakReference == null) {
            C4448t.w("nestedScrollingChildRef");
            weakReference = null;
        }
        if (C4448t.a(target, weakReference.get()) && this.nestedScrolled) {
            if (this.lastNestedScrollDy > 0) {
                int top = child.getTop();
                int i11 = this.parentHeight;
                int i12 = this.anchorPosition;
                if (top > i11 - i12) {
                    i10 = i11 - i12;
                    this.isShowReloadButtonByAnchorPosition = true;
                    j10 = 3;
                } else {
                    i10 = this.minOffset;
                }
            } else if (this.hideable && e0(child, W())) {
                i10 = this.parentHeight;
                j10 = 6;
            } else {
                if (this.lastNestedScrollDy == 0) {
                    int top2 = child.getTop();
                    if (Math.abs(top2 - this.minOffset) < Math.abs(top2 - this.maxOffset)) {
                        i10 = this.minOffset;
                    } else {
                        i10 = this.maxOffset;
                    }
                } else {
                    int top3 = child.getTop();
                    int i13 = this.parentHeight;
                    int i14 = this.anchorPosition;
                    if (top3 > i13 - i14) {
                        i10 = this.maxOffset;
                    } else {
                        i10 = i13 - i14;
                        this.isShowReloadButtonByAnchorPosition = false;
                        j10 = 3;
                    }
                }
                j10 = 5;
            }
            p249t0.c cVar = this.dragHelper;
            C4448t.c(cVar);
            if (cVar.H(child, child.getLeft(), i10)) {
                d0(2L);
                Q.c0(child, new f(this, child, j10));
            } else {
                d0(j10);
            }
            this.nestedScrolled = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean D(CoordinatorLayout parent, V child, MotionEvent ev) {
        p249t0.c cVar;
        C4448t.f(parent, "parent");
        C4448t.f(child, "child");
        C4448t.f(ev, "ev");
        if (!child.isShown()) {
            return false;
        }
        int actionMasked = ev.getActionMasked();
        if (this.state == 1 && actionMasked == 0) {
            return true;
        }
        p249t0.c cVar2 = this.dragHelper;
        if (cVar2 != null) {
            cVar2.z(ev);
        }
        if (actionMasked == 0) {
            Z();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(ev);
        }
        if (actionMasked == 2 && !this.ignoreEvents) {
            p249t0.c cVar3 = this.dragHelper;
            if (Math.abs(this.initialY - ev.getY()) > (cVar3 != null ? cVar3.u() : 0) && (cVar = this.dragHelper) != null) {
                cVar.b(child, ev.getPointerId(ev.getActionIndex()));
            }
        }
        return !this.ignoreEvents;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final int getActivePointerId() {
        return this.activePointerId;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final int getAnchorPosition() {
        return this.anchorPosition;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final p249t0.c getDragHelper() {
        return this.dragHelper;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final boolean getHideable() {
        return this.hideable;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final int getMaxOffset() {
        return this.maxOffset;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final int getMinOffset() {
        return this.minOffset;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final int getPeekHeight() {
        return this.peekHeight;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final long getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final boolean getTouchingScrollingChild() {
        return this.touchingScrollingChild;
    }

    protected final WeakReference<View> V() {
        return this.viewRef;
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final boolean getIsShowReloadButtonByAnchorPosition() {
        return this.isShowReloadButtonByAnchorPosition;
    }

    public final void a0(b bVar) {
        this.callback = bVar;
    }

    public final void c0(boolean z10) {
        this.isShowReloadButtonByAnchorPosition = z10;
    }

    protected void d0(long state) {
        b bVar;
        if (this.state == state) {
            return;
        }
        this.state = state;
        if (state == 1 || state == 2 || (bVar = this.callback) == null) {
            return;
        }
        bVar.a(state);
    }

    public final void h0(int newPeekHeight) {
        if (this.state != 5) {
            b0(newPeekHeight);
            return;
        }
        int iY = Y(newPeekHeight);
        int i10 = this.parentHeight;
        if (i10 == iY) {
            return;
        }
        this.maxOffset = Math.max(this.minOffset, i10 - iY);
        WeakReference<View> weakReference = this.viewRef;
        View view = weakReference != null ? weakReference.get() : null;
        if (view != null) {
            f0(view, newPeekHeight);
        }
    }

    public final void i0(final long newState) {
        if (this.state == newState) {
            return;
        }
        WeakReference<View> weakReference = this.viewRef;
        if (weakReference == null) {
            if (newState == 5 || newState == 4 || newState == 3 || (this.hideable && newState == 6)) {
                this.state = newState;
                return;
            }
            return;
        }
        final View view = weakReference != null ? weakReference.get() : null;
        ViewParent parent = view != null ? view.getParent() : null;
        if (parent != null) {
            if (parent.isLayoutRequested() && Q.O(view)) {
                view.post(new Runnable() { // from class: I8.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        CustomBottomSheetBehavior.j0(this.f2978a, view, newState);
                    }
                });
            } else {
                g0(view, newState);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean k(CoordinatorLayout parent, V child, MotionEvent ev) {
        C4448t.f(parent, "parent");
        C4448t.f(child, "child");
        C4448t.f(ev, "ev");
        if (!child.isShown()) {
            return false;
        }
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            Z();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(ev);
        }
        WeakReference<View> weakReference = null;
        if (actionMasked == 0) {
            int x10 = (int) ev.getX();
            this.initialY = (int) ev.getY();
            if (this.state == 3) {
                this.activePointerId = ev.getPointerId(ev.getActionIndex());
                this.touchingScrollingChild = true;
            } else {
                WeakReference<View> weakReference2 = this.nestedScrollingChildRef;
                if (weakReference2 == null) {
                    C4448t.w("nestedScrollingChildRef");
                    weakReference2 = null;
                }
                View view = weakReference2.get();
                if (view != null && parent.D(view, x10, this.initialY)) {
                    this.activePointerId = ev.getPointerId(ev.getActionIndex());
                    this.touchingScrollingChild = true;
                }
            }
            this.ignoreEvents = this.activePointerId == -1 && !parent.D(child, x10, this.initialY);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.touchingScrollingChild = false;
            this.activePointerId = -1;
            if (this.ignoreEvents) {
                this.ignoreEvents = false;
                return false;
            }
        }
        if (!this.ignoreEvents) {
            p249t0.c cVar = this.dragHelper;
            C4448t.c(cVar);
            if (cVar.G(ev)) {
                return true;
            }
        }
        WeakReference<View> weakReference3 = this.nestedScrollingChildRef;
        if (weakReference3 == null) {
            C4448t.w("nestedScrollingChildRef");
        } else {
            weakReference = weakReference3;
        }
        View view2 = weakReference.get();
        p249t0.c cVar2 = this.dragHelper;
        return (actionMasked != 2 || view2 == null || this.ignoreEvents || this.state == 1 || parent.D(view2, (int) ev.getX(), (int) ev.getY()) || Math.abs(((float) this.initialY) - ev.getY()) <= ((float) (cVar2 != null ? cVar2.u() : 0))) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout parent, V child, int layoutDirection) {
        C4448t.f(parent, "parent");
        C4448t.f(child, "child");
        int top = child.getTop();
        parent.K(child, layoutDirection);
        this.parentHeight = parent.getHeight();
        this.navigationBarInsetBottom = N.n(child);
        this.minOffset = Math.max(0, this.parentHeight - child.getHeight());
        int iMax = Math.max(this.minOffset, this.parentHeight - Y(this.peekHeight));
        this.maxOffset = iMax;
        int i10 = this.parentHeight;
        int i11 = i10 - this.anchorTopMargin;
        this.anchorPosition = i11;
        long j10 = this.state;
        if (j10 == 3) {
            Q.V(child, i10 - i11);
        } else if (j10 == 4) {
            Q.V(child, this.minOffset);
        } else if (j10 == 6) {
            Q.V(child, i10);
        } else if (j10 == 5) {
            Q.V(child, iMax);
        } else if (j10 == 1 || j10 == 2) {
            Q.V(child, top - child.getTop());
        }
        if (this.dragHelper == null) {
            this.dragHelper = p249t0.c.m(parent, this.dragCallback);
        }
        this.viewRef = new WeakReference<>(child);
        this.nestedScrollingChildRef = new WeakReference<>(L(child));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean o(CoordinatorLayout coordinatorLayout, V child, View target, float velocityX, float velocityY) {
        C4448t.f(coordinatorLayout, "coordinatorLayout");
        C4448t.f(child, "child");
        C4448t.f(target, "target");
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        if (weakReference == null) {
            C4448t.w("nestedScrollingChildRef");
            weakReference = null;
        }
        return (C4448t.a(target, weakReference.get()) && this.state != 4) || super.o(coordinatorLayout, child, target, velocityX, velocityY);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void q(CoordinatorLayout coordinatorLayout, V child, View target, int dx, int dy, int[] consumed, int type) {
        C4448t.f(coordinatorLayout, "coordinatorLayout");
        C4448t.f(child, "child");
        C4448t.f(target, "target");
        C4448t.f(consumed, "consumed");
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        if (weakReference == null) {
            C4448t.w("nestedScrollingChildRef");
            weakReference = null;
        }
        if (C4448t.a(target, weakReference.get())) {
            int top = child.getTop();
            int i10 = top - dy;
            if (dy > 0) {
                int i11 = this.minOffset;
                if (i10 < i11) {
                    int i12 = top - i11;
                    consumed[1] = i12;
                    Q.V(child, -i12);
                    d0(4L);
                } else {
                    consumed[1] = dy;
                    Q.V(child, -dy);
                    d0(1L);
                }
            } else if (dy < 0 && !target.canScrollVertically(-1)) {
                int i13 = this.maxOffset;
                if (i10 <= i13 || this.hideable) {
                    consumed[1] = dy;
                    Q.V(child, -dy);
                    d0(1L);
                } else {
                    int i14 = top - i13;
                    consumed[1] = i14;
                    Q.V(child, -i14);
                    d0(5L);
                }
            }
            K(child.getTop());
            this.lastNestedScrollDy = dy;
            this.nestedScrolled = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:4:0x001a  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void t(CoordinatorLayout coordinatorLayout, V child, View target, int dxConsumed, int dyConsumed, int dxUnconsumed, int dyUnconsumed, int type, int[] consumed) {
        boolean z10;
        C4448t.f(coordinatorLayout, "coordinatorLayout");
        C4448t.f(child, "child");
        C4448t.f(target, "target");
        C4448t.f(consumed, "consumed");
        super.t(coordinatorLayout, child, target, dxConsumed, dyConsumed, dxUnconsumed, dyUnconsumed, type, consumed);
        if (dyUnconsumed > 0) {
            z10 = true;
        } else {
            z10 = false;
            if (dyUnconsumed < 0 && child.getTop() >= this.maxOffset) {
                z10 = true;
            }
        }
        if (type == 1 && z10) {
            RecyclerView recyclerView = target instanceof RecyclerView ? (RecyclerView) target : null;
            if (recyclerView != null) {
                recyclerView.R1();
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void x(CoordinatorLayout parent, V child, Parcelable state) {
        C4448t.f(parent, "parent");
        C4448t.f(child, "child");
        C4448t.f(state, "state");
        e eVar = (e) state;
        Parcelable parcelableA = eVar.a();
        C4448t.c(parcelableA);
        super.x(parent, child, parcelableA);
        if (eVar.getState() == 1 || eVar.getState() == 2) {
            this.state = 5L;
        } else {
            this.state = eVar.getState();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable y(CoordinatorLayout parent, V child) {
        C4448t.f(parent, "parent");
        C4448t.f(child, "child");
        Parcelable parcelableY = super.y(parent, child);
        C4448t.c(parcelableY);
        return new e(parcelableY, this.state);
    }

    /* JADX INFO: compiled from: CustomBottomSheetBehavior.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0015B\u001d\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0006\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u000b\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$e;", "Ls0/a;", "Landroid/os/Parcel;", "source", "Ljava/lang/ClassLoader;", "loader", "<init>", "(Landroid/os/Parcel;Ljava/lang/ClassLoader;)V", "Landroid/os/Parcelable;", "superState", "", "state", "(Landroid/os/Parcelable;J)V", "out", "", "flags", "Lza/G;", "writeToParcel", "(Landroid/os/Parcel;I)V", "c", "J", "b", "()J", "d", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends p236s0.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final long state;
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: compiled from: CustomBottomSheetBehavior.kt */
        @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$e$a", "Landroid/os/Parcelable$ClassLoaderCreator;", "Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$e;", "Landroid/os/Parcel;", "in", "Ljava/lang/ClassLoader;", "loader", "b", "(Landroid/os/Parcel;Ljava/lang/ClassLoader;)Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$e;", "a", "(Landroid/os/Parcel;)Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$e;", "", "size", "", "c", "(I)[Ljp/tokyodisneyresort/portalapp/ui/behaviors/CustomBottomSheetBehavior$e;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Parcelable.ClassLoaderCreator<e> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel in) {
                C4448t.f(in, "in");
                return new e(in, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel in, ClassLoader loader) {
                C4448t.f(in, "in");
                C4448t.f(loader, "loader");
                return new e(in, loader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int size) {
                return new e[size];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Parcel source, ClassLoader classLoader) {
            super(source, classLoader);
            C4448t.f(source, "source");
            this.state = source.readLong();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getState() {
            return this.state;
        }

        @Override // p236s0.a, android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            C4448t.f(out, "out");
            super.writeToParcel(out, flags);
            out.writeLong(this.state);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Parcelable superState, long j10) {
            super(superState);
            C4448t.f(superState, "superState");
            this.state = j10;
        }
    }
}
