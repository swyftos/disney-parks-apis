package jp.tokyodisneyresort.portalapp.ui.common;

import Ka.l;
import L8.C0383y;
import Ta.m;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.ui.common.DragDownScaleLayout;
import n0.W;
import n0.r;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: DragDownScaleLayout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R.\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00100\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/DragDownScaleLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/view/MotionEvent;", "event", "", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "Lza/G;", "computeScroll", "()V", "Lkotlin/Function0;", "y", "LKa/a;", "getOnDragDown", "()LKa/a;", "setOnDragDown", "(LKa/a;)V", "onDragDown", "Lkotlin/Function1;", "", "z", "LKa/l;", "getOnChangeDragDownDiffRate", "()LKa/l;", "setOnChangeDragDownDiffRate", "(LKa/l;)V", "onChangeDragDownDiffRate", "LL8/y;", "A", "LL8/y;", "dragDownScaleHelper", "Ln0/r;", "B", "Ln0/r;", "gestureDetector", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class DragDownScaleLayout extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final C0383y dragDownScaleHelper;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final r gestureDetector;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private Ka.a<G> onDragDown;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private l<? super Float, G> onChangeDragDownDiffRate;

    /* JADX INFO: compiled from: DragDownScaleLayout.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/common/DragDownScaleLayout$a", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "Landroid/view/MotionEvent;", "e", "", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean b(int i, int i2, View it) {
            C1346t.f(it, "it");
            int left = it.getLeft();
            if (i > it.getRight() || left > i) {
                return false;
            }
            return i2 <= it.getBottom() && it.getTop() <= i2;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e) {
            C1346t.f(e, "e");
            final int x = (int) e.getX();
            final int y = (int) e.getY();
            Iterator it = m.y(W.a(DragDownScaleLayout.this), new l() { // from class: L8.D
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(DragDownScaleLayout.a.b(x, y, (View) obj));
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
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(DragDownScaleLayout dragDownScaleLayout, float f) {
        dragDownScaleLayout.onChangeDragDownDiffRate.invoke(Float.valueOf(f));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(DragDownScaleLayout dragDownScaleLayout) {
        dragDownScaleLayout.onDragDown.invoke();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(float f) {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N() {
        return G.a;
    }

    public void computeScroll() {
        this.dragDownScaleHelper.m();
    }

    public final l<Float, G> getOnChangeDragDownDiffRate() {
        return this.onChangeDragDownDiffRate;
    }

    public final Ka.a<G> getOnDragDown() {
        return this.onDragDown;
    }

    public boolean onInterceptTouchEvent(MotionEvent event) {
        C1346t.f(event, "event");
        return true;
    }

    public boolean onTouchEvent(MotionEvent event) {
        C1346t.f(event, "event");
        this.dragDownScaleHelper.s(event);
        this.gestureDetector.a(event);
        return true;
    }

    public final void setOnChangeDragDownDiffRate(l<? super Float, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onChangeDragDownDiffRate = lVar;
    }

    public final void setOnDragDown(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onDragDown = aVar;
    }

    public /* synthetic */ DragDownScaleLayout(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DragDownScaleLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.onDragDown = new Ka.a() { // from class: L8.z
            @Override // Ka.a
            public final Object invoke() {
                return DragDownScaleLayout.N();
            }
        };
        this.onChangeDragDownDiffRate = new l() { // from class: L8.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DragDownScaleLayout.M(((Float) obj).floatValue());
            }
        };
        C0383y c0383y = new C0383y(this);
        c0383y.u(new l() { // from class: L8.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DragDownScaleLayout.K(this.a, ((Float) obj).floatValue());
            }
        });
        c0383y.v(new Ka.a() { // from class: L8.C
            @Override // Ka.a
            public final Object invoke() {
                return DragDownScaleLayout.L(this.a);
            }
        });
        this.dragDownScaleHelper = c0383y;
        this.gestureDetector = new r(context, new a());
    }
}
