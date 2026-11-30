package androidx.core.view.insets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class ProtectionLayout extends FrameLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f7480c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b> f7481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f7482b;

    class a implements b.a.InterfaceC0100a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FrameLayout.LayoutParams f7483a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f7484b;

        a(FrameLayout.LayoutParams layoutParams, View view) {
            this.f7483a = layoutParams;
            this.f7484b = view;
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0100a
        public void a(Drawable drawable) {
            this.f7484b.setBackground(drawable);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0100a
        public void b(i4.e eVar) {
            FrameLayout.LayoutParams layoutParams = this.f7483a;
            layoutParams.leftMargin = eVar.f17353a;
            layoutParams.topMargin = eVar.f17354b;
            layoutParams.rightMargin = eVar.f17355c;
            layoutParams.bottomMargin = eVar.f17356d;
            this.f7484b.setLayoutParams(layoutParams);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0100a
        public void c(int i6) {
            FrameLayout.LayoutParams layoutParams = this.f7483a;
            layoutParams.height = i6;
            this.f7484b.setLayoutParams(layoutParams);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0100a
        public void d(boolean z6) {
            this.f7484b.setVisibility(z6 ? 0 : 8);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0100a
        public void e(float f6) {
            this.f7484b.setAlpha(f6);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0100a
        public void f(int i6) {
            FrameLayout.LayoutParams layoutParams = this.f7483a;
            layoutParams.width = i6;
            this.f7484b.setLayoutParams(layoutParams);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0100a
        public void g(float f6) {
            this.f7484b.setTranslationX(f6);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0100a
        public void h(float f6) {
            this.f7484b.setTranslationY(f6);
        }
    }

    public ProtectionLayout(Context context, List<b> list) {
        super(context);
        this.f7481a = new ArrayList();
        setProtections(list);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x008c  */
    private void a(Context context, int i6, b bVar) {
        int iQ;
        int i7;
        int iM;
        b.a aVarC = bVar.c();
        int iE = bVar.e();
        int i8 = -1;
        if (iE != 1) {
            if (iE == 2) {
                iM = aVarC.m();
                i7 = 48;
            } else if (iE == 4) {
                iQ = aVarC.q();
                i7 = 5;
            } else {
                if (iE != 8) {
                    throw new IllegalArgumentException("Unexpected side: " + bVar.e());
                }
                iM = aVarC.m();
                i7 = 80;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i8, iM, i7);
            i4.e eVarN = aVarC.n();
            layoutParams.leftMargin = eVarN.f17353a;
            layoutParams.topMargin = eVarN.f17354b;
            layoutParams.rightMargin = eVarN.f17355c;
            layoutParams.bottomMargin = eVarN.f17356d;
            View view = new View(context);
            view.setTag(f7480c);
            view.setTranslationX(aVarC.o());
            view.setTranslationY(aVarC.p());
            view.setAlpha(aVarC.k());
            view.setVisibility(aVarC.r() ? 0 : 8);
            view.setBackground(aVarC.l());
            aVarC.t(new a(layoutParams, view));
            addView(view, i6, layoutParams);
        }
        iQ = aVarC.q();
        i7 = 3;
        i8 = iQ;
        iM = -1;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i8, iM, i7);
        i4.e eVarN2 = aVarC.n();
        layoutParams2.leftMargin = eVarN2.f17353a;
        layoutParams2.topMargin = eVarN2.f17354b;
        layoutParams2.rightMargin = eVarN2.f17355c;
        layoutParams2.bottomMargin = eVarN2.f17356d;
        View view2 = new View(context);
        view2.setTag(f7480c);
        view2.setTranslationX(aVarC.o());
        view2.setTranslationY(aVarC.p());
        view2.setAlpha(aVarC.k());
        view2.setVisibility(aVarC.r() ? 0 : 8);
        view2.setBackground(aVarC.l());
        aVarC.t(new a(layoutParams2, view2));
        addView(view2, i6, layoutParams2);
    }

    private void b() {
        if (this.f7481a.isEmpty()) {
            d();
            return;
        }
        SystemBarStateMonitor orInstallSystemBarStateMonitor = getOrInstallSystemBarStateMonitor();
        d();
        this.f7482b = new c(orInstallSystemBarStateMonitor, this.f7481a);
        int childCount = getChildCount();
        int iG = this.f7482b.g();
        for (int i6 = 0; i6 < iG; i6++) {
            a(getContext(), i6 + childCount, this.f7482b.f(i6));
        }
    }

    private void c() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(e4.d.R);
        if (tag instanceof SystemBarStateMonitor) {
            SystemBarStateMonitor systemBarStateMonitor = (SystemBarStateMonitor) tag;
            if (systemBarStateMonitor.l()) {
                return;
            }
            systemBarStateMonitor.i();
            viewGroup.setTag(e4.d.R, null);
        }
    }

    private void d() {
        if (this.f7482b != null) {
            removeViews(getChildCount() - this.f7482b.g(), this.f7482b.g());
            int iG = this.f7482b.g();
            for (int i6 = 0; i6 < iG; i6++) {
                this.f7482b.f(i6).c().t(null);
            }
            this.f7482b.e();
            this.f7482b = null;
        }
    }

    private SystemBarStateMonitor getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(e4.d.R);
        if (tag instanceof SystemBarStateMonitor) {
            return (SystemBarStateMonitor) tag;
        }
        SystemBarStateMonitor systemBarStateMonitor = new SystemBarStateMonitor(viewGroup);
        viewGroup.setTag(e4.d.R, systemBarStateMonitor);
        return systemBarStateMonitor;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != f7480c) {
            c cVar = this.f7482b;
            int childCount = getChildCount() - (cVar != null ? cVar.g() : 0);
            if (i6 > childCount || i6 < 0) {
                i6 = childCount;
            }
        }
        super.addView(view, i6, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        c();
    }

    public void setProtections(List<b> list) {
        this.f7481a.clear();
        this.f7481a.addAll(list);
        if (isAttachedToWindow()) {
            b();
            requestApplyInsets();
        }
    }
}
