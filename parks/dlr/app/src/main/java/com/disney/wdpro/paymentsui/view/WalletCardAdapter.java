package com.disney.wdpro.paymentsui.view;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DisplayCardComparator;
import com.disney.wdpro.paymentsui.utils.DisplayCardExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005VWXYZB\u0082\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00070\u0005\u0012:\u0010\u0011\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00070\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001d\u001a\u00020\t2\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u001aj\b\u0012\u0004\u0012\u00020\u0006`\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b \u0010\u0019J\u0015\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0006¢\u0006\u0004\b%\u0010#J\u0015\u0010&\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0006¢\u0006\u0004\b&\u0010#J\u0015\u0010'\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0006¢\u0006\u0004\b'\u0010#J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060(¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060(¢\u0006\u0004\b-\u0010*J\u0013\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060(¢\u0006\u0004\b.\u0010*J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060(¢\u0006\u0004\b/\u0010*J\u0013\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060(¢\u0006\u0004\b0\u0010*J\u001f\u00105\u001a\u00020\u00022\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u000203H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002032\u0006\u00109\u001a\u000203H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u00022\u0006\u00109\u001a\u000203H\u0016¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010?R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010@R/\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010@RH\u0010\u0011\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010F\u001a\b\u0012\u0004\u0012\u00020E0(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR6\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00060(2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00060(8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010G\u001a\u0004\bJ\u0010*\"\u0004\bK\u0010LR(\u0010M\u001a\u0004\u0018\u00010\u00062\b\u0010H\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010,R(\u0010P\u001a\u0004\u0018\u00010\u00062\b\u0010H\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bP\u0010N\u001a\u0004\bQ\u0010,RD\u0010R\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u001aj\b\u0012\u0004\u0012\u00020\u0006`\u001b2\u0016\u0010H\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u001aj\b\u0012\u0004\u0012\u00020\u0006`\u001b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U¨\u0006["}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "", "headerText", "Lkotlin/Function1;", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "", "onCardClicked", "", "Lkotlin/ParameterName;", "name", "isValidSelection", "onSelectionChanged", "Lkotlin/Function2;", "selectedCredit", "selectedRewards", "onAddPaymentMethodClickListener", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "updateItemsList", "()V", "notifyCardSelected", "rewardsCard", "isValidRewardsCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "giftCards", "isValidGift", "(Ljava/util/ArrayList;)Z", "creditCard", "isValidCreditCard", "card", "prependCardToList", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "displayCard", "setSelectedWalletCreditCard", "setSelectedWalletRewardsCard", "setSelectedWalletGiftCard", "", "getNonSelectedGiftCards", "()Ljava/util/List;", "getNonSelectedRewardsCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "getNonSelectedCreditCards", "getAllCreditCards", "getNonSelectedPaymentMethods", "getSelectedPaymentMethods", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "Landroid/content/Context;", "context", "Landroid/content/Context;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item;", "itemList", "Ljava/util/List;", "value", "walletCardList", "getWalletCardList", "setWalletCardList", "(Ljava/util/List;)V", "selectedCreditCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "getSelectedCreditCard", "selectedRewardsCard", "getSelectedRewardsCard", "selectedGiftCards", "Ljava/util/ArrayList;", "getSelectedGiftCards", "()Ljava/util/ArrayList;", "Item", "HeaderViewHolder", "FooterViewHolder", "DpayViewHolder", "WalletCardViewHolder", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletCardAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletCardAdapter.kt\ncom/disney/wdpro/paymentsui/view/WalletCardAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,490:1\n774#2:491\n865#2,2:492\n1563#2:494\n1634#2,3:495\n774#2:498\n865#2,2:499\n295#2,2:501\n774#2:503\n865#2,2:504\n774#2:506\n865#2,2:507\n774#2:509\n865#2,2:510\n*S KotlinDebug\n*F\n+ 1 WalletCardAdapter.kt\ncom/disney/wdpro/paymentsui/view/WalletCardAdapter\n*L\n64#1:491\n64#1:492,2\n93#1:494\n93#1:495,3\n99#1:498\n99#1:499,2\n101#1:501,2\n103#1:503\n103#1:504,2\n105#1:506\n105#1:507,2\n107#1:509\n107#1:510,2\n*E\n"})
public final class WalletCardAdapter extends RecyclerView.h<RecyclerView.g0> {
    private Context context;

    @NotNull
    private final String headerText;

    @NotNull
    private List<? extends Item> itemList;

    @NotNull
    private final Function2<DisplayCard, DisplayCard, Unit> onAddPaymentMethodClickListener;

    @NotNull
    private final Function1<DisplayCard, Unit> onCardClicked;

    @NotNull
    private final Function1<Boolean, Unit> onSelectionChanged;

    @Nullable
    private DisplayCard selectedCreditCard;

    @NotNull
    private ArrayList<DisplayCard> selectedGiftCards;

    @Nullable
    private DisplayCard selectedRewardsCard;

    @NotNull
    private List<DisplayCard> walletCardList;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b¦\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$DpayViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lz9/a;", "cardBinding", "<init>", "(Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;Lz9/a;)V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public abstract class DpayViewHolder extends RecyclerView.g0 {
        final /* synthetic */ WalletCardAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DpayViewHolder(@NotNull WalletCardAdapter walletCardAdapter, z9.a aVar) {
            super(aVar.getRoot());
            Intrinsics.checkNotNullParameter(aVar, "cardBinding");
            this.this$0 = walletCardAdapter;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$FooterViewHolder;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$DpayViewHolder;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;", "Lrm/b0;", "cardBinding", "<init>", "(Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;Lrm/b0;)V", "", "bind", "()V", "footerBinding", "Lrm/b0;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class FooterViewHolder extends DpayViewHolder {

        @NotNull
        private rm.b0 footerBinding;
        final /* synthetic */ WalletCardAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FooterViewHolder(@NotNull WalletCardAdapter walletCardAdapter, rm.b0 b0Var) {
            super(walletCardAdapter, b0Var);
            Intrinsics.checkNotNullParameter(b0Var, "cardBinding");
            this.this$0 = walletCardAdapter;
            this.footerBinding = b0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(WalletCardAdapter walletCardAdapter, View view) {
            walletCardAdapter.onAddPaymentMethodClickListener.invoke(walletCardAdapter.getSelectedCreditCard(), walletCardAdapter.getSelectedRewardsCard());
        }

        public final void bind() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.topMargin = 35;
            this.footerBinding.b().setLayoutParams(marginLayoutParams);
            TextView textView = this.footerBinding.addNewAddressText;
            Context context = this.this$0.context;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            textView.setText(PaymentCopyTextKt.paymentCopy(context, "payment_add_a_payment_method"));
            LinearLayout linearLayoutB = this.footerBinding.b();
            Context context3 = this.this$0.context;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                context2 = context3;
            }
            linearLayoutB.setContentDescription(PaymentCopyTextKt.paymentCopy(context2, "payment_add_a_payment_method_button"));
            LinearLayout linearLayoutB2 = this.footerBinding.b();
            final WalletCardAdapter walletCardAdapter = this.this$0;
            linearLayoutB2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.e0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalletCardAdapter.FooterViewHolder.bind$lambda$0(walletCardAdapter, view);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$HeaderViewHolder;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$DpayViewHolder;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;", "Lrm/c0;", "cardBinding", "<init>", "(Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;Lrm/c0;)V", "", "bind", "()V", "binding", "Lrm/c0;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class HeaderViewHolder extends DpayViewHolder {

        @NotNull
        private rm.c0 binding;
        final /* synthetic */ WalletCardAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderViewHolder(@NotNull WalletCardAdapter walletCardAdapter, rm.c0 c0Var) {
            super(walletCardAdapter, c0Var);
            Intrinsics.checkNotNullParameter(c0Var, "cardBinding");
            this.this$0 = walletCardAdapter;
            this.binding = c0Var;
        }

        public final void bind() {
            this.binding.headerText.setText(this.this$0.headerText);
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item;", "", "<init>", "()V", "Card", "Header", "Footer", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item$Card;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item$Footer;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item$Header;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class Item {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item$Card;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item;", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "<init>", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "getDisplayCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Card extends Item {

            @NotNull
            private final DisplayCard displayCard;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Card(@NotNull DisplayCard displayCard) {
                super(null);
                Intrinsics.checkNotNullParameter(displayCard, "displayCard");
                this.displayCard = displayCard;
            }

            public static /* synthetic */ Card copy$default(Card card, DisplayCard displayCard, int i, Object obj) {
                if ((i & 1) != 0) {
                    displayCard = card.displayCard;
                }
                return card.copy(displayCard);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final DisplayCard getDisplayCard() {
                return this.displayCard;
            }

            @NotNull
            public final Card copy(@NotNull DisplayCard displayCard) {
                Intrinsics.checkNotNullParameter(displayCard, "displayCard");
                return new Card(displayCard);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Card) && Intrinsics.areEqual(this.displayCard, ((Card) other).displayCard);
            }

            @NotNull
            public final DisplayCard getDisplayCard() {
                return this.displayCard;
            }

            public int hashCode() {
                return this.displayCard.hashCode();
            }

            @NotNull
            public String toString() {
                return "Card(displayCard=" + this.displayCard + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item$Footer;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Footer extends Item {

            @NotNull
            public static final Footer INSTANCE = new Footer();

            private Footer() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item$Header;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item;", "<init>", "()V", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Header extends Item {

            @NotNull
            public static final Header INSTANCE = new Header();

            private Header() {
                super(null);
            }
        }

        public /* synthetic */ Item(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Item() {
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\rJ'\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u0019R\"\u0010\u001b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010\u0013¨\u0006 "}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$WalletCardViewHolder;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$DpayViewHolder;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;", "Lrm/z;", "cardBinding", "<init>", "(Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;Lrm/z;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCard", "Landroid/content/Context;", "context", "", "bindCreditCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Lrm/z;Landroid/content/Context;)V", "addBillingAddress", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Lrm/z;)V", "bindRewardsCard", "bindGiftCard", "initializeViews", "(Lrm/z;)V", "bind", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;Landroid/content/Context;)V", "", "isCardSelected", "handleGiftClick", "(ZLcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "handleRewardClick", "binding", "Lrm/z;", "getBinding", "()Lrm/z;", "setBinding", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class WalletCardViewHolder extends DpayViewHolder {

        @NotNull
        private rm.z binding;
        final /* synthetic */ WalletCardAdapter this$0;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[IssuerNameEnum.values().length];
                try {
                    iArr[IssuerNameEnum.SV.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[IssuerNameEnum.GC.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WalletCardViewHolder(@NotNull WalletCardAdapter walletCardAdapter, rm.z zVar) {
            super(walletCardAdapter, zVar);
            Intrinsics.checkNotNullParameter(zVar, "cardBinding");
            this.this$0 = walletCardAdapter;
            this.binding = zVar;
        }

        private final void addBillingAddress(DisplayCard displayCard, rm.z cardBinding) {
            cardBinding.defaultCardImageView.setVisibility(8);
            if (displayCard.getDetails().getType() == CardTypeEnum.REWARDS_CARD || displayCard.getDetails().getType() == CardTypeEnum.GIFT_CARD || displayCard.getDetails().getBillingAddress() == null) {
                cardBinding.cardAddressLine1.setVisibility(8);
                cardBinding.cardAddressCity.setVisibility(8);
                cardBinding.cardAddressLineState.setVisibility(8);
                cardBinding.cardAddressComma.setVisibility(8);
                cardBinding.cardAddressLineZip.setVisibility(8);
                return;
            }
            cardBinding.cardAddressLine1.setText(displayCard.getDetails().getBillingAddress().getAddressLine1());
            String addressLine2 = displayCard.getDetails().getBillingAddress().getAddressLine2();
            if (addressLine2 != null) {
                cardBinding.cardAddressLine2.setText(addressLine2);
                cardBinding.cardAddressLine2.setVisibility(0);
            }
            cardBinding.cardAddressCity.setText(displayCard.getDetails().getBillingAddress().getCity());
            cardBinding.cardAddressLineState.setText(displayCard.getDetails().getBillingAddress().getStateProvince());
            cardBinding.cardAddressLineZip.setText(displayCard.getDetails().getBillingAddress().getPostalCode());
            if (!StringsKt.equals(displayCard.getDetails().getBillingAddress().getCountry(), PaymentsConstants.US, true) || CardValidator.INSTANCE.getFinancialSettingsHelper().getDisplayCountry()) {
                TextView textView = cardBinding.cardAddressCountry;
                CardValidator cardValidator = CardValidator.INSTANCE;
                Address billingAddress = displayCard.getDetails().getBillingAddress();
                Intrinsics.checkNotNullExpressionValue(billingAddress, "getBillingAddress(...)");
                textView.setText(cardValidator.findCountryName(billingAddress));
                textView.setVisibility(0);
            }
        }

        private final void bindCreditCard(final DisplayCard displayCard, rm.z cardBinding, Context context) {
            final WalletCardAdapter walletCardAdapter = this.this$0;
            cardBinding.walletCardRadioButton.setVisibility(0);
            cardBinding.walletGiftCardCheckBox.setVisibility(8);
            initializeViews(cardBinding);
            cardBinding.defaultCardImageView.setVisibility(displayCard.getDetails().isWalletDefault() ? 0 : 8);
            if (DisplayCardExtensionsKt.isDvicCard(displayCard.getDetails())) {
                ImageView imageView = cardBinding.issuerImageView;
                Intrinsics.checkNotNullExpressionValue(imageView, "issuerImageView");
                String cardArtName = displayCard.getCardArtName();
                if (cardArtName == null) {
                    cardArtName = PaymentsConstants.DVIS;
                }
                String creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
                if (creditCardImageUrlForDvicCard == null) {
                    creditCardImageUrlForDvicCard = CardValidator.INSTANCE.getCardImages("m").get(PaymentsConstants.DVIS);
                }
                ImageDownloaderUtilKt.getIcon(imageView, creditCardImageUrlForDvicCard);
                cardBinding.issuerImageView.setContentDescription(PaymentCopyTextKt.paymentCopy(context, "payment_save_dvic_header_content"));
                cardBinding.cardIssuerName.setText(PaymentCopyTextKt.paymentCopyAsHtml(context, "payment_save_dvic_header", new Object[0]));
            } else {
                ImageView imageView2 = cardBinding.issuerImageView;
                Intrinsics.checkNotNullExpressionValue(imageView2, "issuerImageView");
                ImageDownloaderUtilKt.getIcon(imageView2, CardHelperKt.getCreditCardImageUrlForSavedCard(displayCard));
                String creditCardImageDescription = CardHelperKt.getCreditCardImageDescription(displayCard);
                if (creditCardImageDescription != null) {
                    cardBinding.issuerImageView.setContentDescription(Intrinsics.areEqual(creditCardImageDescription, "payment_save_dvic_header") ? PaymentCopyTextKt.paymentCopy(context, "payment_save_dvic_header_content") : PaymentCopyTextKt.paymentCopy(context, creditCardImageDescription));
                }
                if (displayCard.isDisneyVisa()) {
                    cardBinding.cardIssuerName.setText(PaymentCopyTextKt.paymentCopyAsHtml(context, "payment_save_dvic_header", new Object[0]));
                } else {
                    TextView textView = cardBinding.cardIssuerName;
                    RelativeLayout relativeLayoutB = cardBinding.b();
                    Intrinsics.checkNotNullExpressionValue(relativeLayoutB, "getRoot(...)");
                    textView.setText(CardHelperKt.getIssuerName(relativeLayoutB, displayCard));
                }
            }
            RelativeLayout relativeLayoutB2 = cardBinding.b();
            Intrinsics.checkNotNullExpressionValue(relativeLayoutB2, "getRoot(...)");
            String creditCardTokenizedNumberWithExpirationDate = CardHelperKt.getCreditCardTokenizedNumberWithExpirationDate(relativeLayoutB2, displayCard);
            CardValidator cardValidator = CardValidator.INSTANCE;
            boolean zValidateExpirationDate = cardValidator.validateExpirationDate(displayCard.getDetails().getExprDate());
            if (zValidateExpirationDate) {
                cardBinding.cardSecondaryInformation.setText(creditCardTokenizedNumberWithExpirationDate);
            } else {
                int iIndexOf$default = StringsKt.indexOf$default(creditCardTokenizedNumberWithExpirationDate, PaymentCopyTextKt.paymentCopy(context, "payment_item_wallet_expiry_date_prefix"), 0, false, 6, (Object) null);
                int length = creditCardTokenizedNumberWithExpirationDate.length();
                TextView textView2 = cardBinding.cardSecondaryInformation;
                SpannableString spannableString = new SpannableString(creditCardTokenizedNumberWithExpirationDate);
                spannableString.setSpan(new StyleSpan(1), iIndexOf$default, length, 18);
                spannableString.setSpan(new ForegroundColorSpan(androidx.core.content.a.getColor(((RecyclerView.g0) this).itemView.getContext(), com.disney.wdpro.b.payment_red_error_message)), iIndexOf$default, length, 18);
                textView2.setText(spannableString);
            }
            addBillingAddress(displayCard, cardBinding);
            final boolean zAreEqual = Intrinsics.areEqual(displayCard, walletCardAdapter.getSelectedCreditCard());
            if (zAreEqual && !zValidateExpirationDate) {
                cardBinding.expiryDateErrorMessage.setVisibility(0);
            } else if (!cardValidator.validateAddress(displayCard.getDetails().getBillingAddress()) && zValidateExpirationDate) {
                cardBinding.invalidAddressErrorMessage.setVisibility(0);
            }
            cardBinding.cardHolderName.setText(displayCard.getDetails().getCardholderName());
            cardBinding.walletCardRadioButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalletCardAdapter.WalletCardViewHolder.bindCreditCard$lambda$0$2(walletCardAdapter, zAreEqual, displayCard, view);
                }
            });
            cardBinding.walletCardRadioButton.setChecked(zAreEqual);
            cardBinding.walletItemContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalletCardAdapter.WalletCardViewHolder.bindCreditCard$lambda$0$3(walletCardAdapter, zAreEqual, displayCard, view);
                }
            });
            cardBinding.cardEditCarrot.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.k0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalletCardAdapter.WalletCardViewHolder.bindCreditCard$lambda$0$4(walletCardAdapter, displayCard, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindCreditCard$lambda$0$2(WalletCardAdapter walletCardAdapter, boolean z, DisplayCard displayCard, View view) {
            if (z) {
                displayCard = null;
            }
            walletCardAdapter.selectedCreditCard = displayCard;
            walletCardAdapter.notifyCardSelected();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindCreditCard$lambda$0$3(WalletCardAdapter walletCardAdapter, boolean z, DisplayCard displayCard, View view) {
            if (z) {
                displayCard = null;
            }
            walletCardAdapter.selectedCreditCard = displayCard;
            walletCardAdapter.notifyCardSelected();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindCreditCard$lambda$0$4(WalletCardAdapter walletCardAdapter, DisplayCard displayCard, View view) {
            walletCardAdapter.onCardClicked.invoke(displayCard);
        }

        private final void bindGiftCard(final DisplayCard displayCard, rm.z cardBinding, Context context) {
            final WalletCardAdapter walletCardAdapter = this.this$0;
            cardBinding.walletCardRadioButton.setVisibility(8);
            cardBinding.walletGiftCardCheckBox.setVisibility(0);
            initializeViews(cardBinding);
            String nickname = displayCard.getDetails().getNickname();
            if (nickname != null) {
                cardBinding.cardIssuerName.setText(nickname);
            } else {
                cardBinding.cardIssuerName.setText(PaymentCopyTextKt.paymentCopy(context, "payment_disney_gift_card"));
                Unit unit = Unit.INSTANCE;
            }
            cardBinding.cardHolderName.setVisibility(8);
            ImageView imageView = cardBinding.issuerImageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "issuerImageView");
            ImageDownloaderUtilKt.getIcon(imageView, CardHelperKt.getGiftCardIconUrl());
            cardBinding.issuerImageView.setContentDescription(PaymentCopyTextKt.paymentCopy(context, "payment_disney_gift_card"));
            addBillingAddress(displayCard, cardBinding);
            final boolean zContains = walletCardAdapter.getSelectedGiftCards().contains(displayCard);
            cardBinding.cardAddressLine1.setVisibility(0);
            if (zContains) {
                String points = CardHelperKt.formatPoints(displayCard.getAppliedAmount());
                cardBinding.cardAddressLine1.setText(PaymentCopyTextKt.paymentCopy(context, "payment_applied_points", "$" + points));
            } else {
                String points2 = CardHelperKt.formatPoints(displayCard.getBalance());
                cardBinding.cardAddressLine1.setText(PaymentCopyTextKt.paymentCopy(context, "payment_available_points", "$" + points2));
            }
            cardBinding.walletGiftCardCheckBox.setChecked(zContains);
            cardBinding.walletGiftCardCheckBox.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.l0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.handleGiftClick(zContains, displayCard);
                }
            });
            cardBinding.walletItemContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.m0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.handleGiftClick(zContains, displayCard);
                }
            });
            cardBinding.cardEditCarrot.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.n0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalletCardAdapter.WalletCardViewHolder.bindGiftCard$lambda$0$4(walletCardAdapter, displayCard, view);
                }
            });
            cardBinding.cardSecondaryInformation.setText(displayCard.getDisplayNumber());
            if (zContains && displayCard.getBalance() == 0.0d) {
                cardBinding.rewardsCardErrorMessage.setVisibility(0);
                cardBinding.cardSecondaryInformation.setTextColor(androidx.core.content.a.getColor(context, com.disney.wdpro.b.payment_red_error_message));
                cardBinding.rewardsCardErrorNormalText.setText(PaymentCopyTextKt.paymentCopy(context, "payment_no_points_on_the_card"));
                cardBinding.rewardsCardErrorBoldText.setText(PaymentCopyTextKt.paymentCopy(context, "payment_please_remove_or_select_a_new"));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindGiftCard$lambda$0$4(WalletCardAdapter walletCardAdapter, DisplayCard displayCard, View view) {
            walletCardAdapter.onCardClicked.invoke(displayCard);
        }

        private final void bindRewardsCard(final DisplayCard displayCard, rm.z cardBinding, Context context) {
            final WalletCardAdapter walletCardAdapter = this.this$0;
            cardBinding.walletCardRadioButton.setVisibility(0);
            cardBinding.walletGiftCardCheckBox.setVisibility(8);
            initializeViews(cardBinding);
            cardBinding.cardHolderName.setVisibility(8);
            ImageView imageView = cardBinding.issuerImageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "issuerImageView");
            ImageDownloaderUtilKt.getIcon(imageView, CardHelperKt.getRewardsCardIconUrl());
            cardBinding.issuerImageView.setContentDescription(PaymentCopyTextKt.paymentCopy(context, "payment_rewards_card"));
            cardBinding.cardIssuerName.setText(PaymentCopyTextKt.paymentCopy(context, "payment_rewards_card_with_line_break"));
            addBillingAddress(displayCard, cardBinding);
            final boolean zAreEqual = Intrinsics.areEqual(displayCard, walletCardAdapter.getSelectedRewardsCard());
            cardBinding.cardAddressLine1.setVisibility(0);
            if (zAreEqual) {
                cardBinding.cardAddressLine1.setText(PaymentCopyTextKt.paymentCopy(context, "payment_applied_points", CardHelperKt.formatPoints(displayCard.getAppliedAmount())));
            } else {
                cardBinding.cardAddressLine1.setText(PaymentCopyTextKt.paymentCopy(context, "payment_available_points", CardHelperKt.formatPoints(displayCard.getBalance())));
            }
            cardBinding.walletCardRadioButton.setChecked(zAreEqual);
            cardBinding.walletCardRadioButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.f0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.handleRewardClick(zAreEqual, displayCard);
                }
            });
            cardBinding.walletItemContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.g0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.handleRewardClick(zAreEqual, displayCard);
                }
            });
            cardBinding.cardEditCarrot.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.h0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WalletCardAdapter.WalletCardViewHolder.bindRewardsCard$lambda$0$2(walletCardAdapter, displayCard, view);
                }
            });
            TextView textView = cardBinding.cardSecondaryInformation;
            RelativeLayout relativeLayoutB = cardBinding.b();
            Intrinsics.checkNotNullExpressionValue(relativeLayoutB, "getRoot(...)");
            textView.setText(CardHelperKt.getCreditCardTokenizedNumber(relativeLayoutB, displayCard));
            if (zAreEqual && displayCard.getBalance() == 0.0d) {
                cardBinding.rewardsCardErrorMessage.setVisibility(0);
                cardBinding.cardSecondaryInformation.setTextColor(androidx.core.content.a.getColor(context, com.disney.wdpro.b.payment_red_error_message));
                cardBinding.rewardsCardErrorNormalText.setText(PaymentCopyTextKt.paymentCopy(context, "payment_no_points_on_the_card"));
                cardBinding.rewardsCardErrorBoldText.setText(PaymentCopyTextKt.paymentCopy(context, "payment_please_remove_or_select_a_new"));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindRewardsCard$lambda$0$2(WalletCardAdapter walletCardAdapter, DisplayCard displayCard, View view) {
            walletCardAdapter.onCardClicked.invoke(displayCard);
        }

        private final void initializeViews(rm.z cardBinding) {
            WalletCardAdapter walletCardAdapter = this.this$0;
            cardBinding.defaultCardImageView.setVisibility(8);
            cardBinding.expiryDateErrorMessage.setVisibility(8);
            cardBinding.invalidAddressErrorMessage.setVisibility(8);
            cardBinding.rewardsCardErrorMessage.setVisibility(8);
            cardBinding.cardHolderName.setVisibility(0);
            cardBinding.cardSecondaryInformation.setVisibility(0);
            TextView textView = cardBinding.cardSecondaryInformation;
            Context context = walletCardAdapter.context;
            Context context2 = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            textView.setTextColor(androidx.core.content.a.getColor(context, com.disney.wdpro.b.payment_dark_label));
            TextView textView2 = cardBinding.walletDefaultBadgeLabel;
            Context context3 = walletCardAdapter.context;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            textView2.setText(PaymentCopyTextKt.paymentCopy(context3, "payment_default_text"));
            TextView textView3 = cardBinding.walletCardExpiryErrorPrimary;
            Context context4 = walletCardAdapter.context;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            textView3.setText(PaymentCopyTextKt.paymentCopy(context4, "payment_item_wallet_card_expired_error_message"));
            TextView textView4 = cardBinding.walletCardExpiryErrorSuggestion;
            Context context5 = walletCardAdapter.context;
            if (context5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context5 = null;
            }
            textView4.setText(PaymentCopyTextKt.paymentCopy(context5, "payment_item_wallet_card_expired_suggestion_message"));
            TextView textView5 = cardBinding.walletCardAddressErrorPrimary;
            Context context6 = walletCardAdapter.context;
            if (context6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context6 = null;
            }
            textView5.setText(PaymentCopyTextKt.paymentCopy(context6, "payment_item_wallet_card_address_error_message"));
            TextView textView6 = cardBinding.walletCardAddressErrorSuggestion;
            Context context7 = walletCardAdapter.context;
            if (context7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context7 = null;
            }
            textView6.setText(PaymentCopyTextKt.paymentCopy(context7, "payment_item_wallet_card_address_suggestion_message"));
            ImageView imageView = cardBinding.cardEditCarrot;
            Context context8 = walletCardAdapter.context;
            if (context8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            } else {
                context2 = context8;
            }
            imageView.setContentDescription(PaymentCopyTextKt.paymentCopy(context2, "payment_edit_header"));
        }

        public final void bind(@NotNull DisplayCard displayCard, @NotNull Context context) {
            Intrinsics.checkNotNullParameter(displayCard, "displayCard");
            Intrinsics.checkNotNullParameter(context, "context");
            IssuerNameEnum issuer = displayCard.getIssuer();
            int i = issuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()];
            if (i == 1) {
                bindRewardsCard(displayCard, this.binding, context);
            } else if (i != 2) {
                bindCreditCard(displayCard, this.binding, context);
            } else {
                bindGiftCard(displayCard, this.binding, context);
            }
        }

        @NotNull
        public final rm.z getBinding() {
            return this.binding;
        }

        public final void handleGiftClick(boolean isCardSelected, @NotNull DisplayCard displayCard) {
            Intrinsics.checkNotNullParameter(displayCard, "displayCard");
            if (!isCardSelected) {
                this.this$0.setSelectedWalletGiftCard(displayCard);
                return;
            }
            if (!DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getAppliedAmount()))) {
                displayCard.setOriginalAmountOnCard(displayCard.getAppliedAmount());
            }
            displayCard.setAppliedAmount(0.0d);
            this.this$0.getSelectedGiftCards().remove(displayCard);
            this.this$0.notifyCardSelected();
        }

        public final void handleRewardClick(boolean isCardSelected, @NotNull DisplayCard displayCard) {
            Intrinsics.checkNotNullParameter(displayCard, "displayCard");
            if (!isCardSelected) {
                this.this$0.setSelectedWalletRewardsCard(displayCard);
                return;
            }
            if (!DoubleExtensionsKt.isNotPositive(Double.valueOf(displayCard.getAppliedAmount()))) {
                displayCard.setOriginalAmountOnCard(displayCard.getAppliedAmount());
            }
            displayCard.setAppliedAmount(0.0d);
            this.this$0.selectedRewardsCard = null;
            this.this$0.notifyCardSelected();
        }

        public final void setBinding(@NotNull rm.z zVar) {
            Intrinsics.checkNotNullParameter(zVar, "<set-?>");
            this.binding = zVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WalletCardAdapter(@NotNull String str, @NotNull Function1<? super DisplayCard, Unit> function1, @NotNull Function1<? super Boolean, Unit> function2, @NotNull Function2<? super DisplayCard, ? super DisplayCard, Unit> function3) {
        Intrinsics.checkNotNullParameter(str, "headerText");
        Intrinsics.checkNotNullParameter(function1, "onCardClicked");
        Intrinsics.checkNotNullParameter(function2, "onSelectionChanged");
        Intrinsics.checkNotNullParameter(function3, "onAddPaymentMethodClickListener");
        this.headerText = str;
        this.onCardClicked = function1;
        this.onSelectionChanged = function2;
        this.onAddPaymentMethodClickListener = function3;
        this.itemList = CollectionsKt.listOf(new Item[]{Item.Header.INSTANCE, Item.Footer.INSTANCE});
        this.walletCardList = CollectionsKt.emptyList();
        this.selectedGiftCards = new ArrayList<>();
    }

    private final boolean isValidCreditCard(DisplayCard creditCard) {
        if (creditCard == null) {
            return false;
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        CardDetails details = creditCard.getDetails();
        if (!cardValidator.validateExpirationDate(details != null ? details.getExprDate() : null)) {
            return false;
        }
        CardDetails details2 = creditCard.getDetails();
        return cardValidator.validateAddress(details2 != null ? details2.getBillingAddress() : null);
    }

    private final boolean isValidGift(ArrayList<DisplayCard> giftCards) {
        Iterator<DisplayCard> it = giftCards.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        boolean z = true;
        while (it.hasNext()) {
            DisplayCard next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (DoubleExtensionsKt.isNotPositive(Double.valueOf(next.getBalance()))) {
                z = false;
            }
        }
        return z;
    }

    private final boolean isValidRewardsCard(DisplayCard rewardsCard) {
        return rewardsCard != null && rewardsCard.getBalance() > 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyCardSelected() {
        DisplayCard displayCard = this.selectedCreditCard;
        DisplayCard displayCard2 = this.selectedRewardsCard;
        this.onSelectionChanged.invoke(Boolean.valueOf((displayCard == null && isValidRewardsCard(displayCard2)) || (displayCard2 == null && isValidCreditCard(displayCard)) || (isValidCreditCard(displayCard) && isValidRewardsCard(displayCard2))));
        notifyDataSetChanged();
    }

    private final void updateItemsList() {
        List<? extends Item> listEmptyList = this.headerText.length() == 0 ? CollectionsKt.emptyList() : CollectionsKt.listOf(Item.Header.INSTANCE);
        this.itemList = listEmptyList;
        List<? extends Item> list = listEmptyList;
        List listSortedWith = CollectionsKt.sortedWith(this.walletCardList, new DisplayCardComparator(false, 1, null));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(new Item.Card((DisplayCard) it.next()));
        }
        this.itemList = CollectionsKt.plus(CollectionsKt.plus(list, arrayList), CollectionsKt.listOf(Item.Footer.INSTANCE));
        notifyDataSetChanged();
    }

    @NotNull
    public final List<DisplayCard> getAllCreditCards() {
        List<DisplayCard> list = this.walletCardList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            DisplayCard displayCard = (DisplayCard) obj;
            if (displayCard.getIssuer() != IssuerNameEnum.SV && displayCard.getIssuer() != IssuerNameEnum.GC) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public int getItemCount() {
        return this.itemList.size();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public int getItemViewType(int position) throws NoWhenBranchMatchedException {
        Item item = this.itemList.get(position);
        if (item instanceof Item.Header) {
            return 0;
        }
        if (item instanceof Item.Card) {
            return 1;
        }
        if (item instanceof Item.Footer) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final List<DisplayCard> getNonSelectedCreditCards() {
        List<DisplayCard> list = this.walletCardList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            DisplayCard displayCard = (DisplayCard) obj;
            if (displayCard.getIssuer() != IssuerNameEnum.SV && displayCard.getIssuer() != IssuerNameEnum.GC && !Intrinsics.areEqual(displayCard, this.selectedCreditCard)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<DisplayCard> getNonSelectedGiftCards() {
        List<DisplayCard> list = this.walletCardList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            DisplayCard displayCard = (DisplayCard) obj;
            if (displayCard.getIssuer() == IssuerNameEnum.GC && !this.selectedGiftCards.contains(displayCard)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<DisplayCard> getNonSelectedPaymentMethods() {
        List<DisplayCard> list = this.walletCardList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            DisplayCard displayCard = (DisplayCard) obj;
            if (!Intrinsics.areEqual(displayCard, this.selectedCreditCard) && !Intrinsics.areEqual(displayCard, this.selectedRewardsCard) && !this.selectedGiftCards.contains(displayCard)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Nullable
    public final DisplayCard getNonSelectedRewardsCard() {
        Object next;
        Iterator<T> it = this.walletCardList.iterator();
        while (it.hasNext()) {
            next = it.next();
            DisplayCard displayCard = (DisplayCard) next;
            if (displayCard.getIssuer() == IssuerNameEnum.SV && !Intrinsics.areEqual(displayCard, this.selectedRewardsCard)) {
                return (DisplayCard) next;
            }
        }
        next = null;
        return (DisplayCard) next;
    }

    @Nullable
    public final DisplayCard getSelectedCreditCard() {
        return this.selectedCreditCard;
    }

    @NotNull
    public final ArrayList<DisplayCard> getSelectedGiftCards() {
        return this.selectedGiftCards;
    }

    @NotNull
    public final List<DisplayCard> getSelectedPaymentMethods() {
        return CollectionsKt.plus(CollectionsKt.listOfNotNull(new DisplayCard[]{this.selectedCreditCard, this.selectedRewardsCard}), this.selectedGiftCards);
    }

    @Nullable
    public final DisplayCard getSelectedRewardsCard() {
        return this.selectedRewardsCard;
    }

    @NotNull
    public final List<DisplayCard> getWalletCardList() {
        return this.walletCardList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Item item = this.itemList.get(position);
        if (!(item instanceof Item.Card)) {
            if (item instanceof Item.Footer) {
                ((FooterViewHolder) holder).bind();
                return;
            } else {
                if (!(item instanceof Item.Header)) {
                    throw new NoWhenBranchMatchedException();
                }
                ((HeaderViewHolder) holder).bind();
                return;
            }
        }
        WalletCardViewHolder walletCardViewHolder = (WalletCardViewHolder) holder;
        DisplayCard displayCard = ((Item.Card) item).getDisplayCard();
        Context context = this.context;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        walletCardViewHolder.bind(displayCard, context);
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.context = context;
        if (viewType == 0) {
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            rm.c0 c0VarC = rm.c0.c(LayoutInflater.from(context));
            Intrinsics.checkNotNullExpressionValue(c0VarC, "inflate(...)");
            return new HeaderViewHolder(this, c0VarC);
        }
        if (viewType == 1) {
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            rm.z zVarC = rm.z.c(LayoutInflater.from(context));
            Intrinsics.checkNotNullExpressionValue(zVarC, "inflate(...)");
            return new WalletCardViewHolder(this, zVarC);
        }
        if (viewType != 2) {
            throw new IllegalStateException("Unknown viewType");
        }
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        rm.b0 b0VarC = rm.b0.c(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(b0VarC, "inflate(...)");
        return new FooterViewHolder(this, b0VarC);
    }

    public final void prependCardToList(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        List listListOf = CollectionsKt.listOf(card);
        List<DisplayCard> list = this.walletCardList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((DisplayCard) obj).getDetails().getCardToken(), card.getDetails().getCardToken())) {
                arrayList.add(obj);
            }
        }
        setWalletCardList(CollectionsKt.plus(listListOf, arrayList));
    }

    public final void setSelectedWalletCreditCard(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        this.selectedCreditCard = displayCard;
        notifyCardSelected();
        updateItemsList();
    }

    public final void setSelectedWalletGiftCard(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        CardHelperKt.addUniqueCardToList$default(displayCard, this.selectedGiftCards, false, 4, null);
        notifyCardSelected();
        updateItemsList();
    }

    public final void setSelectedWalletRewardsCard(@NotNull DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        this.selectedRewardsCard = displayCard;
        notifyCardSelected();
        updateItemsList();
    }

    public final void setWalletCardList(@NotNull List<DisplayCard> list) {
        Intrinsics.checkNotNullParameter(list, "value");
        this.walletCardList = list;
        updateItemsList();
    }
}
