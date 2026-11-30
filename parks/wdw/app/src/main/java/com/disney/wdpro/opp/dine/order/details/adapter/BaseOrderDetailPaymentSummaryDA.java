package com.disney.wdpro.opp.dine.order.details.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.x0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.PaymentCard;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.TotalWithPayments;
import com.disney.wdpro.opp.dine.ui.model.OrderDetailPaymentCopyModel;
import com.disney.wdpro.opp.dine.ui.model.OrderDetailPaymentSummaryRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.opp.dine.util.PaymentMethodUtils;
import com.disney.wdpro.profile_ui.utils.CreditCardLogos;
import com.disney.wdpro.service.util.CreditCardUtils;
import com.squareup.picasso.Picasso;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00132\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\bJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/OrderDetailPaymentSummaryRecyclerModel;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getLayoutId", "()I", "getSvcDetailLayoutId", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA$ViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA$ViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/OrderDetailPaymentSummaryRecyclerModel;)V", "Companion", "ViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseOrderDetailPaymentSummaryDA implements c<ViewHolder, OrderDetailPaymentSummaryRecyclerModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 2402;

    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0010J'\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\nJ\u001d\u0010$\u001a\u00020\u001f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b$\u0010%J\u001d\u0010+\u001a\u00020\b2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0000¢\u0006\u0004\b)\u0010*J\r\u0010,\u001a\u00020\u001f¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u001f¢\u0006\u0004\b.\u0010-R\u0017\u00100\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u00105\u001a\u0002048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u00109\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010=\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00106R\u0014\u0010>\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00106R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010C\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0017\u0010E\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lcom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/opp/dine/ui/model/OrderDetailPaymentSummaryRecyclerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "showCreditCard", "(Lcom/disney/wdpro/opp/dine/ui/model/OrderDetailPaymentSummaryRecyclerModel;)V", "setCreditCardText", "setCreditCardLogo", "showApplePay", "setApplePayText", "setApplePayLogo", "()V", "hideCreditCard", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TotalWithPayments;", "totalWithPayments", "Lcom/disney/wdpro/opp/dine/ui/model/OrderDetailPaymentCopyModel;", "copyModel", "showSvcInfo", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TotalWithPayments;Lcom/disney/wdpro/opp/dine/ui/model/OrderDetailPaymentCopyModel;)V", "hideSvcInfo", "Landroid/view/View;", "svcItem", "setStoredValueCardText", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TotalWithPayments;Landroid/view/View;Lcom/disney/wdpro/opp/dine/ui/model/OrderDetailPaymentCopyModel;)V", "setStoredValueCardLogo", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TotalWithPayments;Landroid/view/View;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "svcCardType", "getStoredValueCardLogo", "(Ljava/lang/String;)Ljava/lang/String;", "bind", "getStoredValueCardText", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/TotalWithPayments;Lcom/disney/wdpro/opp/dine/ui/model/OrderDetailPaymentCopyModel;)Ljava/lang/String;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "accessibilityLabels", "setStoreValueCardContentDescription$opp_dine_ui_release", "(Ljava/util/List;)V", "setStoreValueCardContentDescription", "getCreditCardName", "()Ljava/lang/String;", "getCreditCardDetailText", "Landroid/widget/LinearLayout;", "container", "Landroid/widget/LinearLayout;", "getContainer", "()Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "header", "Landroid/widget/TextView;", "getHeader", "()Landroid/widget/TextView;", "creditCardDetailContainer", "Landroid/view/View;", "getCreditCardDetailContainer", "()Landroid/view/View;", "orderDateTextView", "creditCardDetailTextView", "Landroid/widget/ImageView;", "creditCardTypeImageView", "Landroid/widget/ImageView;", "Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "ccType", "Lcom/disney/wdpro/service/util/CreditCardUtils$CreditCardType;", "svcDetailContainer", "Landroid/view/ViewGroup;", "getSvcDetailContainer", "()Landroid/view/ViewGroup;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBaseOrderDetailPaymentSummaryDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseOrderDetailPaymentSummaryDA.kt\ncom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA$ViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,193:1\n1869#2,2:194\n1332#3,3:196\n*S KotlinDebug\n*F\n+ 1 BaseOrderDetailPaymentSummaryDA.kt\ncom/disney/wdpro/opp/dine/order/details/adapter/BaseOrderDetailPaymentSummaryDA$ViewHolder\n*L\n68#1:194,2\n180#1:196,3\n*E\n"})
    public final class ViewHolder extends RecyclerView.g0 {

        @Nullable
        private CreditCardUtils.CreditCardType ccType;

        @NotNull
        private final LinearLayout container;

        @NotNull
        private final View creditCardDetailContainer;

        @NotNull
        private final TextView creditCardDetailTextView;

        @NotNull
        private final ImageView creditCardTypeImageView;

        @NotNull
        private final TextView header;

        @NotNull
        private final TextView orderDateTextView;

        @NotNull
        private final ViewGroup svcDetailContainer;
        final /* synthetic */ BaseOrderDetailPaymentSummaryDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull BaseOrderDetailPaymentSummaryDA baseOrderDetailPaymentSummaryDA, ViewGroup viewGroup) {
            super(ViewExtensionKt.inflate$default(viewGroup, baseOrderDetailPaymentSummaryDA.getLayoutId(), false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = baseOrderDetailPaymentSummaryDA;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_payment_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.container = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_payment_detail_view_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.header = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_cc_payment_info_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.creditCardDetailContainer = viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_order_date);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.orderDateTextView = (TextView) viewFindViewById4;
            View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_cc_txt);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.creditCardDetailTextView = (TextView) viewFindViewById5;
            View viewFindViewById6 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_cc_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.creditCardTypeImageView = (ImageView) viewFindViewById6;
            View viewFindViewById7 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_svc_payment_info_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.svcDetailContainer = (ViewGroup) viewFindViewById7;
        }

        private final String getStoredValueCardLogo(String svcCardType) {
            if (Intrinsics.areEqual(svcCardType, "disney_gift_card")) {
                return "https://cdn1.parksmedia.wdprapps.disney.com/dam/global/cards/gc-3x.png?1570029183063";
            }
            return Intrinsics.areEqual(svcCardType, "disney_rewards_card") ? "https://cdn1.parksmedia.wdprapps.disney.com/dam/global/cards/sv-3x.png?1570029183067" : FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }

        private final void hideCreditCard() {
            ViewExtensionKt.setAsGone(this.creditCardDetailContainer);
        }

        private final void hideSvcInfo() {
            ViewExtensionKt.setAsGone(this.svcDetailContainer);
        }

        private final void setApplePayLogo() {
            this.creditCardTypeImageView.setImageResource(R.drawable.opp_dine_apple_pay_logo);
        }

        private final void setApplePayText(OrderDetailPaymentSummaryRecyclerModel model) {
            TextView textView = this.creditCardDetailTextView;
            Function1 amountChargedWithApplePay = model.getCopyModel().getAmountChargedWithApplePay();
            String formattedPrice = OppDineUtils.getFormattedPrice(model.getCcPaymentTotal());
            Intrinsics.checkNotNullExpressionValue(formattedPrice, "getFormattedPrice(...)");
            textView.setText((CharSequence) amountChargedWithApplePay.invoke(formattedPrice));
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final void setCreditCardLogo(OrderDetailPaymentSummaryRecyclerModel model) throws NoWhenBranchMatchedException {
            CreditCardUtils.CreditCardType paymentCardType = PaymentMethodUtils.getPaymentCardType(model.getCreditCardType(), model.getCardBrandName());
            if (paymentCardType != null) {
                CreditCardLogos.Companion companion = CreditCardLogos.Companion;
                Boolean boolIsDisneyVisaComplianceArtUpdateEnabled = model.isDisneyVisaComplianceArtUpdateEnabled();
                Intrinsics.checkNotNullExpressionValue(boolIsDisneyVisaComplianceArtUpdateEnabled, "isDisneyVisaComplianceArtUpdateEnabled(...)");
                int iconResId = companion.getFromCreditCardType(paymentCardType, boolIsDisneyVisaComplianceArtUpdateEnabled.booleanValue()).getIconResId();
                boolean z = iconResId > 0;
                if (z) {
                    this.creditCardTypeImageView.setImageResource(iconResId);
                } else {
                    if (z) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.creditCardTypeImageView.setImageDrawable(null);
                }
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final void setCreditCardText(OrderDetailPaymentSummaryRecyclerModel model) throws NoWhenBranchMatchedException {
            String str;
            TextView textView = this.creditCardDetailTextView;
            String creditCardLastFourDigit = model.getCreditCardLastFourDigit();
            boolean z = creditCardLastFourDigit == null || creditCardLastFourDigit.length() == 0;
            if (z) {
                str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                Function1 endingIn = model.getCopyModel().getEndingIn();
                String creditCardLastFourDigit2 = model.getCreditCardLastFourDigit();
                Intrinsics.checkNotNullExpressionValue(creditCardLastFourDigit2, "getCreditCardLastFourDigit(...)");
                str = (String) endingIn.invoke(creditCardLastFourDigit2);
            }
            textView.setText(str);
        }

        private final void setStoredValueCardLogo(TotalWithPayments totalWithPayments, View svcItem) {
            ImageView imageView = (ImageView) svcItem.findViewById(R.id.opp_dine_svc_image);
            String paymentType = totalWithPayments.getPaymentType();
            if (Intrinsics.areEqual(paymentType, "disney_gift_card")) {
                Picasso.get().load(getStoredValueCardLogo(totalWithPayments.getPaymentType())).into(imageView);
            } else if (Intrinsics.areEqual(paymentType, "disney_rewards_card")) {
                imageView.setImageResource(R.drawable.opp_drrc_icon);
            }
        }

        private final void setStoredValueCardText(TotalWithPayments totalWithPayments, View svcItem, OrderDetailPaymentCopyModel copyModel) {
            String lastFourDigits;
            ((TextView) svcItem.findViewById(R.id.opp_dine_svc_label)).setText(getStoredValueCardText(totalWithPayments, copyModel));
            TextView textView = (TextView) svcItem.findViewById(R.id.opp_dine_svc_number);
            PaymentCard paymentCard = totalWithPayments.getPaymentCard();
            if (paymentCard == null || (lastFourDigits = paymentCard.getLastFourDigits()) == null) {
                lastFourDigits = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            textView.setText(lastFourDigits);
        }

        private final void showApplePay(OrderDetailPaymentSummaryRecyclerModel model) {
            ViewExtensionKt.setAsVisible(this.creditCardDetailContainer);
            setApplePayText(model);
            setApplePayLogo();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final void showCreditCard(OrderDetailPaymentSummaryRecyclerModel model) throws NoWhenBranchMatchedException {
            ViewExtensionKt.setAsVisible(this.creditCardDetailContainer);
            setCreditCardText(model);
            setCreditCardLogo(model);
        }

        private final void showSvcInfo(TotalWithPayments totalWithPayments, OrderDetailPaymentCopyModel copyModel) {
            View viewInflate = LayoutInflater.from(this.header.getContext()).inflate(this.this$0.getSvcDetailLayoutId(), (ViewGroup) this.container, false);
            Intrinsics.checkNotNull(viewInflate);
            setStoredValueCardText(totalWithPayments, viewInflate, copyModel);
            setStoredValueCardLogo(totalWithPayments, viewInflate);
            this.svcDetailContainer.addView(viewInflate);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(@NotNull OrderDetailPaymentSummaryRecyclerModel model) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(model, "model");
            OrderDetailPaymentCopyModel copyModel = model.getCopyModel();
            if (copyModel != null) {
                this.header.setText(copyModel.getTitle());
                TextView textView = this.orderDateTextView;
                Function1 placedOn = copyModel.getPlacedOn();
                String orderDate = model.getOrderDate();
                Intrinsics.checkNotNullExpressionValue(orderDate, "getOrderDate(...)");
                textView.setText((CharSequence) placedOn.invoke(orderDate));
            }
            boolean zHasCreditCardPayment = model.hasCreditCardPayment();
            if (zHasCreditCardPayment) {
                boolean zIsCreditCardApplePay = model.isCreditCardApplePay();
                if (zIsCreditCardApplePay) {
                    showApplePay(model);
                } else {
                    if (zIsCreditCardApplePay) {
                        throw new NoWhenBranchMatchedException();
                    }
                    showCreditCard(model);
                }
            } else {
                if (zHasCreditCardPayment) {
                    throw new NoWhenBranchMatchedException();
                }
                hideCreditCard();
            }
            if (!model.hasSvcPayment().booleanValue()) {
                hideSvcInfo();
                return;
            }
            List<TotalWithPayments> svcPayments = model.getSvcPayments();
            Intrinsics.checkNotNullExpressionValue(svcPayments, "getSvcPayments(...)");
            for (TotalWithPayments totalWithPayments : svcPayments) {
                Intrinsics.checkNotNull(totalWithPayments);
                OrderDetailPaymentCopyModel copyModel2 = model.getCopyModel();
                Intrinsics.checkNotNullExpressionValue(copyModel2, "getCopyModel(...)");
                showSvcInfo(totalWithPayments, copyModel2);
            }
        }

        @NotNull
        public final LinearLayout getContainer() {
            return this.container;
        }

        @NotNull
        public final View getCreditCardDetailContainer() {
            return this.creditCardDetailContainer;
        }

        @NotNull
        public final String getCreditCardDetailText() {
            return this.creditCardDetailTextView.getText().toString();
        }

        @NotNull
        public final String getCreditCardName() {
            String name;
            CreditCardUtils.CreditCardType creditCardType = this.ccType;
            return (creditCardType == null || (name = creditCardType.getName()) == null) ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : name;
        }

        @NotNull
        public final TextView getHeader() {
            return this.header;
        }

        @NotNull
        public final String getStoredValueCardText(@NotNull TotalWithPayments totalWithPayments, @NotNull OrderDetailPaymentCopyModel copyModel) {
            Intrinsics.checkNotNullParameter(totalWithPayments, "totalWithPayments");
            Intrinsics.checkNotNullParameter(copyModel, "copyModel");
            String paymentType = totalWithPayments.getPaymentType();
            if (Intrinsics.areEqual(paymentType, "disney_gift_card")) {
                return copyModel.getDisneyGiftCard();
            }
            return Intrinsics.areEqual(paymentType, "disney_rewards_card") ? copyModel.getDisneyRewardsCard() : FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }

        @NotNull
        public final ViewGroup getSvcDetailContainer() {
            return this.svcDetailContainer;
        }

        public final void setStoreValueCardContentDescription$opp_dine_ui_release(@NotNull List<? extends CharSequence> accessibilityLabels) {
            Intrinsics.checkNotNullParameter(accessibilityLabels, "accessibilityLabels");
            int i = 0;
            for (Object obj : x0.a(this.svcDetailContainer)) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ((View) obj).setContentDescription(accessibilityLabels.get(i));
                i = i2;
            }
        }
    }

    public abstract int getLayoutId();

    public abstract int getSvcDetailLayoutId();

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull OrderDetailPaymentSummaryRecyclerModel item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
