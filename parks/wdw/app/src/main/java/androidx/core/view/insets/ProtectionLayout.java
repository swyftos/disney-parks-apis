package androidx.core.view.insets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ProtectionLayout extends FrameLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f7183c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b> f7184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f7185b;

    class a implements b.a.InterfaceC0094a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FrameLayout.LayoutParams f7186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f7187b;

        a(FrameLayout.LayoutParams layoutParams, View view) {
            this.f7186a = layoutParams;
            this.f7187b = view;
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0094a
        public void a(Drawable drawable) {
            this.f7187b.setBackground(drawable);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0094a
        public void b(m4.e eVar) {
            FrameLayout.LayoutParams layoutParams = this.f7186a;
            layoutParams.leftMargin = eVar.f18721a;
            layoutParams.topMargin = eVar.f18722b;
            layoutParams.rightMargin = eVar.f18723c;
            layoutParams.bottomMargin = eVar.f18724d;
            this.f7187b.setLayoutParams(layoutParams);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0094a
        public void c(int i6) {
            FrameLayout.LayoutParams layoutParams = this.f7186a;
            layoutParams.height = i6;
            this.f7187b.setLayoutParams(layoutParams);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0094a
        public void d(boolean z5) {
            this.f7187b.setVisibility(z5 ? 0 : 8);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0094a
        public void e(float f6) {
            this.f7187b.setAlpha(f6);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0094a
        public void f(int i6) {
            FrameLayout.LayoutParams layoutParams = this.f7186a;
            layoutParams.width = i6;
            this.f7187b.setLayoutParams(layoutParams);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0094a
        public void g(float f6) {
            this.f7187b.setTranslationX(f6);
        }

        @Override // androidx.core.view.insets.b.a.InterfaceC0094a
        public void h(float f6) {
            this.f7187b.setTranslationY(f6);
        }
    }

    public ProtectionLayout(Context context, List<b> list) {
        super(context);
        this.f7184a = new ArrayList();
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
            m4.e eVarN = aVarC.n();
            layoutParams.leftMargin = eVarN.f18721a;
            layoutParams.topMargin = eVarN.f18722b;
            layoutParams.rightMargin = eVarN.f18723c;
            layoutParams.bottomMargin = eVarN.f18724d;
            View view = new View(context);
            view.setTag(f7183c);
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
        m4.e eVarN2 = aVarC.n();
        layoutParams2.leftMargin = eVarN2.f18721a;
        layoutParams2.topMargin = eVarN2.f18722b;
        layoutParams2.rightMargin = eVarN2.f18723c;
        layoutParams2.bottomMargin = eVarN2.f18724d;
        View view2 = new View(context);
        view2.setTag(f7183c);
        view2.setTranslationX(aVarC.o());
        view2.setTranslationY(aVarC.p());
        view2.setAlpha(aVarC.k());
        view2.setVisibility(aVarC.r() ? 0 : 8);
        view2.setBackground(aVarC.l());
        aVarC.t(new a(layoutParams2, view2));
        addView(view2, i6, layoutParams2);
    }

    private void b() {
        if (this.f7184a.isEmpty()) {
            d();
            return;
        }
        SystemBarStateMonitor orInstallSystemBarStateMonitor = getOrInstallSystemBarStateMonitor();
        d();
        this.f7185b = new c(orInstallSystemBarStateMonitor, this.f7184a);
        int childCount = getChildCount();
        int i6 = this.f7185b.i();
        for (int i7 = 0; i7 < i6; i7++) {
            a(getContext(), i7 + childCount, this.f7185b.h(i7));
        }
    }

    private void c() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(i4.e.tag_system_bar_state_monitor);
        if (tag instanceof SystemBarStateMonitor) {
            SystemBarStateMonitor systemBarStateMonitor = (SystemBarStateMonitor) tag;
            if (systemBarStateMonitor.l()) {
                return;
            }
            systemBarStateMonitor.i();
            viewGroup.setTag(i4.e.tag_system_bar_state_monitor, null);
        }
    }

    private void d() {
        if (this.f7185b != null) {
            removeViews(getChildCount() - this.f7185b.i(), this.f7185b.i());
            int i6 = this.f7185b.i();
            for (int i7 = 0; i7 < i6; i7++) {
                this.f7185b.h(i7).c().t(null);
            }
            this.f7185b.g();
            this.f7185b = null;
        }
    }

    private SystemBarStateMonitor getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(i4.e.tag_system_bar_state_monitor);
        if (tag instanceof SystemBarStateMonitor) {
            return (SystemBarStateMonitor) tag;
        }
        SystemBarStateMonitor systemBarStateMonitor = new SystemBarStateMonitor(viewGroup);
        viewGroup.setTag(i4.e.tag_system_bar_state_monitor, systemBarStateMonitor);
        return systemBarStateMonitor;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != f7183c) {
            c cVar = this.f7185b;
            int childCount = getChildCount() - (cVar != null ? cVar.i() : 0);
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
        this.f7184a.clear();
        this.f7184a.addAll(list);
        if (isAttachedToWindow()) {
            b();
            requestApplyInsets();
        }
    }
}
