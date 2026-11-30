package com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products;

import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Pricing;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B»\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0016\u00100\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010 J\u0016\u00101\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010 J\u000b\u00102\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00105\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010'J\u0010\u00106\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0002\u0010'JÂ\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0002\u00108J\u0013\u00109\u001a\u00020\u00132\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u001b\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\"\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010(\u001a\u0004\b\u0012\u0010'R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\n\n\u0002\u0010(\u001a\u0004\b)\u0010'¨\u0006?"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KProduct;", "Ljava/io/Serializable;", TicketsAndPassesConstants.KEY_ID, "", "urlFriendlyId", "sku", "numDays", "ageGroup", "names", "", "Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/Name;", "policyIds", "", "featureIds", "pricing", "Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Pricing;", "sellableStartDateTime", "sellableEndDateTime", "isUserDefinedPrice", "", "hasRelationships", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[Ljava/lang/String;[Ljava/lang/String;Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Pricing;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getId", "()Ljava/lang/String;", "getUrlFriendlyId", "getSku", "getNumDays", "getAgeGroup", "getNames", "()Ljava/util/Map;", "getPolicyIds", "()[Ljava/lang/String;", "[Ljava/lang/String;", "getFeatureIds", "getPricing", "()Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Pricing;", "getSellableStartDateTime", "getSellableEndDateTime", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getHasRelationships", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;[Ljava/lang/String;[Ljava/lang/String;Lcom/disney/wdpro/ticketsandpasses/service/model/evas/Pricing;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/ticketsandpasses/service/model/lexvas/sales/products/KProduct;", "equals", "other", "", "hashCode", "", "toString", "tickets-and-passes-client-services_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public final /* data */ class KProduct implements Serializable {

    @Nullable
    private final String ageGroup;

    @Nullable
    private final String[] featureIds;

    @Nullable
    private final Boolean hasRelationships;

    @Nullable
    private final String id;

    @Nullable
    private final Boolean isUserDefinedPrice;

    @Nullable
    private final Map<String, Name> names;

    @Nullable
    private final String numDays;

    @Nullable
    private final String[] policyIds;

    @Nullable
    private final Pricing pricing;

    @Nullable
    private final String sellableEndDateTime;

    @Nullable
    private final String sellableStartDateTime;

    @Nullable
    private final String sku;

    @Nullable
    private final String urlFriendlyId;

    public KProduct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KProduct copy$default(KProduct kProduct, String str, String str2, String str3, String str4, String str5, Map map, String[] strArr, String[] strArr2, Pricing pricing, String str6, String str7, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kProduct.id;
        }
        return kProduct.copy(str, (i & 2) != 0 ? kProduct.urlFriendlyId : str2, (i & 4) != 0 ? kProduct.sku : str3, (i & 8) != 0 ? kProduct.numDays : str4, (i & 16) != 0 ? kProduct.ageGroup : str5, (i & 32) != 0 ? kProduct.names : map, (i & 64) != 0 ? kProduct.policyIds : strArr, (i & 128) != 0 ? kProduct.featureIds : strArr2, (i & 256) != 0 ? kProduct.pricing : pricing, (i & 512) != 0 ? kProduct.sellableStartDateTime : str6, (i & 1024) != 0 ? kProduct.sellableEndDateTime : str7, (i & 2048) != 0 ? kProduct.isUserDefinedPrice : bool, (i & 4096) != 0 ? kProduct.hasRelationships : bool2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSellableStartDateTime() {
        return this.sellableStartDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSellableEndDateTime() {
        return this.sellableEndDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsUserDefinedPrice() {
        return this.isUserDefinedPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getHasRelationships() {
        return this.hasRelationships;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrlFriendlyId() {
        return this.urlFriendlyId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSku() {
        return this.sku;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNumDays() {
        return this.numDays;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAgeGroup() {
        return this.ageGroup;
    }

    @Nullable
    public final Map<String, Name> component6() {
        return this.names;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String[] getPolicyIds() {
        return this.policyIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String[] getFeatureIds() {
        return this.featureIds;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Pricing getPricing() {
        return this.pricing;
    }

    @NotNull
    public final KProduct copy(@Nullable String id, @Nullable String urlFriendlyId, @Nullable String sku, @Nullable String numDays, @Nullable String ageGroup, @Nullable Map<String, ? extends Name> names, @Nullable String[] policyIds, @Nullable String[] featureIds, @Nullable Pricing pricing, @Nullable String sellableStartDateTime, @Nullable String sellableEndDateTime, @Nullable Boolean isUserDefinedPrice, @Nullable Boolean hasRelationships) {
        return new KProduct(id, urlFriendlyId, sku, numDays, ageGroup, names, policyIds, featureIds, pricing, sellableStartDateTime, sellableEndDateTime, isUserDefinedPrice, hasRelationships);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KProduct)) {
            return false;
        }
        KProduct kProduct = (KProduct) other;
        return Intrinsics.areEqual(this.id, kProduct.id) && Intrinsics.areEqual(this.urlFriendlyId, kProduct.urlFriendlyId) && Intrinsics.areEqual(this.sku, kProduct.sku) && Intrinsics.areEqual(this.numDays, kProduct.numDays) && Intrinsics.areEqual(this.ageGroup, kProduct.ageGroup) && Intrinsics.areEqual(this.names, kProduct.names) && Intrinsics.areEqual(this.policyIds, kProduct.policyIds) && Intrinsics.areEqual(this.featureIds, kProduct.featureIds) && Intrinsics.areEqual(this.pricing, kProduct.pricing) && Intrinsics.areEqual(this.sellableStartDateTime, kProduct.sellableStartDateTime) && Intrinsics.areEqual(this.sellableEndDateTime, kProduct.sellableEndDateTime) && Intrinsics.areEqual(this.isUserDefinedPrice, kProduct.isUserDefinedPrice) && Intrinsics.areEqual(this.hasRelationships, kProduct.hasRelationships);
    }

    @Nullable
    public final String getAgeGroup() {
        return this.ageGroup;
    }

    @Nullable
    public final String[] getFeatureIds() {
        return this.featureIds;
    }

    @Nullable
    public final Boolean getHasRelationships() {
        return this.hasRelationships;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final Map<String, Name> getNames() {
        return this.names;
    }

    @Nullable
    public final String getNumDays() {
        return this.numDays;
    }

    @Nullable
    public final String[] getPolicyIds() {
        return this.policyIds;
    }

    @Nullable
    public final Pricing getPricing() {
        return this.pricing;
    }

    @Nullable
    public final String getSellableEndDateTime() {
        return this.sellableEndDateTime;
    }

    @Nullable
    public final String getSellableStartDateTime() {
        return this.sellableStartDateTime;
    }

    @Nullable
    public final String getSku() {
        return this.sku;
    }

    @Nullable
    public final String getUrlFriendlyId() {
        return this.urlFriendlyId;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.urlFriendlyId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sku;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.numDays;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ageGroup;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map<String, Name> map = this.names;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        String[] strArr = this.policyIds;
        int iHashCode7 = (iHashCode6 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String[] strArr2 = this.featureIds;
        int iHashCode8 = (iHashCode7 + (strArr2 == null ? 0 : Arrays.hashCode(strArr2))) * 31;
        Pricing pricing = this.pricing;
        int iHashCode9 = (iHashCode8 + (pricing == null ? 0 : pricing.hashCode())) * 31;
        String str6 = this.sellableStartDateTime;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.sellableEndDateTime;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.isUserDefinedPrice;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.hasRelationships;
        return iHashCode12 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @Nullable
    public final Boolean isUserDefinedPrice() {
        return this.isUserDefinedPrice;
    }

    @NotNull
    public String toString() {
        return "KProduct(id=" + this.id + ", urlFriendlyId=" + this.urlFriendlyId + ", sku=" + this.sku + ", numDays=" + this.numDays + ", ageGroup=" + this.ageGroup + ", names=" + this.names + ", policyIds=" + Arrays.toString(this.policyIds) + ", featureIds=" + Arrays.toString(this.featureIds) + ", pricing=" + this.pricing + ", sellableStartDateTime=" + this.sellableStartDateTime + ", sellableEndDateTime=" + this.sellableEndDateTime + ", isUserDefinedPrice=" + this.isUserDefinedPrice + ", hasRelationships=" + this.hasRelationships + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public KProduct(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Map<String, ? extends Name> map, @Nullable String[] strArr, @Nullable String[] strArr2, @Nullable Pricing pricing, @Nullable String str6, @Nullable String str7, @Nullable Boolean bool, @Nullable Boolean bool2) {
        this.id = str;
        this.urlFriendlyId = str2;
        this.sku = str3;
        this.numDays = str4;
        this.ageGroup = str5;
        this.names = map;
        this.policyIds = strArr;
        this.featureIds = strArr2;
        this.pricing = pricing;
        this.sellableStartDateTime = str6;
        this.sellableEndDateTime = str7;
        this.isUserDefinedPrice = bool;
        this.hasRelationships = bool2;
    }

    public /* synthetic */ KProduct(String str, String str2, String str3, String str4, String str5, Map map, String[] strArr, String[] strArr2, Pricing pricing, String str6, String str7, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : strArr, (i & 128) != 0 ? null : strArr2, (i & 256) != 0 ? null : pricing, (i & 512) != 0 ? null : str6, (i & 1024) == 0 ? str7 : null, (i & 2048) != 0 ? Boolean.FALSE : bool, (i & 4096) != 0 ? Boolean.FALSE : bool2);
    }
}
