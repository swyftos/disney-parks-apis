package androidx.core.view.insets;

import android.content.res.Configuration;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.d0;
import androidx.core.view.g1;
import androidx.core.view.l1;
import androidx.core.view.r0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class SystemBarStateMonitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f7189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<c> f7190b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m4.e f7191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m4.e f7192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7193e;

    class a extends g1.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final HashMap<g1, Integer> f7196c;

        a(int i6) {
            super(i6);
            this.f7196c = new HashMap<>();
        }

        private boolean g(g1 g1Var) {
            return (g1Var.d() & l1.r.i()) != 0;
        }

        @Override // androidx.core.view.g1.b
        public void c(g1 g1Var) {
            if (g(g1Var)) {
                this.f7196c.remove(g1Var);
                for (int size = SystemBarStateMonitor.this.f7190b.size() - 1; size >= 0; size--) {
                    ((c) SystemBarStateMonitor.this.f7190b.get(size)).a();
                }
            }
        }

        @Override // androidx.core.view.g1.b
        public void d(g1 g1Var) {
            if (g(g1Var)) {
                for (int size = SystemBarStateMonitor.this.f7190b.size() - 1; size >= 0; size--) {
                    ((c) SystemBarStateMonitor.this.f7190b.get(size)).c();
                }
            }
        }

        @Override // androidx.core.view.g1.b
        public l1 e(l1 l1Var, List<g1> list) {
            RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
            int i6 = 0;
            for (int size = list.size() - 1; size >= 0; size--) {
                g1 g1Var = list.get(size);
                Integer num = this.f7196c.get(g1Var);
                if (num != null) {
                    int iIntValue = num.intValue();
                    float fA = g1Var.a();
                    if ((iIntValue & 1) != 0) {
                        rectF.left = fA;
                    }
                    if ((iIntValue & 2) != 0) {
                        rectF.top = fA;
                    }
                    if ((iIntValue & 4) != 0) {
                        rectF.right = fA;
                    }
                    if ((iIntValue & 8) != 0) {
                        rectF.bottom = fA;
                    }
                    i6 |= iIntValue;
                }
            }
            m4.e eVarJ = SystemBarStateMonitor.this.j(l1Var);
            for (int size2 = SystemBarStateMonitor.this.f7190b.size() - 1; size2 >= 0; size2--) {
                ((c) SystemBarStateMonitor.this.f7190b.get(size2)).d(i6, eVarJ, rectF);
            }
            return l1Var;
        }

        @Override // androidx.core.view.g1.b
        public g1.a f(g1 g1Var, g1.a aVar) {
            if (!g(g1Var)) {
                return aVar;
            }
            m4.e eVarB = aVar.b();
            m4.e eVarA = aVar.a();
            int i6 = eVarB.f18721a != eVarA.f18721a ? 1 : 0;
            if (eVarB.f18722b != eVarA.f18722b) {
                i6 |= 2;
            }
            if (eVarB.f18723c != eVarA.f18723c) {
                i6 |= 4;
            }
            if (eVarB.f18724d != eVarA.f18724d) {
                i6 |= 8;
            }
            this.f7196c.put(g1Var, Integer.valueOf(i6));
            return aVar;
        }
    }

    class b implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f7198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f7199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f7200c;

        b(ViewGroup viewGroup, View view, int i6) {
            this.f7198a = viewGroup;
            this.f7199b = view;
            this.f7200c = i6;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f7198a.addView(this.f7199b, this.f7200c);
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f7198a.addView(this.f7199b, this.f7200c);
            view.removeOnAttachStateChangeListener(this);
        }
    }

    interface c {
        void a();

        void b(m4.e eVar, m4.e eVar2);

        void c();

        void d(int i6, m4.e eVar, RectF rectF);

        void e(int i6);
    }

    SystemBarStateMonitor(final ViewGroup viewGroup) {
        m4.e eVar = m4.e.f18720e;
        this.f7191c = eVar;
        this.f7192d = eVar;
        Drawable background = viewGroup.getBackground();
        this.f7193e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        View view = new View(viewGroup.getContext()) { // from class: androidx.core.view.insets.SystemBarStateMonitor.1
            @Override // android.view.View
            protected void onConfigurationChanged(Configuration configuration) {
                Drawable background2 = viewGroup.getBackground();
                int color = background2 instanceof ColorDrawable ? ((ColorDrawable) background2).getColor() : 0;
                if (SystemBarStateMonitor.this.f7193e != color) {
                    SystemBarStateMonitor.this.f7193e = color;
                    for (int size = SystemBarStateMonitor.this.f7190b.size() - 1; size >= 0; size--) {
                        ((c) SystemBarStateMonitor.this.f7190b.get(size)).e(color);
                    }
                }
            }
        };
        this.f7189a = view;
        view.setVisibility(8);
        view.setWillNotDraw(true);
        r0.A0(view, new d0() { // from class: androidx.core.view.insets.d
            @Override // androidx.core.view.d0
            public final l1 a(View view2, l1 l1Var) {
                return SystemBarStateMonitor.b(this.f7234a, view2, l1Var);
            }
        });
        r0.J0(view, new a(0));
        h(viewGroup, view, 0);
    }

    public static /* synthetic */ void a(SystemBarStateMonitor systemBarStateMonitor) {
        ViewParent parent = systemBarStateMonitor.f7189a.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(systemBarStateMonitor.f7189a);
        }
    }

    public static /* synthetic */ l1 b(SystemBarStateMonitor systemBarStateMonitor, View view, l1 l1Var) {
        m4.e eVarJ = systemBarStateMonitor.j(l1Var);
        m4.e eVarK = systemBarStateMonitor.k(l1Var);
        if (!eVarJ.equals(systemBarStateMonitor.f7191c) || !eVarK.equals(systemBarStateMonitor.f7192d)) {
            systemBarStateMonitor.f7191c = eVarJ;
            systemBarStateMonitor.f7192d = eVarK;
            for (int size = systemBarStateMonitor.f7190b.size() - 1; size >= 0; size--) {
                systemBarStateMonitor.f7190b.get(size).b(eVarJ, eVarK);
            }
        }
        return l1Var;
    }

    private static void h(ViewGroup viewGroup, View view, int i6) {
        View childAt;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                childAt = null;
                break;
            }
            childAt = viewGroup.getChildAt(childCount);
            if (childAt.isAttachedToWindow() != viewGroup.isAttachedToWindow()) {
                break;
            } else {
                childCount--;
            }
        }
        if (childAt == null) {
            viewGroup.addView(view, i6);
        } else {
            childAt.addOnAttachStateChangeListener(new b(viewGroup, view, i6));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m4.e j(l1 l1Var) {
        return m4.e.b(l1Var.g(l1.r.i()), l1Var.g(l1.r.k()));
    }

    private m4.e k(l1 l1Var) {
        return m4.e.b(l1Var.h(l1.r.i()), l1Var.h(l1.r.k()));
    }

    void g(c cVar) {
        if (this.f7190b.contains(cVar)) {
            return;
        }
        this.f7190b.add(cVar);
        cVar.b(this.f7191c, this.f7192d);
        cVar.e(this.f7193e);
    }

    void i() {
        this.f7189a.post(new Runnable() { // from class: androidx.core.view.insets.e
            @Override // java.lang.Runnable
            public final void run() {
                SystemBarStateMonitor.a(this.f7235a);
            }
        });
    }

    boolean l() {
        return !this.f7190b.isEmpty();
    }

    void m(c cVar) {
        this.f7190b.remove(cVar);
    }
}
