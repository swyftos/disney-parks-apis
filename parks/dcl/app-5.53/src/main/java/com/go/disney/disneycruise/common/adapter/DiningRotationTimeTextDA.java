package com.go.disney.disneycruise.common.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.view.DiningRotationTimeText;
import com.go.disney.disneycruise.common.view.LayoutViewHolder;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiningRotationTimeTextDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u000f\u0010\u0011B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextRM;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextDA$DiningRotationTimeTextDAListener;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextDA$DiningRotationTimeTextDAListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "DiningRotationTimeTextDAListener", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DiningRotationTimeTextDA implements DelegateAdapter<ViewHolder, DiningRotationTimeTextRM> {
    private final DiningRotationTimeTextDAListener listener;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: DiningRotationTimeTextDA.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextDA$DiningRotationTimeTextDAListener;", "", "navigateToLearnMore", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface DiningRotationTimeTextDAListener {
        void navigateToLearnMore();
    }

    public DiningRotationTimeTextDA(DiningRotationTimeTextDAListener diningRotationTimeTextDAListener) {
        Intrinsics.checkNotNullParameter(diningRotationTimeTextDAListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = diningRotationTimeTextDAListener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(ViewHolder holder, DiningRotationTimeTextRM item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dcl_commons_release(item);
    }

    /* JADX INFO: compiled from: DiningRotationTimeTextDA.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0010¢\u0006\u0002\b\u0014R\u0018\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u0018\u0010\u000b\u001a\n \t*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0018\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextDA$ViewHolder;", "Lcom/go/disney/disneycruise/common/view/LayoutViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextRM;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextDA;Landroid/view/ViewGroup;)V", "diningRotationText", "Lcom/go/disney/disneycruise/common/view/DiningRotationTimeText;", "kotlin.jvm.PlatformType", "Lcom/go/disney/disneycruise/common/view/DiningRotationTimeText;", "reservedDiningTimeView", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "diningRotationTimeLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bind", "", "item", "bind$dcl_commons_release", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public final class ViewHolder extends LayoutViewHolder<DiningRotationTimeTextRM> {
        private final DiningRotationTimeText diningRotationText;
        private final ConstraintLayout diningRotationTimeLayout;
        private final TextView reservedDiningTimeView;
        final /* synthetic */ DiningRotationTimeTextDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DiningRotationTimeTextDA diningRotationTimeTextDA, ViewGroup viewGroup) {
            super(viewGroup, R$layout.layout_dining_rotation_time_text);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = diningRotationTimeTextDA;
            this.diningRotationText = (DiningRotationTimeText) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.diningRotationText);
            this.reservedDiningTimeView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.reservedDiningTimeView);
            this.diningRotationTimeLayout = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.diningRotationTimeLayout);
        }

        public void bind$dcl_commons_release(DiningRotationTimeTextRM item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.diningRotationText.setLabelAndStartTime(item.getLabel(), item.getValue());
            this.reservedDiningTimeView.setVisibility(Intrinsics.areEqual(item.getValue(), "Reserved Dining Time") ? 0 : 8);
            ConstraintLayout constraintLayout = this.diningRotationTimeLayout;
            final DiningRotationTimeTextDA diningRotationTimeTextDA = this.this$0;
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.common.adapter.DiningRotationTimeTextDA$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DiningRotationTimeTextDA.ViewHolder.bind$lambda$2(this.f$0, diningRotationTimeTextDA, view);
                }
            });
            ConstraintLayout constraintLayout2 = this.diningRotationTimeLayout;
            constraintLayout2.setImportantForAccessibility(item.getImportantForAccessibility() ? 1 : 2);
            constraintLayout2.setFocusable(item.getImportantForAccessibility());
            constraintLayout2.setClickable(item.getImportantForAccessibility());
            constraintLayout2.setContentDescription(item.getImportantForAccessibility() ? constraintLayout2.getResources().getString(R$string.accessibility_menu_learn_more_about_reserved_dining_time) : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$2(ViewHolder viewHolder, DiningRotationTimeTextDA diningRotationTimeTextDA, View view) {
            if (viewHolder.reservedDiningTimeView.isShown()) {
                diningRotationTimeTextDA.listener.navigateToLearnMore();
            }
        }
    }
}
