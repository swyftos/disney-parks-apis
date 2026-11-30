package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MotionLayout f6718a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashSet<View> f6720c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<s.b> f6722e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<s> f6719b = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f6721d = "ViewTransitionController";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ArrayList<s.b> f6723f = new ArrayList<>();

    class a implements androidx.constraintlayout.widget.g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s f6724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f6725b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f6726c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f6727d;

        a(s sVar, int i6, boolean z6, int i7) {
            this.f6724a = sVar;
            this.f6725b = i6;
            this.f6726c = z6;
            this.f6727d = i7;
        }
    }

    public t(MotionLayout motionLayout) {
        this.f6718a = motionLayout;
    }

    private void e(s sVar, boolean z6) {
        ConstraintLayout.getSharedValues().a(sVar.h(), new a(sVar, sVar.h(), z6, sVar.g()));
    }

    private void i(s sVar, View... viewArr) {
        int currentState = this.f6718a.getCurrentState();
        if (sVar.f6684e == 2) {
            sVar.c(this, this.f6718a, currentState, null, viewArr);
            return;
        }
        if (currentState == -1) {
            this.f6718a.toString();
            return;
        }
        androidx.constraintlayout.widget.c cVarU = this.f6718a.U(currentState);
        if (cVarU == null) {
            return;
        }
        sVar.c(this, this.f6718a, currentState, cVarU, viewArr);
    }

    public void a(s sVar) {
        this.f6719b.add(sVar);
        this.f6720c = null;
        if (sVar.i() == 4) {
            e(sVar, true);
        } else if (sVar.i() == 5) {
            e(sVar, false);
        }
    }

    void b(s.b bVar) {
        if (this.f6722e == null) {
            this.f6722e = new ArrayList<>();
        }
        this.f6722e.add(bVar);
    }

    void c() {
        ArrayList<s.b> arrayList = this.f6722e;
        if (arrayList == null) {
            return;
        }
        Iterator<s.b> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.f6722e.removeAll(this.f6723f);
        this.f6723f.clear();
        if (this.f6722e.isEmpty()) {
            this.f6722e = null;
        }
    }

    void d() {
        this.f6718a.invalidate();
    }

    void f(s.b bVar) {
        this.f6723f.add(bVar);
    }

    void g(MotionEvent motionEvent) {
        t tVar;
        int currentState = this.f6718a.getCurrentState();
        if (currentState == -1) {
            return;
        }
        if (this.f6720c == null) {
            this.f6720c = new HashSet<>();
            for (s sVar : this.f6719b) {
                int childCount = this.f6718a.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = this.f6718a.getChildAt(i6);
                    if (sVar.j(childAt)) {
                        childAt.getId();
                        this.f6720c.add(childAt);
                    }
                }
            }
        }
        float x6 = motionEvent.getX();
        float y6 = motionEvent.getY();
        Rect rect = new Rect();
        int action = motionEvent.getAction();
        ArrayList<s.b> arrayList = this.f6722e;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<s.b> it = this.f6722e.iterator();
            while (it.hasNext()) {
                it.next().d(action, x6, y6);
            }
        }
        if (action == 0 || action == 1) {
            androidx.constraintlayout.widget.c cVarU = this.f6718a.U(currentState);
            for (s sVar2 : this.f6719b) {
                if (sVar2.l(action)) {
                    for (View view : this.f6720c) {
                        if (sVar2.j(view)) {
                            view.getHitRect(rect);
                            if (rect.contains((int) x6, (int) y6)) {
                                View[] viewArr = {view};
                                tVar = this;
                                sVar2.c(tVar, this.f6718a, currentState, cVarU, viewArr);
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
        for (s sVar : this.f6719b) {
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
