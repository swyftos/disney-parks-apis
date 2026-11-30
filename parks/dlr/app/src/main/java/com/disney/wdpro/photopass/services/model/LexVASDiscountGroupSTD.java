package com.disney.wdpro.photopass.services.model;

import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\bE\b\u0086\b\u0018\u00002\u00020\u0001Bç\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0013\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003¢\u0006\u0004\b!\u0010\"J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0006HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0010HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0013HÆ\u0003J\t\u0010P\u001a\u00020\u0013HÆ\u0003J\t\u0010Q\u001a\u00020\u0013HÆ\u0003J\t\u0010R\u001a\u00020\u0017HÆ\u0003J\t\u0010S\u001a\u00020\u0017HÆ\u0003J\t\u0010T\u001a\u00020\u0013HÆ\u0003J\u000f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bHÆ\u0003J\u000f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bHÆ\u0003J\u000f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bHÆ\u0003J\u000f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bHÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\u009b\u0002\u0010[\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00132\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u0003HÆ\u0001J\u0013\u0010\\\u001a\u00020\u00172\b\u0010]\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010^\u001a\u00020\u0010HÖ\u0001J\t\u0010_\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010$R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010$R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b5\u00104R\u0011\u0010\u0015\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\u0018\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b9\u00108R\u0011\u0010\u0019\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b:\u00104R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b¢\u0006\b\n\u0000\u001a\u0004\b=\u0010<R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b¢\u0006\b\n\u0000\u001a\u0004\b>\u0010<R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b¢\u0006\b\n\u0000\u001a\u0004\b?\u0010<R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010$R\u0011\u0010 \u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010$¨\u0006`"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTD;", "", "productInstanceId", "", "productId", "names", "Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNames;", PhotoPassConstants.DESTINATION_ID_KEY, PhotoPassConstants.STORE_ID_KEY, "discountGroupId", "productType", "sourceSystem", "sku", "categoryId", "ageGroup", "numDays", "", "currency", "subtotal", "", "tax", "total", "renewal", "", "upgrade", "subTotalPricePerDay", "addOns", "", "entitlementIds", "policyIds", "deliveryOptions", "sellableStartDateTime", "sellableEndDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNames;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;DDDZZDLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getProductInstanceId", "()Ljava/lang/String;", "getProductId", "getNames", "()Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNames;", "getDestinationId", "getStoreId", "getDiscountGroupId", "getProductType", "getSourceSystem", "getSku", "getCategoryId", "getAgeGroup", "getNumDays", "()I", "getCurrency", "getSubtotal", "()D", "getTax", "getTotal", "getRenewal", "()Z", "getUpgrade", "getSubTotalPricePerDay", "getAddOns", "()Ljava/util/List;", "getEntitlementIds", "getPolicyIds", "getDeliveryOptions", "getSellableStartDateTime", "getSellableEndDateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "equals", "other", "hashCode", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class LexVASDiscountGroupSTD {

    @NotNull
    private final List<String> addOns;

    @NotNull
    private final String ageGroup;

    @NotNull
    private final String categoryId;

    @NotNull
    private final String currency;

    @NotNull
    private final List<String> deliveryOptions;

    @NotNull
    private final String destinationId;

    @NotNull
    private final String discountGroupId;

    @NotNull
    private final List<String> entitlementIds;

    @NotNull
    private final LexVASDiscountGroupSTDNames names;
    private final int numDays;

    @NotNull
    private final List<String> policyIds;

    @NotNull
    private final String productId;

    @NotNull
    private final String productInstanceId;

    @NotNull
    private final String productType;
    private final boolean renewal;

    @NotNull
    private final String sellableEndDateTime;

    @NotNull
    private final String sellableStartDateTime;

    @NotNull
    private final String sku;

    @NotNull
    private final String sourceSystem;

    @NotNull
    private final String storeId;
    private final double subTotalPricePerDay;
    private final double subtotal;
    private final double tax;
    private final double total;
    private final boolean upgrade;

    public LexVASDiscountGroupSTD(@NotNull String str, @NotNull String str2, @NotNull LexVASDiscountGroupSTDNames lexVASDiscountGroupSTDNames, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, int i, @NotNull String str11, double d, double d2, double d3, boolean z, boolean z2, double d4, @NotNull List<String> list, @NotNull List<String> list2, @NotNull List<String> list3, @NotNull List<String> list4, @NotNull String str12, @NotNull String str13) {
        Intrinsics.checkNotNullParameter(str, "productInstanceId");
        Intrinsics.checkNotNullParameter(str2, "productId");
        Intrinsics.checkNotNullParameter(lexVASDiscountGroupSTDNames, "names");
        Intrinsics.checkNotNullParameter(str3, PhotoPassConstants.DESTINATION_ID_KEY);
        Intrinsics.checkNotNullParameter(str4, PhotoPassConstants.STORE_ID_KEY);
        Intrinsics.checkNotNullParameter(str5, "discountGroupId");
        Intrinsics.checkNotNullParameter(str6, "productType");
        Intrinsics.checkNotNullParameter(str7, "sourceSystem");
        Intrinsics.checkNotNullParameter(str8, "sku");
        Intrinsics.checkNotNullParameter(str9, "categoryId");
        Intrinsics.checkNotNullParameter(str10, "ageGroup");
        Intrinsics.checkNotNullParameter(str11, "currency");
        Intrinsics.checkNotNullParameter(list, "addOns");
        Intrinsics.checkNotNullParameter(list2, "entitlementIds");
        Intrinsics.checkNotNullParameter(list3, "policyIds");
        Intrinsics.checkNotNullParameter(list4, "deliveryOptions");
        Intrinsics.checkNotNullParameter(str12, "sellableStartDateTime");
        Intrinsics.checkNotNullParameter(str13, "sellableEndDateTime");
        this.productInstanceId = str;
        this.productId = str2;
        this.names = lexVASDiscountGroupSTDNames;
        this.destinationId = str3;
        this.storeId = str4;
        this.discountGroupId = str5;
        this.productType = str6;
        this.sourceSystem = str7;
        this.sku = str8;
        this.categoryId = str9;
        this.ageGroup = str10;
        this.numDays = i;
        this.currency = str11;
        this.subtotal = d;
        this.tax = d2;
        this.total = d3;
        this.renewal = z;
        this.upgrade = z2;
        this.subTotalPricePerDay = d4;
        this.addOns = list;
        this.entitlementIds = list2;
        this.policyIds = list3;
        this.deliveryOptions = list4;
        this.sellableStartDateTime = str12;
        this.sellableEndDateTime = str13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LexVASDiscountGroupSTD copy$default(LexVASDiscountGroupSTD lexVASDiscountGroupSTD, String str, String str2, LexVASDiscountGroupSTDNames lexVASDiscountGroupSTDNames, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, String str11, double d, double d2, double d3, boolean z, boolean z2, double d4, List list, List list2, List list3, List list4, String str12, String str13, int i2, Object obj) {
        String str14;
        String str15;
        String str16 = (i2 & 1) != 0 ? lexVASDiscountGroupSTD.productInstanceId : str;
        String str17 = (i2 & 2) != 0 ? lexVASDiscountGroupSTD.productId : str2;
        LexVASDiscountGroupSTDNames lexVASDiscountGroupSTDNames2 = (i2 & 4) != 0 ? lexVASDiscountGroupSTD.names : lexVASDiscountGroupSTDNames;
        String str18 = (i2 & 8) != 0 ? lexVASDiscountGroupSTD.destinationId : str3;
        String str19 = (i2 & 16) != 0 ? lexVASDiscountGroupSTD.storeId : str4;
        String str20 = (i2 & 32) != 0 ? lexVASDiscountGroupSTD.discountGroupId : str5;
        String str21 = (i2 & 64) != 0 ? lexVASDiscountGroupSTD.productType : str6;
        String str22 = (i2 & 128) != 0 ? lexVASDiscountGroupSTD.sourceSystem : str7;
        String str23 = (i2 & 256) != 0 ? lexVASDiscountGroupSTD.sku : str8;
        String str24 = (i2 & 512) != 0 ? lexVASDiscountGroupSTD.categoryId : str9;
        String str25 = (i2 & 1024) != 0 ? lexVASDiscountGroupSTD.ageGroup : str10;
        int i3 = (i2 & 2048) != 0 ? lexVASDiscountGroupSTD.numDays : i;
        String str26 = (i2 & 4096) != 0 ? lexVASDiscountGroupSTD.currency : str11;
        String str27 = str16;
        String str28 = str17;
        double d5 = (i2 & 8192) != 0 ? lexVASDiscountGroupSTD.subtotal : d;
        double d6 = (i2 & 16384) != 0 ? lexVASDiscountGroupSTD.tax : d2;
        double d7 = (i2 & 32768) != 0 ? lexVASDiscountGroupSTD.total : d3;
        boolean z3 = (i2 & ImageMetadata.CONTROL_AE_ANTIBANDING_MODE) != 0 ? lexVASDiscountGroupSTD.renewal : z;
        boolean z4 = (i2 & 131072) != 0 ? lexVASDiscountGroupSTD.upgrade : z2;
        double d8 = d7;
        double d9 = (i2 & 262144) != 0 ? lexVASDiscountGroupSTD.subTotalPricePerDay : d4;
        List list5 = (i2 & ImageMetadata.LENS_APERTURE) != 0 ? lexVASDiscountGroupSTD.addOns : list;
        List list6 = (i2 & ImageMetadata.SHADING_MODE) != 0 ? lexVASDiscountGroupSTD.entitlementIds : list2;
        List list7 = list5;
        List list8 = (i2 & 2097152) != 0 ? lexVASDiscountGroupSTD.policyIds : list3;
        List list9 = (i2 & 4194304) != 0 ? lexVASDiscountGroupSTD.deliveryOptions : list4;
        String str29 = (i2 & 8388608) != 0 ? lexVASDiscountGroupSTD.sellableStartDateTime : str12;
        if ((i2 & 16777216) != 0) {
            str15 = str29;
            str14 = lexVASDiscountGroupSTD.sellableEndDateTime;
        } else {
            str14 = str13;
            str15 = str29;
        }
        return lexVASDiscountGroupSTD.copy(str27, str28, lexVASDiscountGroupSTDNames2, str18, str19, str20, str21, str22, str23, str24, str25, i3, str26, d5, d6, d8, z3, z4, d9, list7, list6, list8, list9, str15, str14);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductInstanceId() {
        return this.productInstanceId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAgeGroup() {
        return this.ageGroup;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getNumDays() {
        return this.numDays;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final double getSubtotal() {
        return this.subtotal;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final double getTax() {
        return this.tax;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final double getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getRenewal() {
        return this.renewal;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getUpgrade() {
        return this.upgrade;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final double getSubTotalPricePerDay() {
        return this.subTotalPricePerDay;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final List<String> component20() {
        return this.addOns;
    }

    @NotNull
    public final List<String> component21() {
        return this.entitlementIds;
    }

    @NotNull
    public final List<String> component22() {
        return this.policyIds;
    }

    @NotNull
    public final List<String> component23() {
        return this.deliveryOptions;
    }

    @NotNull
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getSellableStartDateTime() {
        return this.sellableStartDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getSellableEndDateTime() {
        return this.sellableEndDateTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LexVASDiscountGroupSTDNames getNames() {
        return this.names;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDiscountGroupId() {
        return this.discountGroupId;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getProductType() {
        return this.productType;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSourceSystem() {
        return this.sourceSystem;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    @NotNull
    public final LexVASDiscountGroupSTD copy(@NotNull String productInstanceId, @NotNull String productId, @NotNull LexVASDiscountGroupSTDNames names, @NotNull String destinationId, @NotNull String storeId, @NotNull String discountGroupId, @NotNull String productType, @NotNull String sourceSystem, @NotNull String sku, @NotNull String categoryId, @NotNull String ageGroup, int numDays, @NotNull String currency, double subtotal, double tax, double total, boolean renewal, boolean upgrade, double subTotalPricePerDay, @NotNull List<String> addOns, @NotNull List<String> entitlementIds, @NotNull List<String> policyIds, @NotNull List<String> deliveryOptions, @NotNull String sellableStartDateTime, @NotNull String sellableEndDateTime) {
        Intrinsics.checkNotNullParameter(productInstanceId, "productInstanceId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(destinationId, PhotoPassConstants.DESTINATION_ID_KEY);
        Intrinsics.checkNotNullParameter(storeId, PhotoPassConstants.STORE_ID_KEY);
        Intrinsics.checkNotNullParameter(discountGroupId, "discountGroupId");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(sourceSystem, "sourceSystem");
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(ageGroup, "ageGroup");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(addOns, "addOns");
        Intrinsics.checkNotNullParameter(entitlementIds, "entitlementIds");
        Intrinsics.checkNotNullParameter(policyIds, "policyIds");
        Intrinsics.checkNotNullParameter(deliveryOptions, "deliveryOptions");
        Intrinsics.checkNotNullParameter(sellableStartDateTime, "sellableStartDateTime");
        Intrinsics.checkNotNullParameter(sellableEndDateTime, "sellableEndDateTime");
        return new LexVASDiscountGroupSTD(productInstanceId, productId, names, destinationId, storeId, discountGroupId, productType, sourceSystem, sku, categoryId, ageGroup, numDays, currency, subtotal, tax, total, renewal, upgrade, subTotalPricePerDay, addOns, entitlementIds, policyIds, deliveryOptions, sellableStartDateTime, sellableEndDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LexVASDiscountGroupSTD)) {
            return false;
        }
        LexVASDiscountGroupSTD lexVASDiscountGroupSTD = (LexVASDiscountGroupSTD) other;
        return Intrinsics.areEqual(this.productInstanceId, lexVASDiscountGroupSTD.productInstanceId) && Intrinsics.areEqual(this.productId, lexVASDiscountGroupSTD.productId) && Intrinsics.areEqual(this.names, lexVASDiscountGroupSTD.names) && Intrinsics.areEqual(this.destinationId, lexVASDiscountGroupSTD.destinationId) && Intrinsics.areEqual(this.storeId, lexVASDiscountGroupSTD.storeId) && Intrinsics.areEqual(this.discountGroupId, lexVASDiscountGroupSTD.discountGroupId) && Intrinsics.areEqual(this.productType, lexVASDiscountGroupSTD.productType) && Intrinsics.areEqual(this.sourceSystem, lexVASDiscountGroupSTD.sourceSystem) && Intrinsics.areEqual(this.sku, lexVASDiscountGroupSTD.sku) && Intrinsics.areEqual(this.categoryId, lexVASDiscountGroupSTD.categoryId) && Intrinsics.areEqual(this.ageGroup, lexVASDiscountGroupSTD.ageGroup) && this.numDays == lexVASDiscountGroupSTD.numDays && Intrinsics.areEqual(this.currency, lexVASDiscountGroupSTD.currency) && Double.compare(this.subtotal, lexVASDiscountGroupSTD.subtotal) == 0 && Double.compare(this.tax, lexVASDiscountGroupSTD.tax) == 0 && Double.compare(this.total, lexVASDiscountGroupSTD.total) == 0 && this.renewal == lexVASDiscountGroupSTD.renewal && this.upgrade == lexVASDiscountGroupSTD.upgrade && Double.compare(this.subTotalPricePerDay, lexVASDiscountGroupSTD.subTotalPricePerDay) == 0 && Intrinsics.areEqual(this.addOns, lexVASDiscountGroupSTD.addOns) && Intrinsics.areEqual(this.entitlementIds, lexVASDiscountGroupSTD.entitlementIds) && Intrinsics.areEqual(this.policyIds, lexVASDiscountGroupSTD.policyIds) && Intrinsics.areEqual(this.deliveryOptions, lexVASDiscountGroupSTD.deliveryOptions) && Intrinsics.areEqual(this.sellableStartDateTime, lexVASDiscountGroupSTD.sellableStartDateTime) && Intrinsics.areEqual(this.sellableEndDateTime, lexVASDiscountGroupSTD.sellableEndDateTime);
    }

    @NotNull
    public final List<String> getAddOns() {
        return this.addOns;
    }

    @NotNull
    public final String getAgeGroup() {
        return this.ageGroup;
    }

    @NotNull
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    @NotNull
    public final List<String> getDeliveryOptions() {
        return this.deliveryOptions;
    }

    @NotNull
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    public final String getDiscountGroupId() {
        return this.discountGroupId;
    }

    @NotNull
    public final List<String> getEntitlementIds() {
        return this.entitlementIds;
    }

    @NotNull
    public final LexVASDiscountGroupSTDNames getNames() {
        return this.names;
    }

    public final int getNumDays() {
        return this.numDays;
    }

    @NotNull
    public final List<String> getPolicyIds() {
        return this.policyIds;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final String getProductInstanceId() {
        return this.productInstanceId;
    }

    @NotNull
    public final String getProductType() {
        return this.productType;
    }

    public final boolean getRenewal() {
        return this.renewal;
    }

    @NotNull
    public final String getSellableEndDateTime() {
        return this.sellableEndDateTime;
    }

    @NotNull
    public final String getSellableStartDateTime() {
        return this.sellableStartDateTime;
    }

    @NotNull
    public final String getSku() {
        return this.sku;
    }

    @NotNull
    public final String getSourceSystem() {
        return this.sourceSystem;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    public final double getSubTotalPricePerDay() {
        return this.subTotalPricePerDay;
    }

    public final double getSubtotal() {
        return this.subtotal;
    }

    public final double getTax() {
        return this.tax;
    }

    public final double getTotal() {
        return this.total;
    }

    public final boolean getUpgrade() {
        return this.upgrade;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((this.productInstanceId.hashCode() * 31) + this.productId.hashCode()) * 31) + this.names.hashCode()) * 31) + this.destinationId.hashCode()) * 31) + this.storeId.hashCode()) * 31) + this.discountGroupId.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.sourceSystem.hashCode()) * 31) + this.sku.hashCode()) * 31) + this.categoryId.hashCode()) * 31) + this.ageGroup.hashCode()) * 31) + Integer.hashCode(this.numDays)) * 31) + this.currency.hashCode()) * 31) + Double.hashCode(this.subtotal)) * 31) + Double.hashCode(this.tax)) * 31) + Double.hashCode(this.total)) * 31) + Boolean.hashCode(this.renewal)) * 31) + Boolean.hashCode(this.upgrade)) * 31) + Double.hashCode(this.subTotalPricePerDay)) * 31) + this.addOns.hashCode()) * 31) + this.entitlementIds.hashCode()) * 31) + this.policyIds.hashCode()) * 31) + this.deliveryOptions.hashCode()) * 31) + this.sellableStartDateTime.hashCode()) * 31) + this.sellableEndDateTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "LexVASDiscountGroupSTD(productInstanceId=" + this.productInstanceId + ", productId=" + this.productId + ", names=" + this.names + ", destinationId=" + this.destinationId + ", storeId=" + this.storeId + ", discountGroupId=" + this.discountGroupId + ", productType=" + this.productType + ", sourceSystem=" + this.sourceSystem + ", sku=" + this.sku + ", categoryId=" + this.categoryId + ", ageGroup=" + this.ageGroup + ", numDays=" + this.numDays + ", currency=" + this.currency + ", subtotal=" + this.subtotal + ", tax=" + this.tax + ", total=" + this.total + ", renewal=" + this.renewal + ", upgrade=" + this.upgrade + ", subTotalPricePerDay=" + this.subTotalPricePerDay + ", addOns=" + this.addOns + ", entitlementIds=" + this.entitlementIds + ", policyIds=" + this.policyIds + ", deliveryOptions=" + this.deliveryOptions + ", sellableStartDateTime=" + this.sellableStartDateTime + ", sellableEndDateTime=" + this.sellableEndDateTime + ")";
    }
}
