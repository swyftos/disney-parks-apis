package w80;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.core.view.q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class d extends y {
    private static TimeInterpolator sDefaultInterpolator;
    private ArrayList<RecyclerView.f0> mPendingRemovals = new ArrayList<>();
    private ArrayList<RecyclerView.f0> mPendingAdditions = new ArrayList<>();
    private ArrayList<g> mPendingMoves = new ArrayList<>();
    private ArrayList<f> mPendingChanges = new ArrayList<>();
    ArrayList<ArrayList<RecyclerView.f0>> mAdditionsList = new ArrayList<>();
    ArrayList<ArrayList<g>> mMovesList = new ArrayList<>();
    ArrayList<ArrayList<f>> mChangesList = new ArrayList<>();
    ArrayList<RecyclerView.f0> mAddAnimations = new ArrayList<>();
    ArrayList<RecyclerView.f0> mMoveAnimations = new ArrayList<>();
    ArrayList<RecyclerView.f0> mRemoveAnimations = new ArrayList<>();
    ArrayList<RecyclerView.f0> mChangeAnimations = new ArrayList<>();

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ ViewPropertyAnimator val$animation;
        final /* synthetic */ RecyclerView.f0 val$holder;
        final /* synthetic */ View val$view;

        a(RecyclerView.f0 f0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.val$holder = f0Var;
            this.val$animation = viewPropertyAnimator;
            this.val$view = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.val$animation.setListener(null);
            this.val$view.setAlpha(1.0f);
            d.this.dispatchRemoveFinished(this.val$holder);
            d.this.mRemoveAnimations.remove(this.val$holder);
            d.this.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            d.this.dispatchRemoveStarting(this.val$holder);
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ ViewPropertyAnimator val$animation;
        final /* synthetic */ RecyclerView.f0 val$holder;
        final /* synthetic */ View val$view;

        b(RecyclerView.f0 f0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.val$holder = f0Var;
            this.val$view = view;
            this.val$animation = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.val$view.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.val$animation.setListener(null);
            d.this.dispatchAddFinished(this.val$holder);
            d.this.mAddAnimations.remove(this.val$holder);
            d.this.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            d.this.dispatchAddStarting(this.val$holder);
        }
    }

    class c extends AnimatorListenerAdapter {
        final /* synthetic */ ViewPropertyAnimator val$animation;
        final /* synthetic */ int val$deltaX;
        final /* synthetic */ int val$deltaY;
        final /* synthetic */ RecyclerView.f0 val$holder;
        final /* synthetic */ View val$view;

        c(RecyclerView.f0 f0Var, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
            this.val$holder = f0Var;
            this.val$deltaX = i;
            this.val$view = view;
            this.val$deltaY = i2;
            this.val$animation = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.val$deltaX != 0) {
                this.val$view.setTranslationX(0.0f);
            }
            if (this.val$deltaY != 0) {
                this.val$view.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.val$animation.setListener(null);
            d.this.dispatchMoveFinished(this.val$holder);
            d.this.mMoveAnimations.remove(this.val$holder);
            d.this.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            d.this.dispatchMoveStarting(this.val$holder);
        }
    }

    /* JADX INFO: renamed from: w80.d$d, reason: collision with other inner class name */
    class C0068d extends AnimatorListenerAdapter {
        final /* synthetic */ f val$changeInfo;
        final /* synthetic */ ViewPropertyAnimator val$oldViewAnim;
        final /* synthetic */ View val$view;

        C0068d(f fVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.val$changeInfo = fVar;
            this.val$oldViewAnim = viewPropertyAnimator;
            this.val$view = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.val$oldViewAnim.setListener(null);
            this.val$view.setAlpha(1.0f);
            this.val$view.setTranslationX(0.0f);
            this.val$view.setTranslationY(0.0f);
            d.this.dispatchChangeFinished(this.val$changeInfo.oldHolder, true);
            d.this.mChangeAnimations.remove(this.val$changeInfo.oldHolder);
            d.this.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            d.this.dispatchChangeStarting(this.val$changeInfo.oldHolder, true);
        }
    }

    class e extends AnimatorListenerAdapter {
        final /* synthetic */ f val$changeInfo;
        final /* synthetic */ View val$newView;
        final /* synthetic */ ViewPropertyAnimator val$newViewAnimation;

        e(f fVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.val$changeInfo = fVar;
            this.val$newViewAnimation = viewPropertyAnimator;
            this.val$newView = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.val$newViewAnimation.setListener(null);
            this.val$newView.setAlpha(1.0f);
            this.val$newView.setTranslationX(0.0f);
            this.val$newView.setTranslationY(0.0f);
            d.this.dispatchChangeFinished(this.val$changeInfo.newHolder, false);
            d.this.mChangeAnimations.remove(this.val$changeInfo.newHolder);
            d.this.dispatchFinishedWhenDone();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            d.this.dispatchChangeStarting(this.val$changeInfo.newHolder, false);
        }
    }

    private static class g {
        private final int fromX;
        private final int fromY;
        private final RecyclerView.f0 holder;
        private final int toX;
        private final int toY;

        g(RecyclerView.f0 f0Var, int i, int i2, int i3, int i4) {
            this.holder = f0Var;
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }
    }

    private void animateRemoveImpl(RecyclerView.f0 f0Var) {
        View view = f0Var.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.mRemoveAnimations.add(f0Var);
        viewPropertyAnimatorAnimate.setDuration(getRemoveDuration()).alpha(0.0f).setListener(new a(f0Var, viewPropertyAnimatorAnimate, view)).start();
    }

    private void e(View view, RecyclerView.f0 f0Var) {
        for (int size = this.mAdditionsList.size() - 1; size >= 0; size--) {
            ArrayList<RecyclerView.f0> arrayList = this.mAdditionsList.get(size);
            if (arrayList.remove(f0Var)) {
                view.setAlpha(1.0f);
                dispatchAddFinished(f0Var);
                if (arrayList.isEmpty()) {
                    this.mAdditionsList.remove(size);
                }
            }
        }
    }

    private void endChangeAnimation(List<f> list, RecyclerView.f0 f0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            f fVar = list.get(size);
            if (q(fVar, f0Var) && fVar.oldHolder == null && fVar.newHolder == null) {
                list.remove(fVar);
            }
        }
    }

    private void f(RecyclerView.f0 f0Var) {
        for (int size = this.mChangesList.size() - 1; size >= 0; size--) {
            ArrayList<f> arrayList = this.mChangesList.get(size);
            endChangeAnimation(arrayList, f0Var);
            if (arrayList.isEmpty()) {
                this.mChangesList.remove(size);
            }
        }
    }

    private void g(View view, RecyclerView.f0 f0Var) {
        for (int size = this.mMovesList.size() - 1; size >= 0; size--) {
            ArrayList<g> arrayList = this.mMovesList.get(size);
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                if (arrayList.get(size2).holder == f0Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchMoveFinished(f0Var);
                    arrayList.remove(size2);
                    if (!arrayList.isEmpty()) {
                        break;
                    }
                    this.mMovesList.remove(size);
                    break;
                }
            }
        }
    }

    private void h(View view, RecyclerView.f0 f0Var) {
        for (int size = this.mPendingMoves.size() - 1; size >= 0; size--) {
            if (this.mPendingMoves.get(size).holder == f0Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchMoveFinished(f0Var);
                this.mPendingMoves.remove(size);
            }
        }
    }

    private void i(int i, ArrayList<RecyclerView.f0> arrayList) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            RecyclerView.f0 f0Var = arrayList.get(i2);
            f0Var.itemView.setAlpha(1.0f);
            dispatchAddFinished(f0Var);
            arrayList.remove(i2);
            if (arrayList.isEmpty()) {
                this.mAdditionsList.remove(arrayList);
            }
        }
    }

    private void j(int i, ArrayList<f> arrayList) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            p(arrayList.get(i2));
            if (arrayList.isEmpty()) {
                this.mChangesList.remove(arrayList);
            }
        }
    }

    private void k(int i, ArrayList<g> arrayList) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            g gVar = arrayList.get(i2);
            View view = gVar.holder.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(gVar.holder);
            arrayList.remove(i2);
            if (arrayList.isEmpty()) {
                this.mMovesList.remove(arrayList);
            }
        }
    }

    private void l(int i) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            RecyclerView.f0 f0Var = this.mPendingAdditions.get(i2);
            f0Var.itemView.setAlpha(1.0f);
            dispatchAddFinished(f0Var);
            this.mPendingAdditions.remove(i2);
        }
    }

    private void m(int i) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            p(this.mPendingChanges.get(i2));
        }
    }

    private void n(int i) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            g gVar = this.mPendingMoves.get(i2);
            View view = gVar.holder.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchMoveFinished(gVar.holder);
            this.mPendingMoves.remove(i2);
        }
    }

    private void o(int i) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            dispatchRemoveFinished(this.mPendingRemovals.get(i2));
            this.mPendingRemovals.remove(i2);
        }
    }

    private void p(f fVar) {
        if (fVar.oldHolder != null) {
            q(fVar, fVar.oldHolder);
        }
        if (fVar.newHolder != null) {
            q(fVar, fVar.newHolder);
        }
    }

    private boolean q(f fVar, RecyclerView.f0 f0Var) {
        boolean z = false;
        if (fVar.newHolder == f0Var) {
            fVar.newHolder = null;
        } else {
            if (fVar.oldHolder != f0Var) {
                return false;
            }
            fVar.oldHolder = null;
            z = true;
        }
        f0Var.itemView.setAlpha(1.0f);
        f0Var.itemView.setTranslationX(0.0f);
        f0Var.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(f0Var, z);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            animateAddImpl((RecyclerView.f0) it.next());
        }
        arrayList.clear();
        this.mAdditionsList.remove(arrayList);
    }

    private void resetAnimation(RecyclerView.f0 f0Var) {
        if (sDefaultInterpolator == null) {
            sDefaultInterpolator = new ValueAnimator().getInterpolator();
        }
        f0Var.itemView.animate().setInterpolator(sDefaultInterpolator);
        endAnimation(f0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            d((f) it.next());
        }
        arrayList.clear();
        this.mChangesList.remove(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            animateMoveImpl(gVar.holder, gVar.fromX, gVar.fromY, gVar.toX, gVar.toY);
        }
        arrayList.clear();
        this.mMovesList.remove(arrayList);
    }

    private void u(boolean z, boolean z2, boolean z3) {
        final ArrayList<RecyclerView.f0> arrayList = new ArrayList<>();
        arrayList.addAll(this.mPendingAdditions);
        this.mAdditionsList.add(arrayList);
        this.mPendingAdditions.clear();
        Runnable runnable = new Runnable() { // from class: w80.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r(arrayList);
            }
        };
        if (z || z2 || z3) {
            q0.e0(arrayList.get(0).itemView, runnable, (z ? getRemoveDuration() : 0L) + Math.max(z2 ? getMoveDuration() : 0L, z3 ? getChangeDuration() : 0L));
        } else {
            runnable.run();
        }
    }

    private void v(boolean z) {
        final ArrayList<f> arrayList = new ArrayList<>();
        arrayList.addAll(this.mPendingChanges);
        this.mChangesList.add(arrayList);
        this.mPendingChanges.clear();
        Runnable runnable = new Runnable() { // from class: w80.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s(arrayList);
            }
        };
        if (z) {
            q0.e0(arrayList.get(0).oldHolder.itemView, runnable, getRemoveDuration());
        } else {
            runnable.run();
        }
    }

    private void w(boolean z) {
        final ArrayList<g> arrayList = new ArrayList<>();
        arrayList.addAll(this.mPendingMoves);
        this.mMovesList.add(arrayList);
        this.mPendingMoves.clear();
        Runnable runnable = new Runnable() { // from class: w80.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.t(arrayList);
            }
        };
        if (z) {
            q0.e0(arrayList.get(0).holder.itemView, runnable, getRemoveDuration());
        } else {
            runnable.run();
        }
    }

    private void x() {
        Iterator<RecyclerView.f0> it = this.mPendingRemovals.iterator();
        while (it.hasNext()) {
            animateRemoveImpl(it.next());
        }
        this.mPendingRemovals.clear();
    }

    public boolean animateAdd(RecyclerView.f0 f0Var) {
        resetAnimation(f0Var);
        f0Var.itemView.setAlpha(0.0f);
        this.mPendingAdditions.add(f0Var);
        return true;
    }

    void animateAddImpl(RecyclerView.f0 f0Var) {
        View view = f0Var.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.mAddAnimations.add(f0Var);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(getAddDuration()).setListener(new b(f0Var, view, viewPropertyAnimatorAnimate)).start();
    }

    public boolean animateChange(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i, int i2, int i3, int i4) {
        if (f0Var == f0Var2) {
            return animateMove(f0Var, i, i2, i3, i4);
        }
        float translationX = f0Var.itemView.getTranslationX();
        float translationY = f0Var.itemView.getTranslationY();
        resetAnimation(f0Var);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        f0Var.itemView.setTranslationX(translationX);
        f0Var.itemView.setTranslationY(translationY);
        if (f0Var2 != null) {
            resetAnimation(f0Var2);
            f0Var2.itemView.setTranslationX(-i5);
            f0Var2.itemView.setTranslationY(-i6);
        }
        this.mPendingChanges.add(new f(f0Var, f0Var2, i, i2, i3, i4));
        return true;
    }

    public boolean animateMove(RecyclerView.f0 f0Var, int i, int i2, int i3, int i4) {
        View view = f0Var.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) f0Var.itemView.getTranslationY());
        resetAnimation(f0Var);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            dispatchMoveFinished(f0Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        this.mPendingMoves.add(new g(f0Var, translationX, translationY, i3, i4));
        return true;
    }

    void animateMoveImpl(RecyclerView.f0 f0Var, int i, int i2, int i3, int i4) {
        View view = f0Var.itemView;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.mMoveAnimations.add(f0Var);
        viewPropertyAnimatorAnimate.setDuration(getMoveDuration()).setListener(new c(f0Var, i5, view, i6, viewPropertyAnimatorAnimate)).start();
    }

    public boolean animateRemove(RecyclerView.f0 f0Var) {
        resetAnimation(f0Var);
        this.mPendingRemovals.add(f0Var);
        return true;
    }

    public boolean canReuseUpdatedViewHolder(RecyclerView.f0 f0Var, List<Object> list) {
        return !list.isEmpty() || super/*androidx.recyclerview.widget.RecyclerView.n*/.canReuseUpdatedViewHolder(f0Var, list);
    }

    void cancelAll(List<RecyclerView.f0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    void d(f fVar) {
        RecyclerView.f0 f0Var = fVar.oldHolder;
        View view = f0Var == null ? null : f0Var.itemView;
        RecyclerView.f0 f0Var2 = fVar.newHolder;
        View view2 = f0Var2 != null ? f0Var2.itemView : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(getChangeDuration());
            this.mChangeAnimations.add(fVar.oldHolder);
            duration.translationX(fVar.toX - fVar.fromX);
            duration.translationY(fVar.toY - fVar.fromY);
            duration.alpha(0.0f).setListener(new C0068d(fVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.mChangeAnimations.add(fVar.newHolder);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(getChangeDuration()).alpha(1.0f).setListener(new e(fVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    void dispatchFinishedWhenDone() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    public void endAnimation(RecyclerView.f0 f0Var) {
        View view = f0Var.itemView;
        view.animate().cancel();
        h(view, f0Var);
        endChangeAnimation(this.mPendingChanges, f0Var);
        if (this.mPendingRemovals.remove(f0Var)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(f0Var);
        }
        if (this.mPendingAdditions.remove(f0Var)) {
            view.setAlpha(1.0f);
            dispatchAddFinished(f0Var);
        }
        f(f0Var);
        g(view, f0Var);
        e(view, f0Var);
        this.mRemoveAnimations.remove(f0Var);
        this.mAddAnimations.remove(f0Var);
        this.mChangeAnimations.remove(f0Var);
        this.mMoveAnimations.remove(f0Var);
        dispatchFinishedWhenDone();
    }

    public void endAnimations() {
        n(this.mPendingMoves.size());
        o(this.mPendingRemovals.size());
        l(this.mPendingAdditions.size());
        m(this.mPendingChanges.size());
        this.mPendingChanges.clear();
        if (isRunning()) {
            for (int size = this.mMovesList.size() - 1; size >= 0; size--) {
                ArrayList<g> arrayList = this.mMovesList.get(size);
                k(arrayList.size(), arrayList);
            }
            for (int size2 = this.mAdditionsList.size() - 1; size2 >= 0; size2--) {
                ArrayList<RecyclerView.f0> arrayList2 = this.mAdditionsList.get(size2);
                i(arrayList2.size(), arrayList2);
            }
            for (int size3 = this.mChangesList.size() - 1; size3 >= 0; size3--) {
                ArrayList<f> arrayList3 = this.mChangesList.get(size3);
                j(arrayList3.size(), arrayList3);
            }
            cancelAll(this.mRemoveAnimations);
            cancelAll(this.mMoveAnimations);
            cancelAll(this.mAddAnimations);
            cancelAll(this.mChangeAnimations);
            dispatchAnimationsFinished();
        }
    }

    public boolean isRunning() {
        return (this.mPendingAdditions.isEmpty() && this.mPendingChanges.isEmpty() && this.mPendingMoves.isEmpty() && this.mPendingRemovals.isEmpty() && this.mMoveAnimations.isEmpty() && this.mRemoveAnimations.isEmpty() && this.mAddAnimations.isEmpty() && this.mChangeAnimations.isEmpty() && this.mMovesList.isEmpty() && this.mAdditionsList.isEmpty() && this.mChangesList.isEmpty()) ? false : true;
    }

    public void runPendingAnimations() {
        boolean zIsEmpty = this.mPendingRemovals.isEmpty();
        boolean z = !zIsEmpty;
        boolean zIsEmpty2 = this.mPendingMoves.isEmpty();
        boolean z2 = !zIsEmpty2;
        boolean zIsEmpty3 = this.mPendingChanges.isEmpty();
        boolean z3 = !zIsEmpty3;
        boolean zIsEmpty4 = this.mPendingAdditions.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        x();
        if (!zIsEmpty2) {
            w(z);
        }
        if (!zIsEmpty3) {
            v(z);
        }
        if (zIsEmpty4) {
            return;
        }
        u(z, z2, z3);
    }

    private static class f {
        private int fromX;
        private int fromY;
        private RecyclerView.f0 newHolder;
        private RecyclerView.f0 oldHolder;
        private int toX;
        private int toY;

        private f(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2) {
            this.oldHolder = f0Var;
            this.newHolder = f0Var2;
        }

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.oldHolder + ", newHolder=" + this.newHolder + ", fromX=" + this.fromX + ", fromY=" + this.fromY + ", toX=" + this.toX + ", toY=" + this.toY + '}';
        }

        f(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i, int i2, int i3, int i4) {
            this(f0Var, f0Var2);
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }
    }
}
