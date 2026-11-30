package com.disney.wdpro.sag.data.datasource.database.bag.converter;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.SignedCart;
import com.disney.wdpro.sag.data.datasource.database.BaseTypeConverter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/data/datasource/database/bag/converter/SignedCartTypeConverter;", "Lcom/disney/wdpro/sag/data/datasource/database/BaseTypeConverter;", "<init>", "()V", "fromSignedCartToString", "", "signedCart", "Lcom/disney/wdpro/sag/checkout/model/SignedCart;", "toSignedCartFromString", "signedCartJsonString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@Instrumented
public final class SignedCartTypeConverter extends BaseTypeConverter {
    public static final int $stable = 8;

    @NotNull
    public final String fromSignedCartToString(@NotNull SignedCart signedCart) {
        Intrinsics.checkNotNullParameter(signedCart, "signedCart");
        Gson gson = getGson();
        String json = gson == null ? gson.toJson(signedCart) : GsonInstrumentation.toJson(gson, signedCart);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @NotNull
    public final SignedCart toSignedCartFromString(@NotNull String signedCartJsonString) {
        Intrinsics.checkNotNullParameter(signedCartJsonString, "signedCartJsonString");
        Gson gson = getGson();
        Object objFromJson = gson == null ? gson.fromJson(signedCartJsonString, SignedCart.class) : GsonInstrumentation.fromJson(gson, signedCartJsonString, SignedCart.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (SignedCart) objFromJson;
    }
}
