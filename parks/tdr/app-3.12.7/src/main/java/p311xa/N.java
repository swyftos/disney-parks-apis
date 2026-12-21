package p311xa;

import android.view.View;
import android.view.ViewGroup;
import p015b0.f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p159m0.G;
import p159m0.Q;
import p159m0.f0;

/* JADX INFO: compiled from: InsetsExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001d\u0010\b\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\b\u0010\u0005\u001a\u001d\u0010\t\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\t\u0010\u0005\u001a\u001d\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\r\u001a\u0011\u0010\u0011\u001a\u00020\u0010*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroid/view/View;", "", "set", "Lza/G;", "e", "(Landroid/view/View;Z)V", "f", "j", "g", "h", "content", "root", "l", "(Landroid/view/View;Landroid/view/View;)V", "target", "c", "", "n", "(Landroid/view/View;)I", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class N {

    /* JADX INFO: compiled from: InsetsExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f60577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f60578c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f60579d;

        public a(int i10, int i11, int i12, int i13) {
            this.f60576a = i10;
            this.f60577b = i11;
            this.f60578c = i12;
            this.f60579d = i13;
        }

        @Override // p159m0.G
        public final f0 a(View v10, f0 windowInsets) {
            C4448t.f(v10, "v");
            C4448t.f(windowInsets, "windowInsets");
            f fVarF = windowInsets.f(f0.k.e());
            C4448t.e(fVarF, "getInsets(...)");
            ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = this.f60576a + fVarF.f22481a;
                marginLayoutParams.topMargin = this.f60577b + fVarF.f22482b;
                marginLayoutParams.rightMargin = this.f60578c + fVarF.f22483c;
                marginLayoutParams.bottomMargin = this.f60579d + fVarF.f22484d;
                v10.requestLayout();
            }
            Q.y0(v10, null);
            return windowInsets;
        }
    }

    /* JADX INFO: compiled from: InsetsExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f60581b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f60582c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f60583d;

        public b(int i10, int i11, int i12, int i13) {
            this.f60580a = i10;
            this.f60581b = i11;
            this.f60582c = i12;
            this.f60583d = i13;
        }

        @Override // p159m0.G
        public final f0 a(View v10, f0 windowInsets) {
            C4448t.f(v10, "v");
            C4448t.f(windowInsets, "windowInsets");
            f fVarF = windowInsets.f(f0.k.e());
            C4448t.e(fVarF, "getInsets(...)");
            v10.setPadding(this.f60580a + fVarF.f22481a, this.f60581b + fVarF.f22482b, this.f60582c + fVarF.f22483c, this.f60583d + fVarF.f22484d);
            Q.y0(v10, null);
            return windowInsets;
        }
    }

    /* JADX INFO: compiled from: InsetsExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60584a;

        public c(int i10) {
            this.f60584a = i10;
        }

        @Override // p159m0.G
        public final f0 a(View v10, f0 windowInsets) {
            C4448t.f(v10, "v");
            C4448t.f(windowInsets, "windowInsets");
            f fVarF = windowInsets.f(f0.k.e());
            C4448t.e(fVarF, "getInsets(...)");
            ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = this.f60584a + fVarF.f22484d;
                v10.requestLayout();
            }
            Q.y0(v10, null);
            return windowInsets;
        }
    }

    /* JADX INFO: compiled from: InsetsExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60585a;

        public d(int i10) {
            this.f60585a = i10;
        }

        @Override // p159m0.G
        public final f0 a(View v10, f0 windowInsets) {
            C4448t.f(v10, "v");
            C4448t.f(windowInsets, "windowInsets");
            f fVarF = windowInsets.f(f0.k.e());
            C4448t.e(fVarF, "getInsets(...)");
            v10.setPadding(v10.getPaddingLeft(), v10.getPaddingTop(), v10.getPaddingRight(), this.f60585a + fVarF.f22484d);
            Q.y0(v10, null);
            return windowInsets;
        }
    }

    /* JADX INFO: compiled from: InsetsExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f60586a;

        public e(int i10) {
            this.f60586a = i10;
        }

        @Override // p159m0.G
        public final f0 a(View v10, f0 windowInsets) {
            C4448t.f(v10, "v");
            C4448t.f(windowInsets, "windowInsets");
            f fVarF = windowInsets.f(f0.k.e());
            C4448t.e(fVarF, "getInsets(...)");
            ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = this.f60586a + fVarF.f22482b;
                v10.requestLayout();
            }
            Q.y0(v10, null);
            return windowInsets;
        }
    }

    public static final void c(final View target, View root) {
        C4448t.f(target, "target");
        C4448t.f(root, "root");
        ViewGroup.LayoutParams layoutParams = target.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        final int i10 = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
        Q.y0(root, new G() { // from class: xa.M
            @Override // p159m0.G
            public final f0 a(View view, f0 f0Var) {
                return N.d(target, i10, view, f0Var);
            }
        });
        root.requestApplyInsets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 d(View view, int i10, View view2, f0 windowInsets) {
        C4448t.f(view2, "<unused var>");
        C4448t.f(windowInsets, "windowInsets");
        boolean zO = windowInsets.o(f0.k.a());
        f fVarF = windowInsets.f(f0.k.a());
        C4448t.e(fVarF, "getInsets(...)");
        f fVarF2 = windowInsets.f(f0.k.e());
        C4448t.e(fVarF2, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = i10 + (zO ? fVarF.f22484d : fVarF2.f22484d);
        view.setLayoutParams(marginLayoutParams);
        return windowInsets;
    }

    public static final void e(View view, boolean z10) {
        C4448t.f(view, "<this>");
        if (z10) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            Q.y0(view, new a(marginLayoutParams != null ? marginLayoutParams.leftMargin : 0, marginLayoutParams != null ? marginLayoutParams.topMargin : 0, marginLayoutParams != null ? marginLayoutParams.rightMargin : 0, marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0));
            view.requestApplyInsets();
        }
    }

    public static final void f(View view, boolean z10) {
        C4448t.f(view, "<this>");
        if (z10) {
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

    public static final void g(View view, boolean z10) {
        C4448t.f(view, "<this>");
        if (z10) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            Q.y0(view, new c(marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0));
            view.requestApplyInsets();
        }
    }

    public static final void h(View view, boolean z10) {
        C4448t.f(view, "<this>");
        if (z10) {
            int paddingBottom = view.getPaddingBottom();
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup != null) {
                viewGroup.setClipToPadding(false);
            }
            Q.y0(view, new d(paddingBottom));
            view.requestApplyInsets();
        }
    }

    public static /* synthetic */ void i(View view, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        h(view, z10);
    }

    public static final void j(View view, boolean z10) {
        C4448t.f(view, "<this>");
        if (z10) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            Q.y0(view, new e(marginLayoutParams != null ? marginLayoutParams.topMargin : 0));
            view.requestApplyInsets();
        }
    }

    public static /* synthetic */ void k(View view, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        j(view, z10);
    }

    public static final void l(final View content, View root) {
        C4448t.f(content, "content");
        C4448t.f(root, "root");
        final int paddingBottom = content.getPaddingBottom();
        ViewGroup viewGroup = content instanceof ViewGroup ? (ViewGroup) content : null;
        if (viewGroup != null) {
            viewGroup.setClipToPadding(false);
        }
        Q.y0(root, new G() { // from class: xa.L
            @Override // p159m0.G
            public final f0 a(View view, f0 f0Var) {
                return N.m(content, paddingBottom, view, f0Var);
            }
        });
        root.requestApplyInsets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 m(View view, int i10, View v10, f0 windowInsets) {
        C4448t.f(v10, "v");
        C4448t.f(windowInsets, "windowInsets");
        f fVarF = windowInsets.f(f0.k.e());
        C4448t.e(fVarF, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10 + fVarF.f22484d);
        v10.setPadding(v10.getPaddingLeft(), v10.getPaddingTop(), v10.getPaddingRight(), -fVarF.f22484d);
        return windowInsets;
    }

    public static final int n(View view) {
        f fVarF;
        C4448t.f(view, "<this>");
        f0 f0VarE = Q.E(view);
        if (f0VarE == null || (fVarF = f0VarE.f(f0.k.d())) == null) {
            return 0;
        }
        return fVarF.f22484d;
    }
}
