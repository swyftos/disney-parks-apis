package com.disney.wdpro.paymentsui.view;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.disney.wdpro.payments.models.Address;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.utils.CardHelperKt;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.DisplayCardComparator;
import com.disney.wdpro.paymentsui.utils.ImageDownloaderUtilKt;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WalletCardAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004DEFGB\u0082\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00070\u0005\u0012:\u0010\u0011\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00070\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010\u001eJ\u0015\u0010!\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u001eJ\u001f\u0010&\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020$2\u0006\u0010*\u001a\u00020$H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\u00022\u0006\u0010*\u001a\u00020$H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00100R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00101R/\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00101RH\u0010\u0011\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00070\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00102R\u001c\u00105\u001a\b\u0012\u0004\u0012\u000204038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R6\u00108\u001a\b\u0012\u0004\u0012\u00020\u0006032\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u0006038\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00106\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010>\u001a\u0004\u0018\u00010\u00062\b\u0010=\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR(\u0010B\u001a\u0004\u0018\u00010\u00062\b\u0010=\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bB\u0010?\u001a\u0004\bC\u0010A¨\u0006H"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "headerText", "Lkotlin/Function1;", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "", "onCardClicked", "", "Lkotlin/ParameterName;", "name", "isValidSelection", "onSelectionChanged", "Lkotlin/Function2;", "selectedCredit", "selectedRewards", "onAddPaymentMethodClickListener", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "updateItemsList", "()V", "notifyCardSelected", "rewardsCard", "isValidRewardsCard", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)Z", "creditCard", "isValidCreditCard", "card", "prependCardToList", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "displayCard", "setSelectedWalletCreditCard", "setSelectedWalletRewardsCard", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item;", "itemList", "Ljava/util/List;", "value", "walletCardList", "getWalletCardList", "()Ljava/util/List;", "setWalletCardList", "(Ljava/util/List;)V", "<set-?>", "selectedCreditCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "getSelectedCreditCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "selectedRewardsCard", "getSelectedRewardsCard", "FooterViewHolder", "HeaderViewHolder", "Item", "WalletCardViewHolder", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WalletCardAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final String headerText;
    private List<? extends Item> itemList;
    private final Function2<DisplayCard, DisplayCard, Unit> onAddPaymentMethodClickListener;
    private final Function1<DisplayCard, Unit> onCardClicked;
    private final Function1<Boolean, Unit> onSelectionChanged;
    private DisplayCard selectedCreditCard;
    private DisplayCard selectedRewardsCard;
    private List<DisplayCard> walletCardList;

    /* JADX WARN: Multi-variable type inference failed */
    public WalletCardAdapter(String headerText, Function1<? super DisplayCard, Unit> onCardClicked, Function1<? super Boolean, Unit> onSelectionChanged, Function2<? super DisplayCard, ? super DisplayCard, Unit> onAddPaymentMethodClickListener) {
        Intrinsics.checkNotNullParameter(headerText, "headerText");
        Intrinsics.checkNotNullParameter(onCardClicked, "onCardClicked");
        Intrinsics.checkNotNullParameter(onSelectionChanged, "onSelectionChanged");
        Intrinsics.checkNotNullParameter(onAddPaymentMethodClickListener, "onAddPaymentMethodClickListener");
        this.headerText = headerText;
        this.onCardClicked = onCardClicked;
        this.onSelectionChanged = onSelectionChanged;
        this.onAddPaymentMethodClickListener = onAddPaymentMethodClickListener;
        this.itemList = CollectionsKt.listOf((Object[]) new Item[]{Item.Header.INSTANCE, Item.Footer.INSTANCE});
        this.walletCardList = CollectionsKt.emptyList();
    }

    /* JADX INFO: compiled from: WalletCardAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item;", "", "()V", "Card", "Footer", "Header", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item$Card;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item$Footer;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item$Header;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class Item {
        public /* synthetic */ Item(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: WalletCardAdapter.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item$Card;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item;", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "displayCard", "<init>", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "getDisplayCard", "()Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class Card extends Item {
            private final DisplayCard displayCard;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Card) && Intrinsics.areEqual(this.displayCard, ((Card) other).displayCard);
            }

            public int hashCode() {
                return this.displayCard.hashCode();
            }

            public String toString() {
                return "Card(displayCard=" + this.displayCard + ')';
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Card(DisplayCard displayCard) {
                super(null);
                Intrinsics.checkNotNullParameter(displayCard, "displayCard");
                this.displayCard = displayCard;
            }

            public final DisplayCard getDisplayCard() {
                return this.displayCard;
            }
        }

        private Item() {
        }

        /* JADX INFO: compiled from: WalletCardAdapter.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item$Header;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item;", "()V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Header extends Item {
            public static final Header INSTANCE = new Header();

            private Header() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: WalletCardAdapter.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item$Footer;", "Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$Item;", "()V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Footer extends Item {
            public static final Footer INSTANCE = new Footer();

            private Footer() {
                super(null);
            }
        }
    }

    public final List<DisplayCard> getWalletCardList() {
        return this.walletCardList;
    }

    public final void setWalletCardList(List<DisplayCard> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.walletCardList = value;
        updateItemsList();
    }

    public final DisplayCard getSelectedCreditCard() {
        return this.selectedCreditCard;
    }

    public final DisplayCard getSelectedRewardsCard() {
        return this.selectedRewardsCard;
    }

    public final void prependCardToList(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        List listListOf = CollectionsKt.listOf(card);
        List<DisplayCard> list = this.walletCardList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((DisplayCard) obj).getDetails().getCardToken(), card.getDetails().getCardToken())) {
                arrayList.add(obj);
            }
        }
        setWalletCardList(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList));
    }

    public final void setSelectedWalletCreditCard(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        this.selectedCreditCard = displayCard;
        notifyCardSelected();
        updateItemsList();
    }

    public final void setSelectedWalletRewardsCard(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        this.selectedRewardsCard = displayCard;
        notifyCardSelected();
        updateItemsList();
    }

    private final void updateItemsList() {
        List<? extends Item> listListOf;
        if (this.headerText.length() == 0) {
            listListOf = CollectionsKt.emptyList();
        } else {
            listListOf = CollectionsKt.listOf(Item.Header.INSTANCE);
        }
        this.itemList = listListOf;
        List<? extends Item> list = listListOf;
        List listSortedWith = CollectionsKt.sortedWith(this.walletCardList, new DisplayCardComparator());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(new Item.Card((DisplayCard) it.next()));
        }
        this.itemList = CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) list, (Iterable) arrayList), (Iterable) CollectionsKt.listOf(Item.Footer.INSTANCE));
        notifyDataSetChanged();
    }

    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 0) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_wallet_header, parent, false);
            ((TextView) viewInflate.findViewById(R.id.headerText)).setText(this.headerText);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…ext\n                    }");
            return new HeaderViewHolder(this, viewInflate);
        }
        if (viewType == 1) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_wallet_card, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(\n                  …llet_card, parent, false)");
            return new WalletCardViewHolder(this, viewInflate2);
        }
        if (viewType == 2) {
            View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_wallet_footer_button, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate3, "from(parent.context).inf…er_button, parent, false)");
            return new FooterViewHolder(this, viewInflate3);
        }
        throw new IllegalStateException("Unknown viewType");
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

    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Item item = this.itemList.get(position);
        if (item instanceof Item.Card) {
            ((WalletCardViewHolder) holder).bind(((Item.Card) item).getDisplayCard());
        } else if (item instanceof Item.Footer) {
            ((FooterViewHolder) holder).bind();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyCardSelected() {
        DisplayCard displayCard = this.selectedCreditCard;
        DisplayCard displayCard2 = this.selectedRewardsCard;
        this.onSelectionChanged.invoke(Boolean.valueOf((displayCard == null && isValidRewardsCard(displayCard2)) || (displayCard2 == null && isValidCreditCard(displayCard)) || (isValidCreditCard(displayCard) && isValidRewardsCard(displayCard2))));
        notifyDataSetChanged();
    }

    private final boolean isValidRewardsCard(DisplayCard rewardsCard) {
        return rewardsCard != null && rewardsCard.getBalance() > 0.0d;
    }

    private final boolean isValidCreditCard(DisplayCard creditCard) {
        return creditCard != null && CardValidator.INSTANCE.validateExpirationDate(creditCard.getDetails().getExprDate());
    }

    /* JADX INFO: compiled from: WalletCardAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$HeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;Landroid/view/View;)V", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class HeaderViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ WalletCardAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HeaderViewHolder(WalletCardAdapter walletCardAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = walletCardAdapter;
        }
    }

    /* JADX INFO: compiled from: WalletCardAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$FooterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;Landroid/view/View;)V", "bind", "", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class FooterViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ WalletCardAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FooterViewHolder(WalletCardAdapter walletCardAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = walletCardAdapter;
        }

        public final void bind() {
            ((RecyclerView.ViewHolder) this).itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            View view = ((RecyclerView.ViewHolder) this).itemView;
            final WalletCardAdapter walletCardAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.WalletCardAdapter$FooterViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WalletCardAdapter.FooterViewHolder.bind$lambda$0(walletCardAdapter, view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(WalletCardAdapter this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.onAddPaymentMethodClickListener.invoke(this$0.getSelectedCreditCard(), this$0.getSelectedRewardsCard());
        }
    }

    /* JADX INFO: compiled from: WalletCardAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0002J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0003H\u0002¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter$WalletCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/disney/wdpro/paymentsui/view/WalletCardAdapter;Landroid/view/View;)V", "bind", "", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "bindCreditCard", "view", "bindRewardsCard", "initializeViews", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public final class WalletCardViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ WalletCardAdapter this$0;

        /* JADX INFO: compiled from: WalletCardAdapter.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[IssuerNameEnum.values().length];
                try {
                    iArr[IssuerNameEnum.SV.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WalletCardViewHolder(WalletCardAdapter walletCardAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = walletCardAdapter;
        }

        public final void bind(DisplayCard displayCard) {
            Intrinsics.checkNotNullParameter(displayCard, "displayCard");
            IssuerNameEnum issuer = displayCard.getIssuer();
            if ((issuer == null ? -1 : WhenMappings.$EnumSwitchMapping$0[issuer.ordinal()]) == 1) {
                View itemView = ((RecyclerView.ViewHolder) this).itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                bindRewardsCard(displayCard, itemView);
            } else {
                View itemView2 = ((RecyclerView.ViewHolder) this).itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                bindCreditCard(displayCard, itemView2);
            }
        }

        private final void bindCreditCard(final DisplayCard displayCard, View view) {
            final WalletCardAdapter walletCardAdapter = this.this$0;
            initializeViews(view);
            if (displayCard.getDetails().getType() == CardTypeEnum.DVIC) {
                ImageView issuerImageView = (ImageView) view.findViewById(R.id.issuerImageView);
                Intrinsics.checkNotNullExpressionValue(issuerImageView, "issuerImageView");
                String cardArtName = displayCard.getCardArtName();
                if (cardArtName == null) {
                    cardArtName = "dvis";
                }
                String creditCardImageUrlForDvicCard = CardHelperKt.getCreditCardImageUrlForDvicCard(cardArtName);
                if (creditCardImageUrlForDvicCard == null) {
                    creditCardImageUrlForDvicCard = CardValidator.INSTANCE.getCardImages("m").get("dvis");
                }
                ImageDownloaderUtilKt.getIcon(issuerImageView, creditCardImageUrlForDvicCard);
                ((ImageView) view.findViewById(R.id.issuerImageView)).setContentDescription(view.getResources().getString(R.string.payment_save_dvic_header_content));
                ((TextView) view.findViewById(R.id.cardIssuerName)).setText(view.getResources().getString(R.string.payment_save_dvic_header));
            } else {
                ImageView issuerImageView2 = (ImageView) view.findViewById(R.id.issuerImageView);
                Intrinsics.checkNotNullExpressionValue(issuerImageView2, "issuerImageView");
                ImageDownloaderUtilKt.getIcon(issuerImageView2, CardHelperKt.getCreditCardImageUrlForSavedCard(displayCard));
                Integer creditCardImageDescription = CardHelperKt.getCreditCardImageDescription(displayCard);
                if (creditCardImageDescription != null) {
                    ((ImageView) view.findViewById(R.id.issuerImageView)).setContentDescription(view.getResources().getString(creditCardImageDescription.intValue()));
                }
                if (displayCard.getIsDisneyVisa()) {
                    ((TextView) view.findViewById(R.id.cardIssuerName)).setText(view.getResources().getString(R.string.payment_save_dvic_header));
                } else {
                    ((TextView) view.findViewById(R.id.cardIssuerName)).setText(CardHelperKt.getIssuerName(view, displayCard));
                }
            }
            String creditCardTokenizedNumberWithExpirationDate = CardHelperKt.getCreditCardTokenizedNumberWithExpirationDate(view, displayCard);
            CardValidator cardValidator = CardValidator.INSTANCE;
            boolean zValidateExpirationDate = cardValidator.validateExpirationDate(displayCard.getDetails().getExprDate());
            if (!zValidateExpirationDate) {
                String string = view.getResources().getString(R.string.payment_item_wallet_expiry_date_prefix);
                Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…allet_expiry_date_prefix)");
                int iIndexOf$default = StringsKt.indexOf$default(creditCardTokenizedNumberWithExpirationDate, string, 0, false, 6, (Object) null);
                int length = creditCardTokenizedNumberWithExpirationDate.length();
                TextView textView = (TextView) view.findViewById(R.id.cardSecondaryInformation);
                SpannableString spannableString = new SpannableString(creditCardTokenizedNumberWithExpirationDate);
                spannableString.setSpan(new StyleSpan(1), iIndexOf$default, length, 18);
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), R.color.payment_red_error_message)), iIndexOf$default, length, 18);
                textView.setText(spannableString);
            } else {
                ((TextView) view.findViewById(R.id.cardSecondaryInformation)).setText(creditCardTokenizedNumberWithExpirationDate);
            }
            ((TextView) view.findViewById(R.id.cardAddressLine1)).setText(displayCard.getDetails().getBillingAddress().getAddressLine1());
            String addressLine2 = displayCard.getDetails().getBillingAddress().getAddressLine2();
            if (addressLine2 != null) {
                Intrinsics.checkNotNullExpressionValue(addressLine2, "addressLine2");
                ((TextView) view.findViewById(R.id.cardAddressLine2)).setText(addressLine2);
                ((TextView) view.findViewById(R.id.cardAddressLine2)).setVisibility(0);
            }
            ((TextView) view.findViewById(R.id.cardAddressCity)).setText(displayCard.getDetails().getBillingAddress().getCity());
            ((TextView) view.findViewById(R.id.cardAddressLineState)).setText(displayCard.getDetails().getBillingAddress().getStateProvince());
            ((TextView) view.findViewById(R.id.cardAddressLineZip)).setText(displayCard.getDetails().getBillingAddress().getPostalCode());
            if (!StringsKt.equals(displayCard.getDetails().getBillingAddress().getCountry(), "US", true) || cardValidator.getFinancialSettingsHelper().getDisplayCountry()) {
                TextView textView2 = (TextView) view.findViewById(R.id.cardAddressCountry);
                Address billingAddress = displayCard.getDetails().getBillingAddress();
                Intrinsics.checkNotNullExpressionValue(billingAddress, "displayCard.details.billingAddress");
                textView2.setText(cardValidator.findCountryName(billingAddress));
                textView2.setVisibility(0);
            }
            final boolean zAreEqual = Intrinsics.areEqual(displayCard, walletCardAdapter.getSelectedCreditCard());
            if (zAreEqual && !zValidateExpirationDate) {
                ((LinearLayout) view.findViewById(R.id.expiryDateErrorMessage)).setVisibility(0);
            }
            ((TextView) view.findViewById(R.id.cardHolderName)).setText(displayCard.getDetails().getCardholderName());
            ((RadioButton) view.findViewById(R.id.walletCardRadioButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.WalletCardAdapter$WalletCardViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WalletCardAdapter.WalletCardViewHolder.bindCreditCard$lambda$7$lambda$4(walletCardAdapter, zAreEqual, displayCard, view2);
                }
            });
            ((RadioButton) view.findViewById(R.id.walletCardRadioButton)).setChecked(zAreEqual);
            ((RelativeLayout) view.findViewById(R.id.walletItemContainer)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.WalletCardAdapter$WalletCardViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WalletCardAdapter.WalletCardViewHolder.bindCreditCard$lambda$7$lambda$5(walletCardAdapter, zAreEqual, displayCard, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.cardEditCarrot)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.WalletCardAdapter$WalletCardViewHolder$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WalletCardAdapter.WalletCardViewHolder.bindCreditCard$lambda$7$lambda$6(walletCardAdapter, displayCard, view2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindCreditCard$lambda$7$lambda$4(WalletCardAdapter this$0, boolean z, DisplayCard displayCard, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(displayCard, "$displayCard");
            if (z) {
                displayCard = null;
            }
            this$0.selectedCreditCard = displayCard;
            this$0.notifyCardSelected();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindCreditCard$lambda$7$lambda$5(WalletCardAdapter this$0, boolean z, DisplayCard displayCard, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(displayCard, "$displayCard");
            if (z) {
                displayCard = null;
            }
            this$0.selectedCreditCard = displayCard;
            this$0.notifyCardSelected();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindCreditCard$lambda$7$lambda$6(WalletCardAdapter this$0, DisplayCard displayCard, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(displayCard, "$displayCard");
            this$0.onCardClicked.invoke(displayCard);
        }

        private final void bindRewardsCard(final DisplayCard displayCard, View view) {
            final WalletCardAdapter walletCardAdapter = this.this$0;
            initializeViews(view);
            ((TextView) view.findViewById(R.id.cardHolderName)).setVisibility(8);
            ImageView issuerImageView = (ImageView) view.findViewById(R.id.issuerImageView);
            Intrinsics.checkNotNullExpressionValue(issuerImageView, "issuerImageView");
            ImageDownloaderUtilKt.getIcon(issuerImageView, CardHelperKt.getRewardsCardIconUrl());
            ((ImageView) view.findViewById(R.id.issuerImageView)).setContentDescription(view.getResources().getString(R.string.payment_rewards_card));
            ((TextView) view.findViewById(R.id.cardIssuerName)).setText(view.getResources().getString(R.string.payment_rewards_card_with_line_break));
            ((TextView) view.findViewById(R.id.cardSecondaryInformation)).setText(view.getResources().getString(R.string.payment_available_points, CardHelperKt.formatPoints(displayCard.getBalance())));
            final boolean zAreEqual = Intrinsics.areEqual(displayCard, walletCardAdapter.getSelectedRewardsCard());
            ((RadioButton) view.findViewById(R.id.walletCardRadioButton)).setChecked(zAreEqual);
            ((RadioButton) view.findViewById(R.id.walletCardRadioButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.WalletCardAdapter$WalletCardViewHolder$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WalletCardAdapter.WalletCardViewHolder.bindRewardsCard$lambda$11$lambda$8(walletCardAdapter, zAreEqual, displayCard, view2);
                }
            });
            ((RelativeLayout) view.findViewById(R.id.walletItemContainer)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.WalletCardAdapter$WalletCardViewHolder$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WalletCardAdapter.WalletCardViewHolder.bindRewardsCard$lambda$11$lambda$9(walletCardAdapter, zAreEqual, displayCard, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.cardEditCarrot)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.view.WalletCardAdapter$WalletCardViewHolder$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    WalletCardAdapter.WalletCardViewHolder.bindRewardsCard$lambda$11$lambda$10(walletCardAdapter, displayCard, view2);
                }
            });
            if (zAreEqual && displayCard.getBalance() == 0.0d) {
                ((LinearLayout) view.findViewById(R.id.rewardsCardErrorMessage)).setVisibility(0);
                ((TextView) view.findViewById(R.id.cardSecondaryInformation)).setTextColor(ContextCompat.getColor(view.getContext(), R.color.payment_red_error_message));
                ((TextView) view.findViewById(R.id.rewardsCardErrorNormalText)).setText(view.getResources().getString(R.string.payment_no_points_on_the_card));
                ((TextView) view.findViewById(R.id.rewardsCardErrorBoldText)).setText(view.getResources().getString(R.string.payment_please_remove_or_select_a_new));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindRewardsCard$lambda$11$lambda$8(WalletCardAdapter this$0, boolean z, DisplayCard displayCard, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(displayCard, "$displayCard");
            if (z) {
                displayCard = null;
            }
            this$0.selectedRewardsCard = displayCard;
            this$0.notifyCardSelected();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindRewardsCard$lambda$11$lambda$9(WalletCardAdapter this$0, boolean z, DisplayCard displayCard, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(displayCard, "$displayCard");
            if (z) {
                displayCard = null;
            }
            this$0.selectedRewardsCard = displayCard;
            this$0.notifyCardSelected();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindRewardsCard$lambda$11$lambda$10(WalletCardAdapter this$0, DisplayCard displayCard, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(displayCard, "$displayCard");
            this$0.onCardClicked.invoke(displayCard);
        }

        private final void initializeViews(View view) {
            ((LinearLayout) view.findViewById(R.id.expiryDateErrorMessage)).setVisibility(8);
            ((LinearLayout) view.findViewById(R.id.rewardsCardErrorMessage)).setVisibility(8);
            ((TextView) view.findViewById(R.id.cardHolderName)).setVisibility(0);
            ((TextView) view.findViewById(R.id.cardSecondaryInformation)).setVisibility(0);
            ((TextView) view.findViewById(R.id.cardSecondaryInformation)).setTextColor(ContextCompat.getColor(view.getContext(), R.color.payment_dark_label));
        }
    }
}
