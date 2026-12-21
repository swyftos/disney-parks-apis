package com.go.disney.disneycruise.common.adapter;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.RoundedButtonActionModel;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonViewState;
import com.go.disney.disneycruise.common.view.RoundedButton;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoundedButtonDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0014\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001\u0011B\u001d\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001e\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/RoundedButtonDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/RoundedButtonDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/RoundedButtonRM;", "layoutId", "", "buttonClickListener", "", "<init>", "(ILjava/lang/Object;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "roundedButtonRM", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class RoundedButtonDA implements DelegateAdapter<ViewHolder, RoundedButtonRM> {
    private Object buttonClickListener;
    private final int layoutId;

    /* JADX WARN: Illegal instructions before constructor call */
    public RoundedButtonDA() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(0, defaultConstructorMarker, 3, defaultConstructorMarker);
    }

    public RoundedButtonDA(int i, Object obj) {
        this.layoutId = i;
        this.buttonClickListener = obj;
    }

    public /* synthetic */ RoundedButtonDA(int i, Object obj, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? R$layout.rounded_primary_button_item : i, (i2 & 2) != 0 ? null : obj);
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(this.layoutId, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(ViewHolder holder, RoundedButtonRM roundedButtonRM) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(roundedButtonRM, this.buttonClickListener);
    }

    /* JADX INFO: compiled from: RoundedButtonDA.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/RoundedButtonDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/RoundedButtonDA;Landroid/view/View;)V", "bind", "", "roundedButtonRM", "Lcom/go/disney/disneycruise/common/adapter/RoundedButtonRM;", "buttonClickListener", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ RoundedButtonDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RoundedButtonDA roundedButtonDA, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = roundedButtonDA;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(final RoundedButtonRM roundedButtonRM, final Object buttonClickListener) throws NoWhenBranchMatchedException {
            if (((RecyclerView.ViewHolder) this).itemView instanceof RoundedButton) {
                if ((roundedButtonRM != null ? roundedButtonRM.getRoundedButtonViewState() : null) != null) {
                    Object obj = ((RecyclerView.ViewHolder) this).itemView;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.common.view.RoundedButton");
                    ((RoundedButton) obj).render(roundedButtonRM.getRoundedButtonViewState());
                    if (roundedButtonRM.getRoundedButtonViewState() instanceof RoundedButtonModel) {
                        RoundedButtonViewState roundedButtonViewState = roundedButtonRM.getRoundedButtonViewState();
                        Intrinsics.checkNotNull(roundedButtonViewState, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.RoundedButtonModel");
                        if (((RoundedButtonModel) roundedButtonViewState).getHeight() != null) {
                            ViewGroup.LayoutParams layoutParams = ((RecyclerView.ViewHolder) this).itemView.getLayoutParams();
                            Resources resources = ((RecyclerView.ViewHolder) this).itemView.getContext().getResources();
                            RoundedButtonViewState roundedButtonViewState2 = roundedButtonRM.getRoundedButtonViewState();
                            Intrinsics.checkNotNull(roundedButtonViewState2, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.RoundedButtonModel");
                            Integer height = ((RoundedButtonModel) roundedButtonViewState2).getHeight();
                            layoutParams.height = resources.getDimensionPixelSize(height != null ? height.intValue() : R.dimen.button_height);
                            ((RecyclerView.ViewHolder) this).itemView.requestLayout();
                        }
                    }
                    if (buttonClickListener == null || !(roundedButtonRM.getRoundedButtonViewState() instanceof RoundedButtonModel)) {
                        return;
                    }
                    ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.RoundedButtonDA$ViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            RoundedButtonDA.ViewHolder.bind$lambda$0(roundedButtonRM, buttonClickListener, this, view);
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(RoundedButtonRM roundedButtonRM, Object obj, ViewHolder viewHolder, View view) {
            RoundedButtonViewState roundedButtonViewState = roundedButtonRM.getRoundedButtonViewState();
            Intrinsics.checkNotNull(roundedButtonViewState, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.RoundedButtonModel");
            Object actionData = ((RoundedButtonModel) roundedButtonViewState).getActionData();
            if (obj instanceof HalfStackListener) {
                ((HalfStackListener) obj).onItemClicked(new RoundedButtonActionModel(viewHolder.getAdapterPosition(), actionData));
            } else if (obj instanceof DelegateClickEventListener) {
                ((DelegateClickEventListener) obj).onClickEvent(1103, actionData);
            }
        }
    }
}
