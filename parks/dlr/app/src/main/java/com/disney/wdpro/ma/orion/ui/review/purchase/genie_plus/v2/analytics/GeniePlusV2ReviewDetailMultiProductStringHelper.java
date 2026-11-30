package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.order.model.OrionGeniePlusOrderDetails;
import com.disney.wdpro.ma.orion.services.ea.models.response.Guest;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.maps.GeniePlusV2ReviewDetailScreenLoadContextMap;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.Period;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailMultiProductStringHelper;", "", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;", "orderDetailItems", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/maps/GeniePlusV2ReviewDetailScreenLoadContextMap$ProductsAndEvents;", "getProductsAndEvents", "([Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails$OrionGeniePlusOrderItemDetails;)Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/maps/GeniePlusV2ReviewDetailScreenLoadContextMap$ProductsAndEvents;", "Lcom/disney/wdpro/commons/x;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeniePlusV2ReviewDetailMultiProductStringHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeniePlusV2ReviewDetailMultiProductStringHelper.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailMultiProductStringHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n1#2:53\n1761#3,3:54\n*S KotlinDebug\n*F\n+ 1 GeniePlusV2ReviewDetailMultiProductStringHelper.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/analytics/GeniePlusV2ReviewDetailMultiProductStringHelper\n*L\n23#1:54,3\n*E\n"})
public final class GeniePlusV2ReviewDetailMultiProductStringHelper {
    public static final int $stable = 8;

    @NotNull
    private final x time;

    @Inject
    public GeniePlusV2ReviewDetailMultiProductStringHelper(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getProductsAndEvents$lambda$0(GeniePlusV2ReviewDetailMultiProductStringHelper geniePlusV2ReviewDetailMultiProductStringHelper, List list, final OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails) {
        Intrinsics.checkNotNullParameter(orionGeniePlusOrderItemDetails, OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT);
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.a
            public final Object invoke(Object obj) {
                return GeniePlusV2ReviewDetailMultiProductStringHelper.getProductsAndEvents$lambda$0$0(orionGeniePlusOrderItemDetails, (MAAnalyticsEventString.Builder) obj);
            }
        });
        list.add(mAAnalyticsEventStringCreate.toString());
        final int size = orionGeniePlusOrderItemDetails.getGuests().size();
        final String strValueOf = String.valueOf(Period.between(orionGeniePlusOrderItemDetails.getDate(), TimeExtensionsKt.toLocalDate(geniePlusV2ReviewDetailMultiProductStringHelper.time)).getDays());
        MAAnalyticsProductString.Companion companion = MAAnalyticsProductString.Companion;
        String productId = orionGeniePlusOrderItemDetails.getProductId();
        String strRemovePrefix = StringsKt.removePrefix(orionGeniePlusOrderItemDetails.getTotalPrice(), "$");
        if (StringsKt.isBlank(strRemovePrefix)) {
            strRemovePrefix = "0.00";
        }
        return companion.createProductString("gplus", productId, size, strRemovePrefix, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.b
            public final Object invoke(Object obj) {
                return GeniePlusV2ReviewDetailMultiProductStringHelper.getProductsAndEvents$lambda$0$3(mAAnalyticsEventStringCreate, size, strValueOf, orionGeniePlusOrderItemDetails, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getProductsAndEvents$lambda$0$0(OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        List guests = orionGeniePlusOrderItemDetails.getGuests();
        List list = guests;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    guests = null;
                    break;
                }
            } while (!Intrinsics.areEqual(((Guest) it.next()).getPrimary(), Boolean.TRUE));
        } else {
            guests = null;
            break;
        }
        if (guests != null) {
            builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
        }
        String productPricePer = orionGeniePlusOrderItemDetails.getProductPricePer();
        String str = StringsKt.isBlank(productPricePer) ? null : productPricePer;
        if (str != null) {
            builder.addEvent("event276", StringsKt.removePrefix(str, "$"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getProductsAndEvents$lambda$0$3(MAAnalyticsEventString mAAnalyticsEventString, int i, String str, OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetails, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar104=" + i);
        builder.addConversionVar("eVar17=" + str);
        builder.addConversionVar("eVar18=" + orionGeniePlusOrderItemDetails.getDate().format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()));
        return Unit.INSTANCE;
    }

    @NotNull
    public final GeniePlusV2ReviewDetailScreenLoadContextMap.ProductsAndEvents getProductsAndEvents(@NotNull OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails... orderDetailItems) {
        Intrinsics.checkNotNullParameter(orderDetailItems, "orderDetailItems");
        final ArrayList arrayList = new ArrayList();
        return new GeniePlusV2ReviewDetailScreenLoadContextMap.ProductsAndEvents(ArraysKt.joinToString$default(orderDetailItems, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.analytics.c
            public final Object invoke(Object obj) {
                return GeniePlusV2ReviewDetailMultiProductStringHelper.getProductsAndEvents$lambda$0(this.a, arrayList, (OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails) obj);
            }
        }, 30, (Object) null), CollectionsKt.joinToString$default(CollectionsKt.distinct(arrayList), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }
}
