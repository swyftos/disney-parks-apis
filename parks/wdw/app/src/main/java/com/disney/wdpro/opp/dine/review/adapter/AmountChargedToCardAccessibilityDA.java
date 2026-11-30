package com.disney.wdpro.opp.dine.review.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/AmountChargedToCardAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA;", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$Model;", "<init>", "()V", "holder", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$ViewHolder;Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$Model;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AmountChargedToCardAccessibilityDA implements com.disney.wdpro.commons.adapter.a<BaseAmountChargedToCardDA.ViewHolder, BaseAmountChargedToCardDA.Model> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull BaseAmountChargedToCardDA.ViewHolder holder, @NotNull BaseAmountChargedToCardDA.Model model) {
        String string;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        BaseAmountChargedToCardDA.AccessibilityModel accessibilityModel = model.getAccessibilityModel();
        String paymentType = accessibilityModel.getPaymentType();
        if (Intrinsics.areEqual(paymentType, "disney_gift_card")) {
            string = context.getString(R.string.opp_dine_accessibility_gift_card_label);
        } else {
            string = Intrinsics.areEqual(paymentType, "disney_rewards_card") ? context.getString(R.string.opp_dine_accessibility_reward_card_label) : FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        Intrinsics.checkNotNull(string);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) holder).itemView.getContext());
        dVar.f(string);
        AccessibilityUtil.appendPriceDescription(context, dVar, accessibilityModel.getAmountCharged());
        if (accessibilityModel.getBalanceRemaining() != null) {
            dVar.k(R.string.opp_dine_accessibility_and_has);
            AccessibilityUtil.appendPriceDescription(context, dVar, accessibilityModel.getBalanceRemaining().intValue());
            dVar.a(R.string.opp_dine_accessibility_remaining);
        }
        holder.getContainer().setContentDescription(dVar.p());
    }
}
