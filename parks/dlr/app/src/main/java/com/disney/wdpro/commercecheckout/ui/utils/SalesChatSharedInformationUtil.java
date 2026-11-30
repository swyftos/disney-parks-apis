package com.disney.wdpro.commercecheckout.ui.utils;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.SpecialEventTicketBody;
import com.disney.wdpro.bookingservices.model.TicketBody;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.annualpass.AnnualPassesCheckoutBody;
import com.disney.wdpro.bookingservices.model.response.AnnualPass;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.CartInformation;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.ConfirmationInformation;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Error;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.ErrorInformation;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Lead;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.PageId;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Product;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.ProductInformation;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dine.util.DineConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006\u001a\u0016\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002\u001a\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0002\u001a\u0016\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016\u001a\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0019H\u0002\u001a\u0016\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0019\u001a\u0010\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\u001a\u001e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u001e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001f\u001a\u0014\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0003\u001a\u0018\u0010#\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002\u001a\u0014\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"gson", "Lcom/google/gson/Gson;", "orderItems", "", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel$OrderItem;", "SALES_CHAT_PERMISSIONS_EXTENSION_KEY", "", "SALES_CHAT_JSON_INFORMATION_KEY", "SALES_CHAT_LIVE_CHAT_TILE_EXTENSION_KEY", "SALES_CHAT_LIVE_CHAT_CAMPAIGN_ID_KEY", "SALES_CHAT_LIVE_CHAT_ENGAGEMENT_ID_KEY", "AGE_GROUP_CHILD", "AGE_GROUP_ADULT", "AGE_GROUP_ALL_AGES", "ANNUAL_PASS", "getPageIdInfo", "page", "error", "Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/Error;", "getInternalPageIdInfo", "getReviewAndPurchaseSharedInfo", "cartInformation", "Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/CartInformation;", "getConfirmationSharedInfo", "confirmationInformation", "Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/ConfirmationInformation;", "getErrorInformationSharedInfo", "getProductInformation", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/commercecheckout/ui/model/saleschat/Product;", "checkoutBody", "Lcom/disney/wdpro/bookingservices/model/CheckoutBody;", "getTotalProductSize", "", "products", "getApCommerceCompleteProductName", f0.NAME_PROPERTY, "ageGroup", "setOrderItems", "", "orderItemsList", "commerce-checkout-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@JvmName(name = "SalesChatSharedInformationUtil")
public final class SalesChatSharedInformationUtil {

    @NotNull
    public static final String AGE_GROUP_ADULT = "(Ages 10+)";

    @NotNull
    public static final String AGE_GROUP_ALL_AGES = "(Ages 3+)";

    @NotNull
    public static final String AGE_GROUP_CHILD = "(Ages 3 - 9)";

    @NotNull
    public static final String ANNUAL_PASS = "AnnualPass";

    @NotNull
    public static final String SALES_CHAT_JSON_INFORMATION_KEY = "SDE";

    @NotNull
    public static final String SALES_CHAT_LIVE_CHAT_CAMPAIGN_ID_KEY = "campaignId";

    @NotNull
    public static final String SALES_CHAT_LIVE_CHAT_ENGAGEMENT_ID_KEY = "engagementId";

    @NotNull
    public static final String SALES_CHAT_LIVE_CHAT_TILE_EXTENSION_KEY = "LiveChatTileExtension";

    @NotNull
    public static final String SALES_CHAT_PERMISSIONS_EXTENSION_KEY = "permissionsExtension";

    @NotNull
    private static final Gson gson = new Gson();

    @Nullable
    private static List<CreateOrderModel.OrderItem> orderItems;

    private static final String getApCommerceCompleteProductName(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" ");
        int iHashCode = str2.hashCode();
        if (iHashCode != -912728939) {
            if (iHashCode != 92676538) {
                if (iHashCode == 94631196 && str2.equals(DineConstants.KEY_TYPE_PERSON_CHILD)) {
                    sb.append(AGE_GROUP_CHILD);
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
            } else if (str2.equals(DineConstants.KEY_TYPE_PERSON_ADULT)) {
                sb.append("(Ages 10+)");
                String string2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                return string2;
            }
        } else if (str2.equals("allAges")) {
            sb.append("(Ages 3+)");
            String string3 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            return string3;
        }
        return str;
    }

