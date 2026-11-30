package com.disney.wdpro.sag.price_checker.data.api.ext;

import com.disney.wdpro.sag.data.service.model.StoreSettings;
import com.disney.wdpro.sag.price_checker.data.api.model.PriceCheckerSettings;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toStoreSettings", "Lcom/disney/wdpro/sag/data/service/model/StoreSettings;", "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings;", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class PriceCheckerExtKt {
    @NotNull
    public static final StoreSettings toStoreSettings(@NotNull PriceCheckerSettings priceCheckerSettings) {
        Intrinsics.checkNotNullParameter(priceCheckerSettings, "<this>");
        Integer distanceInMeters = priceCheckerSettings.getDistanceInMeters();
        List<StoreSettings.Coordinate> geolocationCoordinates = priceCheckerSettings.getGeolocationCoordinates();
        Boolean enableDiscountsInCart = priceCheckerSettings.getEnableDiscountsInCart();
        Boolean enableGeolocationValidation = priceCheckerSettings.getEnableGeolocationValidation();
        boolean zBooleanValue = enableGeolocationValidation != null ? enableGeolocationValidation.booleanValue() : false;
        Boolean enableQRCodeBypassForGeolocationValidation = priceCheckerSettings.getEnableQRCodeBypassForGeolocationValidation();
        boolean zBooleanValue2 = enableQRCodeBypassForGeolocationValidation != null ? enableQRCodeBypassForGeolocationValidation.booleanValue() : false;
        Boolean enableCheckoutGeolocationValidation = priceCheckerSettings.getEnableCheckoutGeolocationValidation();
        boolean zBooleanValue3 = enableCheckoutGeolocationValidation != null ? enableCheckoutGeolocationValidation.booleanValue() : false;
        Boolean enableQRCodeBypassForCheckoutGeolocationValidation = priceCheckerSettings.getEnableQRCodeBypassForCheckoutGeolocationValidation();
        return new StoreSettings(distanceInMeters, geolocationCoordinates, enableDiscountsInCart, zBooleanValue, zBooleanValue2, zBooleanValue3, enableQRCodeBypassForCheckoutGeolocationValidation != null ? enableQRCodeBypassForCheckoutGeolocationValidation.booleanValue() : false, priceCheckerSettings.getContinuousScannerAutoDismissInSeconds(), null, 256, null);
    }
}
