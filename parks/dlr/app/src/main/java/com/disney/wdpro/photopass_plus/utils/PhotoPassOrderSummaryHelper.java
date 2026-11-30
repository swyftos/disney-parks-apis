package com.disney.wdpro.photopass_plus.utils;

import android.content.Context;
import com.disney.wdpro.photopass_plus.R;
import com.disney.wdpro.photopass_plus.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopass_plus.models.CapturedMediaInfo;
import com.disney.wdpro.photopass_plus.models.PhotoPassProduct;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.google.common.base.s;
import com.google.common.base.y;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.MissingFormatArgumentException;
import java.util.UnknownFormatConversionException;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class PhotoPassOrderSummaryHelper {
    private static final String MM_ONE_DAY_EXPIRY_CHECKBOX_LABEL_DATE_FORMAT = "EEEE, MMMM d, yyyy";
    private CapturedMediaInfo capturedMediaInfo;
    private Context context;
    private String expirationPolicyCheckBoxLabel;
    private SelectedTicketProducts selectedTicketProducts;

    /* JADX INFO: renamed from: com.disney.wdpro.photopass_plus.utils.PhotoPassOrderSummaryHelper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType;

        static {
            int[] iArr = new int[ProductCategoryType.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType = iArr;
            try {
                iArr[ProductCategoryType.PHOTO_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[ProductCategoryType.MEMORY_MAKER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public PhotoPassOrderSummaryHelper(Context context, CapturedMediaInfo capturedMediaInfo, SelectedTicketProducts selectedTicketProducts) {
        s.t(context, "Context is null!");
        s.t(capturedMediaInfo, "CapturedMediaInfo is null!");
        s.t(capturedMediaInfo.getCaptureDate(), "CapturedMediaInfo capture date is null!");
        s.t(selectedTicketProducts, "SelectedTicketProducts is null!");
        s.t(selectedTicketProducts.getProductCategoryType(), "ProductCategoryType product category type is null!");
        this.context = context;
        this.capturedMediaInfo = capturedMediaInfo;
        this.selectedTicketProducts = selectedTicketProducts;
        this.expirationPolicyCheckBoxLabel = checkProductForExpirationPolicyCheckBoxLabel();
    }

    private String checkProductForExpirationPolicyCheckBoxLabel() {
        ProductCategoryType productCategoryType = this.selectedTicketProducts.getProductCategoryType();
        PhotoPassProduct product = PhotoPassProduct.getProduct(this.selectedTicketProducts);
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$ProductCategoryType[productCategoryType.ordinal()];
        if (i == 1) {
            return PhotoPassProduct.ONE_DAY_MEMORY_MAKER.equals(product) ? formatExpirationDateString(this.context.getString(R.string.order_confirm_memory_maker_one_day_dlr_expiration_policy), this.context.getString(R.string.order_confirm_memory_maker_one_day_dlr_expiration_policy_fallback)) : PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.order_confirm_photo_pass_expiration_policy));
        }
        if (i != 2) {
            return "";
        }
        if (PhotoPassProduct.ONE_DAY_MEMORY_MAKER.equals(product)) {
            return formatExpirationDateString(this.context.getString(R.string.order_confirm_memory_maker_one_day_expiration_policy), this.context.getString(R.string.order_confirm_memory_maker_one_day_expiration_policy_fallback));
        }
        return PhotoPassProduct.MULTI_DAY_MEMORY_MAKER.equals(product) ? PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.order_confirm_memory_maker_thirty_day_expiration_policy)) : "";
    }

    private String formatExpirationDateString(String str, String str2) {
        try {
            return String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(str), new SimpleDateFormat(MM_ONE_DAY_EXPIRY_CHECKBOX_LABEL_DATE_FORMAT, Locale.ENGLISH).format(this.capturedMediaInfo.getCaptureDate()));
        } catch (MissingFormatArgumentException | UnknownFormatConversionException unused) {
            return str2;
        }
    }

    public String getExpirationPolicyCheckBoxLabel() {
        return this.expirationPolicyCheckBoxLabel;
    }

    public boolean isExpirationPolicyCheckBoxRequired() {
        return !y.b(this.expirationPolicyCheckBoxLabel);
    }
}
