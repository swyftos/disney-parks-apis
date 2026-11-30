package com.disney.commerce.hkdlcommercelib.domain.mapper;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.entity.ProductDiscountPrice;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.Localization;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.Price;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.ProductPriceResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/mapper/ProductPriceMapper;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "convertProductPrice", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/ProductDiscountPrice;", "response", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/ProductPriceResponse;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProductPriceMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductPriceMapper.kt\ncom/disney/commerce/hkdlcommercelib/domain/mapper/ProductPriceMapper\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,30:1\n126#2:31\n153#2,3:32\n*S KotlinDebug\n*F\n+ 1 ProductPriceMapper.kt\ncom/disney/commerce/hkdlcommercelib/domain/mapper/ProductPriceMapper\n*L\n11#1:31\n11#1:32,3\n*E\n"})
public final class ProductPriceMapper {
    public static final int $stable = 0;

    @Inject
    public ProductPriceMapper() {
    }

    public final List<ProductDiscountPrice> convertProductPrice(ProductPriceResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Map<String, Localization> code = response.getCode();
        Map<String, Price> productPrice = response.getProductPrice();
        ArrayList arrayList = new ArrayList(productPrice.size());
        for (Map.Entry<String, Price> entry : productPrice.entrySet()) {
            List listSplit$default = StringsKt.split$default(entry.getKey(), new String[]{"_"}, false, 0, 6, (Object) null);
            String str = null;
            String str2 = !listSplit$default.isEmpty() ? (String) listSplit$default.get(0) : null;
            String str3 = listSplit$default.size() >= 2 ? (String) listSplit$default.get(1) : null;
            if (listSplit$default.size() >= 3) {
                str = (String) listSplit$default.get(2);
            }
            arrayList.add(new ProductDiscountPrice(str2, str3, str, entry.getValue().getCode(), entry.getValue().getOriginalPrice(), entry.getValue().getNetPrice(), entry.getValue().getResultType().contains("DISCOUNT"), entry.getValue().getDiscountPercentage(), entry.getValue().getDiscountAmount(), entry.getValue().getMaRelated(), code.get(entry.getValue().getCode())));
        }
        return arrayList;
    }
}
