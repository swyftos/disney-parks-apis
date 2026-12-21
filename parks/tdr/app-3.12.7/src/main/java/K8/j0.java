package K8;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: StickyDoubleHeadersTouchListener.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\r\u0017B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u000b\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0015R \u0010\u0019\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010 \u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"LK8/j0;", "Landroidx/recyclerview/widget/RecyclerView$t;", "Landroid/content/Context;", "context", "Lpa/d;", "decor", "<init>", "(Landroid/content/Context;Lpa/d;)V", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroid/view/MotionEvent;", "e", "Lza/G;", "a", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "", "c", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "disallowIntercept", "(Z)V", "Landroid/view/GestureDetector;", "Landroid/view/GestureDetector;", "mTapDetector", "b", "Lpa/d;", "mDecor", "LK8/j0$a;", "LK8/j0$a;", "d", "()LK8/j0$a;", "f", "(LK8/j0$a;)V", "onHeaderClickListener", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j0 implements RecyclerView.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private GestureDetector mTapDetector;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private p207pa.d<?, ?> mDecor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a onHeaderClickListener;

    /* JADX INFO: compiled from: StickyDoubleHeadersTouchListener.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"LK8/j0$a;", "", "Landroid/view/View;", "header", "", "x", "Lza/G;", "b", "(Landroid/view/View;F)V", "subHeader", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        void b(View header, float x10);

        void f(View subHeader, float x10);
    }

    /* JADX INFO: compiled from: StickyDoubleHeadersTouchListener.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"LK8/j0$b;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "<init>", "(LK8/j0;)V", "Landroid/view/MotionEvent;", "e", "", "onSingleTapUp", "(Landroid/view/MotionEvent;)Z", "onDoubleTap", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e10) {
            C4448t.f(e10, "e");
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e10) {
            C4448t.f(e10, "e");
            p207pa.d dVar = j0.this.mDecor;
            View viewK = dVar != null ? dVar.k(e10.getX(), e10.getY()) : null;
            if (viewK != null) {
                a onHeaderClickListener = j0.this.getOnHeaderClickListener();
                if (onHeaderClickListener != null) {
                    onHeaderClickListener.b(viewK, e10.getX());
                }
                return true;
            }
            p207pa.d dVar2 = j0.this.mDecor;
            View viewL = dVar2 != null ? dVar2.l(e10.getX(), e10.getY()) : null;
            if (viewL == null) {
                return super.onSingleTapUp(e10);
            }
            a onHeaderClickListener2 = j0.this.getOnHeaderClickListener();
            if (onHeaderClickListener2 != null) {
                onHeaderClickListener2.f(viewL, e10.getX());
            }
            return true;
        }
    }

    public j0(Context context, p207pa.d<?, ?> decor) {
        C4448t.f(context, "context");
        C4448t.f(decor, "decor");
        this.mTapDetector = new GestureDetector(context, new b());
        this.mDecor = decor;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void a(RecyclerView rv, MotionEvent e10) {
        C4448t.f(rv, "rv");
        C4448t.f(e10, "e");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public boolean c(RecyclerView rv, MotionEvent e10) {
        C4448t.f(rv, "rv");
        C4448t.f(e10, "e");
        return this.mTapDetector.onTouchEvent(e10);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final a getOnHeaderClickListener() {
        return this.onHeaderClickListener;
    }

    public final void f(a aVar) {
        this.onHeaderClickListener = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.t
    public void e(boolean disallowIntercept) {
    }
}
