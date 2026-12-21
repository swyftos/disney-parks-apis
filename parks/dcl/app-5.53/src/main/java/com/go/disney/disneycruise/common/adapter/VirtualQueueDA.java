package com.go.disney.disneycruise.common.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonViewState;
import com.go.disney.disneycruise.common.model.VirtualQueueActive;
import com.go.disney.disneycruise.common.model.VirtualQueueCardViewState;
import com.go.disney.disneycruise.common.model.VirtualQueueClosed;
import com.go.disney.disneycruise.common.model.VirtualQueueInQueue;
import com.go.disney.disneycruise.common.model.VirtualQueueInQueueYourTurn;
import com.go.disney.disneycruise.common.model.VirtualQueueJoinQueueLoading;
import com.go.disney.disneycruise.common.model.VirtualQueueLeaveQueueLoading;
import com.go.disney.disneycruise.common.model.VirtualQueueUpcoming;
import com.go.disney.disneycruise.common.view.VirtualQueueCardView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VirtualQueueDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0018\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00030\u0001:\u0002)*B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\"\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\f\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\u0016J\u0016\u0010\u000f\u001a\u00020\f2\f\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\u0002J\u001c\u0010\u0010\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001c\u0010\u0013\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u001c\u0010\u0016\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u001c\u0010\u0019\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0014\u001a\u00020\u001aH\u0002J\u001c\u0010\u001b\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001c\u0010\u001e\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u001f\u001a\u00020 H\u0002J\u001c\u0010!\u001a\u00020\f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u001f\u001a\u00020\"H\u0002J\u000e\u0010#\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007J\u0017\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'H\u0002¢\u0006\u0002\u0010(R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/VirtualQueueDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/VirtualQueueDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/VirtualQueueRM;", "<init>", "()V", "actionListener", "Lcom/go/disney/disneycruise/common/adapter/VirtualQueueDA$ActionListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "virtualQueue", "assignActionListener", "assignVirtualQueueInQueueYourTurnActionListener", "virtualQueueInQueueYourTurn", "Lcom/go/disney/disneycruise/common/model/VirtualQueueInQueueYourTurn;", "assignVirtualQueueInQueueActionListener", "virtualQueueOpenQueue", "Lcom/go/disney/disneycruise/common/model/VirtualQueueInQueue;", "assignVirtualQueueLeaveQueueLoadingActionListener", "virtualQueueInQueueLoading", "Lcom/go/disney/disneycruise/common/model/VirtualQueueLeaveQueueLoading;", "assignVirtualQueueActiveActionListener", "Lcom/go/disney/disneycruise/common/model/VirtualQueueActive;", "assignVirtualQueueJoinQueueLoadingActionListener", "virtualQueueOpenQueueLoading", "Lcom/go/disney/disneycruise/common/model/VirtualQueueJoinQueueLoading;", "assignVirtualQueueUpcomingActionListener", "virtualQueuePreQueue", "Lcom/go/disney/disneycruise/common/model/VirtualQueueUpcoming;", "assignVirtualQueueClosedActionListener", "Lcom/go/disney/disneycruise/common/model/VirtualQueueClosed;", "setActionListener", "playIntroAnimation", "", "itemView", "Landroid/view/View;", "(Landroid/view/View;)Ljava/lang/Boolean;", "ViewHolder", "ActionListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualQueueDA implements DelegateAdapter<ViewHolder, VirtualQueueRM<?>> {
    private ActionListener actionListener;

    /* JADX INFO: compiled from: VirtualQueueDA.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H&J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/VirtualQueueDA$ActionListener;", "", "onClickLearnMore", "", "virtualQueue", "Lcom/go/disney/disneycruise/common/adapter/VirtualQueueRM;", "onClickJoinQueue", "onClickLeaveQueue", "onClickViewTicket", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface ActionListener {
        void onClickJoinQueue(VirtualQueueRM<?> virtualQueue);

        void onClickLearnMore(VirtualQueueRM<?> virtualQueue);

        void onClickLeaveQueue(VirtualQueueRM<?> virtualQueue);

        void onClickViewTicket(VirtualQueueRM<?> virtualQueue);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.virtual_queue_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(final ViewHolder holder, final VirtualQueueRM<?> virtualQueue) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        assignActionListener(virtualQueue);
        holder.bind(virtualQueue);
        ((RecyclerView.ViewHolder) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VirtualQueueDA.onBindViewHolder$lambda$0(virtualQueue, this, holder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(VirtualQueueRM virtualQueueRM, VirtualQueueDA virtualQueueDA, ViewHolder viewHolder, View view) {
        if ((virtualQueueRM != null ? virtualQueueRM.getVirtualQueueCardViewState() : null) instanceof VirtualQueueClosed) {
            return;
        }
        VirtualQueueCardViewState virtualQueueCardViewState = virtualQueueRM != null ? virtualQueueRM.getVirtualQueueCardViewState() : null;
        if (virtualQueueCardViewState instanceof VirtualQueueInQueueYourTurn) {
            ActionListener actionListener = virtualQueueDA.actionListener;
            if (actionListener != null) {
                actionListener.onClickViewTicket(virtualQueueRM);
                return;
            }
            return;
        }
        if (virtualQueueCardViewState instanceof VirtualQueueInQueue) {
            View view2 = ((RecyclerView.ViewHolder) viewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            virtualQueueDA.playIntroAnimation(view2);
        } else {
            ActionListener actionListener2 = virtualQueueDA.actionListener;
            if (actionListener2 != null) {
                actionListener2.onClickLearnMore(virtualQueueRM);
            }
        }
    }

    private final void assignActionListener(VirtualQueueRM<?> virtualQueue) {
        if (virtualQueue != null) {
            VirtualQueueCardViewState virtualQueueCardViewState = virtualQueue.getVirtualQueueCardViewState();
            if (virtualQueueCardViewState instanceof VirtualQueueUpcoming) {
                VirtualQueueCardViewState virtualQueueCardViewState2 = virtualQueue.getVirtualQueueCardViewState();
                Intrinsics.checkNotNull(virtualQueueCardViewState2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.VirtualQueueUpcoming");
                assignVirtualQueueUpcomingActionListener(virtualQueue, (VirtualQueueUpcoming) virtualQueueCardViewState2);
                return;
            }
            if (virtualQueueCardViewState instanceof VirtualQueueActive) {
                VirtualQueueCardViewState virtualQueueCardViewState3 = virtualQueue.getVirtualQueueCardViewState();
                Intrinsics.checkNotNull(virtualQueueCardViewState3, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.VirtualQueueActive");
                assignVirtualQueueActiveActionListener(virtualQueue, (VirtualQueueActive) virtualQueueCardViewState3);
                return;
            }
            if (virtualQueueCardViewState instanceof VirtualQueueJoinQueueLoading) {
                VirtualQueueCardViewState virtualQueueCardViewState4 = virtualQueue.getVirtualQueueCardViewState();
                Intrinsics.checkNotNull(virtualQueueCardViewState4, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.VirtualQueueJoinQueueLoading");
                assignVirtualQueueJoinQueueLoadingActionListener(virtualQueue, (VirtualQueueJoinQueueLoading) virtualQueueCardViewState4);
                return;
            }
            if (virtualQueueCardViewState instanceof VirtualQueueInQueue) {
                VirtualQueueCardViewState virtualQueueCardViewState5 = virtualQueue.getVirtualQueueCardViewState();
                Intrinsics.checkNotNull(virtualQueueCardViewState5, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.VirtualQueueInQueue");
                assignVirtualQueueInQueueActionListener(virtualQueue, (VirtualQueueInQueue) virtualQueueCardViewState5);
                return;
            }
            if (virtualQueueCardViewState instanceof VirtualQueueLeaveQueueLoading) {
                VirtualQueueCardViewState virtualQueueCardViewState6 = virtualQueue.getVirtualQueueCardViewState();
                Intrinsics.checkNotNull(virtualQueueCardViewState6, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.VirtualQueueLeaveQueueLoading");
                assignVirtualQueueLeaveQueueLoadingActionListener(virtualQueue, (VirtualQueueLeaveQueueLoading) virtualQueueCardViewState6);
            } else if (virtualQueueCardViewState instanceof VirtualQueueInQueueYourTurn) {
                VirtualQueueCardViewState virtualQueueCardViewState7 = virtualQueue.getVirtualQueueCardViewState();
                Intrinsics.checkNotNull(virtualQueueCardViewState7, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.VirtualQueueInQueueYourTurn");
                assignVirtualQueueInQueueYourTurnActionListener(virtualQueue, (VirtualQueueInQueueYourTurn) virtualQueueCardViewState7);
            } else if (virtualQueueCardViewState instanceof VirtualQueueClosed) {
                VirtualQueueCardViewState virtualQueueCardViewState8 = virtualQueue.getVirtualQueueCardViewState();
                Intrinsics.checkNotNull(virtualQueueCardViewState8, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.VirtualQueueClosed");
                assignVirtualQueueClosedActionListener(virtualQueue, (VirtualQueueClosed) virtualQueueCardViewState8);
            }
        }
    }

    private final void assignVirtualQueueInQueueYourTurnActionListener(final VirtualQueueRM<?> virtualQueue, VirtualQueueInQueueYourTurn virtualQueueInQueueYourTurn) {
        RoundedButtonViewState roundedButtonViewState = (RoundedButtonViewState) CollectionsKt.firstOrNull(virtualQueueInQueueYourTurn.getCardButtons());
        if (roundedButtonViewState instanceof RoundedButtonModel) {
            ((RoundedButtonModel) roundedButtonViewState).setOnClickListener(new Function1() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$$ExternalSyntheticLambda11
                public final Object invoke(Object obj) {
                    return VirtualQueueDA.assignVirtualQueueInQueueYourTurnActionListener$lambda$2(this.f$0, virtualQueue, (RoundedButtonViewState) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assignVirtualQueueInQueueYourTurnActionListener$lambda$2(VirtualQueueDA virtualQueueDA, VirtualQueueRM virtualQueueRM, RoundedButtonViewState roundedButtonViewState) {
        Intrinsics.checkNotNullParameter(roundedButtonViewState, "it");
        ActionListener actionListener = virtualQueueDA.actionListener;
        if (actionListener != null) {
            actionListener.onClickViewTicket(virtualQueueRM);
        }
        return Unit.INSTANCE;
    }

    private final void assignVirtualQueueInQueueActionListener(final VirtualQueueRM<?> virtualQueue, VirtualQueueInQueue virtualQueueOpenQueue) {
        RoundedButtonViewState roundedButtonViewState = (RoundedButtonViewState) CollectionsKt.firstOrNull(virtualQueueOpenQueue.getCardButtons());
        if (roundedButtonViewState instanceof RoundedButtonModel) {
            ((RoundedButtonModel) roundedButtonViewState).setOnClickListener(new Function1() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return VirtualQueueDA.assignVirtualQueueInQueueActionListener$lambda$3(this.f$0, virtualQueue, (RoundedButtonViewState) obj);
                }
            });
        }
        RoundedButtonViewState roundedButtonViewState2 = (RoundedButtonViewState) CollectionsKt.lastOrNull(virtualQueueOpenQueue.getCardButtons());
        if (roundedButtonViewState2 instanceof RoundedButtonModel) {
            ((RoundedButtonModel) roundedButtonViewState2).setOnClickListener(new Function1() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$$ExternalSyntheticLambda3
                public final Object invoke(Object obj) {
                    return VirtualQueueDA.assignVirtualQueueInQueueActionListener$lambda$4(this.f$0, virtualQueue, (RoundedButtonViewState) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assignVirtualQueueInQueueActionListener$lambda$3(VirtualQueueDA virtualQueueDA, VirtualQueueRM virtualQueueRM, RoundedButtonViewState roundedButtonViewState) {
        Intrinsics.checkNotNullParameter(roundedButtonViewState, "it");
        ActionListener actionListener = virtualQueueDA.actionListener;
        if (actionListener != null) {
            actionListener.onClickLearnMore(virtualQueueRM);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assignVirtualQueueInQueueActionListener$lambda$4(VirtualQueueDA virtualQueueDA, VirtualQueueRM virtualQueueRM, RoundedButtonViewState roundedButtonViewState) {
        Intrinsics.checkNotNullParameter(roundedButtonViewState, "it");
        ActionListener actionListener = virtualQueueDA.actionListener;
        if (actionListener != null) {
            actionListener.onClickLeaveQueue(virtualQueueRM);
        }
        return Unit.INSTANCE;
    }

    private final void assignVirtualQueueLeaveQueueLoadingActionListener(final VirtualQueueRM<?> virtualQueue, VirtualQueueLeaveQueueLoading virtualQueueInQueueLoading) {
        RoundedButtonViewState roundedButtonViewState = (RoundedButtonViewState) CollectionsKt.firstOrNull(virtualQueueInQueueLoading.getCardButtons());
        if (roundedButtonViewState instanceof RoundedButtonModel) {
            ((RoundedButtonModel) roundedButtonViewState).setOnClickListener(new Function1() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$$ExternalSyntheticLambda6
                public final Object invoke(Object obj) {
                    return VirtualQueueDA.assignVirtualQueueLeaveQueueLoadingActionListener$lambda$5(this.f$0, virtualQueue, (RoundedButtonViewState) obj);
                }
            });
        }
        RoundedButtonViewState roundedButtonViewState2 = (RoundedButtonViewState) CollectionsKt.lastOrNull(virtualQueueInQueueLoading.getCardButtons());
        if (roundedButtonViewState2 instanceof RoundedButtonModel) {
            ((RoundedButtonModel) roundedButtonViewState2).setOnClickListener(new Function1() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$$ExternalSyntheticLambda7
                public final Object invoke(Object obj) {
                    return VirtualQueueDA.assignVirtualQueueLeaveQueueLoadingActionListener$lambda$6(this.f$0, virtualQueue, (RoundedButtonViewState) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assignVirtualQueueLeaveQueueLoadingActionListener$lambda$5(VirtualQueueDA virtualQueueDA, VirtualQueueRM virtualQueueRM, RoundedButtonViewState roundedButtonViewState) {
        Intrinsics.checkNotNullParameter(roundedButtonViewState, "it");
        ActionListener actionListener = virtualQueueDA.actionListener;
        if (actionListener != null) {
            actionListener.onClickLearnMore(virtualQueueRM);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assignVirtualQueueLeaveQueueLoadingActionListener$lambda$6(VirtualQueueDA virtualQueueDA, VirtualQueueRM virtualQueueRM, RoundedButtonViewState roundedButtonViewState) {
        Intrinsics.checkNotNullParameter(roundedButtonViewState, "it");
        ActionListener actionListener = virtualQueueDA.actionListener;
        if (actionListener != null) {
            actionListener.onClickLeaveQueue(virtualQueueRM);
        }
        return Unit.INSTANCE;
    }

    private final void assignVirtualQueueActiveActionListener(final VirtualQueueRM<?> virtualQueue, VirtualQueueActive virtualQueueOpenQueue) {
        RoundedButtonViewState roundedButtonViewState = (RoundedButtonViewState) CollectionsKt.firstOrNull(virtualQueueOpenQueue.getCardButtons());
        if (roundedButtonViewState instanceof RoundedButtonModel) {
            ((RoundedButtonModel) roundedButtonViewState).setOnClickListener(new Function1() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$$ExternalSyntheticLambda4
                public final Object invoke(Object obj) {
                    return VirtualQueueDA.assignVirtualQueueActiveActionListener$lambda$7(this.f$0, virtualQueue, (RoundedButtonViewState) obj);
                }
            });
        }
        RoundedButtonViewState roundedButtonViewState2 = (RoundedButtonViewState) CollectionsKt.lastOrNull(virtualQueueOpenQueue.getCardButtons());
        if (roundedButtonViewState2 instanceof RoundedButtonModel) {
            ((RoundedButtonModel) roundedButtonViewState2).setOnClickListener(new Function1() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$$ExternalSyntheticLambda5
                public final Object invoke(Object obj) {
                    return VirtualQueueDA.assignVirtualQueueActiveActionListener$lambda$8(this.f$0, virtualQueue, (RoundedButtonViewState) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assignVirtualQueueActiveActionListener$lambda$7(VirtualQueueDA virtualQueueDA, VirtualQueueRM virtualQueueRM, RoundedButtonViewState roundedButtonViewState) {
        Intrinsics.checkNotNullParameter(roundedButtonViewState, "it");
        ActionListener actionListener = virtualQueueDA.actionListener;
        if (actionListener != null) {
            actionListener.onClickLearnMore(virtualQueueRM);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assignVirtualQueueActiveActionListener$lambda$8(VirtualQueueDA virtualQueueDA, VirtualQueueRM virtualQueueRM, RoundedButtonViewState roundedButtonViewState) {
        Intrinsics.checkNotNullParameter(roundedButtonViewState, "it");
        ActionListener actionListener = virtualQueueDA.actionListener;
        if (actionListener != null) {
            actionListener.onClickJoinQueue(virtualQueueRM);
        }
        return Unit.INSTANCE;
    }

    private final void assignVirtualQueueJoinQueueLoadingActionListener(final VirtualQueueRM<?> virtualQueue, VirtualQueueJoinQueueLoading virtualQueueOpenQueueLoading) {
        RoundedButtonViewState roundedButtonViewState = (RoundedButtonViewState) CollectionsKt.firstOrNull(virtualQueueOpenQueueLoading.getCardButtons());
        if (roundedButtonViewState instanceof RoundedButtonModel) {
            ((RoundedButtonModel) roundedButtonViewState).setOnClickListener(new Function1() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$$ExternalSyntheticLambda8
                public final Object invoke(Object obj) {
                    return VirtualQueueDA.assignVirtualQueueJoinQueueLoadingActionListener$lambda$9(this.f$0, virtualQueue, (RoundedButtonViewState) obj);
                }
            });
        }
        RoundedButtonViewState roundedButtonViewState2 = (RoundedButtonViewState) CollectionsKt.lastOrNull(virtualQueueOpenQueueLoading.getCardButtons());
        if (roundedButtonViewState2 instanceof RoundedButtonModel) {
            ((RoundedButtonModel) roundedButtonViewState2).setOnClickListener(new Function1() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$$ExternalSyntheticLambda9
                public final Object invoke(Object obj) {
                    return VirtualQueueDA.assignVirtualQueueJoinQueueLoadingActionListener$lambda$10(this.f$0, virtualQueue, (RoundedButtonViewState) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assignVirtualQueueJoinQueueLoadingActionListener$lambda$9(VirtualQueueDA virtualQueueDA, VirtualQueueRM virtualQueueRM, RoundedButtonViewState roundedButtonViewState) {
        Intrinsics.checkNotNullParameter(roundedButtonViewState, "it");
        ActionListener actionListener = virtualQueueDA.actionListener;
        if (actionListener != null) {
            actionListener.onClickLearnMore(virtualQueueRM);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assignVirtualQueueJoinQueueLoadingActionListener$lambda$10(VirtualQueueDA virtualQueueDA, VirtualQueueRM virtualQueueRM, RoundedButtonViewState roundedButtonViewState) {
        Intrinsics.checkNotNullParameter(roundedButtonViewState, "it");
        ActionListener actionListener = virtualQueueDA.actionListener;
        if (actionListener != null) {
            actionListener.onClickJoinQueue(virtualQueueRM);
        }
        return Unit.INSTANCE;
    }

    private final void assignVirtualQueueUpcomingActionListener(final VirtualQueueRM<?> virtualQueue, VirtualQueueUpcoming virtualQueuePreQueue) {
        RoundedButtonViewState roundedButtonViewState = (RoundedButtonViewState) CollectionsKt.firstOrNull(virtualQueuePreQueue.getCardButtons());
        if (roundedButtonViewState instanceof RoundedButtonModel) {
            ((RoundedButtonModel) roundedButtonViewState).setOnClickListener(new Function1() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return VirtualQueueDA.assignVirtualQueueUpcomingActionListener$lambda$11(this.f$0, virtualQueue, (RoundedButtonViewState) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assignVirtualQueueUpcomingActionListener$lambda$11(VirtualQueueDA virtualQueueDA, VirtualQueueRM virtualQueueRM, RoundedButtonViewState roundedButtonViewState) {
        Intrinsics.checkNotNullParameter(roundedButtonViewState, "it");
        ActionListener actionListener = virtualQueueDA.actionListener;
        if (actionListener != null) {
            actionListener.onClickLearnMore(virtualQueueRM);
        }
        return Unit.INSTANCE;
    }

    private final void assignVirtualQueueClosedActionListener(final VirtualQueueRM<?> virtualQueue, VirtualQueueClosed virtualQueuePreQueue) {
        RoundedButtonViewState roundedButtonViewState = (RoundedButtonViewState) CollectionsKt.firstOrNull(virtualQueuePreQueue.getCardButtons());
        if (roundedButtonViewState instanceof RoundedButtonModel) {
            ((RoundedButtonModel) roundedButtonViewState).setOnClickListener(new Function1() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$$ExternalSyntheticLambda10
                public final Object invoke(Object obj) {
                    return VirtualQueueDA.assignVirtualQueueClosedActionListener$lambda$12(this.f$0, virtualQueue, (RoundedButtonViewState) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit assignVirtualQueueClosedActionListener$lambda$12(VirtualQueueDA virtualQueueDA, VirtualQueueRM virtualQueueRM, RoundedButtonViewState roundedButtonViewState) {
        Intrinsics.checkNotNullParameter(roundedButtonViewState, "it");
        ActionListener actionListener = virtualQueueDA.actionListener;
        if (actionListener != null) {
            actionListener.onClickLearnMore(virtualQueueRM);
        }
        return Unit.INSTANCE;
    }

    public final void setActionListener(ActionListener actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.actionListener = actionListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Boolean playIntroAnimation(View itemView) {
        if (itemView instanceof VirtualQueueCardView) {
            return ((VirtualQueueCardView) itemView).playIntroAnimation();
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: compiled from: VirtualQueueDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/VirtualQueueDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/VirtualQueueDA;Landroid/view/View;)V", "bind", "", "virtualQueue", "Lcom/go/disney/disneycruise/common/adapter/VirtualQueueRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ VirtualQueueDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(VirtualQueueDA virtualQueueDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = virtualQueueDA;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(final VirtualQueueRM<?> virtualQueue) throws NoWhenBranchMatchedException {
            VirtualQueueCardViewState virtualQueueCardViewState;
            if (((RecyclerView.ViewHolder) this).itemView instanceof VirtualQueueCardView) {
                if (virtualQueue != null && (virtualQueueCardViewState = virtualQueue.getVirtualQueueCardViewState()) != null) {
                    Object obj = ((RecyclerView.ViewHolder) this).itemView;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.VirtualQueueCardView");
                    ((VirtualQueueCardView) obj).render(virtualQueueCardViewState);
                }
                if (virtualQueue != null) {
                    virtualQueue.setUpdateUi(new Function0() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$ViewHolder$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return VirtualQueueDA.ViewHolder.bind$lambda$2(virtualQueue, this);
                        }
                    });
                }
                if (virtualQueue != null) {
                    final VirtualQueueDA virtualQueueDA = this.this$0;
                    virtualQueue.setPlayIntroAnimation(new Function0() { // from class: com.go.disney.disneycruise.common.adapter.VirtualQueueDA$ViewHolder$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return VirtualQueueDA.ViewHolder.bind$lambda$3(virtualQueueDA, this);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public static final Unit bind$lambda$2(VirtualQueueRM virtualQueueRM, ViewHolder viewHolder) throws NoWhenBranchMatchedException {
            VirtualQueueCardViewState virtualQueueCardViewState;
            if (virtualQueueRM != null && (virtualQueueCardViewState = virtualQueueRM.getVirtualQueueCardViewState()) != null) {
                Object obj = ((RecyclerView.ViewHolder) viewHolder).itemView;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.VirtualQueueCardView");
                ((VirtualQueueCardView) obj).updateUi(virtualQueueCardViewState);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Boolean bind$lambda$3(VirtualQueueDA virtualQueueDA, ViewHolder viewHolder) {
            View view = ((RecyclerView.ViewHolder) viewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            return virtualQueueDA.playIntroAnimation(view);
        }
    }
}
