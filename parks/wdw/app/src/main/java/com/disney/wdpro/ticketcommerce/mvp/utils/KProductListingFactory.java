package com.disney.wdpro.ticketcommerce.mvp.utils;

import com.disney.wdpro.ticketcommerce.mvp.models.KProductCard;
import com.disney.wdpro.ticketcommerce.mvp.models.KTicketModel;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.KListOfSellableTicketsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.KProductData;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.KTicketDay;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J \u0010\b\u001a\u00020\t2\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/mvp/utils/KProductListingFactory;", "", "<init>", "()V", "buildTicketsModel", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KTicketModel;", "rawResponse", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KListOfSellableTicketsResponse;", "isZeroNumDaysReturned", "", "ticketDays", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KTicketDay;", "Lkotlin/collections/ArrayList;", "getKProductCard", "Lcom/disney/wdpro/ticketcommerce/mvp/models/KProductCard;", "productData", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KProductData;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKProductListingFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KProductListingFactory.kt\ncom/disney/wdpro/ticketcommerce/mvp/utils/KProductListingFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,60:1\n1869#2,2:61\n*S KotlinDebug\n*F\n+ 1 KProductListingFactory.kt\ncom/disney/wdpro/ticketcommerce/mvp/utils/KProductListingFactory\n*L\n29#1:61,2\n*E\n"})
public final class KProductListingFactory {
    @Inject
    public KProductListingFactory() {
    }

    private final KProductCard getKProductCard(KProductData productData) {
        String title = productData.getTitle();
        String description = productData.getDescription();
        String parkSpecificDescription = productData.getParkSpecificDescription();
        List adultProducts = productData.getAdultProducts();
        if (adultProducts == null) {
            adultProducts = CollectionsKt.emptyList();
        }
        List list = adultProducts;
        List childProducts = productData.getChildProducts();
        if (childProducts == null) {
            childProducts = CollectionsKt.emptyList();
        }
        return new KProductCard(title, description, parkSpecificDescription, list, childProducts, productData.getImageUrl());
    }

    private final boolean isZeroNumDaysReturned(ArrayList<KTicketDay> ticketDays) {
        Iterator<KTicketDay> it = ticketDays.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            KTicketDay next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Integer numDays = next.getNumDays();
            if (numDays != null && numDays.intValue() == 0) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final KTicketModel buildTicketsModel(@NotNull KListOfSellableTicketsResponse rawResponse) {
        Intrinsics.checkNotNullParameter(rawResponse, "rawResponse");
        HashMap map = new HashMap();
        Map products = rawResponse.getProducts();
        boolean z = false;
        if (products != null) {
            ArrayList<KTicketDay> ticketDays = rawResponse.getTicketDays();
            if (ticketDays != null && (products.isEmpty() || isZeroNumDaysReturned(ticketDays))) {
                z = true;
            }
            for (Map.Entry entry : products.entrySet()) {
                map.put(entry.getKey(), getKProductCard((KProductData) entry.getValue()));
            }
        }
        return new KTicketModel(z, map);
    }
}
