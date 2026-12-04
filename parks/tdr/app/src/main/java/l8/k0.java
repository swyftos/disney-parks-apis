package L8;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: StickyHeaderTouchListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\rB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u000b\u0010\u0013R\u0018\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R:\u0010!\u001a\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f0\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"LL8/k0;", "Landroidx/recyclerview/widget/RecyclerView$t;", "Landroid/content/Context;", "context", "Lqa/h;", "decor", "<init>", "(Landroid/content/Context;Lqa/h;)V", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroid/view/MotionEvent;", "e", "Lza/G;", "a", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "", "c", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "disallowIntercept", "(Z)V", "Lqa/h;", "Landroid/view/GestureDetector;", "b", "Landroid/view/GestureDetector;", "tapDetector", "Lkotlin/Function3;", "Landroid/view/View;", "", "LKa/q;", "f", "()LKa/q;", "h", "(LKa/q;)V", "onHeaderClickListener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class k0 implements RecyclerView.t {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p049qa.h<?> decor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private GestureDetector tapDetector;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Ka.q<? super View, ? super Float, ? super Float, p079za.G> onHeaderClickListener;

    /* JADX INFO: compiled from: StickyHeaderTouchListener.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"LL8/k0$a;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "<init>", "(LL8/k0;)V", "Landroid/view/MotionEvent;", "event", "", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", "e", "onDoubleTap", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e) {
            C1346t.f(e, "e");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent event) {
            C1346t.f(event, "event");
            View viewI = k0.this.decor.i(event.getX(), event.getY());
            if (viewI == null) {
                return super.onSingleTapUp(event);
            }
            k0.this.f().invoke(viewI, Float.valueOf(event.getX()), Float.valueOf(event.getY()));
            return true;
        }
    }

    public k0(Context context, p049qa.h<?> decor) {
        C1346t.f(context, "context");
        C1346t.f(decor, "decor");
        this.decor = decor;
        this.tapDetector = new GestureDetector(context, new a());
        this.onHeaderClickListener = new Ka.q() { // from class: L8.j0
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return k0.g((View) obj, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G g(View view, float f, float f2) {
        C1346t.f(view, "<unused var>");
        return p079za.G.a;
    }

    public void a(RecyclerView rv, MotionEvent e) {
        C1346t.f(rv, "rv");
        C1346t.f(e, "e");
    }

    public boolean c(RecyclerView rv, MotionEvent e) {
        C1346t.f(rv, "rv");
        C1346t.f(e, "e");
        return this.tapDetector.onTouchEvent(e);
    }

    public final Ka.q<View, Float, Float, p079za.G> f() {
        return this.onHeaderClickListener;
    }

    public final void h(Ka.q<? super View, ? super Float, ? super Float, p079za.G> qVar) {
        C1346t.f(qVar, "<set-?>");
        this.onHeaderClickListener = qVar;
    }

    public void e(boolean disallowIntercept) {
    }
}
