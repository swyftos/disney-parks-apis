package K8;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: K8.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DragDownScaleHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 52\u00020\u0001:\u0002\u0015\u0018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00066"}, d2 = {"LK8/y;", "", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Landroid/view/View;", "child", "", "p", "(Landroid/view/View;)F", "diffRate", "Lza/G;", "t", "(Landroid/view/View;F)V", "Landroid/view/MotionEvent;", "event", "s", "(Landroid/view/MotionEvent;)V", "m", "()V", "a", "Landroid/view/ViewGroup;", "Lkotlin/Function0;", "b", "LKa/a;", "o", "()LKa/a;", "v", "(LKa/a;)V", "onDragDown", "Lkotlin/Function1;", "c", "LKa/l;", "n", "()LKa/l;", "u", "(LKa/l;)V", "onChangeDragDownDiffRate", "", "d", "I", "initialTop", "e", "initialLeft", "", "f", "Z", "dragged", "Lt0/c;", "g", "Lt0/c;", "dragHelper", "h", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0993y {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup parent;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Ka.a<p337za.G> onDragDown;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Ka.l<? super Float, p337za.G> onChangeDragDownDiffRate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int initialTop;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int initialLeft;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean dragged;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final p249t0.c dragHelper;

    /* JADX INFO: renamed from: K8.y$b */
    /* JADX INFO: compiled from: DragDownScaleHelper.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"LK8/y$b;", "Lt0/c$c;", "<init>", "(LK8/y;)V", "Landroid/view/View;", "view", "", "activePointerId", "", "m", "(Landroid/view/View;I)Z", "child", "top", "dy", "b", "(Landroid/view/View;II)I", "left", "dx", "a", "releasedChild", "", "xvel", "yvel", "Lza/G;", "l", "(Landroid/view/View;FF)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends p249t0.c.AbstractC0493c {
        public b() {
        }

        @Override // p249t0.c.AbstractC0493c
        public int a(View child, int left, int dx) {
            C4448t.f(child, "child");
            return C0993y.this.dragged ? left : child.getLeft();
        }

        @Override // p249t0.c.AbstractC0493c
        public int b(View child, int top, int dy) {
            C4448t.f(child, "child");
            C0993y c0993y = C0993y.this;
            c0993y.dragged = c0993y.dragged || C0993y.this.initialTop - top < 0;
            float fP = C0993y.this.p(child);
            C0993y.this.t(child, fP);
            C0993y.this.n().invoke(Float.valueOf(fP));
            return C0993y.this.dragged ? top : child.getTop();
        }

        @Override // p249t0.c.AbstractC0493c
        public void l(View releasedChild, float xvel, float yvel) {
            C4448t.f(releasedChild, "releasedChild");
            if (C0993y.this.initialTop - releasedChild.getTop() < (-C0993y.this.dragHelper.u())) {
                C0993y.this.o().invoke();
            } else {
                C0993y.this.dragHelper.H(releasedChild, C0993y.this.initialLeft, C0993y.this.initialTop);
                C0993y.this.parent.invalidate();
            }
            C0993y.this.dragged = false;
        }

        @Override // p249t0.c.AbstractC0493c
        public boolean m(View view, int activePointerId) {
            C4448t.f(view, "view");
            if (C0993y.this.initialTop != -1 && C0993y.this.initialLeft != -1) {
                return true;
            }
            C0993y.this.initialTop = view.getTop();
            C0993y.this.initialLeft = view.getLeft();
            return true;
        }
    }

    public C0993y(ViewGroup parent) {
        C4448t.f(parent, "parent");
        this.parent = parent;
        this.onDragDown = new Ka.a() { // from class: K8.w
            @Override // Ka.a
            public final Object invoke() {
                return C0993y.r();
            }
        };
        this.onChangeDragDownDiffRate = new Ka.l() { // from class: K8.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C0993y.q(((Float) obj).floatValue());
            }
        };
        this.initialTop = -1;
        this.initialLeft = -1;
        p249t0.c cVarL = p249t0.c.l(parent, 0.7f, new b());
        C4448t.e(cVarL, "create(...)");
        this.dragHelper = cVarL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float p(View child) {
        float top = child.getTop() - this.initialTop;
        if (top > 0.0f) {
            return 1.0f - (top / this.parent.getBottom());
        }
        return 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G q(float f10) {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G r() {
        return p337za.G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(View child, float diffRate) {
        child.setScaleX(diffRate);
        child.setScaleY(diffRate);
    }

    public final void m() {
        if (this.dragHelper.k(true)) {
            this.parent.invalidate();
        }
    }

    public final Ka.l<Float, p337za.G> n() {
        return this.onChangeDragDownDiffRate;
    }

    public final Ka.a<p337za.G> o() {
        return this.onDragDown;
    }

    public final void s(MotionEvent event) {
        C4448t.f(event, "event");
        this.dragHelper.z(event);
    }

    public final void u(Ka.l<? super Float, p337za.G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onChangeDragDownDiffRate = lVar;
    }

    public final void v(Ka.a<p337za.G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onDragDown = aVar;
    }
}
