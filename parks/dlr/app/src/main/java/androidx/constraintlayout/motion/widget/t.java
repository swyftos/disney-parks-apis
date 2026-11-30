package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MotionLayout f6798a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashSet<View> f6800c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<s.b> f6802e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<s> f6799b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f6801d = "ViewTransitionController";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<s.b> f6803f = new ArrayList<>();

    class a implements androidx.constraintlayout.widget.g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f6804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f6805b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f6806c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6807d;

        a(s sVar, int i6, boolean z5, int i7) {
            this.f6804a = sVar;
            this.f6805b = i6;
            this.f6806c = z5;
            this.f6807d = i7;
        }
    }

    public t(MotionLayout motionLayout) {
        this.f6798a = motionLayout;
    }

    private void e(s sVar, boolean z5) {
        ConstraintLayout.getSharedValues().a(sVar.h(), new a(sVar, sVar.h(), z5, sVar.g()));
    }

    private void i(s sVar, View... viewArr) {
        int currentState = this.f6798a.getCurrentState();
        if (sVar.f6764e == 2) {
            sVar.c(this, this.f6798a, currentState, null, viewArr);
            return;
        }
        if (currentState == -1) {
            this.f6798a.toString();
            return;
        }
        androidx.constraintlayout.widget.c cVarN = this.f6798a.N(currentState);
        if (cVarN == null) {
            return;
        }
        sVar.c(this, this.f6798a, currentState, cVarN, viewArr);
    }

    public void a(s sVar) {
        this.f6799b.add(sVar);
        this.f6800c = null;
        if (sVar.i() == 4) {
            e(sVar, true);
        } else if (sVar.i() == 5) {
            e(sVar, false);
        }
    }

    void b(s.b bVar) {
        if (this.f6802e == null) {
            this.f6802e = new ArrayList<>();
        }
        this.f6802e.add(bVar);
    }

    void c() {
        ArrayList<s.b> arrayList = this.f6802e;
        if (arrayList == null) {
            return;
        }
        Iterator<s.b> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f6802e.removeAll(this.f6803f);
        this.f6803f.clear();
        if (this.f6802e.isEmpty()) {
            this.f6802e = null;
        }
    }

    void d() {
        this.f6798a.invalidate();
    }

    void f(s.b bVar) {
        this.f6803f.add(bVar);
    }

    void g(MotionEvent motionEvent) {
        t tVar;
        int currentState = this.f6798a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (this.f6800c == null) {
            this.f6800c = new HashSet<>();
            for (s sVar : this.f6799b) {
                int childCount = this.f6798a.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.f6798a.getChildAt(i6);
                    if (sVar.j(childAt)) {
                        childAt.getId();
                        this.f6800c.add(childAt);
                    }
                }
            }
        }
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList<s.b> arrayList = this.f6802e;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<s.b> it = this.f6802e.iterator();
            while (it.hasNext()) {
                it.next().d(action, x5, y5);
            }
        }
        if (action == 0 || action == 1) {
            androidx.constraintlayout.widget.c cVarN = this.f6798a.N(currentState);
            for (s sVar2 : this.f6799b) {
                if (sVar2.l(action)) {
                    for (View view : this.f6800c) {
                        if (sVar2.j(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x5, (int) y5)) {
                                View[] viewArr = {view};
                                tVar = this;
                                sVar2.c(tVar, this.f6798a, currentState, cVarN, viewArr);
                            } else {
                                tVar = this;
                            }
                            this = tVar;
                        }
                    }
                }
                this = this;
            }
        }
    }

    void h(int i6, View... viewArr) {
        ArrayList arrayList = new ArrayList();
        for (s sVar : this.f6799b) {
            if (sVar.e() == i6) {
                for (View view : viewArr) {
                    if (sVar.d(view)) {
                        arrayList.add(view);
                    }
                }
                if (!arrayList.isEmpty()) {
                    i(sVar, (View[]) arrayList.toArray(new View[0]));
                    arrayList.clear();
                }
            }
        }
    }
}
