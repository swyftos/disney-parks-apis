package com.disney.wdpro.android.mdx.views.anim;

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

/* JADX INFO: loaded from: classes33.dex */
public class h extends y {
    private static final boolean DEBUG = false;
    private static t<C0012h> findDownMovementPredicate = new t() { // from class: com.disney.wdpro.android.mdx.views.anim.b
        public final boolean apply(Object obj) {
            return h.f((h.C0012h) obj);
        }
    };
    private long mRemoveMoveDifferenceDuration;
    private ArrayList<RecyclerView.g0> mBeforeMovePendingRemovals = q1.i();
    private ArrayList<RecyclerView.g0> mAfterMovePendingRemovals = q1.i();
    private ArrayList<RecyclerView.g0> mPendingAdditions = q1.i();
    private ArrayList<C0012h> mPendingMoves = q1.i();
    private ArrayList<g> mPendingChanges = q1.i();
    private ArrayList<ArrayList<RecyclerView.g0>> mAfterMoveList = q1.i();
    private ArrayList<ArrayList<RecyclerView.g0>> mAdditionsList = q1.i();
    private ArrayList<ArrayList<C0012h>> mMovesList = q1.i();
    private ArrayList<ArrayList<g>> mChangesList = q1.i();
    private ArrayList<RecyclerView.g0> mAddAnimations = q1.i();
    private ArrayList<RecyclerView.g0> mMoveAnimations = q1.i();
    private ArrayList<RecyclerView.g0> mRemoveAnimations = q1.i();
    private ArrayList<RecyclerView.g0> mChangeAnimations = q1.i();
    private final ArrayList<f> animationListeners = q1.i();

    class a extends i {
        final /* synthetic */ b1 val$animation;
        final /* synthetic */ RecyclerView.g0 val$holder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(RecyclerView.g0 g0Var, b1 b1Var) {
            super();
            this.val$holder = g0Var;
            this.val$animation = b1Var;
        }

        public void onAnimationEnd(View view) {
            this.val$animation.g((c1) null);
            r0.q0(view, 1.0f);
            h.this.dispatchRemoveFinished(this.val$holder);
            h.this.mRemoveAnimations.remove(this.val$holder);
            h.this.dispatchAllFinished();
        }

        public void onAnimationStart(View view) {
            h.this.dispatchRemoveStarting(this.val$holder);
        }
    }

    class b extends i {
        final /* synthetic */ b1 val$animation;
        final /* synthetic */ RecyclerView.g0 val$holder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(RecyclerView.g0 g0Var, b1 b1Var) {
            super();
            this.val$holder = g0Var;
            this.val$animation = b1Var;
        }

        @Override // com.disney.wdpro.android.mdx.views.anim.h.i
        public void onAnimationCancel(View view) {
            r0.q0(view, 1.0f);
        }

        public void onAnimationEnd(View view) {
            this.val$animation.g((c1) null);
            h.this.dispatchAddFinished(this.val$holder);
            h.this.mAddAnimations.remove(this.val$holder);
            h.this.dispatchFinishedWhenDone();
            h.this.animationsFinished();
        }

        public void onAnimationStart(View view) {
            h.this.dispatchAddStarting(this.val$holder);
        }
    }

    class c extends i {
        final /* synthetic */ b1 val$animation;
        final /* synthetic */ int val$deltaX;
        final /* synthetic */ int val$deltaY;
        final /* synthetic */ RecyclerView.g0 val$holder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RecyclerView.g0 g0Var, int i, int i2, b1 b1Var) {
            super();
            this.val$holder = g0Var;
            this.val$deltaX = i;
            this.val$deltaY = i2;
            this.val$animation = b1Var;
        }

