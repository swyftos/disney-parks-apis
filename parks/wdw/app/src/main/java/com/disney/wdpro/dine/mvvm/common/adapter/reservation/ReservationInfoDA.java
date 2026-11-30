package com.disney.wdpro.dine.mvvm.common.adapter.reservation;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.databinding.DineUiReservationDetailsRecyclerItemBinding;
import com.disney.wdpro.dinecheckin.services.checkin.model.StringExtensionsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;)V", "Companion", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReservationInfoDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, ReservationInfoRecyclerModel> {
    public static final int VIEW_TYPE = 102;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0000¢\u0006\u0002\b\u0013R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiReservationDetailsRecyclerItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "dineLunchTime", "Landroid/widget/TextView;", "mealPeriodDetailHeader", "lunchMembersSize", "confirmationNumberHeader", CBDineDetailConstants.CONFIRMATION_NUMBER, "experienceTypeHeader", "experienceTypeDetail", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoRecyclerModel;", "bind$dine_ui_release", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nReservationInfoDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReservationInfoDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,71:1\n20#2:72\n*S KotlinDebug\n*F\n+ 1 ReservationInfoDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/reservation/ReservationInfoDA$ViewHolder\n*L\n33#1:72\n*E\n"})
    public static final class ViewHolder extends LayoutViewHolder<DineUiReservationDetailsRecyclerItemBinding> {

        @NotNull
        private final TextView confirmationNumber;

        @NotNull
        private final TextView confirmationNumberHeader;

        @NotNull
        private final TextView dineLunchTime;

        @NotNull
        private final TextView experienceTypeDetail;

        @NotNull
        private final TextView experienceTypeHeader;

        @NotNull
        private final TextView lunchMembersSize;

        @NotNull
        private final TextView mealPeriodDetailHeader;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiReservationDetailsRecyclerItemBinding dineUiReservationDetailsRecyclerItemBindingInflate = DineUiReservationDetailsRecyclerItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiReservationDetailsRecyclerItemBindingInflate, "create(...)");
            super(dineUiReservationDetailsRecyclerItemBindingInflate);
            TextView textView = getBinding().tvDineLunchTime;
            Intrinsics.checkNotNullExpressionValue(textView, "tvDineLunchTime");
            this.dineLunchTime = textView;
            TextView textView2 = getBinding().tvDineMealPeriodDetailHeader;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvDineMealPeriodDetailHeader");
            this.mealPeriodDetailHeader = textView2;
            TextView textView3 = getBinding().tvDineLunchMembersSize;
            Intrinsics.checkNotNullExpressionValue(textView3, "tvDineLunchMembersSize");
            this.lunchMembersSize = textView3;
            TextView textView4 = getBinding().tvConfirmationNumberHeader;
            Intrinsics.checkNotNullExpressionValue(textView4, "tvConfirmationNumberHeader");
            this.confirmationNumberHeader = textView4;
            TextView textView5 = getBinding().tvConfirmationNumber;
            Intrinsics.checkNotNullExpressionValue(textView5, "tvConfirmationNumber");
            this.confirmationNumber = textView5;
            TextView textView6 = getBinding().tvExperienceTypeHeader;
            Intrinsics.checkNotNullExpressionValue(textView6, "tvExperienceTypeHeader");
            this.experienceTypeHeader = textView6;
            TextView textView7 = getBinding().tvExperienceTypeDetail;
            Intrinsics.checkNotNullExpressionValue(textView7, "tvExperienceTypeDetail");
            this.experienceTypeDetail = textView7;
        }

        public final void bind$dine_ui_release(@NotNull ReservationInfoRecyclerModel item) {
            Pair<String, String> pairSplitMeridiemOrEmpty;
            Intrinsics.checkNotNullParameter(item, "item");
            getBinding().tvDineReservationAt.setText(item.getReservationAtLabel());
            String formattedTime = item.getFormattedTime();
            if (formattedTime != null && (pairSplitMeridiemOrEmpty = StringExtensionsKt.splitMeridiemOrEmpty(formattedTime)) != null) {
                String str = (String) pairSplitMeridiemOrEmpty.component1();
                String str2 = (String) pairSplitMeridiemOrEmpty.component2();
                this.dineLunchTime.setText(str + APCommerceConstants.BLANK_SPACE + str2);
            }
            this.mealPeriodDetailHeader.setText(item.getReservationForLabel());
            this.lunchMembersSize.setText(item.getGuestTotalLabel());
            if (item.getConfirmationNumber() == null) {
                this.confirmationNumberHeader.setVisibility(8);
                this.confirmationNumber.setVisibility(8);
            } else {
                this.confirmationNumberHeader.setVisibility(0);
                this.confirmationNumber.setVisibility(0);
                this.confirmationNumberHeader.setText(item.getConfirmationNumberLabel());
                this.confirmationNumber.setText(item.getConfirmationNumber());
            }
            if (item.getExperienceType() == null) {
                this.experienceTypeHeader.setVisibility(8);
                this.experienceTypeDetail.setVisibility(8);
            } else {
                this.experienceTypeHeader.setVisibility(0);
                this.experienceTypeDetail.setVisibility(0);
                this.experienceTypeHeader.setText(item.getExperienceTypeLabel());
                this.experienceTypeDetail.setText(item.getExperienceType());
            }
        }
    }

    @Inject
    public ReservationInfoDA() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ReservationInfoRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind$dine_ui_release(item);
    }
}
