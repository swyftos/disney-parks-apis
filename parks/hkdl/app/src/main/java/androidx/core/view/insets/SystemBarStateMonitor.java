package androidx.core.view.insets;

import android.content.res.Configuration;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.c0;
import androidx.core.view.f1;
import androidx.core.view.k1;
import androidx.core.view.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class SystemBarStateMonitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f7486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<c> f7487b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i4.e f7488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i4.e f7489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7490e;

    class a extends f1.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final HashMap<f1, Integer> f7493c;

        a(int i6) {
            super(i6);
            this.f7493c = new HashMap<>();
        }

        private boolean g(f1 f1Var) {
            return (f1Var.d() & k1.r.i()) != 0;
        }

        @Override // androidx.core.view.f1.b
        public void c(f1 f1Var) {
            if (g(f1Var)) {
                this.f7493c.remove(f1Var);
                for (int size = SystemBarStateMonitor.this.f7487b.size() - 1; size >= 0; size--) {
                    ((c) SystemBarStateMonitor.this.f7487b.get(size)).onAnimationEnd();
                }
            }
        }

        @Override // androidx.core.view.f1.b
        public void d(f1 f1Var) {
            if (g(f1Var)) {
                for (int size = SystemBarStateMonitor.this.f7487b.size() - 1; size >= 0; size--) {
                    ((c) SystemBarStateMonitor.this.f7487b.get(size)).onAnimationStart();
                }
            }
        }

        @Override // androidx.core.view.f1.b
        public k1 e(k1 k1Var, List<f1> list) {
            RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
            int i6 = 0;
            for (int size = list.size() - 1; size >= 0; size--) {
                f1 f1Var = list.get(size);
                Integer num = this.f7493c.get(f1Var);
                if (num != null) {
                    int iIntValue = num.intValue();
                    float fA = f1Var.a();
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
            i4.e eVarJ = SystemBarStateMonitor.this.j(k1Var);
            for (int size2 = SystemBarStateMonitor.this.f7487b.size() - 1; size2 >= 0; size2--) {
                ((c) SystemBarStateMonitor.this.f7487b.get(size2)).b(i6, eVarJ, rectF);
            }
            return k1Var;
        }

        @Override // androidx.core.view.f1.b
        public f1.a f(f1 f1Var, f1.a aVar) {
            if (!g(f1Var)) {
                return aVar;
            }
            i4.e eVarB = aVar.b();
            i4.e eVarA = aVar.a();
            int i6 = eVarB.f17353a != eVarA.f17353a ? 1 : 0;
            if (eVarB.f17354b != eVarA.f17354b) {
                i6 |= 2;
            }
            if (eVarB.f17355c != eVarA.f17355c) {
                i6 |= 4;
            }
            if (eVarB.f17356d != eVarA.f17356d) {
                i6 |= 8;
            }
            this.f7493c.put(f1Var, Integer.valueOf(i6));
            return aVar;
        }
    }

    class b implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f7495a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f7496b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f7497c;

        b(ViewGroup viewGroup, View view, int i6) {
            this.f7495a = viewGroup;
            this.f7496b = view;
            this.f7497c = i6;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f7495a.addView(this.f7496b, this.f7497c);
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f7495a.addView(this.f7496b, this.f7497c);
            view.removeOnAttachStateChangeListener(this);
        }
    }

    interface c {
        void a(i4.e eVar, i4.e eVar2);

        void b(int i6, i4.e eVar, RectF rectF);

        void c(int i6);

        void onAnimationEnd();

        void onAnimationStart();
    }

    SystemBarStateMonitor(final ViewGroup viewGroup) {
        i4.e eVar = i4.e.f17352e;
        this.f7488c = eVar;
        this.f7489d = eVar;
        Drawable background = viewGroup.getBackground();
        this.f7490e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        View view = new View(viewGroup.getContext()) { // from class: androidx.core.view.insets.SystemBarStateMonitor.1
            @Override // android.view.View
            protected void onConfigurationChanged(Configuration configuration) {
                Drawable background2 = viewGroup.getBackground();
                int color = background2 instanceof ColorDrawable ? ((ColorDrawable) background2).getColor() : 0;
                if (SystemBarStateMonitor.this.f7490e != color) {
                    SystemBarStateMonitor.this.f7490e = color;
                    for (int size = SystemBarStateMonitor.this.f7487b.size() - 1; size >= 0; size--) {
                        ((c) SystemBarStateMonitor.this.f7487b.get(size)).c(color);
                    }
                }
            }
        };
        this.f7486a = view;
        view.setVisibility(8);
        view.setWillNotDraw(true);
        q0.y0(view, new c0() { // from class: androidx.core.view.insets.d
            @Override // androidx.core.view.c0
            public final k1 b(View view2, k1 k1Var) {
                return SystemBarStateMonitor.b(this.f7531a, view2, k1Var);
            }
        });
        q0.G0(view, new a(0));
        h(viewGroup, view, 0);
    }

    public static /* synthetic */ void a(SystemBarStateMonitor systemBarStateMonitor) {
        ViewParent parent = systemBarStateMonitor.f7486a.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(systemBarStateMonitor.f7486a);
        }
    }

    public static /* synthetic */ k1 b(SystemBarStateMonitor systemBarStateMonitor, View view, k1 k1Var) {
        i4.e eVarJ = systemBarStateMonitor.j(k1Var);
        i4.e eVarK = systemBarStateMonitor.k(k1Var);
        if (!eVarJ.equals(systemBarStateMonitor.f7488c) || !eVarK.equals(systemBarStateMonitor.f7489d)) {
            systemBarStateMonitor.f7488c = eVarJ;
            systemBarStateMonitor.f7489d = eVarK;
            for (int size = systemBarStateMonitor.f7487b.size() - 1; size >= 0; size--) {
                systemBarStateMonitor.f7487b.get(size).a(eVarJ, eVarK);
            }
        }
        return k1Var;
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
    public i4.e j(k1 k1Var) {
        return i4.e.b(k1Var.g(k1.r.i()), k1Var.g(k1.r.k()));
    }

    private i4.e k(k1 k1Var) {
        return i4.e.b(k1Var.h(k1.r.i()), k1Var.h(k1.r.k()));
    }

    void g(c cVar) {
        if (this.f7487b.contains(cVar)) {
            return;
        }
        this.f7487b.add(cVar);
        cVar.a(this.f7488c, this.f7489d);
        cVar.c(this.f7490e);
    }

    void i() {
        this.f7486a.post(new Runnable() { // from class: androidx.core.view.insets.e
            @Override // java.lang.Runnable
            public final void run() {
                SystemBarStateMonitor.a(this.f7532a);
            }
        });
    }

    boolean l() {
        return !this.f7487b.isEmpty();
    }

    void m(c cVar) {
        this.f7487b.remove(cVar);
    }
}
