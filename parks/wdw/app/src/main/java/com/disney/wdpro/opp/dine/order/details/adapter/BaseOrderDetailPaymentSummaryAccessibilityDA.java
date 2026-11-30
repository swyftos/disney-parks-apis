package com.disney.wdpro.opp.dine.order.details.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.a;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.PaymentCard;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.TotalWithPayments;
import com.disney.wdpro.opp.dine.ui.model.OrderDetailPaymentSummaryRecyclerModel;
import com.disney.wdpro.support.accessibility.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA;", "Lcom/disney/wdpro/opp/dine/ui/model/OrderDetailPaymentSummaryRecyclerModel;", "<init>", "()V", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA$ViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/OrderDetailPaymentSummaryRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseOrderDetailPaymentSummaryAccessibilityDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseOrderDetailPaymentSummaryAccessibilityDA.kt\ncom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryAccessibilityDA\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,48:1\n1869#2,2:49\n*S KotlinDebug\n*F\n+ 1 BaseOrderDetailPaymentSummaryAccessibilityDA.kt\ncom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryAccessibilityDA\n*L\n34#1:49,2\n*E\n"})
public final class BaseOrderDetailPaymentSummaryAccessibilityDA implements a<BaseOrderDetailPaymentSummaryDA.ViewHolder, OrderDetailPaymentSummaryRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull BaseOrderDetailPaymentSummaryDA.ViewHolder holder, @NotNull OrderDetailPaymentSummaryRecyclerModel item) {
        String lastFourDigits;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        d dVar = new d(context);
        dVar.a(R.string.opp_dine_payment_summary_view_title_text);
        holder.getHeader().setContentDescription(dVar.p());
        if (item.hasCreditCardPayment()) {
            d dVar2 = new d(context);
            dVar2.f(context.getString(R.string.opp_dine_accessibility_payment_method_type, holder.getCreditCardName(), holder.getCreditCardDetailText()));
            holder.getCreditCardDetailContainer().setContentDescription(dVar2.p());
        }
        ArrayList arrayList = new ArrayList();
        if (item.hasSvcPayment().booleanValue()) {
            List<TotalWithPayments> svcPayments = item.getSvcPayments();
            Intrinsics.checkNotNullExpressionValue(svcPayments, "getSvcPayments(...)");
            for (TotalWithPayments totalWithPayments : svcPayments) {
                String string = Intrinsics.areEqual(totalWithPayments.getPaymentType(), "disney_gift_card") ? context.getString(R.string.opp_dine_order_detail_disney_gift_card_label) : context.getString(R.string.opp_dine_order_detail_disney_rewards_card_label);
                Intrinsics.checkNotNull(string);
                d dVar3 = new d(context);
                dVar3.f(string);
                PaymentCard paymentCard = totalWithPayments.getPaymentCard();
                if (paymentCard == null || (lastFourDigits = paymentCard.getLastFourDigits()) == null) {
                    lastFourDigits = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
                }
                dVar3.f(lastFourDigits);
                arrayList.add(dVar3.p());
            }
            holder.setStoreValueCardContentDescription$opp_dine_ui_release(arrayList);
        }
    }
}
