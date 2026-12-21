package kotlin;

import Ka.l;
import Ta.m;
import android.app.Activity;
import android.view.View;
import androidx.navigation.R$id;
import java.lang.ref.WeakReference;
import p144kotlin.jvm.internal.AbstractC4450v;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@p144kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, d2 = {"LN1/B;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "viewId", "LN1/m;", "b", "(Landroid/app/Activity;I)LN1/m;", "Landroid/view/View;", "view", "c", "(Landroid/view/View;)LN1/m;", "controller", "Lza/G;", "f", "(Landroid/view/View;LN1/m;)V", "d", "e", "navigation-runtime_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f8972a = new B();

    /* JADX INFO: compiled from: Navigation.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/view/View;", "it", "a", "(Landroid/view/View;)Landroid/view/View;"}, k = 3, mv = {1, e.STRING_SET_FIELD_NUMBER, 0})
    static final class a extends AbstractC4450v implements l<View, View> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8973a = new a();

        a() {
            super(1);
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke(View it) {
            C4448t.f(it, "it");
            Object parent = it.getParent();
            if (parent instanceof View) {
                return (View) parent;
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Navigation.kt */
    @p144kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/View;", "it", "LN1/m;", "a", "(Landroid/view/View;)LN1/m;"}, k = 3, mv = {1, e.STRING_SET_FIELD_NUMBER, 0})
    static final class b extends AbstractC4450v implements l<View, m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f8974a = new b();

        b() {
            super(1);
        }

        @Override // Ka.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m invoke(View it) {
            C4448t.f(it, "it");
            return B.f8972a.e(it);
        }
    }

    private B() {
    }

    public static final m b(Activity activity, int viewId) {
        C4448t.f(activity, "activity");
        View viewP = androidx.core.app.a.p(activity, viewId);
        C4448t.e(viewP, "requireViewById<View>(activity, viewId)");
        m mVarD = f8972a.d(viewP);
        if (mVarD != null) {
            return mVarD;
        }
        throw new IllegalStateException("Activity " + activity + " does not have a NavController set on " + viewId);
    }

    public static final m c(View view) {
        C4448t.f(view, "view");
        m mVarD = f8972a.d(view);
        if (mVarD != null) {
            return mVarD;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    private final m d(View view) {
        return (m) m.C(m.J(m.p(view, a.f8973a), b.f8974a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m e(View view) {
        Object tag = view.getTag(R$id.nav_controller_view_tag);
        if (tag instanceof WeakReference) {
            return (m) ((WeakReference) tag).get();
        }
        if (tag instanceof m) {
            return (m) tag;
        }
        return null;
    }

    public static final void f(View view, m controller) {
        C4448t.f(view, "view");
        view.setTag(R$id.nav_controller_view_tag, controller);
    }
}
