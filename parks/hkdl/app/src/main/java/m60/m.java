package m60;

import android.view.View;
import androidx.core.view.a1;
import androidx.core.view.b1;
import androidx.core.view.q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import com.google.common.base.q;
import com.google.common.collect.u0;
import com.google.common.collect.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class m extends y {
    private static q<i> findDownMovementPredicate = new a();
    private long mRemoveMoveDifferenceDuration;
    private final ArrayList<RecyclerView.f0> mBeforeMovePendingRemovals = u0.h();
    private final ArrayList<RecyclerView.f0> mAfterMovePendingRemovals = u0.h();
    private final ArrayList<RecyclerView.f0> mPendingAdditions = u0.h();
    private final ArrayList<i> mPendingMoves = u0.h();
    private final ArrayList<h> mPendingChanges = u0.h();
    private final ArrayList<ArrayList<RecyclerView.f0>> mAfterMoveList = u0.h();
    private final ArrayList<ArrayList<RecyclerView.f0>> mAdditionsList = u0.h();
    private final ArrayList<ArrayList<i>> mMovesList = u0.h();
    private final ArrayList<ArrayList<h>> mChangesList = u0.h();
    private final ArrayList<RecyclerView.f0> mAddAnimations = u0.h();
    private final ArrayList<RecyclerView.f0> mMoveAnimations = u0.h();
    private final ArrayList<RecyclerView.f0> mRemoveAnimations = u0.h();
    private final ArrayList<RecyclerView.f0> mChangeAnimations = u0.h();
    private final ArrayList<g> animationListeners = u0.h();

    class a implements q<i> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(i iVar) {
            return iVar.fromY < iVar.toY;
        }
    }

    class b extends j {
        final /* synthetic */ a1 val$animation;
        final /* synthetic */ RecyclerView.f0 val$holder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(RecyclerView.f0 f0Var, a1 a1Var) {
            super();
            this.val$holder = f0Var;
            this.val$animation = a1Var;
        }

        public void onAnimationEnd(View view) {
            this.val$animation.g((b1) null);
            view.setAlpha(1.0f);
            m.this.dispatchRemoveFinished(this.val$holder);
            m.this.mRemoveAnimations.remove(this.val$holder);
            m.this.dispatchAllFinished();
        }

        public void onAnimationStart(View view) {
            m.this.dispatchRemoveStarting(this.val$holder);
        }
    }

    class c extends j {
        final /* synthetic */ a1 val$animation;
        final /* synthetic */ RecyclerView.f0 val$holder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(RecyclerView.f0 f0Var, a1 a1Var) {
            super();
            this.val$holder = f0Var;
            this.val$animation = a1Var;
        }

        @Override // m60.m.j
        public void onAnimationCancel(View view) {
            view.setAlpha(1.0f);
        }

        public void onAnimationEnd(View view) {
            this.val$animation.g((b1) null);
            m.this.dispatchAddFinished(this.val$holder);
            m.this.mAddAnimations.remove(this.val$holder);
            m.this.dispatchFinishedWhenDone();
            m.this.animationsFinished();
        }

        public void onAnimationStart(View view) {
            m.this.dispatchAddStarting(this.val$holder);
        }
    }

    class d extends j {
        final /* synthetic */ a1 val$animation;
        final /* synthetic */ int val$deltaX;
        final /* synthetic */ int val$deltaY;
        final /* synthetic */ RecyclerView.f0 val$holder;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(RecyclerView.f0 f0Var, int i, int i2, a1 a1Var) {
            super();
            this.val$holder = f0Var;
            this.val$deltaX = i;
            this.val$deltaY = i2;
            this.val$animation = a1Var;
        }

        @Override // m60.m.j
        public void onAnimationCancel(View view) {
            if (this.val$deltaX != 0) {
                view.setTranslationX(0.0f);
            }
            if (this.val$deltaY != 0) {
                view.setTranslationY(0.0f);
            }
        }

        public void onAnimationEnd(View view) {
            this.val$animation.g((b1) null);
            m.this.dispatchMoveFinished(this.val$holder);
            m.this.mMoveAnimations.remove(this.val$holder);
            m.this.dispatchAllFinished();
        }

        public void onAnimationStart(View view) {
            m.this.dispatchMoveStarting(this.val$holder);
        }
    }

    class e extends j {
        final /* synthetic */ h val$changeInfo;
        final /* synthetic */ a1 val$oldViewAnim;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(h hVar, a1 a1Var) {
            super();
            this.val$changeInfo = hVar;
            this.val$oldViewAnim = a1Var;
        }

        public void onAnimationEnd(View view) {
            this.val$oldViewAnim.g((b1) null);
            m.this.setChangeEndAttributesForView(view);
            m.this.dispatchChangeFinished(this.val$changeInfo.oldHolder, true);
            m.this.mChangeAnimations.remove(this.val$changeInfo.oldHolder);
            m.this.dispatchAllFinished();
        }

        public void onAnimationStart(View view) {
            m.this.dispatchChangeStarting(this.val$changeInfo.oldHolder, true);
        }
    }

    class f extends j {
        final /* synthetic */ h val$changeInfo;
        final /* synthetic */ View val$newView;
        final /* synthetic */ a1 val$newViewAnimation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(h hVar, a1 a1Var, View view) {
            super();
            this.val$changeInfo = hVar;
            this.val$newViewAnimation = a1Var;
            this.val$newView = view;
        }

        public void onAnimationEnd(View view) {
            this.val$newViewAnimation.g((b1) null);
            m.this.setChangeEndAttributesForView(this.val$newView);
            m.this.dispatchChangeFinished(this.val$changeInfo.newHolder, false);
            m.this.mChangeAnimations.remove(this.val$changeInfo.newHolder);
            m.this.dispatchAllFinished();
        }

        public void onAnimationStart(View view) {
            m.this.dispatchChangeStarting(this.val$changeInfo.newHolder, false);
        }
    }

    public interface g {
        void animationsFinished();
    }

    private static class h {
        public int fromX;
        public int fromY;
        public RecyclerView.f0 newHolder;
        public RecyclerView.f0 oldHolder;
        public int toX;
        public int toY;

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.oldHolder + ", newHolder=" + this.newHolder + ", fromX=" + this.fromX + ", fromY=" + this.fromY + ", toX=" + this.toX + ", toY=" + this.toY + '}';
        }

        private h(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2) {
            this.oldHolder = f0Var;
            this.newHolder = f0Var2;
        }

        private h(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i, int i2, int i3, int i4) {
            this(f0Var, f0Var2);
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }
    }

    private static class i {
        public int fromX;
        public int fromY;
        public RecyclerView.f0 holder;
        public int toX;
        public int toY;

        private i(RecyclerView.f0 f0Var, int i, int i2, int i3, int i4) {
            this.holder = f0Var;
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }
    }

    private static class j implements b1 {
        public void onAnimationCancel(View view) {
        }

        private j() {
        }
    }

    private void animateAddImpl(RecyclerView.f0 f0Var) {
        View view = f0Var.itemView;
        this.mAddAnimations.add(f0Var);
        a1 a1VarE = q0.e(view);
        a1VarE.b(1.0f).e(((m60.c) f0Var).getIsAnimate() ? getAddDuration() : 0L).g(new c(f0Var, a1VarE)).k();
    }

    private void animateMoveImpl(RecyclerView.f0 f0Var, int i2, int i3, int i4, int i5) {
        View view = f0Var.itemView;
        int i6 = i4 - i2;
        int i7 = i5 - i3;
        if (i6 != 0) {
            q0.e(view).l(0.0f);
        }
        if (i7 != 0) {
            q0.e(view).m(0.0f);
        }
        this.mMoveAnimations.add(f0Var);
        a1 a1VarE = q0.e(view);
        a1VarE.e(getMoveDuration()).g(new d(f0Var, i6, i7, a1VarE)).k();
    }

    private void animateRemoveImpl(RecyclerView.f0 f0Var) {
        a1 a1VarE = q0.e(f0Var.itemView);
        a1VarE.e(((m60.c) f0Var).getIsAnimate() ? getRemoveDuration() : 0L).b(0.0f).g(new b(f0Var, a1VarE)).k();
        this.mRemoveAnimations.add(f0Var);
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

    private void endChangeAnimation(List<h> list, RecyclerView.f0 f0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            h hVar = list.get(size);
            if (o(hVar, f0Var) && hVar.oldHolder == null && hVar.newHolder == null) {
                list.remove(hVar);
            }
        }
    }

    private void m(h hVar) {
        RecyclerView.f0 f0Var = hVar.oldHolder;
        View view = f0Var == null ? null : f0Var.itemView;
        RecyclerView.f0 f0Var2 = hVar.newHolder;
        View view2 = f0Var2 != null ? f0Var2.itemView : null;
        if (view != null) {
            if (((m60.c) f0Var).getIsAnimate()) {
                this.mChangeAnimations.add(hVar.oldHolder);
                a1 a1VarE = q0.e(view).e(getChangeDuration());
                a1VarE.l(hVar.toX - hVar.fromX);
                a1VarE.m(hVar.toY - hVar.fromY);
                a1VarE.b(0.0f).g(new e(hVar, a1VarE)).k();
            } else {
                setChangeEndAttributesForView(view);
                dispatchChangeFinished(hVar.oldHolder, true);
            }
        }
        if (view2 != null) {
            if (!((m60.c) f0Var2).getIsAnimate()) {
                setChangeEndAttributesForView(view2);
                dispatchChangeFinished(hVar.newHolder, false);
            } else {
                this.mChangeAnimations.add(hVar.newHolder);
                a1 a1VarE2 = q0.e(view2);
                a1VarE2.l(0.0f).m(0.0f).e(getChangeDuration()).b(1.0f).g(new f(hVar, a1VarE2, view2)).k();
            }
        }
    }

    private void n(h hVar) {
        RecyclerView.f0 f0Var = hVar.oldHolder;
        if (f0Var != null) {
            o(hVar, f0Var);
        }
        RecyclerView.f0 f0Var2 = hVar.newHolder;
        if (f0Var2 != null) {
            o(hVar, f0Var2);
        }
    }

    private boolean o(h hVar, RecyclerView.f0 f0Var) {
        boolean z = false;
        if (hVar.newHolder == f0Var) {
            hVar.newHolder = null;
        } else {
            if (hVar.oldHolder != f0Var) {
                return false;
            }
            hVar.oldHolder = null;
            z = true;
        }
        f0Var.itemView.setAlpha(1.0f);
        f0Var.itemView.setTranslationX(0.0f);
        f0Var.itemView.setTranslationY(0.0f);
        dispatchChangeFinished(f0Var, z);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        Iterator<g> it = this.animationListeners.iterator();
        while (it.hasNext()) {
            it.next().animationsFinished();
        }
        this.animationListeners.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            animateMoveImpl(iVar.holder, iVar.fromX, iVar.fromY, iVar.toX, iVar.toY);
        }
        arrayList.clear();
        this.mMovesList.remove(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            animateRemoveImpl((RecyclerView.f0) it.next());
        }
        arrayList.clear();
        this.mAfterMoveList.remove(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m((h) it.next());
        }
        arrayList.clear();
        this.mChangesList.remove(arrayList);
        dispatchAllFinished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChangeEndAttributesForView(View view) {
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            animateAddImpl((RecyclerView.f0) it.next());
        }
        arrayList.clear();
        this.mAdditionsList.remove(arrayList);
    }

    public boolean animateAdd(RecyclerView.f0 f0Var) {
        endAnimation(f0Var);
        f0Var.itemView.setAlpha(0.0f);
        this.mPendingAdditions.add(f0Var);
        return true;
    }

    public boolean animateChange(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i2, int i3, int i4, int i5) {
        float translationX = f0Var.itemView.getTranslationX();
        float translationY = f0Var.itemView.getTranslationY();
        float alpha = f0Var.itemView.getAlpha();
        endAnimation(f0Var);
        int i6 = (int) ((i4 - i2) - translationX);
        int i7 = (int) ((i5 - i3) - translationY);
        f0Var.itemView.setTranslationX(translationX);
        f0Var.itemView.setTranslationY(translationY);
        f0Var.itemView.setAlpha(alpha);
        if (f0Var2 != null) {
            endAnimation(f0Var2);
            f0Var2.itemView.setTranslationX(-i6);
            f0Var2.itemView.setTranslationY(-i7);
            f0Var2.itemView.setAlpha(0.0f);
        }
        this.mPendingChanges.add(new h(f0Var, f0Var2, i2, i3, i4, i5));
        return true;
    }

    public boolean animateMove(RecyclerView.f0 f0Var, int i2, int i3, int i4, int i5) {
        View view = f0Var.itemView;
        int translationX = (int) (i2 + view.getTranslationX());
        int translationY = (int) (i3 + f0Var.itemView.getTranslationY());
        endAnimation(f0Var);
        int i6 = i4 - translationX;
        int i7 = i5 - translationY;
        if (i6 == 0 && i7 == 0) {
            dispatchMoveFinished(f0Var);
            return false;
        }
        if (i6 != 0) {
            view.setTranslationX(-i6);
        }
        if (i7 != 0) {
            view.setTranslationY(-i7);
        }
        this.mPendingMoves.add(new i(f0Var, translationX, translationY, i4, i5));
        return true;
    }

    public boolean animateRemove(RecyclerView.f0 f0Var) {
        endAnimation(f0Var);
        if (((m60.c) f0Var).getIsAnimate()) {
            this.mBeforeMovePendingRemovals.add(f0Var);
            return true;
        }
        this.mAfterMovePendingRemovals.add(f0Var);
        return true;
    }

    public void animationsFinished() {
        isRunning(new RecyclerView.n.a() { // from class: m60.l
            public final void onAnimationsFinished() {
                this.a.p();
            }
        });
    }

    void cancelAll(List<RecyclerView.f0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            q0.e(list.get(size).itemView).c();
        }
    }

    public void endAnimation(RecyclerView.f0 f0Var) {
        View view = f0Var.itemView;
        q0.e(view).c();
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.mPendingMoves.get(size).holder == f0Var) {
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                dispatchMoveFinished(f0Var);
                this.mPendingMoves.remove(size);
            }
        }
        endChangeAnimation(this.mPendingChanges, f0Var);
        if (this.mBeforeMovePendingRemovals.remove(f0Var)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(f0Var);
        }
        if (this.mAfterMovePendingRemovals.remove(f0Var)) {
            view.setAlpha(1.0f);
            dispatchRemoveFinished(f0Var);
        }
        if (this.mPendingAdditions.remove(f0Var)) {
            view.setAlpha(1.0f);
            dispatchAddFinished(f0Var);
        }
        for (int size2 = this.mChangesList.size() - 1; size2 >= 0; size2--) {
            ArrayList<h> arrayList = this.mChangesList.get(size2);
            endChangeAnimation(arrayList, f0Var);
            if (arrayList.isEmpty()) {
                this.mChangesList.remove(size2);
            }
        }
        for (int size3 = this.mMovesList.size() - 1; size3 >= 0; size3--) {
            ArrayList<i> arrayList2 = this.mMovesList.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (arrayList2.get(size4).holder == f0Var) {
                    view.setTranslationX(0.0f);
                    view.setTranslationY(0.0f);
                    dispatchMoveFinished(f0Var);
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
            ArrayList<RecyclerView.f0> arrayList3 = this.mAfterMoveList.get(size5);
            if (arrayList3.remove(f0Var)) {
                view.setAlpha(1.0f);
                dispatchRemoveFinished(f0Var);
                if (arrayList3.isEmpty()) {
                    this.mAfterMoveList.remove(size5);
                }
            }
        }
        for (int size6 = this.mAdditionsList.size() - 1; size6 >= 0; size6--) {
            ArrayList<RecyclerView.f0> arrayList4 = this.mAdditionsList.get(size6);
            if (arrayList4.remove(f0Var)) {
                view.setAlpha(1.0f);
                dispatchAddFinished(f0Var);
                if (arrayList4.isEmpty()) {
                    this.mAdditionsList.remove(size6);
                }
            }
        }
        this.mRemoveAnimations.remove(f0Var);
        this.mAddAnimations.remove(f0Var);
        this.mChangeAnimations.remove(f0Var);
        this.mMoveAnimations.remove(f0Var);
        dispatchFinishedWhenDone();
    }

    public void endAnimations() {
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            i iVar = this.mPendingMoves.get(size);
            View view = iVar.holder.itemView;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            dispatchMoveFinished(iVar.holder);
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
            RecyclerView.f0 f0Var = this.mPendingAdditions.get(size4);
            f0Var.itemView.setAlpha(1.0f);
            dispatchAddFinished(f0Var);
            this.mPendingAdditions.remove(size4);
        }
        for (int size5 = this.mPendingChanges.size() - 1; size5 >= 0; size5--) {
            n(this.mPendingChanges.get(size5));
        }
        this.mPendingChanges.clear();
        if (isRunning()) {
            for (int size6 = this.mMovesList.size() - 1; size6 >= 0; size6--) {
                ArrayList<i> arrayList = this.mMovesList.get(size6);
                for (int size7 = arrayList.size() - 1; size7 >= 0; size7--) {
                    i iVar2 = arrayList.get(size7);
                    View view2 = iVar2.holder.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchMoveFinished(iVar2.holder);
                    arrayList.remove(size7);
                    if (arrayList.isEmpty()) {
                        this.mMovesList.remove(arrayList);
                    }
                }
            }
            for (int size8 = this.mAfterMoveList.size() - 1; size8 >= 0; size8--) {
                ArrayList<RecyclerView.f0> arrayList2 = this.mAfterMoveList.get(size8);
                for (int size9 = arrayList2.size() - 1; size9 >= 0; size9--) {
                    RecyclerView.f0 f0Var2 = arrayList2.get(size9);
                    f0Var2.itemView.setAlpha(1.0f);
                    dispatchRemoveFinished(f0Var2);
                    arrayList2.remove(size9);
                    if (arrayList2.isEmpty()) {
                        this.mAfterMoveList.remove(arrayList2);
                    }
                }
            }
            for (int size10 = this.mAdditionsList.size() - 1; size10 >= 0; size10--) {
                ArrayList<RecyclerView.f0> arrayList3 = this.mAdditionsList.get(size10);
                for (int size11 = arrayList3.size() - 1; size11 >= 0; size11--) {
                    RecyclerView.f0 f0Var3 = arrayList3.get(size11);
                    f0Var3.itemView.setAlpha(1.0f);
                    dispatchAddFinished(f0Var3);
                    arrayList3.remove(size11);
                    if (arrayList3.isEmpty()) {
                        this.mAdditionsList.remove(arrayList3);
                    }
                }
            }
            for (int size12 = this.mChangesList.size() - 1; size12 >= 0; size12--) {
                ArrayList<h> arrayList4 = this.mChangesList.get(size12);
                for (int size13 = arrayList4.size() - 1; size13 >= 0; size13--) {
                    n(arrayList4.get(size13));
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

    public void runPendingAnimations() {
        boolean zC;
        boolean zIsEmpty = this.mBeforeMovePendingRemovals.isEmpty();
        boolean zIsEmpty2 = this.mAfterMovePendingRemovals.isEmpty();
        boolean zIsEmpty3 = this.mPendingMoves.isEmpty();
        boolean zIsEmpty4 = this.mPendingChanges.isEmpty();
        boolean zIsEmpty5 = this.mPendingAdditions.isEmpty();
        if (zIsEmpty && zIsEmpty3 && zIsEmpty5 && zIsEmpty4 && zIsEmpty2) {
            return;
        }
        Iterator<RecyclerView.f0> it = this.mBeforeMovePendingRemovals.iterator();
        while (it.hasNext()) {
            animateRemoveImpl(it.next());
        }
        this.mBeforeMovePendingRemovals.clear();
        if (zIsEmpty3) {
            zC = false;
        } else {
            final ArrayList<i> arrayListH = u0.h();
            arrayListH.addAll(this.mPendingMoves);
            this.mMovesList.add(arrayListH);
            this.mPendingMoves.clear();
            zC = x.m(arrayListH).c(findDownMovementPredicate);
            Runnable runnable = new Runnable() { // from class: m60.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.q(arrayListH);
                }
            };
            if (zIsEmpty) {
                runnable.run();
            } else {
                q0.e0(arrayListH.get(0).holder.itemView, runnable, getRemoveDuration());
            }
        }
        if (!zIsEmpty2) {
            final ArrayList<RecyclerView.f0> arrayListH2 = u0.h();
            arrayListH2.addAll(this.mAfterMovePendingRemovals);
            this.mAfterMoveList.add(arrayListH2);
            this.mAfterMovePendingRemovals.clear();
            Runnable runnable2 = new Runnable() { // from class: m60.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.r(arrayListH2);
                }
            };
            if ((zIsEmpty3 && zIsEmpty) || zC) {
                runnable2.run();
            } else {
                q0.e0(arrayListH2.get(0).itemView, runnable2, ((!zIsEmpty ? getRemoveDuration() : 0L) + (!zIsEmpty3 ? getMoveDuration() : 0L)) - this.mRemoveMoveDifferenceDuration);
            }
        }
        if (!zIsEmpty4) {
            final ArrayList<h> arrayListH3 = u0.h();
            arrayListH3.addAll(this.mPendingChanges);
            this.mChangesList.add(arrayListH3);
            this.mPendingChanges.clear();
            Runnable runnable3 = new Runnable() { // from class: m60.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.s(arrayListH3);
                }
            };
            if (zIsEmpty) {
                runnable3.run();
            } else {
                q0.e0(arrayListH3.get(0).oldHolder.itemView, runnable3, getRemoveDuration());
            }
        }
        if (zIsEmpty5) {
            return;
        }
        final ArrayList<RecyclerView.f0> arrayListH4 = u0.h();
        arrayListH4.addAll(this.mPendingAdditions);
        this.mAdditionsList.add(arrayListH4);
        this.mPendingAdditions.clear();
        Runnable runnable4 = new Runnable() { // from class: m60.k
            @Override // java.lang.Runnable
            public final void run() {
                this.a.t(arrayListH4);
            }
        };
        if (zIsEmpty && zIsEmpty3 && zIsEmpty4) {
            runnable4.run();
        } else {
            q0.e0(arrayListH4.get(0).itemView, runnable4, (!zIsEmpty ? getRemoveDuration() : 0L) + Math.max(!zIsEmpty3 ? getMoveDuration() : 0L, zIsEmpty4 ? 0L : getChangeDuration()));
        }
    }

    public void setRemoveMoveDifferenceDuration(long j2) {
        this.mRemoveMoveDifferenceDuration = j2;
    }
}