    private static final String getConfirmationSharedInfo(ConfirmationInformation confirmationInformation) {
        Gson gson2 = gson;
        String json = gson2 == null ? gson2.toJson(confirmationInformation) : GsonInstrumentation.toJson(gson2, confirmationInformation);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    private static final String getErrorInformationSharedInfo(Error error) {
        Gson gson2 = gson;
        ErrorInformation errorInformation = new ErrorInformation(error, null, 2, null);
        String json = gson2 == null ? gson2.toJson(errorInformation) : GsonInstrumentation.toJson(gson2, errorInformation);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    private static final String getInternalPageIdInfo(String str) {
        Gson gson2 = gson;
        PageId pageId = new PageId(new Lead(str, null, 2, null), null, 2, null);
        String json = gson2 == null ? gson2.toJson(pageId) : GsonInstrumentation.toJson(gson2, pageId);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @NotNull
    public static final String getPageIdInfo(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "page");
        return CollectionsKt.listOf(getInternalPageIdInfo(str)).toString();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004e  */
    @NotNull
    public static final ArrayList<Product> getProductInformation(@NotNull CheckoutBody checkoutBody) {
        BigDecimal value;
        Intrinsics.checkNotNullParameter(checkoutBody, "checkoutBody");
        ArrayList<Product> arrayList = new ArrayList<>();
        if (checkoutBody instanceof AnnualPassesCheckoutBody) {
            List<CreateOrderModel.OrderItem> list = orderItems;
            if (list != null) {
                Intrinsics.checkNotNull(list);
                Iterator<CreateOrderModel.OrderItem> it = list.iterator();
                while (it.hasNext()) {
                    AnnualPass annualPass = it.next().getAnnualPass();
                    Intrinsics.checkNotNull(annualPass);
                    String name = annualPass.getName();
                    if (annualPass.getBaseUnitPrice() != null) {
                        AnnualPass.BaseUnitPrice baseUnitPrice = annualPass.getBaseUnitPrice();
                        Intrinsics.checkNotNull(baseUnitPrice);
                        value = baseUnitPrice.getSubtotal().getValue();
                        if (value == null) {
                            value = BigDecimal.ZERO;
                        }
                    } else {
                        value = BigDecimal.ZERO;
                    }
                    Intrinsics.checkNotNull(value);
                    arrayList.add(new Product(new ProductInformation(ANNUAL_PASS, name, value, annualPass.getProductInstanceId()), annualPass.getQuantity()));
                }
            } else {
                for (TicketOrderItem ticketOrderItem : ((AnnualPassesCheckoutBody) checkoutBody).getTicketOrderItemList()) {
                    Object objG = ticketOrderItem.getCategoryId().g(ticketOrderItem.getProductTypeId());
                    Intrinsics.checkNotNullExpressionValue(objG, "or(...)");
                    String str = (String) objG;
                    String productName = ticketOrderItem.getProductName();
                    Intrinsics.checkNotNullExpressionValue(productName, "getProductName(...)");
                    String ageGroup = ticketOrderItem.getAgeGroup();
                    Intrinsics.checkNotNullExpressionValue(ageGroup, "getAgeGroup(...)");
                    String apCommerceCompleteProductName = getApCommerceCompleteProductName(productName, ageGroup);
                    BigDecimal perItemSubtotal = ticketOrderItem.getPerItemSubtotal();
                    if (perItemSubtotal == null) {
                        perItemSubtotal = new BigDecimal(0);
                    }
                    String productInstanceId = ticketOrderItem.getProductInstanceId();
                    if (productInstanceId == null) {
                        productInstanceId = "";
                    }
                    arrayList.add(new Product(new ProductInformation(str, apCommerceCompleteProductName, perItemSubtotal, productInstanceId), ticketOrderItem.getQuantity()));
                }
            }
        } else if (checkoutBody instanceof TicketBody) {
            for (TicketOrderItem ticketOrderItem2 : ((TicketBody) checkoutBody).getTicketOrderItemList()) {
                Object objG2 = ticketOrderItem2.getCategoryId().g(ticketOrderItem2.getProductTypeId());
                Intrinsics.checkNotNullExpressionValue(objG2, "or(...)");
                String str2 = (String) objG2;
                String productName2 = ticketOrderItem2.getProductName();
                Intrinsics.checkNotNullExpressionValue(productName2, "getProductName(...)");
                BigDecimal perItemSubtotal2 = ticketOrderItem2.getPerItemSubtotal();
                if (perItemSubtotal2 == null) {
                    perItemSubtotal2 = new BigDecimal(0);
                }
                String productInstanceId2 = ticketOrderItem2.getProductInstanceId();
                if (productInstanceId2 == null) {
                    productInstanceId2 = "";
                }
                arrayList.add(new Product(new ProductInformation(str2, productName2, perItemSubtotal2, productInstanceId2), ticketOrderItem2.getQuantity()));
            }
        } else if (checkoutBody instanceof SpecialEventTicketBody) {
            for (TicketOrderItem ticketOrderItem3 : ((SpecialEventTicketBody) checkoutBody).getTicketOrderItemList()) {
                Object objG3 = ticketOrderItem3.getCategoryId().g(ticketOrderItem3.getProductTypeId());
                Intrinsics.checkNotNullExpressionValue(objG3, "or(...)");
                String str3 = (String) objG3;
                String productName3 = ticketOrderItem3.getProductName();
                Intrinsics.checkNotNullExpressionValue(productName3, "getProductName(...)");
                BigDecimal perItemSubtotal3 = ticketOrderItem3.getPerItemSubtotal();
                if (perItemSubtotal3 == null) {
                    perItemSubtotal3 = new BigDecimal(0);
                }
                String productInstanceId3 = ticketOrderItem3.getProductInstanceId();
                if (productInstanceId3 == null) {
                    productInstanceId3 = "";
                }
                arrayList.add(new Product(new ProductInformation(str3, productName3, perItemSubtotal3, productInstanceId3), ticketOrderItem3.getQuantity()));
            }
        }
        return arrayList;
    }

    private static final String getReviewAndPurchaseSharedInfo(CartInformation cartInformation) {
        Gson gson2 = gson;
        String json = gson2 == null ? gson2.toJson(cartInformation) : GsonInstrumentation.toJson(gson2, cartInformation);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public static final int getTotalProductSize(@NotNull List<Product> list) {
        Intrinsics.checkNotNullParameter(list, "products");
        Iterator<Product> it = list.iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += it.next().getQuantity();
        }
        return quantity;
    }

    public static final void setOrderItems(@NotNull List<CreateOrderModel.OrderItem> list) {
        Intrinsics.checkNotNullParameter(list, "orderItemsList");
        if (list.isEmpty() || ((CreateOrderModel.OrderItem) CollectionsKt.first(list)).getAnnualPass() == null) {
            return;
        }
        orderItems = list;
    }

    @NotNull
    public static final String getConfirmationSharedInfo(@NotNull String str, @NotNull ConfirmationInformation confirmationInformation) {
        Intrinsics.checkNotNullParameter(str, "page");
        Intrinsics.checkNotNullParameter(confirmationInformation, "confirmationInformation");
        String string = CollectionsKt.arrayListOf(new String[]{getInternalPageIdInfo(str), getConfirmationSharedInfo(confirmationInformation)}).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public static final String getPageIdInfo(@NotNull String str, @NotNull Error error) {
        Intrinsics.checkNotNullParameter(str, "page");
        Intrinsics.checkNotNullParameter(error, "error");
        return CollectionsKt.listOf(new String[]{getInternalPageIdInfo(str), getErrorInformationSharedInfo(error)}).toString();
    }

    @NotNull
    public static final String getReviewAndPurchaseSharedInfo(@NotNull String str, @NotNull CartInformation cartInformation) {
        Intrinsics.checkNotNullParameter(str, "page");
        Intrinsics.checkNotNullParameter(cartInformation, "cartInformation");
        String string = CollectionsKt.arrayListOf(new String[]{getInternalPageIdInfo(str), getReviewAndPurchaseSharedInfo(cartInformation)}).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public static final String getConfirmationSharedInfo(@NotNull String str, @NotNull ConfirmationInformation confirmationInformation, @NotNull Error error) {
        Intrinsics.checkNotNullParameter(str, "page");
        Intrinsics.checkNotNullParameter(confirmationInformation, "confirmationInformation");
        Intrinsics.checkNotNullParameter(error, "error");
        String string = CollectionsKt.arrayListOf(new String[]{getInternalPageIdInfo(str), getConfirmationSharedInfo(confirmationInformation), getErrorInformationSharedInfo(error)}).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public static final String getReviewAndPurchaseSharedInfo(@NotNull String str, @NotNull CartInformation cartInformation, @NotNull Error error) {
        Intrinsics.checkNotNullParameter(str, "page");
        Intrinsics.checkNotNullParameter(cartInformation, "cartInformation");
        Intrinsics.checkNotNullParameter(error, "error");
        String string = CollectionsKt.arrayListOf(new String[]{getInternalPageIdInfo(str), getReviewAndPurchaseSharedInfo(cartInformation), getErrorInformationSharedInfo(error)}).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
