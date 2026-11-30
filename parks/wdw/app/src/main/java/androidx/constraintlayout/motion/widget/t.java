package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MotionLayout f6792a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashSet<View> f6794c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<s.b> f6796e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<s> f6793b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f6795d = "ViewTransitionController";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<s.b> f6797f = new ArrayList<>();

    class a implements androidx.constraintlayout.widget.g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f6798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f6799b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f6800c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6801d;

        a(s sVar, int i6, boolean z5, int i7) {
            this.f6798a = sVar;
            this.f6799b = i6;
            this.f6800c = z5;
            this.f6801d = i7;
        }
    }

    public t(MotionLayout motionLayout) {
        this.f6792a = motionLayout;
    }

    private void e(s sVar, boolean z5) {
        ConstraintLayout.getSharedValues().a(sVar.h(), new a(sVar, sVar.h(), z5, sVar.g()));
    }

    private void i(s sVar, View... viewArr) {
        int currentState = this.f6792a.getCurrentState();
        if (sVar.f6758e == 2) {
            sVar.c(this, this.f6792a, currentState, null, viewArr);
            return;
        }
        if (currentState == -1) {
            this.f6792a.toString();
            return;
        }
        androidx.constraintlayout.widget.c cVarN = this.f6792a.N(currentState);
        if (cVarN == null) {
            return;
        }
        sVar.c(this, this.f6792a, currentState, cVarN, viewArr);
    }

    public void a(s sVar) {
        this.f6793b.add(sVar);
        this.f6794c = null;
        if (sVar.i() == 4) {
            e(sVar, true);
        } else if (sVar.i() == 5) {
            e(sVar, false);
        }
    }

    void b(s.b bVar) {
        if (this.f6796e == null) {
            this.f6796e = new ArrayList<>();
        }
        this.f6796e.add(bVar);
    }

    void c() {
        ArrayList<s.b> arrayList = this.f6796e;
        if (arrayList == null) {
            return;
        }
        Iterator<s.b> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f6796e.removeAll(this.f6797f);
        this.f6797f.clear();
        if (this.f6796e.isEmpty()) {
            this.f6796e = null;
        }
    }

    void d() {
        this.f6792a.invalidate();
    }

    void f(s.b bVar) {
        this.f6797f.add(bVar);
    }

    void g(MotionEvent motionEvent) {
        t tVar;
        int currentState = this.f6792a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (this.f6794c == null) {
            this.f6794c = new HashSet<>();
            for (s sVar : this.f6793b) {
                int childCount = this.f6792a.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.f6792a.getChildAt(i6);
                    if (sVar.j(childAt)) {
                        childAt.getId();
                        this.f6794c.add(childAt);
                    }
                }
            }
        }
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList<s.b> arrayList = this.f6796e;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<s.b> it = this.f6796e.iterator();
            while (it.hasNext()) {
                it.next().d(action, x5, y5);
            }
        }
        if (action == 0 || action == 1) {
            androidx.constraintlayout.widget.c cVarN = this.f6792a.N(currentState);
            for (s sVar2 : this.f6793b) {
                if (sVar2.l(action)) {
                    for (View view : this.f6794c) {
                        if (sVar2.j(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x5, (int) y5)) {
                                View[] viewArr = {view};
                                tVar = this;
                                sVar2.c(tVar, this.f6792a, currentState, cVarN, viewArr);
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
        for (s sVar : this.f6793b) {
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
