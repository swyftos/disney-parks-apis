package com.disney.wdpro.reservations_linking_ui.view.anim;

import android.view.View;
import androidx.core.view.b1;
import androidx.core.view.c1;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import com.google.common.base.t;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public class b extends y {
    private static final boolean DEBUG = false;
    private static t<n> findDownMovementPredicate = new c();
    private long mRemoveMoveDifferenceDuration;
    private ArrayList<RecyclerView.g0> mBeforeMovePendingRemovals = q1.i();
    private ArrayList<RecyclerView.g0> mAfterMovePendingRemovals = q1.i();
    private ArrayList<RecyclerView.g0> mPendingAdditions = q1.i();
    private ArrayList<n> mPendingMoves = q1.i();
    private ArrayList<m> mPendingChanges = q1.i();
    private ArrayList<ArrayList<RecyclerView.g0>> mAfterMoveList = q1.i();
    private ArrayList<ArrayList<RecyclerView.g0>> mAdditionsList = q1.i();
    private ArrayList<ArrayList<n>> mMovesList = q1.i();
    private ArrayList<ArrayList<m>> mChangesList = q1.i();
    private ArrayList<RecyclerView.g0> mAddAnimations = q1.i();
    private ArrayList<RecyclerView.g0> mMoveAnimations = q1.i();
    private ArrayList<RecyclerView.g0> mRemoveAnimations = q1.i();
    private ArrayList<RecyclerView.g0> mChangeAnimations = q1.i();
    private final ArrayList<l> animationListeners = q1.i();

    class a extends o {
        final /* synthetic */ m val$changeInfo;
        final /* synthetic */ View val$newView;
        final /* synthetic */ b1 val$newViewAnimation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m mVar, b1 b1Var, View view) {
            super();
            this.val$changeInfo = mVar;
            this.val$newViewAnimation = b1Var;
            this.val$newView = view;
        }

        public void onAnimationEnd(View view) {
            this.val$newViewAnimation.g((c1) null);
            b.this.setChangeEndAttributesForView(this.val$newView);
            b.this.dispatchChangeFinished(this.val$changeInfo.newHolder, false);
            b.this.mChangeAnimations.remove(this.val$changeInfo.newHolder);
            b.this.dispatchAllFinished();
        }

        public void onAnimationStart(View view) {
            b.this.dispatchChangeStarting(this.val$changeInfo.newHolder, false);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.view.anim.b$b, reason: collision with other inner class name */
    class C0020b implements RecyclerView.n.a {
        C0020b() {
        }

        public void onAnimationsFinished() {
            Iterator it = b.this.animationListeners.iterator();
            while (it.hasNext()) {
                ((l) it.next()).animationsFinished();
            }
            b.this.animationListeners.clear();
        }
    }

    class c implements t<n> {
        c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(n nVar) {
            return nVar.fromY < nVar.toY;
        }
    }

    class d implements Runnable {
        final /* synthetic */ ArrayList val$moves;

        d(ArrayList arrayList) {
            this.val$moves = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (n nVar : this.val$moves) {
                b.this.animateMoveImpl(nVar.holder, nVar.fromX, nVar.fromY, nVar.toX, nVar.toY);
            }
            this.val$moves.clear();
            b.this.mMovesList.remove(this.val$moves);
        }
    }

    class e implements Runnable {
        final /* synthetic */ ArrayList val$removes;

        e(ArrayList arrayList) {
            this.val$removes = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.val$removes.iterator();
            while (it.hasNext()) {
                b.this.animateRemoveImpl((RecyclerView.g0) it.next());
            }
            this.val$removes.clear();
            b.this.mAfterMoveList.remove(this.val$removes);
        }
    }

    class f implements Runnable {
        final /* synthetic */ ArrayList val$changes;

        f(ArrayList arrayList) {
            this.val$changes = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.val$changes.iterator();
            while (it.hasNext()) {
                b.this.r((m) it.next());
            }
            this.val$changes.clear();
            b.this.mChangesList.remove(this.val$changes);
            b.this.dispatchAllFinished();
        }
    }

    class g implements Runnable {
        final /* synthetic */ ArrayList val$additions;

        g(ArrayList arrayList) {
            this.val$additions = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.val$additions.iterator();
            while (it.hasNext()) {
                b.this.animateAddImpl((RecyclerView.g0) it.next());
            }
            this.val$additions.clear();
            b.this.mAdditionsList.remove(this.val$additions);
        }
    }

    class h extends o {
        final /* synthetic */ b1 val$animation;
        final /* synthetic */ RecyclerView.g0 val$holder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(RecyclerView.g0 g0Var, b1 b1Var) {
            super();
            this.val$holder = g0Var;
            this.val$animation = b1Var;
        }

        public void onAnimationEnd(View view) {
            this.val$animation.g((c1) null);
            r0.q0(view, 1.0f);
            b.this.dispatchRemoveFinished(this.val$holder);
            b.this.mRemoveAnimations.remove(this.val$holder);
            b.this.dispatchAllFinished();
        }

        public void onAnimationStart(View view) {
            b.this.dispatchRemoveStarting(this.val$holder);
        }
    }

    class i extends o {
        final /* synthetic */ b1 val$animation;
        final /* synthetic */ RecyclerView.g0 val$holder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(RecyclerView.g0 g0Var, b1 b1Var) {
            super();
            this.val$holder = g0Var;
            this.val$animation = b1Var;
        }

        @Override // com.disney.wdpro.reservations_linking_ui.view.anim.b.o
        public void onAnimationCancel(View view) {
            r0.q0(view, 1.0f);
        }

        public void onAnimationEnd(View view) {
            this.val$animation.g((c1) null);
            b.this.dispatchAddFinished(this.val$holder);
            b.this.mAddAnimations.remove(this.val$holder);
            b.this.dispatchFinishedWhenDone();
            b.this.animationsFinished();
        }

        public void onAnimationStart(View view) {
            b.this.dispatchAddStarting(this.val$holder);
        }
    }

    class j extends o {
        final /* synthetic */ b1 val$animation;
        final /* synthetic */ int val$deltaX;
        final /* synthetic */ int val$deltaY;
        final /* synthetic */ RecyclerView.g0 val$holder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(RecyclerView.g0 g0Var, int i, int i2, b1 b1Var) {
            super();
            this.val$holder = g0Var;
            this.val$deltaX = i;
            this.val$deltaY = i2;
            this.val$animation = b1Var;
        }

        @Override // com.disney.wdpro.reservations_linking_ui.view.anim.b.o
        public void onAnimationCancel(View view) {
            if (this.val$deltaX != 0) {
                r0.G0(view, 0.0f);
            }
            if (this.val$deltaY != 0) {
                r0.H0(view, 0.0f);
            }
        }

        public void onAnimationEnd(View view) {
            this.val$animation.g((c1) null);
            b.this.dispatchMoveFinished(this.val$holder);
            b.this.mMoveAnimations.remove(this.val$holder);
            b.this.dispatchAllFinished();
        }

        public void onAnimationStart(View view) {
            b.this.dispatchMoveStarting(this.val$holder);
        }
    }

    class k extends o {
        final /* synthetic */ m val$changeInfo;
        final /* synthetic */ b1 val$oldViewAnim;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(m mVar, b1 b1Var) {
            super();
            this.val$changeInfo = mVar;
            this.val$oldViewAnim = b1Var;
        }

        public void onAnimationEnd(View view) {
            this.val$oldViewAnim.g((c1) null);
            b.this.setChangeEndAttributesForView(view);
            b.this.dispatchChangeFinished(this.val$changeInfo.oldHolder, true);
            b.this.mChangeAnimations.remove(this.val$changeInfo.oldHolder);
            b.this.dispatchAllFinished();
        }

        public void onAnimationStart(View view) {
            b.this.dispatchChangeStarting(this.val$changeInfo.oldHolder, true);
        }
    }

    public interface l {
        void animationsFinished();
    }

    private static class m {
        public int fromX;
        public int fromY;
        public RecyclerView.g0 newHolder;
        public RecyclerView.g0 oldHolder;
        public int toX;
        public int toY;

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.oldHolder + ", newHolder=" + this.newHolder + ", fromX=" + this.fromX + ", fromY=" + this.fromY + ", toX=" + this.toX + ", toY=" + this.toY + '}';
        }

        private m(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2) {
            this.oldHolder = g0Var;
            this.newHolder = g0Var2;
        }

        private m(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i, int i2, int i3, int i4) {
            this(g0Var, g0Var2);
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }
    }

    private static class n {
        public int fromX;
        public int fromY;
        public RecyclerView.g0 holder;
        public int toX;
        public int toY;

        private n(RecyclerView.g0 g0Var, int i, int i2, int i3, int i4) {
            this.holder = g0Var;
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }
    }

    private static class o implements c1 {
        public void onAnimationCancel(View view) {
        }

        private o() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateAddImpl(RecyclerView.g0 g0Var) {
        View view = g0Var.itemView;
        this.mAddAnimations.add(g0Var);
        b1 b1VarE = r0.e(view);
        b1VarE.b(1.0f).e(((com.disney.wdpro.reservations_linking_ui.view.anim.a) g0Var).isAnimate() ? getAddDuration() : 0L).g(new i(g0Var, b1VarE)).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateMoveImpl(RecyclerView.g0 g0Var, int i2, int i3, int i4, int i5) {
        View view = g0Var.itemView;
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        if (i6 != 0) {
            r0.e(view).l(0.0f);
        }
        if (i7 != 0) {
            r0.e(view).m(0.0f);
        }
        this.mMoveAnimations.add(g0Var);
        b1 b1VarE = r0.e(view);
        b1VarE.e(getMoveDuration()).g(new j(g0Var, i6, i7, b1VarE)).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateRemoveImpl(RecyclerView.g0 g0Var) {
        b1 b1VarE = r0.e(g0Var.itemView);
        b1VarE.e(((com.disney.wdpro.reservations_linking_ui.view.anim.a) g0Var).isAnimate() ? getRemoveDuration() : 0L).b(0.0f).g(new h(g0Var, b1VarE)).k();
        this.mRemoveAnimations.add(g0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchAllFinished() {
        dispatchFinishedWhenDone();
        animationsFinished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchFinishedWhenDone() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    private void endChangeAnimation(List<m> list, RecyclerView.g0 g0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            m mVar = list.get(size);
            if (t(mVar, g0Var) && mVar.oldHolder == null && mVar.newHolder == null) {
                list.remove(mVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(m mVar) {
        RecyclerView.g0 g0Var = mVar.oldHolder;
        View view = g0Var == null ? null : g0Var.itemView;
        RecyclerView.g0 g0Var2 = mVar.newHolder;
        View view2 = g0Var2 != null ? g0Var2.itemView : null;
        if (view != null) {
            if (((com.disney.wdpro.reservations_linking_ui.view.anim.a) g0Var).isAnimate()) {
                this.mChangeAnimations.add(mVar.oldHolder);
                b1 b1VarE = r0.e(view).e(getChangeDuration());
                b1VarE.l(mVar.toX - mVar.fromX);
                b1VarE.m(mVar.toY - mVar.fromY);
                b1VarE.b(0.0f).g(new k(mVar, b1VarE)).k();
            } else {
                setChangeEndAttributesForView(view);
                dispatchChangeFinished(mVar.oldHolder, true);
            }
        }
        if (view2 != null) {
            if (!((com.disney.wdpro.reservations_linking_ui.view.anim.a) g0Var2).isAnimate()) {
                setChangeEndAttributesForView(view2);
                dispatchChangeFinished(mVar.newHolder, false);
            } else {
                this.mChangeAnimations.add(mVar.newHolder);
                b1 b1VarE2 = r0.e(view2);
                b1VarE2.l(0.0f).m(0.0f).e(getChangeDuration()).b(1.0f).g(new a(mVar, b1VarE2, view2)).k();
            }
        }
    }

    private void s(m mVar) {
        RecyclerView.g0 g0Var = mVar.oldHolder;
        if (g0Var != null) {
            t(mVar, g0Var);
        }
        RecyclerView.g0 g0Var2 = mVar.newHolder;
        if (g0Var2 != null) {
            t(mVar, g0Var2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChangeEndAttributesForView(View view) {
        r0.q0(view, 1.0f);
        r0.G0(view, 0.0f);
        r0.H0(view, 0.0f);
    }

    private boolean t(m mVar, RecyclerView.g0 g0Var) {
        boolean z = false;
        if (mVar.newHolder == g0Var) {
            mVar.newHolder = null;
        } else {
            if (mVar.oldHolder != g0Var) {
                return false;
            }
            mVar.oldHolder = null;
            z = true;
        }
        r0.q0(g0Var.itemView, 1.0f);
        r0.G0(g0Var.itemView, 0.0f);
        r0.H0(g0Var.itemView, 0.0f);
        dispatchChangeFinished(g0Var, z);
        return true;
    }

    public boolean animateAdd(RecyclerView.g0 g0Var) {
        endAnimation(g0Var);
        r0.q0(g0Var.itemView, 0.0f);
        this.mPendingAdditions.add(g0Var);
        return true;
    }

    public boolean animateChange(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i2, int i3, int i4, int i5) {
        float fJ = r0.J(g0Var.itemView);
        float fK = r0.K(g0Var.itemView);
        float fP = r0.p(g0Var.itemView);
        endAnimation(g0Var);
        int i6 = (int) ((i4 - i2) - fJ);
        int i7 = (int) ((i5 - i3) - fK);
        r0.G0(g0Var.itemView, fJ);
        r0.H0(g0Var.itemView, fK);
        r0.q0(g0Var.itemView, fP);
        if (g0Var2 != null && g0Var2.itemView != null) {
            endAnimation(g0Var2);
            r0.G0(g0Var2.itemView, -i6);
            r0.H0(g0Var2.itemView, -i7);
            r0.q0(g0Var2.itemView, 0.0f);
        }
        this.mPendingChanges.add(new m(g0Var, g0Var2, i2, i3, i4, i5));
        return true;
    }

    public boolean animateMove(RecyclerView.g0 g0Var, int i2, int i3, int i4, int i5) {
        View view = g0Var.itemView;
        int iJ = (int) (i2 + r0.J(view));
        int iK = (int) (i3 + r0.K(g0Var.itemView));
        endAnimation(g0Var);
        int i6 = i4 - iJ;
        int i7 = i5 - iK;
        if (i6 == 0 && i7 == 0) {
            dispatchMoveFinished(g0Var);
            return false;
        }
        if (i6 != 0) {
            r0.G0(view, -i6);
        }
        if (i7 != 0) {
            r0.H0(view, -i7);
        }
        this.mPendingMoves.add(new n(g0Var, iJ, iK, i4, i5));
        return true;
    }

    public boolean animateRemove(RecyclerView.g0 g0Var) {
        endAnimation(g0Var);
        if (((com.disney.wdpro.reservations_linking_ui.view.anim.a) g0Var).isAnimate()) {
            this.mBeforeMovePendingRemovals.add(g0Var);
            return true;
        }
        this.mAfterMovePendingRemovals.add(g0Var);
        return true;
    }

    public void animationsFinished() {
        isRunning(new C0020b());
    }

    void cancelAll(List<RecyclerView.g0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            r0.e(list.get(size).itemView).c();
        }
    }

    public void endAnimation(RecyclerView.g0 g0Var) {
        View view = g0Var.itemView;
        r0.e(view).c();
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.mPendingMoves.get(size).holder == g0Var) {
                r0.H0(view, 0.0f);
                r0.G0(view, 0.0f);
                dispatchMoveFinished(g0Var);
                this.mPendingMoves.remove(size);
            }
        }
        endChangeAnimation(this.mPendingChanges, g0Var);
        if (this.mBeforeMovePendingRemovals.remove(g0Var)) {
            r0.q0(view, 1.0f);
            dispatchRemoveFinished(g0Var);
        }
        if (this.mAfterMovePendingRemovals.remove(g0Var)) {
            r0.q0(view, 1.0f);
            dispatchRemoveFinished(g0Var);
        }
        if (this.mPendingAdditions.remove(g0Var)) {
            r0.q0(view, 1.0f);
            dispatchAddFinished(g0Var);
        }
        for (int size2 = this.mChangesList.size() - 1; size2 >= 0; size2--) {
            ArrayList<m> arrayList = this.mChangesList.get(size2);
            endChangeAnimation(arrayList, g0Var);
            if (arrayList.isEmpty()) {
                this.mChangesList.remove(size2);
            }
        }
        for (int size3 = this.mMovesList.size() - 1; size3 >= 0; size3--) {
            ArrayList<n> arrayList2 = this.mMovesList.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (arrayList2.get(size4).holder == g0Var) {
                    r0.H0(view, 0.0f);
                    r0.G0(view, 0.0f);
                    dispatchMoveFinished(g0Var);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.mMovesList.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.mAfterMoveList.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.g0> arrayList3 = this.mAfterMoveList.get(size5);
            if (arrayList3.remove(g0Var)) {
                r0.q0(view, 1.0f);
                dispatchRemoveFinished(g0Var);
                if (arrayList3.isEmpty()) {
                    this.mAfterMoveList.remove(size5);
                }
            }
        }
        for (int size6 = this.mAdditionsList.size() - 1; size6 >= 0; size6--) {
            ArrayList<RecyclerView.g0> arrayList4 = this.mAdditionsList.get(size6);
            if (arrayList4.remove(g0Var)) {
                r0.q0(view, 1.0f);
                dispatchAddFinished(g0Var);
                if (arrayList4.isEmpty()) {
                    this.mAdditionsList.remove(size6);
                }
            }
        }
        this.mRemoveAnimations.remove(g0Var);
        this.mAddAnimations.remove(g0Var);
        this.mChangeAnimations.remove(g0Var);
        this.mMoveAnimations.remove(g0Var);
        dispatchFinishedWhenDone();
    }

    public void endAnimations() {
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            n nVar = this.mPendingMoves.get(size);
            View view = nVar.holder.itemView;
            r0.H0(view, 0.0f);
            r0.G0(view, 0.0f);
            dispatchMoveFinished(nVar.holder);
            this.mPendingMoves.remove(size);
        }
        for (int size2 = this.mBeforeMovePendingRemovals.size() - 1; size2 >= 0; size2--) {
            dispatchRemoveFinished(this.mBeforeMovePendingRemovals.get(size2));
            this.mBeforeMovePendingRemovals.remove(size2);
        }
        for (int size3 = this.mAfterMovePendingRemovals.size() - 1; size3 >= 0; size3--) {
            dispatchRemoveFinished(this.mAfterMovePendingRemovals.get(size3));
            this.mAfterMovePendingRemovals.remove(size3);
        }
        int size4 = this.mPendingAdditions.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            RecyclerView.g0 g0Var = this.mPendingAdditions.get(size4);
            r0.q0(g0Var.itemView, 1.0f);
            dispatchAddFinished(g0Var);
            this.mPendingAdditions.remove(size4);
        }
        for (int size5 = this.mPendingChanges.size() - 1; size5 >= 0; size5--) {
            s(this.mPendingChanges.get(size5));
        }
        this.mPendingChanges.clear();
        if (isRunning()) {
            for (int size6 = this.mMovesList.size() - 1; size6 >= 0; size6--) {
                ArrayList<n> arrayList = this.mMovesList.get(size6);
                for (int size7 = arrayList.size() - 1; size7 >= 0; size7--) {
                    n nVar2 = arrayList.get(size7);
                    View view2 = nVar2.holder.itemView;
                    r0.H0(view2, 0.0f);
                    r0.G0(view2, 0.0f);
                    dispatchMoveFinished(nVar2.holder);
                    arrayList.remove(size7);
                    if (arrayList.isEmpty()) {
                        this.mMovesList.remove(arrayList);
                    }
                }
            }
            for (int size8 = this.mAfterMoveList.size() - 1; size8 >= 0; size8--) {
                ArrayList<RecyclerView.g0> arrayList2 = this.mAfterMoveList.get(size8);
                for (int size9 = arrayList2.size() - 1; size9 >= 0; size9--) {
                    RecyclerView.g0 g0Var2 = arrayList2.get(size9);
                    r0.q0(g0Var2.itemView, 1.0f);
                    dispatchRemoveFinished(g0Var2);
                    arrayList2.remove(size9);
                    if (arrayList2.isEmpty()) {
                        this.mAfterMoveList.remove(arrayList2);
                    }
                }
            }
            for (int size10 = this.mAdditionsList.size() - 1; size10 >= 0; size10--) {
                ArrayList<RecyclerView.g0> arrayList3 = this.mAdditionsList.get(size10);
                for (int size11 = arrayList3.size() - 1; size11 >= 0; size11--) {
                    RecyclerView.g0 g0Var3 = arrayList3.get(size11);
                    r0.q0(g0Var3.itemView, 1.0f);
                    dispatchAddFinished(g0Var3);
                    arrayList3.remove(size11);
                    if (arrayList3.isEmpty()) {
                        this.mAdditionsList.remove(arrayList3);
                    }
                }
            }
            for (int size12 = this.mChangesList.size() - 1; size12 >= 0; size12--) {
                ArrayList<m> arrayList4 = this.mChangesList.get(size12);
                for (int size13 = arrayList4.size() - 1; size13 >= 0; size13--) {
                    s(arrayList4.get(size13));
                    if (arrayList4.isEmpty()) {
                        this.mChangesList.remove(arrayList4);
                    }
                }
            }
            cancelAll(this.mRemoveAnimations);
            cancelAll(this.mMoveAnimations);
            cancelAll(this.mAddAnimations);
            cancelAll(this.mChangeAnimations);
            dispatchAnimationsFinished();
        }
    }

    public boolean isRunning() {
        return (this.mPendingAdditions.isEmpty() && this.mPendingChanges.isEmpty() && this.mPendingMoves.isEmpty() && this.mBeforeMovePendingRemovals.isEmpty() && this.mAfterMovePendingRemovals.isEmpty() && this.mMoveAnimations.isEmpty() && this.mRemoveAnimations.isEmpty() && this.mAddAnimations.isEmpty() && this.mChangeAnimations.isEmpty() && this.mAfterMoveList.isEmpty() && this.mMovesList.isEmpty() && this.mAdditionsList.isEmpty() && this.mChangesList.isEmpty()) ? false : true;
    }

    public void q(l lVar) {
        this.animationListeners.add(lVar);
    }

    public void runPendingAnimations() {
        boolean zD;
        boolean zIsEmpty = this.mBeforeMovePendingRemovals.isEmpty();
        boolean zIsEmpty2 = this.mAfterMovePendingRemovals.isEmpty();
        boolean zIsEmpty3 = this.mPendingMoves.isEmpty();
        boolean zIsEmpty4 = this.mPendingChanges.isEmpty();
        boolean zIsEmpty5 = this.mPendingAdditions.isEmpty();
        if (zIsEmpty && zIsEmpty3 && zIsEmpty5 && zIsEmpty4 && zIsEmpty2) {
            return;
        }
        Iterator<RecyclerView.g0> it = this.mBeforeMovePendingRemovals.iterator();
        while (it.hasNext()) {
            animateRemoveImpl(it.next());
        }
        this.mBeforeMovePendingRemovals.clear();
        if (zIsEmpty3) {
            zD = false;
        } else {
            ArrayList<n> arrayListI = q1.i();
            arrayListI.addAll(this.mPendingMoves);
            this.mMovesList.add(arrayListI);
            this.mPendingMoves.clear();
            zD = g0.q(arrayListI).d(findDownMovementPredicate);
            d dVar = new d(arrayListI);
            if (zIsEmpty) {
                dVar.run();
            } else {
                r0.g0(arrayListI.get(0).holder.itemView, dVar, getRemoveDuration());
            }
        }
        if (!zIsEmpty2) {
            ArrayList<RecyclerView.g0> arrayListI2 = q1.i();
            arrayListI2.addAll(this.mAfterMovePendingRemovals);
            this.mAfterMoveList.add(arrayListI2);
            this.mAfterMovePendingRemovals.clear();
            e eVar = new e(arrayListI2);
            if ((zIsEmpty3 && zIsEmpty) || zD) {
                eVar.run();
            } else {
                r0.g0(arrayListI2.get(0).itemView, eVar, ((!zIsEmpty ? getRemoveDuration() : 0L) + (!zIsEmpty3 ? getMoveDuration() : 0L)) - this.mRemoveMoveDifferenceDuration);
            }
        }
        if (!zIsEmpty4) {
            ArrayList<m> arrayListI3 = q1.i();
            arrayListI3.addAll(this.mPendingChanges);
            this.mChangesList.add(arrayListI3);
            this.mPendingChanges.clear();
            f fVar = new f(arrayListI3);
            if (zIsEmpty) {
                fVar.run();
            } else {
                r0.g0(arrayListI3.get(0).oldHolder.itemView, fVar, getRemoveDuration());
            }
        }
        if (zIsEmpty5) {
            return;
        }
        ArrayList<RecyclerView.g0> arrayListI4 = q1.i();
        arrayListI4.addAll(this.mPendingAdditions);
        this.mAdditionsList.add(arrayListI4);
        this.mPendingAdditions.clear();
        g gVar = new g(arrayListI4);
        if (zIsEmpty && zIsEmpty3 && zIsEmpty4) {
            gVar.run();
        } else {
            r0.g0(arrayListI4.get(0).itemView, gVar, (!zIsEmpty ? getRemoveDuration() : 0L) + Math.max(!zIsEmpty3 ? getMoveDuration() : 0L, zIsEmpty4 ? 0L : getChangeDuration()));
        }
    }

    public void setRemoveMoveDifferenceDuration(long j2) {
        this.mRemoveMoveDifferenceDuration = j2;
    }
}
