package com.disney.wdpro.virtualqueue.ui.common;

import android.view.View;
import androidx.core.view.a1;
import androidx.core.view.b1;
import androidx.core.view.q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import com.google.common.collect.u0;
import com.google.common.collect.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public class SnowballItemAnimator extends y {
    private static final boolean DEBUG = false;
    private static com.google.common.base.q<MoveInfo> findDownMovementPredicate = new com.google.common.base.q<MoveInfo>() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.1
        public boolean apply(MoveInfo moveInfo) {
            return moveInfo.fromY < moveInfo.toY;
        }
    };
    private long mRemoveMoveDifferenceDuration;
    private ArrayList<RecyclerView.f0> mBeforeMovePendingRemovals = u0.h();
    private ArrayList<RecyclerView.f0> mAfterMovePendingRemovals = u0.h();
    private ArrayList<RecyclerView.f0> mPendingAdditions = u0.h();
    private ArrayList<MoveInfo> mPendingMoves = u0.h();
    private ArrayList<ChangeInfo> mPendingChanges = u0.h();
    private ArrayList<ArrayList<RecyclerView.f0>> mAfterMoveList = u0.h();
    private ArrayList<ArrayList<RecyclerView.f0>> mAdditionsList = u0.h();
    private ArrayList<ArrayList<MoveInfo>> mMovesList = u0.h();
    private ArrayList<ArrayList<ChangeInfo>> mChangesList = u0.h();
    private ArrayList<RecyclerView.f0> mAddAnimations = u0.h();
    private ArrayList<RecyclerView.f0> mMoveAnimations = u0.h();
    private ArrayList<RecyclerView.f0> mRemoveAnimations = u0.h();
    private ArrayList<RecyclerView.f0> mChangeAnimations = u0.h();
    private final ArrayList<AnimationListener> animationListeners = u0.h();

    public interface AnimationListener {
        void animationsFinished();
    }

    private static class ChangeInfo {
        public int fromX;
        public int fromY;
        public RecyclerView.f0 newHolder;
        public RecyclerView.f0 oldHolder;
        public int toX;
        public int toY;

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.oldHolder + ", newHolder=" + this.newHolder + ", fromX=" + this.fromX + ", fromY=" + this.fromY + ", toX=" + this.toX + ", toY=" + this.toY + '}';
        }

        private ChangeInfo(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2) {
            this.oldHolder = f0Var;
            this.newHolder = f0Var2;
        }

        private ChangeInfo(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i, int i2, int i3, int i4) {
            this(f0Var, f0Var2);
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }
    }

    private static class MoveInfo {
        public int fromX;
        public int fromY;
        public RecyclerView.f0 holder;
        public int toX;
        public int toY;

        private MoveInfo(RecyclerView.f0 f0Var, int i, int i2, int i3, int i4) {
            this.holder = f0Var;
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }
    }

    private static class VpaListenerAdapter implements b1 {
        public void onAnimationCancel(View view) {
        }

        public void onAnimationEnd(View view) {
        }

        public void onAnimationStart(View view) {
        }

        private VpaListenerAdapter() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateAddImpl(final RecyclerView.f0 f0Var) {
        View view = f0Var.itemView;
        this.mAddAnimations.add(f0Var);
        final a1 a1VarE = q0.e(view);
        a1VarE.b(1.0f).e(((AnimateRecyclerViewHolder) f0Var).getIsAnimate() ? getAddDuration() : 0L).g(new VpaListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationCancel(View view2) {
                q0.o0(view2, 1.0f);
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationEnd(View view2) {
                a1VarE.g((b1) null);
                SnowballItemAnimator.this.dispatchAddFinished(f0Var);
                SnowballItemAnimator.this.mAddAnimations.remove(f0Var);
                SnowballItemAnimator.this.dispatchFinishedWhenDone();
                SnowballItemAnimator.this.animationsFinished();
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationStart(View view2) {
                SnowballItemAnimator.this.dispatchAddStarting(f0Var);
            }
        }).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateChangeImpl(final ChangeInfo changeInfo) {
        RecyclerView.f0 f0Var = changeInfo.oldHolder;
        View view = f0Var == null ? null : f0Var.itemView;
        RecyclerView.f0 f0Var2 = changeInfo.newHolder;
        final View view2 = f0Var2 != null ? f0Var2.itemView : null;
        if (view != null) {
            if (((AnimateRecyclerViewHolder) f0Var).getIsAnimate()) {
                this.mChangeAnimations.add(changeInfo.oldHolder);
                final a1 a1VarE = q0.e(view).e(getChangeDuration());
                a1VarE.l(changeInfo.toX - changeInfo.fromX);
                a1VarE.m(changeInfo.toY - changeInfo.fromY);
                a1VarE.b(0.0f).g(new VpaListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super();
                    }

                    @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
                    public void onAnimationEnd(View view3) {
                        a1VarE.g((b1) null);
                        SnowballItemAnimator.this.setChangeEndAttributesForView(view3);
                        SnowballItemAnimator.this.dispatchChangeFinished(changeInfo.oldHolder, true);
                        SnowballItemAnimator.this.mChangeAnimations.remove(changeInfo.oldHolder);
                        SnowballItemAnimator.this.dispatchAllFinished();
                    }

                    @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
                    public void onAnimationStart(View view3) {
                        SnowballItemAnimator.this.dispatchChangeStarting(changeInfo.oldHolder, true);
                    }
                }).k();
            } else {
                setChangeEndAttributesForView(view);
                dispatchChangeFinished(changeInfo.oldHolder, true);
            }
        }
        if (view2 != null) {
            if (!((AnimateRecyclerViewHolder) f0Var2).getIsAnimate()) {
                setChangeEndAttributesForView(view2);
                dispatchChangeFinished(changeInfo.newHolder, false);
            } else {
                this.mChangeAnimations.add(changeInfo.newHolder);
                final a1 a1VarE2 = q0.e(view2);
                a1VarE2.l(0.0f).m(0.0f).e(getChangeDuration()).b(1.0f).g(new VpaListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super();
                    }

                    @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
                    public void onAnimationEnd(View view3) {
                        a1VarE2.g((b1) null);
                        SnowballItemAnimator.this.setChangeEndAttributesForView(view2);
                        SnowballItemAnimator.this.dispatchChangeFinished(changeInfo.newHolder, false);
                        SnowballItemAnimator.this.mChangeAnimations.remove(changeInfo.newHolder);
                        SnowballItemAnimator.this.dispatchAllFinished();
                    }

                    @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
                    public void onAnimationStart(View view3) {
                        SnowballItemAnimator.this.dispatchChangeStarting(changeInfo.newHolder, false);
                    }
                }).k();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateMoveImpl(final RecyclerView.f0 f0Var, int i, int i2, int i3, int i4) {
        View view = f0Var.itemView;
        final int i5 = i3 - i;
        final int i6 = i4 - i2;
        if (i5 != 0) {
            q0.e(view).l(0.0f);
        }
        if (i6 != 0) {
            q0.e(view).m(0.0f);
        }
        this.mMoveAnimations.add(f0Var);
        final a1 a1VarE = q0.e(view);
        a1VarE.e(getMoveDuration()).g(new VpaListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationCancel(View view2) {
                if (i5 != 0) {
                    q0.D0(view2, 0.0f);
                }
                if (i6 != 0) {
                    q0.E0(view2, 0.0f);
                }
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationEnd(View view2) {
                a1VarE.g((b1) null);
                SnowballItemAnimator.this.dispatchMoveFinished(f0Var);
                SnowballItemAnimator.this.mMoveAnimations.remove(f0Var);
                SnowballItemAnimator.this.dispatchAllFinished();
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationStart(View view2) {
                SnowballItemAnimator.this.dispatchMoveStarting(f0Var);
            }
        }).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateRemoveImpl(final RecyclerView.f0 f0Var) {
        final a1 a1VarE = q0.e(f0Var.itemView);
        a1VarE.e(((AnimateRecyclerViewHolder) f0Var).getIsAnimate() ? getRemoveDuration() : 0L).b(0.0f).g(new VpaListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationEnd(View view) {
                a1VarE.g((b1) null);
                q0.o0(view, 1.0f);
                SnowballItemAnimator.this.dispatchRemoveFinished(f0Var);
                SnowballItemAnimator.this.mRemoveAnimations.remove(f0Var);
                SnowballItemAnimator.this.dispatchAllFinished();
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationStart(View view) {
                SnowballItemAnimator.this.dispatchRemoveStarting(f0Var);
            }
        }).k();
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

    private void endChangeAnimation(List<ChangeInfo> list, RecyclerView.f0 f0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ChangeInfo changeInfo = list.get(size);
            if (endChangeAnimationIfNecessary(changeInfo, f0Var) && changeInfo.oldHolder == null && changeInfo.newHolder == null) {
                list.remove(changeInfo);
            }
        }
    }

    private void endChangeAnimationIfNecessary(ChangeInfo changeInfo) {
        RecyclerView.f0 f0Var = changeInfo.oldHolder;
        if (f0Var != null) {
            endChangeAnimationIfNecessary(changeInfo, f0Var);
        }
        RecyclerView.f0 f0Var2 = changeInfo.newHolder;
        if (f0Var2 != null) {
            endChangeAnimationIfNecessary(changeInfo, f0Var2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChangeEndAttributesForView(View view) {
        q0.o0(view, 1.0f);
        q0.D0(view, 0.0f);
        q0.E0(view, 0.0f);
    }

    public void addAnimationListener(AnimationListener animationListener) {
        this.animationListeners.add(animationListener);
    }

    public boolean animateAdd(RecyclerView.f0 f0Var) {
        endAnimation(f0Var);
        q0.o0(f0Var.itemView, 0.0f);
        this.mPendingAdditions.add(f0Var);
        return true;
    }

    public boolean animateChange(RecyclerView.f0 f0Var, RecyclerView.f0 f0Var2, int i, int i2, int i3, int i4) {
        float fH = q0.H(f0Var.itemView);
        float fI = q0.I(f0Var.itemView);
        float fO = q0.o(f0Var.itemView);
        endAnimation(f0Var);
        int i5 = (int) ((i3 - i) - fH);
        int i6 = (int) ((i4 - i2) - fI);
        q0.D0(f0Var.itemView, fH);
        q0.E0(f0Var.itemView, fI);
        q0.o0(f0Var.itemView, fO);
        if (f0Var2 != null && f0Var2.itemView != null) {
            endAnimation(f0Var2);
            q0.D0(f0Var2.itemView, -i5);
            q0.E0(f0Var2.itemView, -i6);
            q0.o0(f0Var2.itemView, 0.0f);
        }
        this.mPendingChanges.add(new ChangeInfo(f0Var, f0Var2, i, i2, i3, i4));
        return true;
    }

    public boolean animateMove(RecyclerView.f0 f0Var, int i, int i2, int i3, int i4) {
        View view = f0Var.itemView;
        int iH = (int) (i + q0.H(view));
        int I = (int) (i2 + q0.I(f0Var.itemView));
        endAnimation(f0Var);
        int i5 = i3 - iH;
        int i6 = i4 - I;
        if (i5 == 0 && i6 == 0) {
            dispatchMoveFinished(f0Var);
            return false;
        }
        if (i5 != 0) {
            q0.D0(view, -i5);
        }
        if (i6 != 0) {
            q0.E0(view, -i6);
        }
        this.mPendingMoves.add(new MoveInfo(f0Var, iH, I, i3, i4));
        return true;
    }

    public boolean animateRemove(RecyclerView.f0 f0Var) {
        endAnimation(f0Var);
        if (((AnimateRecyclerViewHolder) f0Var).getIsAnimate()) {
            this.mBeforeMovePendingRemovals.add(f0Var);
            return true;
        }
        this.mAfterMovePendingRemovals.add(f0Var);
        return true;
    }

    public void animationsFinished() {
        isRunning(new RecyclerView.n.a() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.11
            public void onAnimationsFinished() {
                Iterator it = SnowballItemAnimator.this.animationListeners.iterator();
                while (it.hasNext()) {
                    ((AnimationListener) it.next()).animationsFinished();
                }
                SnowballItemAnimator.this.animationListeners.clear();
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
                q0.E0(view, 0.0f);
                q0.D0(view, 0.0f);
                dispatchMoveFinished(f0Var);
                this.mPendingMoves.remove(size);
            }
        }
        endChangeAnimation(this.mPendingChanges, f0Var);
        if (this.mBeforeMovePendingRemovals.remove(f0Var)) {
            q0.o0(view, 1.0f);
            dispatchRemoveFinished(f0Var);
        }
        if (this.mAfterMovePendingRemovals.remove(f0Var)) {
            q0.o0(view, 1.0f);
            dispatchRemoveFinished(f0Var);
        }
        if (this.mPendingAdditions.remove(f0Var)) {
            q0.o0(view, 1.0f);
            dispatchAddFinished(f0Var);
        }
        for (int size2 = this.mChangesList.size() - 1; size2 >= 0; size2--) {
            ArrayList<ChangeInfo> arrayList = this.mChangesList.get(size2);
            endChangeAnimation(arrayList, f0Var);
            if (arrayList.isEmpty()) {
                this.mChangesList.remove(size2);
            }
        }
        for (int size3 = this.mMovesList.size() - 1; size3 >= 0; size3--) {
            ArrayList<MoveInfo> arrayList2 = this.mMovesList.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (arrayList2.get(size4).holder == f0Var) {
                    q0.E0(view, 0.0f);
                    q0.D0(view, 0.0f);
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
                q0.o0(view, 1.0f);
                dispatchRemoveFinished(f0Var);
                if (arrayList3.isEmpty()) {
                    this.mAfterMoveList.remove(size5);
                }
            }
        }
        for (int size6 = this.mAdditionsList.size() - 1; size6 >= 0; size6--) {
            ArrayList<RecyclerView.f0> arrayList4 = this.mAdditionsList.get(size6);
            if (arrayList4.remove(f0Var)) {
                q0.o0(view, 1.0f);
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
            MoveInfo moveInfo = this.mPendingMoves.get(size);
            View view = moveInfo.holder.itemView;
            q0.E0(view, 0.0f);
            q0.D0(view, 0.0f);
            dispatchMoveFinished(moveInfo.holder);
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
            q0.o0(f0Var.itemView, 1.0f);
            dispatchAddFinished(f0Var);
            this.mPendingAdditions.remove(size4);
        }
        for (int size5 = this.mPendingChanges.size() - 1; size5 >= 0; size5--) {
            endChangeAnimationIfNecessary(this.mPendingChanges.get(size5));
        }
        this.mPendingChanges.clear();
        if (isRunning()) {
            for (int size6 = this.mMovesList.size() - 1; size6 >= 0; size6--) {
                ArrayList<MoveInfo> arrayList = this.mMovesList.get(size6);
                for (int size7 = arrayList.size() - 1; size7 >= 0; size7--) {
                    MoveInfo moveInfo2 = arrayList.get(size7);
                    View view2 = moveInfo2.holder.itemView;
                    q0.E0(view2, 0.0f);
                    q0.D0(view2, 0.0f);
                    dispatchMoveFinished(moveInfo2.holder);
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
                    q0.o0(f0Var2.itemView, 1.0f);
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
                    q0.o0(f0Var3.itemView, 1.0f);
                    dispatchAddFinished(f0Var3);
                    arrayList3.remove(size11);
                    if (arrayList3.isEmpty()) {
                        this.mAdditionsList.remove(arrayList3);
                    }
                }
            }
            for (int size12 = this.mChangesList.size() - 1; size12 >= 0; size12--) {
                ArrayList<ChangeInfo> arrayList4 = this.mChangesList.get(size12);
                for (int size13 = arrayList4.size() - 1; size13 >= 0; size13--) {
                    endChangeAnimationIfNecessary(arrayList4.get(size13));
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
            final ArrayList<MoveInfo> arrayListH = u0.h();
            arrayListH.addAll(this.mPendingMoves);
            this.mMovesList.add(arrayListH);
            this.mPendingMoves.clear();
            zC = x.m(arrayListH).c(findDownMovementPredicate);
            Runnable runnable = new Runnable() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.2
                @Override // java.lang.Runnable
                public void run() {
                    for (MoveInfo moveInfo : arrayListH) {
                        SnowballItemAnimator.this.animateMoveImpl(moveInfo.holder, moveInfo.fromX, moveInfo.fromY, moveInfo.toX, moveInfo.toY);
                    }
                    arrayListH.clear();
                    SnowballItemAnimator.this.mMovesList.remove(arrayListH);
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
            Runnable runnable2 = new Runnable() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.3
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it2 = arrayListH2.iterator();
                    while (it2.hasNext()) {
                        SnowballItemAnimator.this.animateRemoveImpl((RecyclerView.f0) it2.next());
                    }
                    arrayListH2.clear();
                    SnowballItemAnimator.this.mAfterMoveList.remove(arrayListH2);
                }
            };
            if ((zIsEmpty3 && zIsEmpty) || zC) {
                runnable2.run();
            } else {
                q0.e0(arrayListH2.get(0).itemView, runnable2, ((!zIsEmpty ? getRemoveDuration() : 0L) + (!zIsEmpty3 ? getMoveDuration() : 0L)) - this.mRemoveMoveDifferenceDuration);
            }
        }
        if (!zIsEmpty4) {
            final ArrayList<ChangeInfo> arrayListH3 = u0.h();
            arrayListH3.addAll(this.mPendingChanges);
            this.mChangesList.add(arrayListH3);
            this.mPendingChanges.clear();
            Runnable runnable3 = new Runnable() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.4
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it2 = arrayListH3.iterator();
                    while (it2.hasNext()) {
                        SnowballItemAnimator.this.animateChangeImpl((ChangeInfo) it2.next());
                    }
                    arrayListH3.clear();
                    SnowballItemAnimator.this.mChangesList.remove(arrayListH3);
                    SnowballItemAnimator.this.dispatchAllFinished();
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
        Runnable runnable4 = new Runnable() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.5
            @Override // java.lang.Runnable
            public void run() {
                Iterator it2 = arrayListH4.iterator();
                while (it2.hasNext()) {
                    SnowballItemAnimator.this.animateAddImpl((RecyclerView.f0) it2.next());
                }
                arrayListH4.clear();
                SnowballItemAnimator.this.mAdditionsList.remove(arrayListH4);
            }
        };
        if (zIsEmpty && zIsEmpty3 && zIsEmpty4) {
            runnable4.run();
        } else {
            q0.e0(arrayListH4.get(0).itemView, runnable4, (!zIsEmpty ? getRemoveDuration() : 0L) + Math.max(!zIsEmpty3 ? getMoveDuration() : 0L, zIsEmpty4 ? 0L : getChangeDuration()));
        }
    }

    public void setRemoveMoveDifferenceDuration(long j) {
        this.mRemoveMoveDifferenceDuration = j;
    }

    private boolean endChangeAnimationIfNecessary(ChangeInfo changeInfo, RecyclerView.f0 f0Var) {
        boolean z = false;
        if (changeInfo.newHolder == f0Var) {
            changeInfo.newHolder = null;
        } else {
            if (changeInfo.oldHolder != f0Var) {
                return false;
            }
            changeInfo.oldHolder = null;
            z = true;
        }
        q0.o0(f0Var.itemView, 1.0f);
        q0.D0(f0Var.itemView, 0.0f);
        q0.E0(f0Var.itemView, 0.0f);
        dispatchChangeFinished(f0Var, z);
        return true;
    }
}
