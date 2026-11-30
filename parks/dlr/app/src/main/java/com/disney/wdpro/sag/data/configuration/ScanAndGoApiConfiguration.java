package com.disney.wdpro.sag.data.configuration;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/sag/data/configuration/ScanAndGoApiConfiguration;", "", "servicesBaseUrl", "", "refundPolicyUrl", "faqDiscountsAndPromotionsUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getServicesBaseUrl", "()Ljava/lang/String;", "getRefundPolicyUrl$annotations", "()V", "getRefundPolicyUrl", "getFaqDiscountsAndPromotionsUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class ScanAndGoApiConfiguration {
    public static final int $stable = 0;

    @NotNull
    private final String faqDiscountsAndPromotionsUrl;

    @NotNull
    private final String refundPolicyUrl;

    @NotNull
    private final String servicesBaseUrl;

    public ScanAndGoApiConfiguration(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "servicesBaseUrl");
        Intrinsics.checkNotNullParameter(str2, "refundPolicyUrl");
        Intrinsics.checkNotNullParameter(str3, "faqDiscountsAndPromotionsUrl");
        this.servicesBaseUrl = str;
        this.refundPolicyUrl = str2;
        this.faqDiscountsAndPromotionsUrl = str3;
    }

    public static /* synthetic */ ScanAndGoApiConfiguration copy$default(ScanAndGoApiConfiguration scanAndGoApiConfiguration, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = scanAndGoApiConfiguration.servicesBaseUrl;
        }
        if ((i & 2) != 0) {
            str2 = scanAndGoApiConfiguration.refundPolicyUrl;
        }
        if ((i & 4) != 0) {
            str3 = scanAndGoApiConfiguration.faqDiscountsAndPromotionsUrl;
        }
        return scanAndGoApiConfiguration.copy(str, str2, str3);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This link was removed from checkout screen")
    public static /* synthetic */ void getRefundPolicyUrl$annotations() {
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getServicesBaseUrl() {
        return this.servicesBaseUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRefundPolicyUrl() {
        return this.refundPolicyUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFaqDiscountsAndPromotionsUrl() {
        return this.faqDiscountsAndPromotionsUrl;
    }

    @NotNull
    public final ScanAndGoApiConfiguration copy(@NotNull String servicesBaseUrl, @NotNull String refundPolicyUrl, @NotNull String faqDiscountsAndPromotionsUrl) {
        Intrinsics.checkNotNullParameter(servicesBaseUrl, "servicesBaseUrl");
        Intrinsics.checkNotNullParameter(refundPolicyUrl, "refundPolicyUrl");
        Intrinsics.checkNotNullParameter(faqDiscountsAndPromotionsUrl, "faqDiscountsAndPromotionsUrl");
        return new ScanAndGoApiConfiguration(servicesBaseUrl, refundPolicyUrl, faqDiscountsAndPromotionsUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanAndGoApiConfiguration)) {
            return false;
        }
        ScanAndGoApiConfiguration scanAndGoApiConfiguration = (ScanAndGoApiConfiguration) other;
        return Intrinsics.areEqual(this.servicesBaseUrl, scanAndGoApiConfiguration.servicesBaseUrl) && Intrinsics.areEqual(this.refundPolicyUrl, scanAndGoApiConfiguration.refundPolicyUrl) && Intrinsics.areEqual(this.faqDiscountsAndPromotionsUrl, scanAndGoApiConfiguration.faqDiscountsAndPromotionsUrl);
    }

    @NotNull
    public final String getFaqDiscountsAndPromotionsUrl() {
        return this.faqDiscountsAndPromotionsUrl;
    }

    @NotNull
    public final String getRefundPolicyUrl() {
        return this.refundPolicyUrl;
    }

    @NotNull
    public final String getServicesBaseUrl() {
        return this.servicesBaseUrl;
    }

    public int hashCode() {
        return (((this.servicesBaseUrl.hashCode() * 31) + this.refundPolicyUrl.hashCode()) * 31) + this.faqDiscountsAndPromotionsUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "ScanAndGoApiConfiguration(servicesBaseUrl=" + this.servicesBaseUrl + ", refundPolicyUrl=" + this.refundPolicyUrl + ", faqDiscountsAndPromotionsUrl=" + this.faqDiscountsAndPromotionsUrl + ")";
    }
}
