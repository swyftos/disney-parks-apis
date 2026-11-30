package com.snap.camerakit.support.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import cm0.e;
import com.snap.camerakit.internal.n36;
import com.snap.camerakit.support.widget.SnapButtonView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u000249B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0012H\u0002¢\u0006\u0004\b%\u0010\u0016J\u000f\u0010&\u001a\u00020\u0012H\u0002¢\u0006\u0004\b&\u0010\u0016J\u0017\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\r2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b+\u0010*J\u001d\u0010-\u001a\u00020\u0012*\u00020\u00102\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b-\u0010.J\u001b\u00101\u001a\u00020\u0012*\u00020\u00102\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102R$\u00108\u001a\u00020/2\u0006\u00103\u001a\u00020/8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\"\u0010>\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010$\"\u0004\b<\u0010=R*\u0010F\u001a\u00020\b2\u0006\u0010?\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER*\u0010J\u001a\u00020\b2\u0006\u0010?\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010A\u001a\u0004\bH\u0010C\"\u0004\bI\u0010ER\"\u0010N\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010:\u001a\u0004\bL\u0010$\"\u0004\bM\u0010=R\"\u0010T\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010\u0016\"\u0004\bR\u0010SR\"\u0010X\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010:\u001a\u0004\bV\u0010$\"\u0004\bW\u0010=R$\u0010`\u001a\u0004\u0018\u00010Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R*\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR*\u0010l\u001a\u00020\b2\u0006\u0010?\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010A\u001a\u0004\bj\u0010C\"\u0004\bk\u0010ER\u0014\u0010p\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010r\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010oR\u0014\u0010s\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010oR\u001c\u0010w\u001a\n u*\u0004\u0018\u00010t0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010vR\u001c\u0010x\u001a\n u*\u0004\u0018\u00010t0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010vR\u0014\u0010{\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010zR\u0016\u0010|\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00105R\u0016\u0010~\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010AR\u0016\u0010\u007f\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00105R\u0017\u0010\u0080\u0001\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u00105R\u0017\u0010\u0081\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010:R\u0018\u0010\u0083\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010PR\u0018\u0010\u0085\u0001\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u00105R\u0018\u0010\u0089\u0001\u001a\u00030\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u008e\u0001"}, d2 = {"Lcom/snap/camerakit/support/widget/SnapButtonView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "attributeSetId", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "performClick", "()Z", "keyCode", "Landroid/view/KeyEvent;", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onKeyUp", "Landroid/view/accessibility/AccessibilityNodeInfo;", "info", "onInitializeAccessibilityNodeInfo", "(Landroid/view/accessibility/AccessibilityNodeInfo;)V", "s", "()V", "", "t", "()J", "p", "o", "Lcom/snap/camerakit/support/widget/SnapButtonView$a;", "captureType", "q", "(Lcom/snap/camerakit/support/widget/SnapButtonView$a;)V", "n", "view", "u", "(Landroid/view/MotionEvent;Landroid/view/View;)Z", "", "pastEventX", "m", "(Landroid/view/MotionEvent;F)Z", "<set-?>", "a", "F", "getProgress", "()F", "progress", "b", "J", "getProgressDuration", "setProgressDuration", "(J)V", "progressDuration", "value", "c", "I", "getProgressCycleRepeatCount", "()I", "setProgressCycleRepeatCount", "(I)V", "progressCycleRepeatCount", "d", "getProgressCycleEndCapture", "setProgressCycleEndCapture", "progressCycleEndCapture", "e", "getExpandDuration", "setExpandDuration", "expandDuration", "f", "Z", "getCenterFill", "setCenterFill", "(Z)V", "centerFill", "g", "getCenterFillExpandDuration", "setCenterFillExpandDuration", "centerFillExpandDuration", "Lcom/snap/camerakit/support/widget/SnapButtonView$b;", "h", "Lcom/snap/camerakit/support/widget/SnapButtonView$b;", "getOnCaptureRequestListener", "()Lcom/snap/camerakit/support/widget/SnapButtonView$b;", "setOnCaptureRequestListener", "(Lcom/snap/camerakit/support/widget/SnapButtonView$b;)V", "onCaptureRequestListener", "Lkotlin/Function0;", "i", "Lkotlin/jvm/functions/Function0;", "getFallbackTouchHandlerViewProvider", "()Lkotlin/jvm/functions/Function0;", "setFallbackTouchHandlerViewProvider", "(Lkotlin/jvm/functions/Function0;)V", "fallbackTouchHandlerViewProvider", "j", "getFallbackTouchHandlerViewId", "setFallbackTouchHandlerViewId", "fallbackTouchHandlerViewId", "Landroid/graphics/Paint;", "k", "Landroid/graphics/Paint;", "mainCirclePaint", "l", "progressCirclePaint", "centerFillPaint", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "Landroid/animation/ValueAnimator;", "progressCycleExpandAnimator", "centerFillExpandAnimator", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "continuousCaptureStarter", "strokeWidth", "r", "progressRepeatCycle", "progressCycleExpandFactor", "centerFillExpandFactor", "captureInitiatedMillis", "v", "dispatchUnhandledMotionEvents", "w", "motionEventDownX", "", "x", "[I", "temporaryLocation", "Landroid/view/ViewConfiguration;", "y", "Landroid/view/ViewConfiguration;", "viewConfiguration", "camera-kit-support-snap-button_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@SourceDebugExtension({"SMAP\nSnapButtonView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapButtonView.kt\ncom/snap/camerakit/support/widget/SnapButtonView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,562:1\n1#2:563\n*E\n"})
public final class SnapButtonView extends View {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private float progress;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private long progressDuration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int progressCycleRepeatCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int progressCycleEndCapture;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long expandDuration;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean centerFill;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private long centerFillExpandDuration;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private b onCaptureRequestListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private Function0<? extends View> fallbackTouchHandlerViewProvider;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int fallbackTouchHandlerViewId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    private final Paint mainCirclePaint;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final Paint progressCirclePaint;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final Paint centerFillPaint;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ValueAnimator progressCycleExpandAnimator;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ValueAnimator centerFillExpandAnimator;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private final Runnable continuousCaptureStarter;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private float strokeWidth;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int progressRepeatCycle;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private float progressCycleExpandFactor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private float centerFillExpandFactor;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private long captureInitiatedMillis;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private boolean dispatchUnhandledMotionEvents;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private float motionEventDownX;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @NotNull
    private final int[] temporaryLocation;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    private final ViewConfiguration viewConfiguration;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/snap/camerakit/support/widget/SnapButtonView$a;", "", "<init>", "(Ljava/lang/String;I)V", "SNAPSHOT", "CONTINUOUS", "camera-kit-support-snap-button_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public enum a {
        SNAPSHOT,
        CONTINUOUS
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/support/widget/SnapButtonView$b;", "", "Lcom/snap/camerakit/support/widget/SnapButtonView$a;", "captureType", "", "onStart", "(Lcom/snap/camerakit/support/widget/SnapButtonView$a;)V", "onEnd", "camera-kit-support-snap-button_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public interface b {
        void onEnd(@NotNull a captureType);

        void onStart(@NotNull a captureType);
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.SNAPSHOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.CONTINUOUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/view/View;", "f", "()Landroid/view/View;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nSnapButtonView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapButtonView.kt\ncom/snap/camerakit/support/widget/SnapButtonView$fallbackTouchHandlerViewId$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,562:1\n1#2:563\n*E\n"})
    static final class d extends Lambda implements Function0<View> {
        final /* synthetic */ Ref.ObjectRef<View> l;
        final /* synthetic */ SnapButtonView p;
        final /* synthetic */ int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Ref.ObjectRef<View> objectRef, SnapButtonView snapButtonView, int i) {
            super(0);
            this.l = objectRef;
            this.p = snapButtonView;
            this.q = i;
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [T, android.view.View] */
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            View view = this.l.element;
            if (view != null) {
                return view;
            }
            ?? FindViewById = this.p.getRootView().findViewById(this.q);
            if (FindViewById == 0) {
                return null;
            }
            this.l.element = FindViewById;
            return FindViewById;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SnapButtonView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(SnapButtonView this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.centerFillExpandFactor = ((Float) animatedValue).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(SnapButtonView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.q(a.CONTINUOUS);
    }

    private final boolean m(MotionEvent motionEvent, float f) {
        return motionEvent.getEventTime() - motionEvent.getDownTime() < 200 && Math.abs(f - motionEvent.getX()) > ((float) this.viewConfiguration.getScaledTouchSlop());
    }

    private final void n(a captureType) {
        int i = c.a[captureType.ordinal()];
        if (i == 1) {
            announceForAccessibility(getResources().getString(dm0.a.camera_kit_accessibility_label_capture_photo_ended));
        } else if (i == 2) {
            announceForAccessibility(getResources().getString(dm0.a.camera_kit_accessibility_label_capture_video_ended));
        }
        b bVar = this.onCaptureRequestListener;
        if (bVar != null) {
            bVar.onEnd(captureType);
        }
    }

    private final boolean o() {
        long jT = t();
        if (jT == Long.MIN_VALUE) {
            return false;
        }
        if (jT > 200) {
            n(a.CONTINUOUS);
            return true;
        }
        a aVar = a.SNAPSHOT;
        q(aVar);
        n(aVar);
        return true;
    }

    private final boolean p() {
        if (!isEnabled() || getVisibility() == 8 || this.captureInitiatedMillis != Long.MIN_VALUE) {
            return false;
        }
        this.captureInitiatedMillis = SystemClock.elapsedRealtime();
        removeCallbacks(this.continuousCaptureStarter);
        postDelayed(this.continuousCaptureStarter, 200L);
        if (this.progressCycleExpandAnimator.isRunning()) {
            this.progressCycleExpandAnimator.reverse();
            return true;
        }
        this.progressCycleExpandAnimator.setDuration(this.expandDuration).start();
        return true;
    }

    private final void q(a captureType) {
        int i = c.a[captureType.ordinal()];
        if (i == 1) {
            announceForAccessibility(getResources().getString(dm0.a.camera_kit_accessibility_label_capture_photo_started));
        } else if (i == 2) {
            announceForAccessibility(getResources().getString(dm0.a.camera_kit_accessibility_label_capture_video_started));
        }
        b bVar = this.onCaptureRequestListener;
        if (bVar != null) {
            bVar.onStart(captureType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(SnapButtonView this$0, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        this$0.progressCycleExpandFactor = ((Float) animatedValue).floatValue();
        this$0.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        ValueAnimator valueAnimator = this.centerFillExpandAnimator;
        if (valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        this.centerFillExpandFactor = 0.0f;
    }

    private final long t() {
        if (this.captureInitiatedMillis == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        removeCallbacks(this.continuousCaptureStarter);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.captureInitiatedMillis;
        this.captureInitiatedMillis = Long.MIN_VALUE;
        this.progressCycleExpandAnimator.reverse();
        s();
        return jElapsedRealtime;
    }

    private final boolean u(MotionEvent motionEvent, View view) {
        if (view == null) {
            return false;
        }
        view.getLocationOnScreen(this.temporaryLocation);
        motionEvent.setLocation(motionEvent.getRawX() - this.temporaryLocation[0], motionEvent.getRawY() - this.temporaryLocation[1]);
        return view.dispatchTouchEvent(motionEvent);
    }

    public final boolean getCenterFill() {
        return this.centerFill;
    }

    public final long getCenterFillExpandDuration() {
        return this.centerFillExpandDuration;
    }

    public final long getExpandDuration() {
        return this.expandDuration;
    }

    public final int getFallbackTouchHandlerViewId() {
        return this.fallbackTouchHandlerViewId;
    }

    @NotNull
    public final Function0<View> getFallbackTouchHandlerViewProvider() {
        return this.fallbackTouchHandlerViewProvider;
    }

    @Nullable
    public final b getOnCaptureRequestListener() {
        return this.onCaptureRequestListener;
    }

    public final float getProgress() {
        return this.progress;
    }

    public final int getProgressCycleEndCapture() {
        return this.progressCycleEndCapture;
    }

    public final int getProgressCycleRepeatCount() {
        return this.progressCycleRepeatCount;
    }

    public final long getProgressDuration() {
        return this.progressDuration;
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float width = getWidth() * 0.5f;
        float height = getHeight() * 0.5f;
        float fMax = Math.max(Math.max(getPaddingLeft(), getPaddingRight()), Math.max(getPaddingTop(), getPaddingBottom()));
        float fMin = (Math.min(width, height) - (this.strokeWidth * 0.5f)) - fMax;
        float f = this.progressCycleExpandFactor;
        float f2 = ((fMax * f) + fMin) - ((fMin * f) * e.a);
        canvas.drawCircle(width, height, f2, this.mainCirclePaint);
        float f3 = this.progress;
        if (f3 > 0.0f) {
            canvas.drawArc(width - f2, height - f2, width + f2, f2 + height, -90.0f, 360.0f * f3, false, this.progressCirclePaint);
        }
        if (this.centerFill) {
            canvas.drawCircle(width, height, ((Math.min(width, height) - (this.strokeWidth * 0.5f)) - fMax) * 0.8f * this.centerFillExpandFactor, this.centerFillPaint);
        }
        if (this.progressRepeatCycle != this.progressCycleEndCapture || this.progress < 1.0f) {
            return;
        }
        o();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NotNull AccessibilityNodeInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        super.onInitializeAccessibilityNodeInfo(info);
        info.setContentDescription(getResources().getString(dm0.a.camera_kit_accessibility_label_capture_button));
        info.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId(), getResources().getString(dm0.a.camera_kit_accessibility_label_capture_photo)));
        info.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK.getId(), getResources().getString(dm0.a.camera_kit_accessibility_label_capture_video)));
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @NotNull KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return keyCode == 24 ? p() : super.onKeyUp(keyCode, event);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, @NotNull KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return keyCode == 24 ? o() : super.onKeyUp(keyCode, event);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            p();
            this.motionEventDownX = event.getX();
            this.dispatchUnhandledMotionEvents = false;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.dispatchUnhandledMotionEvents) {
                    return u(event, this.fallbackTouchHandlerViewProvider.invoke());
                }
                if (!m(event, this.motionEventDownX)) {
                    return true;
                }
                t();
                this.dispatchUnhandledMotionEvents = true;
                event.setAction(0);
                return u(event, this.fallbackTouchHandlerViewProvider.invoke());
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        o();
        return this.dispatchUnhandledMotionEvents ? u(event, this.fallbackTouchHandlerViewProvider.invoke()) : performClick();
    }

    @Override // android.view.View
    public boolean performClick() {
        super.performClick();
        return true;
    }

    public final void setCenterFill(boolean z) {
        this.centerFill = z;
    }

    public final void setCenterFillExpandDuration(long j) {
        this.centerFillExpandDuration = j;
    }

    public final void setExpandDuration(long j) {
        this.expandDuration = j;
    }

    public final void setFallbackTouchHandlerViewId(int i) {
        if (i == Integer.MIN_VALUE || i == this.fallbackTouchHandlerViewId) {
            return;
        }
        this.fallbackTouchHandlerViewProvider = new d(new Ref.ObjectRef(), this, i);
        this.fallbackTouchHandlerViewId = i;
    }

    public final void setFallbackTouchHandlerViewProvider(@NotNull Function0<? extends View> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.fallbackTouchHandlerViewProvider = function0;
    }

    public final void setOnCaptureRequestListener(@Nullable b bVar) {
        this.onCaptureRequestListener = bVar;
    }

    public final void setProgressCycleEndCapture(int i) {
        if (i <= this.progressCycleRepeatCount) {
            if (i < -1) {
                throw new IllegalArgumentException("Progress cycle to end capture must be equal or greater than 0 or -1 to indicate undefined cycle");
            }
            this.progressCycleEndCapture = i;
        } else {
            throw new IllegalArgumentException("Progress cycle to end capture [" + i + "] cannot be greater than progress cycle repeat count [" + this.progressCycleRepeatCount + ']');
        }
    }

    public final void setProgressCycleRepeatCount(int i) {
        if (i >= this.progressCycleEndCapture) {
            if (i < -1) {
                throw new IllegalArgumentException("Progress cycle repeat count must be equal or greater than 0 or -1 to indicate infinity");
            }
            this.progressCycleRepeatCount = i;
        } else {
            throw new IllegalArgumentException("Progress cycle repeat count [" + i + "] cannot be less than progress cycle to end capture [" + this.progressCycleEndCapture + ']');
        }
    }

    public final void setProgressDuration(long j) {
        this.progressDuration = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapButtonView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.progressDuration = 10000L;
        this.progressCycleEndCapture = -1;
        this.expandDuration = 200L;
        this.centerFillExpandDuration = 300L;
        this.fallbackTouchHandlerViewProvider = com.snap.camerakit.support.widget.a.l;
        this.fallbackTouchHandlerViewId = IntCompanionObject.MIN_VALUE;
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.mainCirclePaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.BUTT);
        this.progressCirclePaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        this.centerFillPaint = paint3;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(e.b);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cm0.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SnapButtonView.r(this.a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new com.snap.camerakit.support.widget.b(this));
        this.progressCycleExpandAnimator = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(e.d);
        valueAnimatorOfFloat2.setDuration(this.progressDuration);
        valueAnimatorOfFloat2.setRepeatCount(0);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cm0.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SnapButtonView.k(this.a, valueAnimator);
            }
        });
        this.centerFillExpandAnimator = valueAnimatorOfFloat2;
        this.continuousCaptureStarter = new Runnable() { // from class: cm0.c
            @Override // java.lang.Runnable
            public final void run() {
                SnapButtonView.l(this.a);
            }
        };
        this.strokeWidth = TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.captureInitiatedMillis = Long.MIN_VALUE;
        this.motionEventDownX = Float.NaN;
        this.temporaryLocation = new int[2];
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        Intrinsics.checkNotNullExpressionValue(viewConfiguration, "get(context)");
        this.viewConfiguration = viewConfiguration;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dm0.b.SnapButtonView, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…nView, attributeSetId, 0)");
        try {
            this.progressDuration = typedArrayObtainStyledAttributes.getInteger(dm0.b.SnapButtonView_progressDuration, (int) this.progressDuration);
            setProgressCycleRepeatCount(typedArrayObtainStyledAttributes.getInteger(dm0.b.SnapButtonView_progressCycleRepeatCount, this.progressCycleRepeatCount));
            setProgressCycleEndCapture(typedArrayObtainStyledAttributes.getInteger(dm0.b.SnapButtonView_progressCycleEndCapture, this.progressCycleEndCapture));
            this.expandDuration = typedArrayObtainStyledAttributes.getInteger(dm0.b.SnapButtonView_expandDuration, (int) this.expandDuration);
            this.strokeWidth = typedArrayObtainStyledAttributes.getDimension(dm0.b.SnapButtonView_strokeWidth, this.strokeWidth);
            int color = typedArrayObtainStyledAttributes.getColor(dm0.b.SnapButtonView_strokeColor, -1);
            int color2 = typedArrayObtainStyledAttributes.getColor(dm0.b.SnapButtonView_strokeColorActivated, -65536);
            int color3 = typedArrayObtainStyledAttributes.getColor(dm0.b.SnapButtonView_centerFillColor, -65536);
            paint.setStrokeWidth(this.strokeWidth);
            paint.setColor(color);
            paint2.setStrokeWidth(this.strokeWidth);
            paint2.setColor(color2);
            paint3.setColor(color3);
            typedArrayObtainStyledAttributes.recycle();
            setFocusable(true);
            setFocusableInTouchMode(true);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
