package com.disney.wdpro.photopass.services.dto;

import com.google.ar.core.ImageMetadata;
import com.google.common.base.p;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u000bR(\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0007\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u000bR(\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0007\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u000bR(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0007\u001a\u0004\b\u001d\u0010\t\"\u0004\b\u001e\u0010\u000bR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0007\u001a\u0004\b \u0010\t\"\u0004\b!\u0010\u000bR(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0007\u001a\u0004\b#\u0010\t\"\u0004\b$\u0010\u000bR(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010\t\"\u0004\b'\u0010\u000bR(\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0007\u001a\u0004\b)\u0010\t\"\u0004\b*\u0010\u000bR(\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010\t\"\u0004\b-\u0010\u000bR(\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0007\u001a\u0004\b/\u0010\t\"\u0004\b0\u0010\u000bR(\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0007\u001a\u0004\b2\u0010\t\"\u0004\b3\u0010\u000bR\"\u00104\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\r\u001a\u0004\b5\u0010\u000f\"\u0004\b6\u0010\u0011R(\u00107\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0007\u001a\u0004\b8\u0010\t\"\u0004\b9\u0010\u000bR.\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0:0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010\u0007\u001a\u0004\b=\u0010\t\"\u0004\b>\u0010\u000bR(\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010E\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bE\u0010\r\u001a\u0004\bF\u0010\u000f\"\u0004\bG\u0010\u0011¨\u0006H"}, d2 = {"Lcom/disney/wdpro/photopass/services/dto/EntitlementResponse;", "", "<init>", "()V", "Lcom/google/common/base/p;", "", "ownerCategory", "Lcom/google/common/base/p;", "getOwnerCategory", "()Lcom/google/common/base/p;", "setOwnerCategory", "(Lcom/google/common/base/p;)V", "entitlementType", "Ljava/lang/String;", "getEntitlementType", "()Ljava/lang/String;", "setEntitlementType", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/photopass/services/dto/ExternalReferences;", "externalReferences", "getExternalReferences", "setExternalReferences", "enterpriseProductName", "getEnterpriseProductName", "setEnterpriseProductName", "enterpriseProductDescription", "getEnterpriseProductDescription", "setEnterpriseProductDescription", "productId", "getProductId", "setProductId", "purchaseDateTime", "getPurchaseDateTime", "setPurchaseDateTime", "redemptionDate", "getRedemptionDate", "setRedemptionDate", "expirationDateTime", "getExpirationDateTime", "setExpirationDateTime", "captureDate", "getCaptureDate", "setCaptureDate", "startDateTime", "getStartDateTime", "setStartDateTime", "endDateTime", "getEndDateTime", "setEndDateTime", "plannedArrivalDate", "getPlannedArrivalDate", "setPlannedArrivalDate", "status", "getStatus", "setStatus", "guestTypeOnEntitlement", "getGuestTypeOnEntitlement", "setGuestTypeOnEntitlement", "", "Lcom/disney/wdpro/photopass/services/dto/LevelNProduct;", "levelNProduct", "getLevelNProduct", "setLevelNProduct", "sites", "Ljava/util/List;", "getSites", "()Ljava/util/List;", "setSites", "(Ljava/util/List;)V", "entitlementId", "getEntitlementId", "setEntitlementId", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class EntitlementResponse {

    @NotNull
    private p<String> captureDate;

    @NotNull
    private p<String> endDateTime;

    @NotNull
    private p<String> enterpriseProductDescription;

    @NotNull
    private p<String> enterpriseProductName;

    @SerializedName("leveln-entitlement-id")
    @NotNull
    private String entitlementId;

    @NotNull
    private String entitlementType;

    @NotNull
    private p<String> expirationDateTime;

    @NotNull
    private p<ExternalReferences> externalReferences;

    @NotNull
    private p<String> guestTypeOnEntitlement;

    @NotNull
    private p<List<LevelNProduct>> levelNProduct;

    @NotNull
    private p<String> ownerCategory;

    @NotNull
    private p<String> plannedArrivalDate;

    @NotNull
    private p<String> productId;

    @NotNull
    private p<String> purchaseDateTime;

    @NotNull
    private p<String> redemptionDate;

    @NotNull
    private List<String> sites;

    @NotNull
    private p<String> startDateTime;

    @NotNull
    private String status;

    public EntitlementResponse() {
        p<String> pVarA = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA, "absent(...)");
        this.ownerCategory = pVarA;
        this.entitlementType = "";
        p<ExternalReferences> pVarA2 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA2, "absent(...)");
        this.externalReferences = pVarA2;
        p<String> pVarA3 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA3, "absent(...)");
        this.enterpriseProductName = pVarA3;
        p<String> pVarA4 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA4, "absent(...)");
        this.enterpriseProductDescription = pVarA4;
        p<String> pVarA5 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA5, "absent(...)");
        this.productId = pVarA5;
        p<String> pVarA6 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA6, "absent(...)");
        this.purchaseDateTime = pVarA6;
        p<String> pVarA7 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA7, "absent(...)");
        this.redemptionDate = pVarA7;
        p<String> pVarA8 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA8, "absent(...)");
        this.expirationDateTime = pVarA8;
        p<String> pVarA9 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA9, "absent(...)");
        this.captureDate = pVarA9;
        p<String> pVarA10 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA10, "absent(...)");
        this.startDateTime = pVarA10;
        p<String> pVarA11 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA11, "absent(...)");
        this.endDateTime = pVarA11;
        p<String> pVarA12 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA12, "absent(...)");
        this.plannedArrivalDate = pVarA12;
        this.status = "";
        p<String> pVarA13 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA13, "absent(...)");
        this.guestTypeOnEntitlement = pVarA13;
        p<List<LevelNProduct>> pVarA14 = p.a();
        Intrinsics.checkNotNullExpressionValue(pVarA14, "absent(...)");
        this.levelNProduct = pVarA14;
        this.sites = CollectionsKt.emptyList();
        this.entitlementId = "";
    }

    @NotNull
    public final p<String> getCaptureDate() {
        return this.captureDate;
    }

    @NotNull
    public final p<String> getEndDateTime() {
        return this.endDateTime;
    }

    @NotNull
    public final p<String> getEnterpriseProductDescription() {
        return this.enterpriseProductDescription;
    }

    @NotNull
    public final p<String> getEnterpriseProductName() {
        return this.enterpriseProductName;
    }

    @NotNull
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    @NotNull
    public final String getEntitlementType() {
        return this.entitlementType;
    }

    @NotNull
    public final p<String> getExpirationDateTime() {
        return this.expirationDateTime;
    }

    @NotNull
    public final p<ExternalReferences> getExternalReferences() {
        return this.externalReferences;
    }

    @NotNull
    public final p<String> getGuestTypeOnEntitlement() {
        return this.guestTypeOnEntitlement;
    }

    @NotNull
    public final p<List<LevelNProduct>> getLevelNProduct() {
        return this.levelNProduct;
    }

    @NotNull
    public final p<String> getOwnerCategory() {
        return this.ownerCategory;
    }

    @NotNull
    public final p<String> getPlannedArrivalDate() {
        return this.plannedArrivalDate;
    }

    @NotNull
    public final p<String> getProductId() {
        return this.productId;
    }

    @NotNull
    public final p<String> getPurchaseDateTime() {
        return this.purchaseDateTime;
    }

    @NotNull
    public final p<String> getRedemptionDate() {
        return this.redemptionDate;
    }

    @NotNull
    public final List<String> getSites() {
        return this.sites;
    }

    @NotNull
    public final p<String> getStartDateTime() {
        return this.startDateTime;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public final void setCaptureDate(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.captureDate = pVar;
    }

    public final void setEndDateTime(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.endDateTime = pVar;
    }

    public final void setEnterpriseProductDescription(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.enterpriseProductDescription = pVar;
    }

    public final void setEnterpriseProductName(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.enterpriseProductName = pVar;
    }

    public final void setEntitlementId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entitlementId = str;
    }

    public final void setEntitlementType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entitlementType = str;
    }

    public final void setExpirationDateTime(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.expirationDateTime = pVar;
    }

    public final void setExternalReferences(@NotNull p<ExternalReferences> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.externalReferences = pVar;
    }

    public final void setGuestTypeOnEntitlement(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.guestTypeOnEntitlement = pVar;
    }

    public final void setLevelNProduct(@NotNull p<List<LevelNProduct>> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.levelNProduct = pVar;
    }

    public final void setOwnerCategory(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.ownerCategory = pVar;
    }

    public final void setPlannedArrivalDate(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.plannedArrivalDate = pVar;
    }

    public final void setProductId(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.productId = pVar;
    }

    public final void setPurchaseDateTime(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.purchaseDateTime = pVar;
    }

    public final void setRedemptionDate(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.redemptionDate = pVar;
    }

    public final void setSites(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sites = list;
    }

    public final void setStartDateTime(@NotNull p<String> pVar) {
        Intrinsics.checkNotNullParameter(pVar, "<set-?>");
        this.startDateTime = pVar;
    }

    public final void setStatus(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.status = str;
    }
}
