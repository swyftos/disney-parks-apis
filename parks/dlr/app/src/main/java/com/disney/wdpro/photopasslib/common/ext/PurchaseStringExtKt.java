package com.disney.wdpro.photopasslib.common.ext;

import com.disney.wdpro.bookingservices.product.AgeGroup;
import com.disney.wdpro.photopass.services.model.LexVASDiscountGroupSTD;
import com.google.common.base.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"getAllAgesATSCode", "", "product", "Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTD;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PurchaseStringExtKt {
    @NotNull
    public static final String getAllAgesATSCode(@NotNull LexVASDiscountGroupSTD lexVASDiscountGroupSTD) {
        Intrinsics.checkNotNullParameter(lexVASDiscountGroupSTD, "product");
        String ageGroup = lexVASDiscountGroupSTD.getAgeGroup();
        String category = AgeGroup.ALL_AGES.getCategory();
        Intrinsics.checkNotNullExpressionValue(category, "getCategory(...)");
        String str = ageGroup.compareTo(category) == 0 ? (String) p.b(lexVASDiscountGroupSTD.getSku()).c() : "";
        Intrinsics.checkNotNull(str);
        return str;
    }
}
