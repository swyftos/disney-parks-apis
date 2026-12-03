package U7;

import android.view.View;
import android.view.ViewGroup;
import c0.f;
import n0.G;
import n0.Q;
import n0.f0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: InsetsExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001d\u0010\b\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\u0005\u001a\u001d\u0010\t\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\u0005\u001a\u001d\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\r\u001a\u0011\u0010\u0011\u001a\u00020\u0010*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroid/view/View;", "", "set", "Lza/G;", "e", "(Landroid/view/View;Z)V", "f", "j", "g", "h", "content", "root", "l", "(Landroid/view/View;Landroid/view/View;)V", "target", "c", "", "n", "(Landroid/view/View;)I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class M {

    /* JADX INFO: compiled from: InsetsExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements G {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        public a(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public final f0 a(View v, f0 windowInsets) {
            C1346t.f(v, "v");
            C1346t.f(windowInsets, "windowInsets");
            f fVarF = windowInsets.f(f0.k.e());
            C1346t.e(fVarF, "getInsets(...)");
            ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = this.a + fVarF.a;
                marginLayoutParams.topMargin = this.b + fVarF.b;
                marginLayoutParams.rightMargin = this.c + fVarF.c;
                marginLayoutParams.bottomMargin = this.d + fVarF.d;
                v.requestLayout();
            }
            Q.y0(v, (G) null);
            return windowInsets;
        }
    }

    /* JADX INFO: compiled from: InsetsExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements G {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        public b(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public final f0 a(View v, f0 windowInsets) {
            C1346t.f(v, "v");
            C1346t.f(windowInsets, "windowInsets");
            f fVarF = windowInsets.f(f0.k.e());
            C1346t.e(fVarF, "getInsets(...)");
            v.setPadding(this.a + fVarF.a, this.b + fVarF.b, this.c + fVarF.c, this.d + fVarF.d);
            Q.y0(v, (G) null);
            return windowInsets;
        }
    }

    /* JADX INFO: compiled from: InsetsExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements G {
        final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        public final f0 a(View v, f0 windowInsets) {
            C1346t.f(v, "v");
            C1346t.f(windowInsets, "windowInsets");
            f fVarF = windowInsets.f(f0.k.e());
            C1346t.e(fVarF, "getInsets(...)");
            ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = this.a + fVarF.d;
                v.requestLayout();
            }
            Q.y0(v, (G) null);
            return windowInsets;
        }
    }

    /* JADX INFO: compiled from: InsetsExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements G {
        final /* synthetic */ int a;

        public d(int i) {
            this.a = i;
        }

        public final f0 a(View v, f0 windowInsets) {
            C1346t.f(v, "v");
            C1346t.f(windowInsets, "windowInsets");
            f fVarF = windowInsets.f(f0.k.e());
            C1346t.e(fVarF, "getInsets(...)");
            v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), this.a + fVarF.d);
            Q.y0(v, (G) null);
            return windowInsets;
        }
    }

    /* JADX INFO: compiled from: InsetsExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements G {
        final /* synthetic */ int a;

        public e(int i) {
            this.a = i;
        }

        public final f0 a(View v, f0 windowInsets) {
            C1346t.f(v, "v");
            C1346t.f(windowInsets, "windowInsets");
            f fVarF = windowInsets.f(f0.k.e());
            C1346t.e(fVarF, "getInsets(...)");
            ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = this.a + fVarF.b;
                v.requestLayout();
            }
            Q.y0(v, (G) null);
            return windowInsets;
        }
    }

    public static final void c(final View target, View root) {
        C1346t.f(target, "target");
        C1346t.f(root, "root");
        ViewGroup.LayoutParams layoutParams = target.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        final int i = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
        Q.y0(root, new G() { // from class: ya.L
            public final f0 a(View view, f0 f0Var) {
                return M.d(target, i, view, f0Var);
            }
        });
        root.requestApplyInsets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 d(View view, int i, View view2, f0 windowInsets) {
        C1346t.f(view2, "<unused var>");
        C1346t.f(windowInsets, "windowInsets");
        boolean zO = windowInsets.o(f0.k.a());
        f fVarF = windowInsets.f(f0.k.a());
        C1346t.e(fVarF, "getInsets(...)");
        f fVarF2 = windowInsets.f(f0.k.e());
        C1346t.e(fVarF2, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = i + (zO ? fVarF.d : fVarF2.d);
        view.setLayoutParams(marginLayoutParams);
        return windowInsets;
    }

    public static final void e(View view, boolean z) {
        C1346t.f(view, "<this>");
        if (z) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            Q.y0(view, new a(marginLayoutParams != null ? marginLayoutParams.leftMargin : 0, marginLayoutParams != null ? marginLayoutParams.topMargin : 0, marginLayoutParams != null ? marginLayoutParams.rightMargin : 0, marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0));
            view.requestApplyInsets();
        }
    }

    public static final void f(View view, boolean z) {
        C1346t.f(view, "<this>");
        if (z) {
            int paddingLeft = view.getPaddingLeft();
            int paddingTop = view.getPaddingTop();
            int paddingRight = view.getPaddingRight();
            int paddingBottom = view.getPaddingBottom();
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                viewGroup.setClipToPadding(false);
            }
            Q.y0(view, new b(paddingLeft, paddingTop, paddingRight, paddingBottom));
            view.requestApplyInsets();
        }
    }

    public static final void g(View view, boolean z) {
        C1346t.f(view, "<this>");
        if (z) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            Q.y0(view, new c(marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0));
            view.requestApplyInsets();
        }
    }

    public static final void h(View view, boolean z) {
        C1346t.f(view, "<this>");
        if (z) {
            int paddingBottom = view.getPaddingBottom();
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                viewGroup.setClipToPadding(false);
            }
            Q.y0(view, new d(paddingBottom));
            view.requestApplyInsets();
        }
    }

    public static /* synthetic */ void i(View view, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        h(view, z);
    }

    public static final void j(View view, boolean z) {
        C1346t.f(view, "<this>");
        if (z) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            Q.y0(view, new e(marginLayoutParams != null ? marginLayoutParams.topMargin : 0));
            view.requestApplyInsets();
        }
    }

    public static /* synthetic */ void k(View view, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        j(view, z);
    }

    public static final void l(final View content, View root) {
        C1346t.f(content, "content");
        C1346t.f(root, "root");
        final int paddingBottom = content.getPaddingBottom();
        ViewGroup viewGroup = content instanceof ViewGroup ? (ViewGroup) content : null;
        if (viewGroup != null) {
            viewGroup.setClipToPadding(false);
        }
        Q.y0(root, new G() { // from class: ya.K
            public final f0 a(View view, f0 f0Var) {
                return M.m(content, paddingBottom, view, f0Var);
            }
        });
        root.requestApplyInsets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 m(View view, int i, View v, f0 windowInsets) {
        C1346t.f(v, "v");
        C1346t.f(windowInsets, "windowInsets");
        f fVarF = windowInsets.f(f0.k.e());
        C1346t.e(fVarF, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i + fVarF.d);
        v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), -fVarF.d);
        return windowInsets;
    }

    public static final int n(View view) {
        f fVarF;
        C1346t.f(view, "<this>");
        f0 f0VarE = Q.E(view);
        if (f0VarE == null || (fVarF = f0VarE.f(f0.k.d())) == null) {
            return 0;
        }
        return fVarF.d;
    }
}
