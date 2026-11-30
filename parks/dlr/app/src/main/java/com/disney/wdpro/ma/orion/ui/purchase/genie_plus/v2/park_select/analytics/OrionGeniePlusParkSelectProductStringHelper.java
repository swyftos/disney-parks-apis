package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.domain.repositories.genieplus.model.OrionGeniePlusAvailabilityProduct;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.park_select.analytics.OrionGeniePlusParkSelectProductStringHelper;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.Period;
import java.util.ArrayList;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\"\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/OrionGeniePlusParkSelectProductStringHelper;", "", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/commons/x;)V", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;", "orderDetailItems", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/ProductsAndEvents;", "getProductsAndEvents", "([Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;)Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/ProductsAndEvents;", OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT, "getSelectedProductAndEventString", "(Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;)Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/ProductsAndEvents;", "Lcom/disney/wdpro/commons/x;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusParkSelectProductStringHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusParkSelectProductStringHelper.kt\ncom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/park_select/analytics/OrionGeniePlusParkSelectProductStringHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
public final class OrionGeniePlusParkSelectProductStringHelper {
    public static final int $stable = 8;

    @NotNull
    private final x time;

    @Inject
    public OrionGeniePlusParkSelectProductStringHelper(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.time = xVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getProductsAndEvents$lambda$0(final OrionGeniePlusParkSelectProductStringHelper orionGeniePlusParkSelectProductStringHelper, List list, final OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProduct) {
        Intrinsics.checkNotNullParameter(orionGeniePlusAvailabilityProduct, OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT);
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: x10.d
            public final Object invoke(Object obj) {
                return OrionGeniePlusParkSelectProductStringHelper.getProductsAndEvents$lambda$0$0(orionGeniePlusAvailabilityProduct, (MAAnalyticsEventString.Builder) obj);
            }
        });
        list.add(mAAnalyticsEventStringCreate.toString());
        final String strValueOf = String.valueOf(Period.between(TimeExtensionsKt.toLocalDate(orionGeniePlusParkSelectProductStringHelper.time), TimeExtensionsKt.toLocalDate(orionGeniePlusParkSelectProductStringHelper.time)).getDays());
        MAAnalyticsProductString.Companion companion = MAAnalyticsProductString.Companion;
        String productId = orionGeniePlusAvailabilityProduct.getProductId();
        String strRemovePrefix = StringsKt.removePrefix(orionGeniePlusAvailabilityProduct.getDisplayPricePer(), "$");
        if (StringsKt.isBlank(strRemovePrefix)) {
            strRemovePrefix = "0.00";
        }
        return companion.createProductString("gplus", productId, 0, strRemovePrefix, new Function1() { // from class: x10.e
            public final Object invoke(Object obj) {
                return OrionGeniePlusParkSelectProductStringHelper.getProductsAndEvents$lambda$0$3(mAAnalyticsEventStringCreate, strValueOf, orionGeniePlusParkSelectProductStringHelper, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getProductsAndEvents$lambda$0$0(OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProduct, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        String displayPricePer = orionGeniePlusAvailabilityProduct.getDisplayPricePer();
        if (StringsKt.isBlank(displayPricePer)) {
            displayPricePer = null;
        }
        if (displayPricePer != null) {
            builder.addEvent("event276", StringsKt.removePrefix(displayPricePer, "$"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getProductsAndEvents$lambda$0$3(MAAnalyticsEventString mAAnalyticsEventString, String str, OrionGeniePlusParkSelectProductStringHelper orionGeniePlusParkSelectProductStringHelper, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar17=" + str);
        builder.addConversionVar("eVar18=" + TimeExtensionsKt.toLocalDate(orionGeniePlusParkSelectProductStringHelper.time).format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSelectedProductAndEventString$lambda$0(OrionGeniePlusAvailabilityProduct orionGeniePlusAvailabilityProduct, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        String displayPricePer = orionGeniePlusAvailabilityProduct.getDisplayPricePer();
        if (StringsKt.isBlank(displayPricePer)) {
            displayPricePer = null;
        }
        if (displayPricePer != null) {
            builder.addEvent("event276", StringsKt.removePrefix(displayPricePer, "$"));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getSelectedProductAndEventString$lambda$2(MAAnalyticsEventString mAAnalyticsEventString, String str, OrionGeniePlusParkSelectProductStringHelper orionGeniePlusParkSelectProductStringHelper, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar("eVar17=" + str);
        builder.addConversionVar("eVar18=" + TimeExtensionsKt.toLocalDate(orionGeniePlusParkSelectProductStringHelper.time).format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()));
        return Unit.INSTANCE;
    }

    @NotNull
    public final ProductsAndEvents getProductsAndEvents(@NotNull OrionGeniePlusAvailabilityProduct... orderDetailItems) {
        Intrinsics.checkNotNullParameter(orderDetailItems, "orderDetailItems");
        final ArrayList arrayList = new ArrayList();
        return new ProductsAndEvents(ArraysKt.joinToString$default(orderDetailItems, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: x10.c
            public final Object invoke(Object obj) {
                return OrionGeniePlusParkSelectProductStringHelper.getProductsAndEvents$lambda$0(this.a, arrayList, (OrionGeniePlusAvailabilityProduct) obj);
            }
        }, 30, (Object) null), CollectionsKt.joinToString$default(CollectionsKt.distinct(arrayList), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
    }

    @NotNull
    public final ProductsAndEvents getSelectedProductAndEventString(@NotNull final OrionGeniePlusAvailabilityProduct product) {
        Intrinsics.checkNotNullParameter(product, OrionDeepLinkConstants.PAM_MODIFY_BUNDLE_PRODUCT);
        final String strValueOf = String.valueOf(Period.between(TimeExtensionsKt.toLocalDate(this.time), TimeExtensionsKt.toLocalDate(this.time)).getDays());
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: x10.a
            public final Object invoke(Object obj) {
                return OrionGeniePlusParkSelectProductStringHelper.getSelectedProductAndEventString$lambda$0(product, (MAAnalyticsEventString.Builder) obj);
            }
        });
        MAAnalyticsProductString.Companion companion = MAAnalyticsProductString.Companion;
        String productId = product.getProductId();
        String strRemovePrefix = StringsKt.removePrefix(product.getDisplayPricePer(), "$");
        if (StringsKt.isBlank(strRemovePrefix)) {
            strRemovePrefix = "0.00";
        }
        return new ProductsAndEvents(companion.createProductString("gplus", productId, 0, strRemovePrefix, new Function1() { // from class: x10.b
            public final Object invoke(Object obj) {
                return OrionGeniePlusParkSelectProductStringHelper.getSelectedProductAndEventString$lambda$2(mAAnalyticsEventStringCreate, strValueOf, this, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString(), mAAnalyticsEventStringCreate.toString());
    }
}
