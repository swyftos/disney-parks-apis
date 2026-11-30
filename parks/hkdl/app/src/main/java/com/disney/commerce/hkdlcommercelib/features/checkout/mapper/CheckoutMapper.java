package com.disney.commerce.hkdlcommercelib.features.checkout.mapper;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.domain.entity.BasketCreateProductDetailData;
import com.disney.commerce.hkdlcommercelib.domain.entity.BasketCreateSelectedItemData;
import com.disney.commerce.hkdlcommercelib.domain.entity.BasketCreateSelectedItemOptionData;
import com.disney.commerce.hkdlcommercelib.domain.entity.BasketItem;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreateProductItemData;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreateProductItemDiscountList;
import com.disney.commerce.hkdlcommercelib.domain.entity.OrderCreateProductItemPrice;
import com.disney.commerce.hkdlcommercelib.domain.entity.request.SelectedItemList;
import com.disney.commerce.hkdlcommercelib.domain.entity.request.SelectedItemOptionList;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.Charge;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.DiscountList;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PriceSummary;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PricesCalculateData;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.Product;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.ProductDetail;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.ProductPrice;
import com.disney.commerce.hkdlcommercelib.extensions.CoreXKt;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.checkout.CheckOutItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.CheckoutItemType;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.entity.PaymentMethodItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.checkout.payment.entity.PaymentProfileDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import com.disney.commerce.hkdlcommercelib.models.database.BasketItemEntityKt;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.database.ItemOptionGroupEntityWithItemOptionEntity;
import com.disney.commerce.hkdlcommercelib.models.responses.ItemOptionGroup;
import com.disney.commerce.hkdlcommercelib.models.responses.ItemOptionList;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.commerce.hkdlcommercelib.models.ui.Item;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdluilib.view.labelcontent.LabelContentDisplayModel;
import com.disney.hkdluilib.view.labelcontent.LabelContentListDisplayModel;
import com.disney.hkdluilib.view.selectquantity.SelectQuantityDisplayModel;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/mapper/CheckoutMapper;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CheckoutMapper {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J[\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 J'\u0010\"\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010&J*\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0 2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0 2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010 J&\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0 2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0 2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010%J&\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0 2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0 2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010%J&\u0010/\u001a\b\u0012\u0004\u0012\u00020\r0 2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0 2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010%J1\u0010'\u001a\b\u0012\u0004\u0012\u00020\u0005002\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\r0 2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u00101J\u000e\u00102\u001a\u0002032\u0006\u0010\u001d\u001a\u00020*J-\u00104\u001a\b\u0012\u0004\u0012\u0002050 2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010$\u001a\u00020%2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u00106J3\u00107\u001a\b\u0012\u0004\u0012\u0002050 2\f\u00108\u001a\b\u0012\u0004\u0012\u0002090 2\u0006\u0010:\u001a\u00020\u001a2\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u0010;¨\u0006<"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/mapper/CheckoutMapper$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "basketToDisplay", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckOutItemDisplayModel;", "checkoutItemType", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutItemType;", "index", C4Constants.LogDomain.DEFAULT, "maxItemToBuyByTnx", "basketTotalSize", "basketItem", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketItem;", "allQuantityForSingleProductId", "decimalPlace", "isDimmed", C4Constants.LogDomain.DEFAULT, "applicationContext", "Landroid/content/Context;", "(Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutItemType;ILjava/lang/Integer;Ljava/lang/Integer;Lcom/disney/commerce/hkdlcommercelib/domain/entity/BasketItem;ILjava/lang/Integer;ZLandroid/content/Context;)Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckOutItemDisplayModel;", "getSelectedPaymentMethodFromDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/entity/PaymentMethodItemDisplayModel;", "paymentProfileDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/payment/entity/PaymentProfileDisplayModel;", "selectedPaymentMethod", C4Constants.LogDomain.DEFAULT, "getPaymentDisplayListFromSelection", "formatOptionString", "product", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "itemOptionGroupEntities", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/database/ItemOptionGroupEntityWithItemOptionEntity;", "calculateToDisplay", "Lcom/disney/hkdluilib/view/labelcontent/LabelContentListDisplayModel;", "calculateData", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;", "(Landroid/content/Context;Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;Ljava/lang/Integer;)Lcom/disney/hkdluilib/view/labelcontent/LabelContentListDisplayModel;", "filterUnavailableItemDisplayModels", "items", "unavailableItems", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Product;", "filterAvailableItems", "basketItems", "pricesCalculateData", "filterUpdatedItems", "filterUnavailableItems", C4Constants.LogDomain.DEFAULT, "(Ljava/util/List;Ljava/lang/Integer;Landroid/content/Context;)Ljava/util/List;", "mapPriceCalculateProduct", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/OrderCreateProductItemData;", "discountToDisplay", "Lcom/disney/hkdluilib/view/labelcontent/LabelContentDisplayModel;", "(Landroid/content/Context;Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;Ljava/lang/Integer;)Ljava/util/List;", "chargesToDisplay", "charges", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/Charge;", "currency", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)Ljava/util/List;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nCheckoutMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckoutMapper.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/mapper/CheckoutMapper$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,490:1\n295#2,2:491\n1563#2:493\n1634#2,3:494\n1563#2:497\n1634#2,3:498\n1878#2,2:501\n1878#2,2:503\n1869#2:505\n1374#2:506\n1460#2,5:507\n1878#2,2:513\n1869#2:515\n1374#2:516\n1460#2,5:517\n1870#2:522\n1880#2:523\n1870#2:524\n1880#2:525\n1880#2:526\n1617#2,9:527\n1869#2:536\n1870#2:538\n1626#2:539\n827#2:540\n855#2,2:541\n1617#2,9:543\n1869#2:552\n774#2:553\n865#2,2:554\n1617#2,9:556\n1869#2:565\n1870#2:567\n1626#2:568\n1870#2:570\n1626#2:571\n1617#2,9:572\n1869#2:581\n774#2:582\n865#2,2:583\n1617#2,9:585\n1869#2:594\n1870#2:596\n1626#2:597\n1870#2:599\n1626#2:600\n1617#2,9:601\n1869#2:610\n774#2:611\n865#2,2:612\n1617#2,9:614\n1869#2:623\n1870#2:625\n1626#2:626\n1870#2:628\n1626#2:629\n1573#2:630\n1604#2,4:631\n1563#2:635\n1634#2,3:636\n1563#2:639\n1634#2,2:640\n1563#2:642\n1634#2,3:643\n1563#2:646\n1634#2,3:647\n1636#2:650\n1563#2:651\n1634#2,3:652\n1563#2:655\n1634#2,3:656\n774#2:659\n865#2,2:660\n1563#2:662\n1634#2,3:663\n1#3:512\n1#3:537\n1#3:566\n1#3:569\n1#3:595\n1#3:598\n1#3:624\n1#3:627\n*S KotlinDebug\n*F\n+ 1 CheckoutMapper.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/mapper/CheckoutMapper$Companion\n*L\n141#1:491,2\n151#1:493\n151#1:494,3\n154#1:497\n154#1:498,3\n166#1:501,2\n174#1:503,2\n176#1:505\n178#1:506\n178#1:507,5\n190#1:513,2\n193#1:515\n196#1:516\n196#1:517,5\n193#1:522\n190#1:523\n176#1:524\n174#1:525\n166#1:526\n301#1:527,9\n301#1:536\n301#1:538\n301#1:539\n303#1:540\n303#1:541,2\n312#1:543,9\n312#1:552\n314#1:553\n314#1:554,2\n315#1:556,9\n315#1:565\n315#1:567\n315#1:568\n312#1:570\n312#1:571\n334#1:572,9\n334#1:581\n336#1:582\n336#1:583,2\n337#1:585,9\n337#1:594\n337#1:596\n337#1:597\n334#1:599\n334#1:600\n356#1:601,9\n356#1:610\n358#1:611\n358#1:612,2\n359#1:614,9\n359#1:623\n359#1:625\n359#1:626\n356#1:628\n356#1:629\n380#1:630\n380#1:631,4\n391#1:635\n391#1:636,3\n408#1:639\n408#1:640,2\n412#1:642\n412#1:643,3\n415#1:646\n415#1:647,3\n408#1:650\n429#1:651\n429#1:652,3\n446#1:655\n446#1:656,3\n480#1:659\n480#1:660,2\n481#1:662\n481#1:663,3\n301#1:537\n315#1:566\n312#1:569\n337#1:595\n334#1:598\n359#1:624\n356#1:627\n*E\n"})
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[CheckoutItemType.values().length];
                try {
                    iArr[CheckoutItemType.UPDATED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CheckoutItemType.AVAILABLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CheckoutItemType.UNAVAILABLE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ CheckOutItemDisplayModel basketToDisplay$default(Companion companion, CheckoutItemType checkoutItemType, int i, Integer num, Integer num2, BasketItem basketItem, int i2, Integer num3, boolean z, Context context, int i3, Object obj) {
            return companion.basketToDisplay(checkoutItemType, i, num, num2, basketItem, i2, num3, (i3 & 128) != 0 ? false : z, context);
        }

        private final List<LabelContentDisplayModel> chargesToDisplay(List<Charge> charges, String currency, Integer decimalPlace) {
            List<LabelContentDisplayModel> list;
            ArrayList arrayList = null;
            List<Charge> list2 = !charges.isEmpty() ? charges : null;
            if (list2 != null) {
                ArrayList<Charge> arrayList2 = new ArrayList();
                for (Object obj : list2) {
                    Charge charge = (Charge) obj;
                    if (charge.getChargeName().length() > 0 && charge.getChargeAmount() != null) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
                for (Charge charge2 : arrayList2) {
                    String chargeName = charge2.getChargeName();
                    Double chargeAmount = charge2.getChargeAmount();
                    arrayList3.add(new LabelContentDisplayModel((String) null, (String) null, (String) null, (Function0) null, chargeName, (Drawable) null, 0, 0, 0, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, currency + (chargeAmount != null ? CoreXKt.toHKD(chargeAmount.doubleValue(), decimalPlace) : null), 0, 0, 0, 0, 507887, (DefaultConstructorMarker) null));
                }
                arrayList = arrayList3;
            }
            return (arrayList == null || (list = CollectionsKt.toList(arrayList)) == null) ? CollectionsKt.emptyList() : list;
        }

        private final List<LabelContentDisplayModel> discountToDisplay(Context applicationContext, PricesCalculateData calculateData, Integer decimalPlace) {
            List<DiscountList> discounts;
            PriceSummary priceSummary = calculateData.getPriceSummary();
            if (priceSummary == null || (discounts = priceSummary.getDiscounts()) == null) {
                return CollectionsKt.emptyList();
            }
            List<DiscountList> list = discounts;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (DiscountList discountList : list) {
                Double discountAmount = discountList.getDiscountAmount();
                double dDoubleValue = discountAmount != null ? discountAmount.doubleValue() : 0.0d;
                CardResponse applicableCard = calculateData.getApplicableCard();
                Drawable drawableOrNull = null;
                if ((applicableCard != null ? applicableCard.getCardNumber() : null) != null && Intrinsics.areEqual(discountList.getMaRelated(), Boolean.TRUE)) {
                    drawableOrNull = ViewKt.getDrawableOrNull(applicationContext, R.drawable.discount);
                }
                arrayList.add(new LabelContentDisplayModel((String) null, AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_PRICE_LBL_DISCOUNT.getValue(), AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_PRICE_LBL_DISCOUNT_VALUE.getValue(), (Function0) null, discountList.getDiscountName(), drawableOrNull, 0, 0, R.array.discount_colors, 0.6f, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, "-" + ViewKt.localize(applicationContext, "page_detail.label.hkd.text") + CoreXKt.toHKD(dDoubleValue, decimalPlace), 0, 0, R.array.discount_colors, 0, 376009, (DefaultConstructorMarker) null));
            }
            return arrayList;
        }

        public static /* synthetic */ List filterAvailableItems$default(Companion companion, List list, PricesCalculateData pricesCalculateData, int i, Object obj) {
            if ((i & 2) != 0) {
                pricesCalculateData = null;
            }
            return companion.filterAvailableItems(list, pricesCalculateData);
        }

        public static /* synthetic */ List filterUnavailableItems$default(Companion companion, List list, PricesCalculateData pricesCalculateData, int i, Object obj) {
            if ((i & 2) != 0) {
                pricesCalculateData = null;
            }
            return companion.filterUnavailableItems(list, pricesCalculateData);
        }

        public static /* synthetic */ List filterUpdatedItems$default(Companion companion, List list, PricesCalculateData pricesCalculateData, int i, Object obj) {
            if ((i & 2) != 0) {
                pricesCalculateData = null;
            }
            return companion.filterUpdatedItems(list, pricesCalculateData);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final CheckOutItemDisplayModel basketToDisplay(CheckoutItemType checkoutItemType, int index, Integer maxItemToBuyByTnx, Integer basketTotalSize, BasketItem basketItem, int allQuantityForSingleProductId, Integer decimalPlace, boolean isDimmed, Context applicationContext) throws NoWhenBranchMatchedException {
            Double totalPriceOfRow;
            String hkd;
            String str;
            String productName;
            Intrinsics.checkNotNullParameter(checkoutItemType, "checkoutItemType");
            Intrinsics.checkNotNullParameter(basketItem, "basketItem");
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            HKDLProductCatalog product = basketItem.getProduct();
            if (product != null) {
                totalPriceOfRow = basketItem.getTotalPriceOfRow();
                if (totalPriceOfRow == null) {
                    totalPriceOfRow = BasketItemEntityKt.sumTotalPriceWithOptionItem(basketItem.getBasketItems(), CollectionsKt.listOf(product));
                }
            } else {
                totalPriceOfRow = null;
            }
            if (totalPriceOfRow == null || (hkd = CoreXKt.toHKD(totalPriceOfRow.doubleValue(), decimalPlace)) == null) {
                hkd = "-";
            }
            int quantity = ((basketItem.getQuantity() >= (product != null ? product.getMaxQtyAllowedPerOrder() : 0) - (allQuantityForSingleProductId - basketItem.getBasketEntityIds().size())) || ((basketTotalSize != null ? basketTotalSize.intValue() : 0) >= (maxItemToBuyByTnx != null ? maxItemToBuyByTnx.intValue() : 0))) ? basketItem.getQuantity() : basketItem.getQuantity() + ((maxItemToBuyByTnx != null ? maxItemToBuyByTnx.intValue() : 0) - (basketTotalSize != null ? basketTotalSize.intValue() : 0));
            Pair pair = TuplesKt.to("{# of item}", String.valueOf(index));
            int i = WhenMappings.$EnumSwitchMapping$0[checkoutItemType.ordinal()];
            if (i == 1) {
                str = "updated";
            } else if (i == 2) {
                str = "available";
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                str = "unavailable";
            }
            Map mapMapOf = MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("{status}", str)});
            String thumbnailURL = product != null ? product.getThumbnailURL() : null;
            if (product == null || (productName = product.getProductName()) == null) {
                productName = C4Constants.LogDomain.DEFAULT;
            }
            String optionDisplayStr = basketItem.getOptionDisplayStr();
            int quantity2 = basketItem.getQuantity();
            int quantity3 = !isDimmed ? 1 : basketItem.getQuantity();
            if (isDimmed) {
                quantity = basketItem.getQuantity();
            }
            return new CheckOutItemDisplayModel(thumbnailURL, productName, optionDisplayStr, isDimmed ? null : ViewKt.localize(applicationContext, "basket.label.update_link.text"), new SelectQuantityDisplayModel((String) null, ViewXKt.applyValue(AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_BASKET_CON_BASKET_ITEM_NUM_OF_ITEM_STATUS_BTN_ADD, mapMapOf), ViewXKt.applyValue(AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_BASKET_CON_BASKET_ITEM_NUM_OF_ITEM_STATUS_BTN_MINUS, mapMapOf), ViewXKt.applyValue(AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_BASKET_CON_BASKET_ITEM_NUM_OF_ITEM_STATUS_LBL_QUANTITY, mapMapOf), quantity2, quantity3, quantity, 0, 0, 0, 897, (DefaultConstructorMarker) null), ViewKt.localize(applicationContext, "page_detail.label.hkd.text") + hkd, !isDimmed, product, basketItem.getBasketEntityIds(), null, AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_BASKET_CON_BASKET_ITEM.getValue(), ViewXKt.applyValue(AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_BASKET_CON_BASKET_ITEM_NUM_OF_ITEM_STATUS_IMG_PRODUCT, mapMapOf), ViewXKt.applyValue(AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_BASKET_CON_BASKET_ITEM_NUM_OF_ITEM_STATUS_LBL_NAME, mapMapOf), ViewXKt.applyValue(AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_BASKET_CON_BASKET_ITEM_NUM_OF_ITEM_STATUS_LBL_MODIFIER, mapMapOf), ViewXKt.applyValue(AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_BASKET_CON_BASKET_ITEM_NUM_OF_ITEM_STATUS_BTN_UPDATE_ITEM, mapMapOf), ViewXKt.applyValue(AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_BASKET_CON_BASKET_ITEM_NUM_OF_ITEM_STATUS_BTN_REMOVE, mapMapOf), ViewXKt.applyValue(AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_BASKET_CON_BASKET_ITEM_NUM_OF_ITEM_STATUS_LBL_PRICE, mapMapOf), 512, null);
        }

        public final LabelContentListDisplayModel calculateToDisplay(Context applicationContext, PricesCalculateData calculateData, Integer decimalPlace) {
            List<Charge> listEmptyList;
            PriceSummary priceSummary;
            PriceSummary priceSummary2;
            PriceSummary priceSummary3;
            Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
            double originalPrice = 0.0d;
            double price = (calculateData == null || (priceSummary3 = calculateData.getPriceSummary()) == null) ? 0.0d : priceSummary3.getPrice();
            if (calculateData != null && (priceSummary2 = calculateData.getPriceSummary()) != null) {
                originalPrice = priceSummary2.getOriginalPrice();
            }
            if (calculateData == null || (priceSummary = calculateData.getPriceSummary()) == null || (listEmptyList = priceSummary.getCharges()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            String strLocalize = ViewKt.localize(applicationContext, "page_detail.label.hkd.text");
            ArrayList arrayList = new ArrayList();
            if (calculateData != null) {
                arrayList.add(new LabelContentDisplayModel((String) null, AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_PRICE_LBL_SUBTOTAL.getValue(), AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_PRICE_LBL_SUBTOTAL_VALUE.getValue(), (Function0) null, ViewKt.localize(applicationContext, "payment.label.subtotal.title"), (Drawable) null, 0, 0, 0, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, strLocalize + CoreXKt.toHKD(originalPrice, decimalPlace), 0, 0, 0, 0, 507881, (DefaultConstructorMarker) null));
                Companion companion = CheckoutMapper.INSTANCE;
                arrayList.addAll(companion.discountToDisplay(applicationContext, calculateData, decimalPlace));
                arrayList.addAll(companion.chargesToDisplay(listEmptyList, strLocalize, decimalPlace));
                arrayList.add(new LabelContentDisplayModel((String) null, AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_PRICE_LBL_TOTAL.getValue(), AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_PRICE_LBL_TOTAL_VALUE.getValue(), (Function0) null, ViewKt.localize(applicationContext, "detail.label.total.text"), (Drawable) null, 0, 0, 0, BitmapDescriptorFactory.HUE_RED, 0, 0, (Integer) null, (TextUtils.TruncateAt) null, strLocalize + CoreXKt.toHKD(price, decimalPlace), 0, R.font.twdc_font_heavy, 0, 0, 442345, (DefaultConstructorMarker) null));
            }
            return new LabelContentListDisplayModel((String) null, AutomationID.GENERAL_CON_CHECKOUT_INFO_CON_PRICE.getValue(), arrayList, (Function1) null, 0, 9, (DefaultConstructorMarker) null);
        }

        public final List<BasketItem> filterAvailableItems(List<BasketItem> basketItems, PricesCalculateData pricesCalculateData) {
            ArrayList arrayList;
            ArrayList arrayList2;
            List<Product> availableItems;
            Intrinsics.checkNotNullParameter(basketItems, "basketItems");
            ArrayList arrayList3 = new ArrayList();
            for (BasketItem basketItem : basketItems) {
                if (pricesCalculateData == null || (availableItems = pricesCalculateData.getAvailableItems()) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    for (Object obj : availableItems) {
                        if (Intrinsics.areEqual(((Product) obj).getReferenceId(), basketItem.getExistingReferenceId())) {
                            arrayList.add(obj);
                        }
                    }
                }
                if (arrayList != null) {
                    arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ProductPrice price = ((Product) it.next()).getPrice();
                        Double totalPrice = price != null ? price.getTotalPrice() : null;
                        if (totalPrice != null) {
                            arrayList2.add(totalPrice);
                        }
                    }
                } else {
                    arrayList2 = null;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    basketItem = null;
                } else if (arrayList2 != null && !arrayList2.isEmpty()) {
                    basketItem.setTotalPriceOfRow(Double.valueOf(CollectionsKt.sumOfDouble(arrayList2)));
                }
                if (basketItem != null) {
                    arrayList3.add(basketItem);
                }
            }
            return arrayList3;
        }

        public final List<BasketItem> filterUnavailableItemDisplayModels(List<BasketItem> items, List<Product> unavailableItems) {
            Collection collectionEmptyList;
            Object next;
            Intrinsics.checkNotNullParameter(items, "items");
            if (unavailableItems != null) {
                collectionEmptyList = new ArrayList();
                Iterator<T> it = unavailableItems.iterator();
                while (it.hasNext()) {
                    String referenceId = ((Product) it.next()).getReferenceId();
                    if (referenceId != null) {
                        collectionEmptyList.add(referenceId);
                    }
                }
            } else {
                collectionEmptyList = CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : items) {
                BasketItem basketItem = (BasketItem) obj;
                Iterator it2 = collectionEmptyList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual((String) next, basketItem.getExistingReferenceId()));
                if (next == null) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        public final List<BasketItem> filterUnavailableItems(List<BasketItem> basketItems, PricesCalculateData pricesCalculateData) {
            ArrayList arrayList;
            ArrayList arrayList2;
            List<Product> unavailableItems;
            Intrinsics.checkNotNullParameter(basketItems, "basketItems");
            ArrayList arrayList3 = new ArrayList();
            for (BasketItem basketItem : basketItems) {
                if (pricesCalculateData == null || (unavailableItems = pricesCalculateData.getUnavailableItems()) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    for (Object obj : unavailableItems) {
                        if (Intrinsics.areEqual(((Product) obj).getReferenceId(), basketItem.getExistingReferenceId())) {
                            arrayList.add(obj);
                        }
                    }
                }
                if (arrayList != null) {
                    arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ProductPrice price = ((Product) it.next()).getPrice();
                        Double totalPrice = price != null ? price.getTotalPrice() : null;
                        if (totalPrice != null) {
                            arrayList2.add(totalPrice);
                        }
                    }
                } else {
                    arrayList2 = null;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    basketItem = null;
                } else if (arrayList2 != null && !arrayList2.isEmpty()) {
                    basketItem.setTotalPriceOfRow(Double.valueOf(CollectionsKt.sumOfDouble(arrayList2)));
                }
                if (basketItem != null) {
                    arrayList3.add(basketItem);
                }
            }
            return arrayList3;
        }

        public final List<BasketItem> filterUpdatedItems(List<BasketItem> basketItems, PricesCalculateData pricesCalculateData) {
            ArrayList arrayList;
            ArrayList arrayList2;
            List<Product> updatedItems;
            Intrinsics.checkNotNullParameter(basketItems, "basketItems");
            ArrayList arrayList3 = new ArrayList();
            for (BasketItem basketItem : basketItems) {
                if (pricesCalculateData == null || (updatedItems = pricesCalculateData.getUpdatedItems()) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    for (Object obj : updatedItems) {
                        if (Intrinsics.areEqual(((Product) obj).getReferenceId(), basketItem.getExistingReferenceId())) {
                            arrayList.add(obj);
                        }
                    }
                }
                if (arrayList != null) {
                    arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ProductPrice price = ((Product) it.next()).getPrice();
                        Double totalPrice = price != null ? price.getTotalPrice() : null;
                        if (totalPrice != null) {
                            arrayList2.add(totalPrice);
                        }
                    }
                } else {
                    arrayList2 = null;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    basketItem = null;
                } else if (arrayList2 != null && !arrayList2.isEmpty()) {
                    basketItem.setTotalPriceOfRow(Double.valueOf(CollectionsKt.sumOfDouble(arrayList2)));
                }
                if (basketItem != null) {
                    arrayList3.add(basketItem);
                }
            }
            return arrayList3;
        }

        public final String formatOptionString(HKDLProductCatalog product, List<ItemOptionGroupEntityWithItemOptionEntity> itemOptionGroupEntities) {
            boolean z;
            boolean z2;
            Object next;
            Iterator it;
            Object obj;
            List<ItemOptionGroupEntityWithItemOptionEntity> list = itemOptionGroupEntities;
            Intrinsics.checkNotNullParameter(product, "product");
            Intrinsics.checkNotNullParameter(list, "itemOptionGroupEntities");
            Iterator it2 = product.getItems().iterator();
            String str = C4Constants.LogDomain.DEFAULT;
            int i = 0;
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Item item = (Item) next2;
                if (str.length() > 0 && i != 0) {
                    str = ((Object) str) + " ";
                }
                List<ItemOptionGroup> itemOptionGroups = item.getItemOptionGroups();
                if (itemOptionGroups != null) {
                    z = false;
                    int i3 = 0;
                    for (Object obj2 : itemOptionGroups) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        for (ItemOptionList itemOptionList : ((ItemOptionGroup) obj2).getItemOptions()) {
                            List<ItemOptionGroupEntityWithItemOptionEntity> list2 = list;
                            ArrayList arrayList = new ArrayList();
                            Iterator<T> it3 = list2.iterator();
                            while (it3.hasNext()) {
                                CollectionsKt.addAll(arrayList, ((ItemOptionGroupEntityWithItemOptionEntity) it3.next()).getItemOptions());
                            }
                            Iterator it4 = arrayList.iterator();
                            do {
                                if (!it4.hasNext()) {
                                    z2 = true;
                                    next = null;
                                    break;
                                }
                                next = it4.next();
                                z2 = true;
                            } while (!Intrinsics.areEqual(((ItemOptionEntity) next).getItemOptionId(), itemOptionList.getItemOptionId()));
                            if (((ItemOptionEntity) next) != null) {
                                if (str.length() > 0) {
                                    str = ((Object) str) + "; ";
                                }
                                str = ((Object) str) + itemOptionList.getItemOptionName();
                                List<ItemOptionGroup> itemOptionGroups2 = itemOptionList.getItemOptionGroups();
                                if (itemOptionGroups2 != null) {
                                    Iterator it5 = itemOptionGroups2.iterator();
                                    int i5 = 0;
                                    while (it5.hasNext()) {
                                        Object next3 = it5.next();
                                        int i6 = i5 + 1;
                                        if (i5 < 0) {
                                            CollectionsKt.throwIndexOverflow();
                                        }
                                        String str2 = C4Constants.LogDomain.DEFAULT;
                                        for (ItemOptionList itemOptionList2 : ((ItemOptionGroup) next3).getItemOptions()) {
                                            Iterator it6 = it5;
                                            ArrayList arrayList2 = new ArrayList();
                                            Iterator<T> it7 = list2.iterator();
                                            while (it7.hasNext()) {
                                                CollectionsKt.addAll(arrayList2, ((ItemOptionGroupEntityWithItemOptionEntity) it7.next()).getItemOptions());
                                                it2 = it2;
                                            }
                                            Iterator it8 = it2;
                                            Iterator it9 = arrayList2.iterator();
                                            while (true) {
                                                if (!it9.hasNext()) {
                                                    obj = null;
                                                    break;
                                                }
                                                Object next4 = it9.next();
                                                Iterator it10 = it9;
                                                if (Intrinsics.areEqual(((ItemOptionEntity) next4).getItemOptionId(), itemOptionList2.getItemOptionId())) {
                                                    obj = next4;
                                                    break;
                                                }
                                                it9 = it10;
                                            }
                                            if (((ItemOptionEntity) obj) != null) {
                                                str2 = ((Object) str2) + itemOptionList2.getItemOptionName();
                                            }
                                            it5 = it6;
                                            it2 = it8;
                                        }
                                        Iterator it11 = it5;
                                        Iterator it12 = it2;
                                        if (!StringsKt.isBlank(str2)) {
                                            String str3 = ((Object) str) + (i5 == 0 ? " (" : " ");
                                            StringBuilder sb = new StringBuilder();
                                            sb.append((Object) str3);
                                            sb.append((Object) str2);
                                            String string = sb.toString();
                                            str = ((Object) string) + (i5 == itemOptionList.getItemOptionGroups().size() + (-1) ? ")" : ";");
                                        }
                                        i5 = i6;
                                        it5 = it11;
                                        it2 = it12;
                                    }
                                }
                                it = it2;
                                z = z2;
                            } else {
                                it = it2;
                            }
                            list = itemOptionGroupEntities;
                            it2 = it;
                        }
                        list = itemOptionGroupEntities;
                        i3 = i4;
                    }
                } else {
                    z = false;
                }
                Iterator it13 = it2;
                if (z && i < product.getItems().size() - 1) {
                    str = ((Object) str) + ";";
                }
                list = itemOptionGroupEntities;
                i = i2;
                it2 = it13;
            }
            if (StringsKt.isBlank(str)) {
                return null;
            }
            return str;
        }

        public final PaymentProfileDisplayModel getPaymentDisplayListFromSelection(PaymentProfileDisplayModel paymentProfileDisplayModel, String selectedPaymentMethod) {
            Intrinsics.checkNotNullParameter(selectedPaymentMethod, "selectedPaymentMethod");
            ArrayList arrayList = null;
            if (paymentProfileDisplayModel == null) {
                return null;
            }
            List<PaymentMethodItemDisplayModel> paymentMethodList = paymentProfileDisplayModel.getPaymentMethodList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(paymentMethodList, 10));
            for (PaymentMethodItemDisplayModel paymentMethodItemDisplayModel : paymentMethodList) {
                arrayList2.add(PaymentMethodItemDisplayModel.copy$default(paymentMethodItemDisplayModel, null, null, null, null, 0, false, Intrinsics.areEqual(paymentMethodItemDisplayModel.getPaymentMethod(), selectedPaymentMethod), null, 191, null));
            }
            List<PaymentMethodItemDisplayModel> officialPartnerPaymentMethodList = paymentProfileDisplayModel.getOfficialPartnerPaymentMethodList();
            if (officialPartnerPaymentMethodList != null) {
                List<PaymentMethodItemDisplayModel> list = officialPartnerPaymentMethodList;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (PaymentMethodItemDisplayModel paymentMethodItemDisplayModel2 : list) {
                    arrayList.add(PaymentMethodItemDisplayModel.copy$default(paymentMethodItemDisplayModel2, null, null, null, null, 0, false, Intrinsics.areEqual(paymentMethodItemDisplayModel2.getPaymentMethod(), selectedPaymentMethod), null, 191, null));
                }
            }
            return paymentProfileDisplayModel.copy(arrayList, arrayList2);
        }

        public final PaymentMethodItemDisplayModel getSelectedPaymentMethodFromDisplayModel(PaymentProfileDisplayModel paymentProfileDisplayModel, String selectedPaymentMethod) {
            Intrinsics.checkNotNullParameter(selectedPaymentMethod, "selectedPaymentMethod");
            Object obj = null;
            if (paymentProfileDisplayModel == null) {
                return null;
            }
            List<PaymentMethodItemDisplayModel> officialPartnerPaymentMethodList = paymentProfileDisplayModel.getOfficialPartnerPaymentMethodList();
            if (officialPartnerPaymentMethodList == null) {
                officialPartnerPaymentMethodList = CollectionsKt.emptyList();
            }
            for (Object obj2 : CollectionsKt.plus(officialPartnerPaymentMethodList, paymentProfileDisplayModel.getPaymentMethodList())) {
                if (Intrinsics.areEqual(((PaymentMethodItemDisplayModel) obj2).getPaymentMethod(), selectedPaymentMethod)) {
                    obj = obj2;
                    break;
                }
            }
            return (PaymentMethodItemDisplayModel) obj;
        }

        public final OrderCreateProductItemData mapPriceCalculateProduct(Product product) {
            List listEmptyList;
            ArrayList arrayList;
            ArrayList arrayList2;
            List<DiscountList> discounts;
            Intrinsics.checkNotNullParameter(product, "product");
            String referenceId = product.getReferenceId();
            if (referenceId == null) {
                referenceId = C4Constants.LogDomain.DEFAULT;
            }
            String str = referenceId;
            String signature = product.getSignature();
            ArrayList arrayList3 = null;
            if (product.getDetail() == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                List<ProductDetail> detail = product.getDetail();
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(detail, 10));
                for (ProductDetail productDetail : detail) {
                    Integer eventId = productDetail.getEventId();
                    String poiCode = productDetail.getPoiCode();
                    List<SelectedItemList> selectedItems = productDetail.getSelectedItems();
                    if (selectedItems != null) {
                        List<SelectedItemList> list = selectedItems;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new BasketCreateSelectedItemData(((SelectedItemList) it.next()).getItemId()));
                        }
                    } else {
                        arrayList = null;
                    }
                    List<SelectedItemOptionList> selectedItemOptions = productDetail.getSelectedItemOptions();
                    if (selectedItemOptions != null) {
                        List<SelectedItemOptionList> list2 = selectedItemOptions;
                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        for (SelectedItemOptionList selectedItemOptionList : list2) {
                            arrayList2.add(new BasketCreateSelectedItemOptionData(selectedItemOptionList.getItemOptionIds(), selectedItemOptionList.getParentItemOptionGroup(), selectedItemOptionList.getParentItem()));
                        }
                    } else {
                        arrayList2 = null;
                    }
                    arrayList4.add(new BasketCreateProductDetailData(eventId, poiCode, arrayList, arrayList2));
                }
                listEmptyList = arrayList4;
            }
            int quantity = product.getQuantity();
            ProductPrice price = product.getPrice();
            Double unitPrice = price != null ? price.getUnitPrice() : null;
            ProductPrice price2 = product.getPrice();
            Double unitPriceAdjustment = price2 != null ? price2.getUnitPriceAdjustment() : null;
            ProductPrice price3 = product.getPrice();
            Double totalPrice = price3 != null ? price3.getTotalPrice() : null;
            ProductPrice price4 = product.getPrice();
            if (price4 != null && (discounts = price4.getDiscounts()) != null) {
                List<DiscountList> list3 = discounts;
                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (DiscountList discountList : list3) {
                    arrayList3.add(new OrderCreateProductItemDiscountList(discountList.getDiscountName(), discountList.getDiscountCode(), discountList.getDiscountAmount(), discountList.getMaRelated()));
                }
            }
            return new OrderCreateProductItemData(str, signature, listEmptyList, quantity, new OrderCreateProductItemPrice(unitPrice, unitPriceAdjustment, totalPrice, arrayList3));
        }

        private Companion() {
        }

        public final List<CheckOutItemDisplayModel> filterUnavailableItemDisplayModels(List<BasketItem> basketItems, Integer decimalPlace, Context applicationContext) {
            Intrinsics.checkNotNullParameter(basketItems, "basketItems");
            Context context = applicationContext;
            Intrinsics.checkNotNullParameter(context, "applicationContext");
            List<BasketItem> list = basketItems;
            ArrayList<CheckOutItemDisplayModel> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(basketToDisplay$default(CheckoutMapper.INSTANCE, CheckoutItemType.UNAVAILABLE, i, null, null, (BasketItem) obj, 0, decimalPlace, false, context, 128, null));
                context = applicationContext;
                i = i2;
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (CheckOutItemDisplayModel checkOutItemDisplayModel : arrayList) {
                SelectQuantityDisplayModel selectQuantityDisplayModel = checkOutItemDisplayModel.getSelectQuantityDisplayModel();
                arrayList2.add(CheckOutItemDisplayModel.copy$default(checkOutItemDisplayModel, null, null, null, null, selectQuantityDisplayModel != null ? SelectQuantityDisplayModel.copy$default(selectQuantityDisplayModel, (String) null, (String) null, (String) null, (String) null, 0, selectQuantityDisplayModel.getDefaultQuantity(), selectQuantityDisplayModel.getDefaultQuantity(), 0, 0, 0, 927, (Object) null) : null, null, false, null, null, null, null, null, null, null, null, null, null, 130991, null));
            }
            return CollectionsKt.toMutableList(arrayList2);
        }
    }
}
