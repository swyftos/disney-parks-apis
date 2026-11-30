package com.disney.wdpro.base_sales_ui_lib.utils;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryDetails;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class RemoteConfigurationUtils {

    /* JADX INFO: renamed from: com.disney.wdpro.base_sales_ui_lib.utils.RemoteConfigurationUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType;

        static {
            int[] iArr = new int[ProductCategoryType.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType = iArr;
            try {
                iArr[ProductCategoryType.MEMORY_MAKER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.PHOTO_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.MAX_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private RemoteConfigurationUtils() {
    }

    public static boolean isForceUpgradeRequired(ProductCategoryDetails productCategoryDetails, RemoteConfiguration remoteConfiguration, a aVar) {
        return isUpgradeRequiredForProductCategory(productCategoryDetails, remoteConfiguration, aVar);
    }

    public static boolean isSalesEnabled(ProductCategoryDetails productCategoryDetails, RemoteConfiguration remoteConfiguration, a aVar) {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[productCategoryDetails.getProductCategoryType().ordinal()];
        if (i == 1 || i == 2) {
            return Boolean.TRUE.equals(remoteConfiguration.getAsType("enablePhotoPassCommerce", Boolean.class));
        }
        return i != 3 ? Boolean.TRUE.equals(remoteConfiguration.getAsType("enableTicketSales", Boolean.class)) : Boolean.TRUE.equals(remoteConfiguration.getAsType("enableMaxPassSales", Boolean.class));
    }

    public static boolean isUpgradeRequiredForProductCategory(ProductCategoryDetails productCategoryDetails, RemoteConfiguration remoteConfiguration, a aVar) {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[productCategoryDetails.getProductCategoryType().ordinal()];
        if (i == 1 || i == 2) {
            return aVar.b((String) remoteConfiguration.getAsType("minAppVersionCodeForPhotoPassCommerceAndroid", String.class), false);
        }
        return i != 3 ? aVar.b((String) remoteConfiguration.getAsType("minAppVersionCodeForTicketSalesAndroid", String.class), false) : aVar.b((String) remoteConfiguration.getAsType("minAppVersionCodeForMaxPassSalesAndroid", String.class), false);
    }
}