        @Override // com.disney.wdpro.android.mdx.views.anim.h.i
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
            h.this.dispatchMoveFinished(this.val$holder);
            h.this.mMoveAnimations.remove(this.val$holder);
            h.this.dispatchAllFinished();
        }

        public void onAnimationStart(View view) {
            h.this.dispatchMoveStarting(this.val$holder);
        }
    }

    class d extends i {
        final /* synthetic */ g val$changeInfo;
        final /* synthetic */ b1 val$oldViewAnim;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(g gVar, b1 b1Var) {
            super();
            this.val$changeInfo = gVar;
            this.val$oldViewAnim = b1Var;
        }

        public void onAnimationEnd(View view) {
            this.val$oldViewAnim.g((c1) null);
            h.this.setChangeEndAttributesForView(view);
            h.this.dispatchChangeFinished(this.val$changeInfo.oldHolder, true);
            h.this.mChangeAnimations.remove(this.val$changeInfo.oldHolder);
            h.this.dispatchAllFinished();
        }

        public void onAnimationStart(View view) {
            h.this.dispatchChangeStarting(this.val$changeInfo.oldHolder, true);
        }
    }

    class e extends i {
        final /* synthetic */ g val$changeInfo;
        final /* synthetic */ View val$newView;
        final /* synthetic */ b1 val$newViewAnimation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(g gVar, b1 b1Var, View view) {
            super();
            this.val$changeInfo = gVar;
            this.val$newViewAnimation = b1Var;
            this.val$newView = view;
        }

        public void onAnimationEnd(View view) {
            this.val$newViewAnimation.g((c1) null);
            h.this.setChangeEndAttributesForView(this.val$newView);
            h.this.dispatchChangeFinished(this.val$changeInfo.newHolder, false);
            h.this.mChangeAnimations.remove(this.val$changeInfo.newHolder);
            h.this.dispatchAllFinished();
        }

        public void onAnimationStart(View view) {
            h.this.dispatchChangeStarting(this.val$changeInfo.newHolder, false);
        }
    }

    public interface f {
        void animationsFinished();
    }

    private static class g {
        public int fromX;
        public int fromY;
        public RecyclerView.g0 newHolder;
        public RecyclerView.g0 oldHolder;
        public int toX;
        public int toY;

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.oldHolder + ", newHolder=" + this.newHolder + ", fromX=" + this.fromX + ", fromY=" + this.fromY + ", toX=" + this.toX + ", toY=" + this.toY + '}';
        }

        private g(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2) {
            this.oldHolder = g0Var;
            this.newHolder = g0Var2;
        }

        private g(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i, int i2, int i3, int i4) {
            this(g0Var, g0Var2);
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.views.anim.h$h, reason: collision with other inner class name */
    static class C0012h {
        public int fromX;
        public int fromY;
        public RecyclerView.g0 holder;
        public int toX;
        public int toY;

        private C0012h(RecyclerView.g0 g0Var, int i, int i2, int i3, int i4) {
            this.holder = g0Var;
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }
    }

    private static class i implements c1 {
        public void onAnimationCancel(View view) {
        }

        private i() {
        }
    }

    private void animateAddImpl(RecyclerView.g0 g0Var) {
        View view = g0Var.itemView;
        this.mAddAnimations.add(g0Var);
        b1 b1VarE = r0.e(view);
        b1VarE.b(1.0f).e(((com.disney.wdpro.android.mdx.views.anim.a) g0Var).isAnimate() ? getAddDuration() : 0L).g(new b(g0Var, b1VarE)).k();
    }

    private void animateMoveImpl(RecyclerView.g0 g0Var, int i2, int i3, int i4, int i5) {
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
        b1VarE.e(getMoveDuration()).g(new c(g0Var, i6, i7, b1VarE)).k();
    }

    private void animateRemoveImpl(RecyclerView.g0 g0Var) {
        b1 b1VarE = r0.e(g0Var.itemView);
        b1VarE.e(((com.disney.wdpro.android.mdx.views.anim.a) g0Var).isAnimate() ? getRemoveDuration() : 0L).b(0.0f).g(new a(g0Var, b1VarE)).k();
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

    private void endChangeAnimation(List<g> list, RecyclerView.g0 g0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            g gVar = list.get(size);
            if (q(gVar, g0Var) && gVar.oldHolder == null && gVar.newHolder == null) {
                list.remove(gVar);
            }
        }
    }

    public static /* synthetic */ boolean f(C0012h c0012h) {
        return c0012h.fromY < c0012h.toY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runPendingAnimations$1(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0012h c0012h = (C0012h) it.next();
            animateMoveImpl(c0012h.holder, c0012h.fromX, c0012h.fromY, c0012h.toX, c0012h.toY);
        }
        arrayList.clear();
        this.mMovesList.remove(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runPendingAnimations$2(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            animateRemoveImpl((RecyclerView.g0) it.next());
        }
        arrayList.clear();
        this.mAfterMoveList.remove(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runPendingAnimations$3(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o((g) it.next());
        }
        arrayList.clear();
        this.mChangesList.remove(arrayList);
        dispatchAllFinished();
    }

    private void o(g gVar) {
        RecyclerView.g0 g0Var = gVar.oldHolder;
        View view = g0Var == null ? null : g0Var.itemView;
        RecyclerView.g0 g0Var2 = gVar.newHolder;
        View view2 = g0Var2 != null ? g0Var2.itemView : null;
        if (view != null) {
            if (((com.disney.wdpro.android.mdx.views.anim.a) g0Var).isAnimate()) {
                this.mChangeAnimations.add(gVar.oldHolder);
                b1 b1VarE = r0.e(view).e(getChangeDuration());
                b1VarE.l(gVar.toX - gVar.fromX);
                b1VarE.m(gVar.toY - gVar.fromY);
                b1VarE.b(0.0f).g(new d(gVar, b1VarE)).k();
            } else {
                setChangeEndAttributesForView(view);
                dispatchChangeFinished(gVar.oldHolder, true);
            }
        }
        if (view2 != null) {
            if (!((com.disney.wdpro.android.mdx.views.anim.a) g0Var2).isAnimate()) {
                setChangeEndAttributesForView(view2);
                dispatchChangeFinished(gVar.newHolder, false);
            } else {
                this.mChangeAnimations.add(gVar.newHolder);
                b1 b1VarE2 = r0.e(view2);
                b1VarE2.l(0.0f).m(0.0f).e(getChangeDuration()).b(1.0f).g(new e(gVar, b1VarE2, view2)).k();
            }
        }
    }

    private void p(g gVar) {
        RecyclerView.g0 g0Var = gVar.oldHolder;
        if (g0Var != null) {
            q(gVar, g0Var);
        }
        RecyclerView.g0 g0Var2 = gVar.newHolder;
        if (g0Var2 != null) {
            q(gVar, g0Var2);
        }
    }

    private boolean q(g gVar, RecyclerView.g0 g0Var) {
        boolean z = false;
        if (gVar.newHolder == g0Var) {
            gVar.newHolder = null;
        } else {
            if (gVar.oldHolder != g0Var) {
                return false;
            }
            gVar.oldHolder = null;
            z = true;
        }
        r0.q0(g0Var.itemView, 1.0f);
        r0.G0(g0Var.itemView, 0.0f);
        r0.H0(g0Var.itemView, 0.0f);
        dispatchChangeFinished(g0Var, z);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        Iterator<f> it = this.animationListeners.iterator();
        while (it.hasNext()) {
            it.next().animationsFinished();
        }
        this.animationListeners.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            animateAddImpl((RecyclerView.g0) it.next());
        }
        arrayList.clear();
        this.mAdditionsList.remove(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChangeEndAttributesForView(View view) {
        r0.q0(view, 1.0f);
        r0.G0(view, 0.0f);
        r0.H0(view, 0.0f);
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
        this.mPendingChanges.add(new g(g0Var, g0Var2, i2, i3, i4, i5));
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
        this.mPendingMoves.add(new C0012h(g0Var, iJ, iK, i4, i5));
        return true;
    }

    public boolean animateRemove(RecyclerView.g0 g0Var) {
        endAnimation(g0Var);
        if (((com.disney.wdpro.android.mdx.views.anim.a) g0Var).isAnimate()) {
            this.mBeforeMovePendingRemovals.add(g0Var);
            return true;
        }
        this.mAfterMovePendingRemovals.add(g0Var);
        return true;
    }

    public void animationsFinished() {
        isRunning(new RecyclerView.n.a() { // from class: com.disney.wdpro.android.mdx.views.anim.g
            public final void onAnimationsFinished() {
                this.a.r();
            }
        });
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
            ArrayList<g> arrayList = this.mChangesList.get(size2);
            endChangeAnimation(arrayList, g0Var);
            if (arrayList.isEmpty()) {
                this.mChangesList.remove(size2);
            }
        }
        for (int size3 = this.mMovesList.size() - 1; size3 >= 0; size3--) {
            ArrayList<C0012h> arrayList2 = this.mMovesList.get(size3);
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
            C0012h c0012h = this.mPendingMoves.get(size);
            View view = c0012h.holder.itemView;
            r0.H0(view, 0.0f);
            r0.G0(view, 0.0f);
            dispatchMoveFinished(c0012h.holder);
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
            p(this.mPendingChanges.get(size5));
        }
        this.mPendingChanges.clear();
        if (isRunning()) {
            for (int size6 = this.mMovesList.size() - 1; size6 >= 0; size6--) {
                ArrayList<C0012h> arrayList = this.mMovesList.get(size6);
                for (int size7 = arrayList.size() - 1; size7 >= 0; size7--) {
                    C0012h c0012h2 = arrayList.get(size7);
                    View view2 = c0012h2.holder.itemView;
                    r0.H0(view2, 0.0f);
                    r0.G0(view2, 0.0f);
                    dispatchMoveFinished(c0012h2.holder);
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
                ArrayList<g> arrayList4 = this.mChangesList.get(size12);
                for (int size13 = arrayList4.size() - 1; size13 >= 0; size13--) {
                    p(arrayList4.get(size13));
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

    public void n(f fVar) {
        this.animationListeners.add(fVar);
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
            final ArrayList<C0012h> arrayListI = q1.i();
            arrayListI.addAll(this.mPendingMoves);
            this.mMovesList.add(arrayListI);
            this.mPendingMoves.clear();
            zD = g0.q(arrayListI).d(findDownMovementPredicate);
            Runnable runnable = new Runnable() { // from class: com.disney.wdpro.android.mdx.views.anim.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$runPendingAnimations$1(arrayListI);
                }
            };
            if (zIsEmpty) {
                runnable.run();
            } else {
                r0.g0(arrayListI.get(0).holder.itemView, runnable, getRemoveDuration());
            }
        }
        if (!zIsEmpty2) {
            final ArrayList<RecyclerView.g0> arrayListI2 = q1.i();
            arrayListI2.addAll(this.mAfterMovePendingRemovals);
            this.mAfterMoveList.add(arrayListI2);
            this.mAfterMovePendingRemovals.clear();
            Runnable runnable2 = new Runnable() { // from class: com.disney.wdpro.android.mdx.views.anim.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$runPendingAnimations$2(arrayListI2);
                }
            };
            if ((zIsEmpty3 && zIsEmpty) || zD) {
                runnable2.run();
            } else {
                r0.g0(arrayListI2.get(0).itemView, runnable2, ((!zIsEmpty ? getRemoveDuration() : 0L) + (!zIsEmpty3 ? getMoveDuration() : 0L)) - this.mRemoveMoveDifferenceDuration);
            }
        }
        if (!zIsEmpty4) {
            final ArrayList<g> arrayListI3 = q1.i();
            arrayListI3.addAll(this.mPendingChanges);
            this.mChangesList.add(arrayListI3);
            this.mPendingChanges.clear();
            Runnable runnable3 = new Runnable() { // from class: com.disney.wdpro.android.mdx.views.anim.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$runPendingAnimations$3(arrayListI3);
                }
            };
            if (zIsEmpty) {
                runnable3.run();
            } else {
                r0.g0(arrayListI3.get(0).oldHolder.itemView, runnable3, getRemoveDuration());
            }
        }
        if (zIsEmpty5) {
            return;
        }
        final ArrayList<RecyclerView.g0> arrayListI4 = q1.i();
        arrayListI4.addAll(this.mPendingAdditions);
        this.mAdditionsList.add(arrayListI4);
        this.mPendingAdditions.clear();
        Runnable runnable4 = new Runnable() { // from class: com.disney.wdpro.android.mdx.views.anim.f
            @Override // java.lang.Runnable
            public final void run() {
                this.a.s(arrayListI4);
            }
        };
        if (zIsEmpty && zIsEmpty3 && zIsEmpty4) {
            runnable4.run();
        } else {
            r0.g0(arrayListI4.get(0).itemView, runnable4, (!zIsEmpty ? getRemoveDuration() : 0L) + Math.max(!zIsEmpty3 ? getMoveDuration() : 0L, zIsEmpty4 ? 0L : getChangeDuration()));
        }
    }

    public void setRemoveMoveDifferenceDuration(long j) {
        this.mRemoveMoveDifferenceDuration = j;
    }
}
