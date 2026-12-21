package com.go.disney.disneycruise.common.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.BorderedWhiteButton;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BorderedWhiteButtonDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0011\u0012B\u0013\b\u0007\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonRM;", "actionsListener", "Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonDA$ActionsListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonDA$ActionsListener;)V", "getActionsListener", "()Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonDA$ActionsListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "ActionsListener", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class BorderedWhiteButtonDA implements DelegateAdapter<ViewHolder, BorderedWhiteButtonRM> {
    private final ActionsListener actionsListener;

    /* JADX INFO: compiled from: BorderedWhiteButtonDA.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonDA$ActionsListener;", "", "onBorderedWhiteButtonClicked", "", "borderedWhiteButtonRM", "Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonRM;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface ActionsListener {
        void onBorderedWhiteButtonClicked(BorderedWhiteButtonRM borderedWhiteButtonRM);
    }

    @Inject
    public BorderedWhiteButtonDA(ActionsListener actionsListener) {
        this.actionsListener = actionsListener;
    }

    public final ActionsListener getActionsListener() {
        return this.actionsListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, BorderedWhiteButtonRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: BorderedWhiteButtonDA.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonRM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/BorderedWhiteButtonDA;Landroid/view/ViewGroup;)V", "bind", "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends LayoutViewHolder<BorderedWhiteButtonRM> {
        final /* synthetic */ BorderedWhiteButtonDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(BorderedWhiteButtonDA borderedWhiteButtonDA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.layout_common_bordered_white_button);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = borderedWhiteButtonDA;
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View, com.go.disney.disneycruise.common.view.BorderedWhiteButton] */
        public void bind$dcl_commons_release(final BorderedWhiteButtonRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Object objFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.BorderedWhiteButton);
            final BorderedWhiteButtonDA borderedWhiteButtonDA = this.this$0;
            ?? r0 = (BorderedWhiteButton) objFindViewById;
            r0.setTitle(item.getTitle());
            ((Button) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.borderedWhiteButtonCTA)).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.BorderedWhiteButtonDA$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BorderedWhiteButtonDA.ViewHolder.bind$lambda$2$lambda$0(borderedWhiteButtonDA, item, view);
                }
            });
            if (item.getContentDescription() != null) {
                r0.setContentDescription(item.getContentDescription());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2$lambda$0(BorderedWhiteButtonDA borderedWhiteButtonDA, BorderedWhiteButtonRM borderedWhiteButtonRM, View view) {
            ActionsListener actionsListener = borderedWhiteButtonDA.getActionsListener();
            if (actionsListener != null) {
                actionsListener.onBorderedWhiteButtonClicked(borderedWhiteButtonRM);
            }
        }
    }
}
