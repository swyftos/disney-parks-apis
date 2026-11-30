package com.disney.wdpro.zootopia_ui_lib.model.mailbox;

import androidx.annotation.Keep;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaUIAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/model/mailbox/ExtraData;", "Ljava/io/Serializable;", ZootopiaUIAnalyticsConstants.PROPERTY_KEY_COUPON_NAME, "", ZootopiaUIAnalyticsConstants.PROPERTY_KEY_COUPON_ID, ZootopiaUIAnalyticsConstants.PROPERTY_KEY_COUPON_PRODUCT_CODE, "coupon_sku", ZootopiaUIAnalyticsConstants.PROPERTY_KEY_COUPON_TYPE, ZootopiaUIAnalyticsConstants.PROPERTY_KEY_REDEMPTION_TYPE, ZootopiaUIAnalyticsConstants.PROPERTY_KEY_REDEMPTION_METHOD, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCoupon_name", "()Ljava/lang/String;", "getCoupon_id", "getCoupon_product_code", "getCoupon_sku", "getCoupon_type", "getRedemption_type", "getRedemption_method", "component1", "component2", "component3", "component4", "component5", "component6", "component7", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ExtraData implements Serializable {
    private final String coupon_id;
    private final String coupon_name;
    private final String coupon_product_code;
    private final String coupon_sku;
    private final String coupon_type;
    private final String redemption_method;
    private final String redemption_type;

    public ExtraData(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.coupon_name = str;
        this.coupon_id = str2;
        this.coupon_product_code = str3;
        this.coupon_sku = str4;
        this.coupon_type = str5;
        this.redemption_type = str6;
        this.redemption_method = str7;
    }

    public static /* synthetic */ ExtraData copy$default(ExtraData extraData, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = extraData.coupon_name;
        }
        if ((i & 2) != 0) {
            str2 = extraData.coupon_id;
        }
        if ((i & 4) != 0) {
            str3 = extraData.coupon_product_code;
        }
        if ((i & 8) != 0) {
            str4 = extraData.coupon_sku;
        }
        if ((i & 16) != 0) {
            str5 = extraData.coupon_type;
        }
        if ((i & 32) != 0) {
            str6 = extraData.redemption_type;
        }
        if ((i & 64) != 0) {
            str7 = extraData.redemption_method;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return extraData.copy(str, str2, str11, str4, str10, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCoupon_name() {
        return this.coupon_name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCoupon_id() {
        return this.coupon_id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCoupon_product_code() {
        return this.coupon_product_code;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCoupon_sku() {
        return this.coupon_sku;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCoupon_type() {
        return this.coupon_type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRedemption_type() {
        return this.redemption_type;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRedemption_method() {
        return this.redemption_method;
    }

    public final ExtraData copy(String coupon_name, String coupon_id, String coupon_product_code, String coupon_sku, String coupon_type, String redemption_type, String redemption_method) {
        return new ExtraData(coupon_name, coupon_id, coupon_product_code, coupon_sku, coupon_type, redemption_type, redemption_method);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtraData)) {
            return false;
        }
        ExtraData extraData = (ExtraData) other;
        return Intrinsics.areEqual(this.coupon_name, extraData.coupon_name) && Intrinsics.areEqual(this.coupon_id, extraData.coupon_id) && Intrinsics.areEqual(this.coupon_product_code, extraData.coupon_product_code) && Intrinsics.areEqual(this.coupon_sku, extraData.coupon_sku) && Intrinsics.areEqual(this.coupon_type, extraData.coupon_type) && Intrinsics.areEqual(this.redemption_type, extraData.redemption_type) && Intrinsics.areEqual(this.redemption_method, extraData.redemption_method);
    }

    public final String getCoupon_id() {
        return this.coupon_id;
    }

    public final String getCoupon_name() {
        return this.coupon_name;
    }

    public final String getCoupon_product_code() {
        return this.coupon_product_code;
    }

    public final String getCoupon_sku() {
        return this.coupon_sku;
    }

    public final String getCoupon_type() {
        return this.coupon_type;
    }

    public final String getRedemption_method() {
        return this.redemption_method;
    }

    public final String getRedemption_type() {
        return this.redemption_type;
    }

    public int hashCode() {
        String str = this.coupon_name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.coupon_id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.coupon_product_code;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.coupon_sku;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.coupon_type;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.redemption_type;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.redemption_method;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "ExtraData(coupon_name=" + this.coupon_name + ", coupon_id=" + this.coupon_id + ", coupon_product_code=" + this.coupon_product_code + ", coupon_sku=" + this.coupon_sku + ", coupon_type=" + this.coupon_type + ", redemption_type=" + this.redemption_type + ", redemption_method=" + this.redemption_method + ")";
    }
}
