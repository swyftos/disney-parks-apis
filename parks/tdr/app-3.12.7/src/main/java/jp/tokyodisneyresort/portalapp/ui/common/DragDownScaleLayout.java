package jp.tokyodisneyresort.portalapp.ui.common;

import K8.C0993y;
import Ka.l;
import Ta.m;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.ui.common.DragDownScaleLayout;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p159m0.W;
import p159m0.r;
import p337za.G;

/* JADX INFO: compiled from: DragDownScaleLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00100\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/DragDownScaleLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/MotionEvent;", "event", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "Lza/G;", "computeScroll", "()V", "Lkotlin/Function0;", "y", "LKa/a;", "getOnDragDown", "()LKa/a;", "setOnDragDown", "(LKa/a;)V", "onDragDown", "Lkotlin/Function1;", "", "z", "LKa/l;", "getOnChangeDragDownDiffRate", "()LKa/l;", "setOnChangeDragDownDiffRate", "(LKa/l;)V", "onChangeDragDownDiffRate", "LK8/y;", "A", "LK8/y;", "dragDownScaleHelper", "Lm0/r;", "B", "Lm0/r;", "gestureDetector", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DragDownScaleLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private final C0993y dragDownScaleHelper;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private final r gestureDetector;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onDragDown;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private l<? super Float, G> onChangeDragDownDiffRate;

    /* JADX INFO: compiled from: DragDownScaleLayout.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/common/DragDownScaleLayout$a", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean b(int i10, int i11, View it) {
            C4448t.f(it, "it");
            int left = it.getLeft();
            if (i10 > it.getRight() || left > i10) {
                return false;
            }
            return i11 <= it.getBottom() && it.getTop() <= i11;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e10) {
            C4448t.f(e10, "e");
            final int x10 = (int) e10.getX();
            final int y10 = (int) e10.getY();
            Iterator it = m.y(W.a(DragDownScaleLayout.this), new l() { // from class: K8.D
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DragDownScaleLayout.a.b(x10, y10, (View) obj));
                }
            }).iterator();
            while (it.hasNext()) {
                ((View) it.next()).performClick();
            }
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DragDownScaleLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(DragDownScaleLayout dragDownScaleLayout, float f10) {
        dragDownScaleLayout.onChangeDragDownDiffRate.invoke(Float.valueOf(f10));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(DragDownScaleLayout dragDownScaleLayout) {
        dragDownScaleLayout.onDragDown.invoke();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(float f10) {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O() {
        return G.f62060a;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.dragDownScaleHelper.m();
    }

    public final l<Float, G> getOnChangeDragDownDiffRate() {
        return this.onChangeDragDownDiffRate;
    }

    public final Ka.a<G> getOnDragDown() {
        return this.onDragDown;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        C4448t.f(event, "event");
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        C4448t.f(event, "event");
        this.dragDownScaleHelper.s(event);
        this.gestureDetector.a(event);
        return true;
    }

    public final void setOnChangeDragDownDiffRate(l<? super Float, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onChangeDragDownDiffRate = lVar;
    }

    public final void setOnDragDown(Ka.a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onDragDown = aVar;
    }

    public /* synthetic */ DragDownScaleLayout(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragDownScaleLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onDragDown = new Ka.a() { // from class: K8.z
            @Override // Ka.a
            public final Object invoke() {
                return DragDownScaleLayout.O();
            }
        };
        this.onChangeDragDownDiffRate = new l() { // from class: K8.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DragDownScaleLayout.N(((Float) obj).floatValue());
            }
        };
        C0993y c0993y = new C0993y(this);
        c0993y.u(new l() { // from class: K8.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DragDownScaleLayout.L(this.f4914a, ((Float) obj).floatValue());
            }
        });
        c0993y.v(new Ka.a() { // from class: K8.C
            @Override // Ka.a
            public final Object invoke() {
                return DragDownScaleLayout.M(this.f4915a);
            }
        });
        this.dragDownScaleHelper = c0993y;
        this.gestureDetector = new r(context, new a());
    }
}
