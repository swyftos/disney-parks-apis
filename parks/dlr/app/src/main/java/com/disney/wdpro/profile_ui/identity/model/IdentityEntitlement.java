package com.disney.wdpro.profile_ui.identity.model;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jb\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012¨\u0006("}, d2 = {"Lcom/disney/wdpro/profile_ui/identity/model/IdentityEntitlement;", "", "assetId", "", "digitalAssetSourceName", "", "effectiveDate", "Ljava/util/Date;", "expirationDate", "policyType", "productId", "digitalAssetName", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDigitalAssetSourceName", "()Ljava/lang/String;", "getEffectiveDate", "()Ljava/util/Date;", "getExpirationDate", "getPolicyType", "getProductId", "getDigitalAssetName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Long;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/identity/model/IdentityEntitlement;", "equals", "", "other", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IdentityEntitlement {

    @Nullable
    private final Long assetId;

    @Nullable
    private final String digitalAssetName;

    @Nullable
    private final String digitalAssetSourceName;

    @Nullable
    private final Date effectiveDate;

    @Nullable
    private final Date expirationDate;

    @Nullable
    private final String policyType;

    @Nullable
    private final Long productId;

    public IdentityEntitlement(@Nullable Long l, @Nullable String str, @Nullable Date date, @Nullable Date date2, @Nullable String str2, @Nullable Long l2, @Nullable String str3) {
        this.assetId = l;
        this.digitalAssetSourceName = str;
        this.effectiveDate = date;
        this.expirationDate = date2;
        this.policyType = str2;
        this.productId = l2;
        this.digitalAssetName = str3;
    }

    public static /* synthetic */ IdentityEntitlement copy$default(IdentityEntitlement identityEntitlement, Long l, String str, Date date, Date date2, String str2, Long l2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            l = identityEntitlement.assetId;
        }
        if ((i & 2) != 0) {
            str = identityEntitlement.digitalAssetSourceName;
        }
        if ((i & 4) != 0) {
            date = identityEntitlement.effectiveDate;
        }
        if ((i & 8) != 0) {
            date2 = identityEntitlement.expirationDate;
        }
        if ((i & 16) != 0) {
            str2 = identityEntitlement.policyType;
        }
        if ((i & 32) != 0) {
            l2 = identityEntitlement.productId;
        }
        if ((i & 64) != 0) {
            str3 = identityEntitlement.digitalAssetName;
        }
        Long l3 = l2;
        String str4 = str3;
        String str5 = str2;
        Date date3 = date;
        return identityEntitlement.copy(l, str, date3, date2, str5, l3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getAssetId() {
        return this.assetId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDigitalAssetSourceName() {
        return this.digitalAssetSourceName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getEffectiveDate() {
        return this.effectiveDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getExpirationDate() {
        return this.expirationDate;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPolicyType() {
        return this.policyType;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getProductId() {
        return this.productId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDigitalAssetName() {
        return this.digitalAssetName;
    }

    @NotNull
    public final IdentityEntitlement copy(@Nullable Long assetId, @Nullable String digitalAssetSourceName, @Nullable Date effectiveDate, @Nullable Date expirationDate, @Nullable String policyType, @Nullable Long productId, @Nullable String digitalAssetName) {
        return new IdentityEntitlement(assetId, digitalAssetSourceName, effectiveDate, expirationDate, policyType, productId, digitalAssetName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityEntitlement)) {
            return false;
        }
        IdentityEntitlement identityEntitlement = (IdentityEntitlement) other;
        return Intrinsics.areEqual(this.assetId, identityEntitlement.assetId) && Intrinsics.areEqual(this.digitalAssetSourceName, identityEntitlement.digitalAssetSourceName) && Intrinsics.areEqual(this.effectiveDate, identityEntitlement.effectiveDate) && Intrinsics.areEqual(this.expirationDate, identityEntitlement.expirationDate) && Intrinsics.areEqual(this.policyType, identityEntitlement.policyType) && Intrinsics.areEqual(this.productId, identityEntitlement.productId) && Intrinsics.areEqual(this.digitalAssetName, identityEntitlement.digitalAssetName);
    }

    @Nullable
    public final Long getAssetId() {
        return this.assetId;
    }

    @Nullable
    public final String getDigitalAssetName() {
        return this.digitalAssetName;
    }

    @Nullable
    public final String getDigitalAssetSourceName() {
        return this.digitalAssetSourceName;
    }

    @Nullable
    public final Date getEffectiveDate() {
        return this.effectiveDate;
    }

    @Nullable
    public final Date getExpirationDate() {
        return this.expirationDate;
    }

    @Nullable
    public final String getPolicyType() {
        return this.policyType;
    }

    @Nullable
    public final Long getProductId() {
        return this.productId;
    }

    public int hashCode() {
        Long l = this.assetId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.digitalAssetSourceName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Date date = this.effectiveDate;
        int iHashCode3 = (iHashCode2 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.expirationDate;
        int iHashCode4 = (iHashCode3 + (date2 == null ? 0 : date2.hashCode())) * 31;
        String str2 = this.policyType;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.productId;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.digitalAssetName;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityEntitlement(assetId=" + this.assetId + ", digitalAssetSourceName=" + this.digitalAssetSourceName + ", effectiveDate=" + this.effectiveDate + ", expirationDate=" + this.expirationDate + ", policyType=" + this.policyType + ", productId=" + this.productId + ", digitalAssetName=" + this.digitalAssetName + ")";
    }
}
