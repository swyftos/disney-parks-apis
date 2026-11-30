package com.disney.wdpro.virtualqueue.ui.common;

import android.view.View;
import androidx.core.view.b1;
import androidx.core.view.c1;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.y;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public class SnowballItemAnimator extends y {
    private static final boolean DEBUG = false;
    private static com.google.common.base.t<MoveInfo> findDownMovementPredicate = new com.google.common.base.t<MoveInfo>() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.1
        public boolean apply(MoveInfo moveInfo) {
            return moveInfo.fromY < moveInfo.toY;
        }
    };
    private long mRemoveMoveDifferenceDuration;
    private ArrayList<RecyclerView.g0> mBeforeMovePendingRemovals = q1.i();
    private ArrayList<RecyclerView.g0> mAfterMovePendingRemovals = q1.i();
    private ArrayList<RecyclerView.g0> mPendingAdditions = q1.i();
    private ArrayList<MoveInfo> mPendingMoves = q1.i();
    private ArrayList<ChangeInfo> mPendingChanges = q1.i();
    private ArrayList<ArrayList<RecyclerView.g0>> mAfterMoveList = q1.i();
    private ArrayList<ArrayList<RecyclerView.g0>> mAdditionsList = q1.i();
    private ArrayList<ArrayList<MoveInfo>> mMovesList = q1.i();
    private ArrayList<ArrayList<ChangeInfo>> mChangesList = q1.i();
    private ArrayList<RecyclerView.g0> mAddAnimations = q1.i();
    private ArrayList<RecyclerView.g0> mMoveAnimations = q1.i();
    private ArrayList<RecyclerView.g0> mRemoveAnimations = q1.i();
    private ArrayList<RecyclerView.g0> mChangeAnimations = q1.i();
    private final ArrayList<AnimationListener> animationListeners = q1.i();

    public interface AnimationListener {
        void animationsFinished();
    }

    private static class ChangeInfo {
        public int fromX;
        public int fromY;
        public RecyclerView.g0 newHolder;
        public RecyclerView.g0 oldHolder;
        public int toX;
        public int toY;

        public String toString() {
            return "ChangeInfo{oldHolder=" + this.oldHolder + ", newHolder=" + this.newHolder + ", fromX=" + this.fromX + ", fromY=" + this.fromY + ", toX=" + this.toX + ", toY=" + this.toY + '}';
        }

        private ChangeInfo(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2) {
            this.oldHolder = g0Var;
            this.newHolder = g0Var2;
        }

        private ChangeInfo(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i, int i2, int i3, int i4) {
            this(g0Var, g0Var2);
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }
    }

    private static class MoveInfo {
        public int fromX;
        public int fromY;
        public RecyclerView.g0 holder;
        public int toX;
        public int toY;

        private MoveInfo(RecyclerView.g0 g0Var, int i, int i2, int i3, int i4) {
            this.holder = g0Var;
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }
    }

    private static class VpaListenerAdapter implements c1 {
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
    public void animateAddImpl(final RecyclerView.g0 g0Var) {
        View view = g0Var.itemView;
        this.mAddAnimations.add(g0Var);
        final b1 b1VarE = r0.e(view);
        b1VarE.b(1.0f).e(((AnimateRecyclerViewHolder) g0Var).getIsAnimate() ? getAddDuration() : 0L).g(new VpaListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationCancel(View view2) {
                r0.q0(view2, 1.0f);
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationEnd(View view2) {
                b1VarE.g((c1) null);
                SnowballItemAnimator.this.dispatchAddFinished(g0Var);
                SnowballItemAnimator.this.mAddAnimations.remove(g0Var);
                SnowballItemAnimator.this.dispatchFinishedWhenDone();
                SnowballItemAnimator.this.animationsFinished();
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationStart(View view2) {
                SnowballItemAnimator.this.dispatchAddStarting(g0Var);
            }
        }).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateChangeImpl(final ChangeInfo changeInfo) {
        RecyclerView.g0 g0Var = changeInfo.oldHolder;
        View view = g0Var == null ? null : g0Var.itemView;
        RecyclerView.g0 g0Var2 = changeInfo.newHolder;
        final View view2 = g0Var2 != null ? g0Var2.itemView : null;
        if (view != null) {
            if (((AnimateRecyclerViewHolder) g0Var).getIsAnimate()) {
                this.mChangeAnimations.add(changeInfo.oldHolder);
                final b1 b1VarE = r0.e(view).e(getChangeDuration());
                b1VarE.l(changeInfo.toX - changeInfo.fromX);
                b1VarE.m(changeInfo.toY - changeInfo.fromY);
                b1VarE.b(BitmapDescriptorFactory.HUE_RED).g(new VpaListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.9
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super();
                    }

                    @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
                    public void onAnimationEnd(View view3) {
                        b1VarE.g((c1) null);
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
            if (!((AnimateRecyclerViewHolder) g0Var2).getIsAnimate()) {
                setChangeEndAttributesForView(view2);
                dispatchChangeFinished(changeInfo.newHolder, false);
            } else {
                this.mChangeAnimations.add(changeInfo.newHolder);
                final b1 b1VarE2 = r0.e(view2);
                b1VarE2.l(BitmapDescriptorFactory.HUE_RED).m(BitmapDescriptorFactory.HUE_RED).e(getChangeDuration()).b(1.0f).g(new VpaListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.10
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super();
                    }

                    @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
                    public void onAnimationEnd(View view3) {
                        b1VarE2.g((c1) null);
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
    public void animateMoveImpl(final RecyclerView.g0 g0Var, int i, int i2, int i3, int i4) {
        View view = g0Var.itemView;
        final int i5 = i3 - i;
        final int i6 = i4 - i2;
        if (i5 != 0) {
            r0.e(view).l(BitmapDescriptorFactory.HUE_RED);
        }
        if (i6 != 0) {
            r0.e(view).m(BitmapDescriptorFactory.HUE_RED);
        }
        this.mMoveAnimations.add(g0Var);
        final b1 b1VarE = r0.e(view);
        b1VarE.e(getMoveDuration()).g(new VpaListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationCancel(View view2) {
                if (i5 != 0) {
                    r0.G0(view2, BitmapDescriptorFactory.HUE_RED);
                }
                if (i6 != 0) {
                    r0.H0(view2, BitmapDescriptorFactory.HUE_RED);
                }
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationEnd(View view2) {
                b1VarE.g((c1) null);
                SnowballItemAnimator.this.dispatchMoveFinished(g0Var);
                SnowballItemAnimator.this.mMoveAnimations.remove(g0Var);
                SnowballItemAnimator.this.dispatchAllFinished();
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationStart(View view2) {
                SnowballItemAnimator.this.dispatchMoveStarting(g0Var);
            }
        }).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateRemoveImpl(final RecyclerView.g0 g0Var) {
        final b1 b1VarE = r0.e(g0Var.itemView);
        b1VarE.e(((AnimateRecyclerViewHolder) g0Var).getIsAnimate() ? getRemoveDuration() : 0L).b(BitmapDescriptorFactory.HUE_RED).g(new VpaListenerAdapter() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationEnd(View view) {
                b1VarE.g((c1) null);
                r0.q0(view, 1.0f);
                SnowballItemAnimator.this.dispatchRemoveFinished(g0Var);
                SnowballItemAnimator.this.mRemoveAnimations.remove(g0Var);
                SnowballItemAnimator.this.dispatchAllFinished();
            }

            @Override // com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.VpaListenerAdapter
            public void onAnimationStart(View view) {
                SnowballItemAnimator.this.dispatchRemoveStarting(g0Var);
            }
        }).k();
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

    private void endChangeAnimation(List<ChangeInfo> list, RecyclerView.g0 g0Var) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ChangeInfo changeInfo = list.get(size);
            if (endChangeAnimationIfNecessary(changeInfo, g0Var) && changeInfo.oldHolder == null && changeInfo.newHolder == null) {
                list.remove(changeInfo);
            }
        }
    }

    private void endChangeAnimationIfNecessary(ChangeInfo changeInfo) {
        RecyclerView.g0 g0Var = changeInfo.oldHolder;
        if (g0Var != null) {
            endChangeAnimationIfNecessary(changeInfo, g0Var);
        }
        RecyclerView.g0 g0Var2 = changeInfo.newHolder;
        if (g0Var2 != null) {
            endChangeAnimationIfNecessary(changeInfo, g0Var2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setChangeEndAttributesForView(View view) {
        r0.q0(view, 1.0f);
        r0.G0(view, BitmapDescriptorFactory.HUE_RED);
        r0.H0(view, BitmapDescriptorFactory.HUE_RED);
    }

    public void addAnimationListener(AnimationListener animationListener) {
        this.animationListeners.add(animationListener);
    }

    public boolean animateAdd(RecyclerView.g0 g0Var) {
        endAnimation(g0Var);
        r0.q0(g0Var.itemView, BitmapDescriptorFactory.HUE_RED);
        this.mPendingAdditions.add(g0Var);
        return true;
    }

    public boolean animateChange(RecyclerView.g0 g0Var, RecyclerView.g0 g0Var2, int i, int i2, int i3, int i4) {
        float fJ = r0.J(g0Var.itemView);
        float fK = r0.K(g0Var.itemView);
        float fP = r0.p(g0Var.itemView);
        endAnimation(g0Var);
        int i5 = (int) ((i3 - i) - fJ);
        int i6 = (int) ((i4 - i2) - fK);
        r0.G0(g0Var.itemView, fJ);
        r0.H0(g0Var.itemView, fK);
        r0.q0(g0Var.itemView, fP);
        if (g0Var2 != null && g0Var2.itemView != null) {
            endAnimation(g0Var2);
            r0.G0(g0Var2.itemView, -i5);
            r0.H0(g0Var2.itemView, -i6);
            r0.q0(g0Var2.itemView, BitmapDescriptorFactory.HUE_RED);
        }
        this.mPendingChanges.add(new ChangeInfo(g0Var, g0Var2, i, i2, i3, i4));
        return true;
    }

    public boolean animateMove(RecyclerView.g0 g0Var, int i, int i2, int i3, int i4) {
        View view = g0Var.itemView;
        int iJ = (int) (i + r0.J(view));
        int iK = (int) (i2 + r0.K(g0Var.itemView));
        endAnimation(g0Var);
        int i5 = i3 - iJ;
        int i6 = i4 - iK;
        if (i5 == 0 && i6 == 0) {
            dispatchMoveFinished(g0Var);
            return false;
        }
        if (i5 != 0) {
            r0.G0(view, -i5);
        }
        if (i6 != 0) {
            r0.H0(view, -i6);
        }
        this.mPendingMoves.add(new MoveInfo(g0Var, iJ, iK, i3, i4));
        return true;
    }

    public boolean animateRemove(RecyclerView.g0 g0Var) {
        endAnimation(g0Var);
        if (((AnimateRecyclerViewHolder) g0Var).getIsAnimate()) {
            this.mBeforeMovePendingRemovals.add(g0Var);
            return true;
        }
        this.mAfterMovePendingRemovals.add(g0Var);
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
                r0.H0(view, BitmapDescriptorFactory.HUE_RED);
                r0.G0(view, BitmapDescriptorFactory.HUE_RED);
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
            ArrayList<ChangeInfo> arrayList = this.mChangesList.get(size2);
            endChangeAnimation(arrayList, g0Var);
            if (arrayList.isEmpty()) {
                this.mChangesList.remove(size2);
            }
        }
        for (int size3 = this.mMovesList.size() - 1; size3 >= 0; size3--) {
            ArrayList<MoveInfo> arrayList2 = this.mMovesList.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (arrayList2.get(size4).holder == g0Var) {
                    r0.H0(view, BitmapDescriptorFactory.HUE_RED);
                    r0.G0(view, BitmapDescriptorFactory.HUE_RED);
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
            MoveInfo moveInfo = this.mPendingMoves.get(size);
            View view = moveInfo.holder.itemView;
            r0.H0(view, BitmapDescriptorFactory.HUE_RED);
            r0.G0(view, BitmapDescriptorFactory.HUE_RED);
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
            RecyclerView.g0 g0Var = this.mPendingAdditions.get(size4);
            r0.q0(g0Var.itemView, 1.0f);
            dispatchAddFinished(g0Var);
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
                    r0.H0(view2, BitmapDescriptorFactory.HUE_RED);
                    r0.G0(view2, BitmapDescriptorFactory.HUE_RED);
                    dispatchMoveFinished(moveInfo2.holder);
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
            final ArrayList<MoveInfo> arrayListI = q1.i();
            arrayListI.addAll(this.mPendingMoves);
            this.mMovesList.add(arrayListI);
            this.mPendingMoves.clear();
            zD = g0.q(arrayListI).d(findDownMovementPredicate);
            Runnable runnable = new Runnable() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.2
                @Override // java.lang.Runnable
                public void run() {
                    for (MoveInfo moveInfo : arrayListI) {
                        SnowballItemAnimator.this.animateMoveImpl(moveInfo.holder, moveInfo.fromX, moveInfo.fromY, moveInfo.toX, moveInfo.toY);
                    }
                    arrayListI.clear();
                    SnowballItemAnimator.this.mMovesList.remove(arrayListI);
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
            Runnable runnable2 = new Runnable() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.3
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it2 = arrayListI2.iterator();
                    while (it2.hasNext()) {
                        SnowballItemAnimator.this.animateRemoveImpl((RecyclerView.g0) it2.next());
                    }
                    arrayListI2.clear();
                    SnowballItemAnimator.this.mAfterMoveList.remove(arrayListI2);
                }
            };
            if ((zIsEmpty3 && zIsEmpty) || zD) {
                runnable2.run();
            } else {
                r0.g0(arrayListI2.get(0).itemView, runnable2, ((!zIsEmpty ? getRemoveDuration() : 0L) + (!zIsEmpty3 ? getMoveDuration() : 0L)) - this.mRemoveMoveDifferenceDuration);
            }
        }
        if (!zIsEmpty4) {
            final ArrayList<ChangeInfo> arrayListI3 = q1.i();
            arrayListI3.addAll(this.mPendingChanges);
            this.mChangesList.add(arrayListI3);
            this.mPendingChanges.clear();
            Runnable runnable3 = new Runnable() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.4
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it2 = arrayListI3.iterator();
                    while (it2.hasNext()) {
                        SnowballItemAnimator.this.animateChangeImpl((ChangeInfo) it2.next());
                    }
                    arrayListI3.clear();
                    SnowballItemAnimator.this.mChangesList.remove(arrayListI3);
                    SnowballItemAnimator.this.dispatchAllFinished();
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
        Runnable runnable4 = new Runnable() { // from class: com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator.5
            @Override // java.lang.Runnable
            public void run() {
                Iterator it2 = arrayListI4.iterator();
                while (it2.hasNext()) {
                    SnowballItemAnimator.this.animateAddImpl((RecyclerView.g0) it2.next());
                }
                arrayListI4.clear();
                SnowballItemAnimator.this.mAdditionsList.remove(arrayListI4);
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

    private boolean endChangeAnimationIfNecessary(ChangeInfo changeInfo, RecyclerView.g0 g0Var) {
        boolean z = false;
        if (changeInfo.newHolder == g0Var) {
            changeInfo.newHolder = null;
        } else {
            if (changeInfo.oldHolder != g0Var) {
                return false;
            }
            changeInfo.oldHolder = null;
            z = true;
        }
        r0.q0(g0Var.itemView, 1.0f);
        r0.G0(g0Var.itemView, BitmapDescriptorFactory.HUE_RED);
        r0.H0(g0Var.itemView, BitmapDescriptorFactory.HUE_RED);
        dispatchChangeFinished(g0Var, z);
        return true;
    }
}
