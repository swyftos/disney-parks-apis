package com.disney.wdpro.ma.das.services.models.response;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/AssignmentDetails;", _UrlKt.FRAGMENT_ENCODE_SET, "product", "Lcom/disney/wdpro/ma/das/services/models/response/AssignmentDetails$Product;", "reason", "Lcom/disney/wdpro/ma/das/services/models/response/AssignmentDetails$Reason;", "originalExperienceId", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/das/services/models/response/AssignmentDetails$Product;Lcom/disney/wdpro/ma/das/services/models/response/AssignmentDetails$Reason;Ljava/lang/String;)V", "getProduct", "()Lcom/disney/wdpro/ma/das/services/models/response/AssignmentDetails$Product;", "getReason", "()Lcom/disney/wdpro/ma/das/services/models/response/AssignmentDetails$Reason;", "getOriginalExperienceId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "Product", "Reason", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AssignmentDetails {

    @Nullable
    private final String originalExperienceId;

    @Nullable
    private final Product product;

    @Nullable
    private final Reason reason;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/AssignmentDetails$Product;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;I)V", "INDIVIDUAL", "FLEX", "GENIE_PLUS", "DISABILITY_ACCESS_SERVICE", "NON_STANDARD", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Product {
        INDIVIDUAL,
        FLEX,
        GENIE_PLUS,
        DISABILITY_ACCESS_SERVICE,
        NON_STANDARD;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Product> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/AssignmentDetails$Reason;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Ljava/lang/String;I)V", "AUTO_RECOVERY", "RECOVERY", "DISABILITY_ACCESS", "ADVANCED_DISABLILITY_ACCESS", "RIDER_SWAP", "LOCATION_RETURN", "OTHER", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum Reason {
        AUTO_RECOVERY,
        RECOVERY,
        DISABILITY_ACCESS,
        ADVANCED_DISABLILITY_ACCESS,
        RIDER_SWAP,
        LOCATION_RETURN,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Reason> getEntries() {
            return $ENTRIES;
        }
    }

    public AssignmentDetails(@Nullable Product product, @Nullable Reason reason, @Nullable String str) {
        this.product = product;
        this.reason = reason;
        this.originalExperienceId = str;
    }

    public static /* synthetic */ AssignmentDetails copy$default(AssignmentDetails assignmentDetails, Product product, Reason reason, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            product = assignmentDetails.product;
        }
        if ((i & 2) != 0) {
            reason = assignmentDetails.reason;
        }
        if ((i & 4) != 0) {
            str = assignmentDetails.originalExperienceId;
        }
        return assignmentDetails.copy(product, reason, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Reason getReason() {
        return this.reason;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOriginalExperienceId() {
        return this.originalExperienceId;
    }

    @NotNull
    public final AssignmentDetails copy(@Nullable Product product, @Nullable Reason reason, @Nullable String originalExperienceId) {
        return new AssignmentDetails(product, reason, originalExperienceId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssignmentDetails)) {
            return false;
        }
        AssignmentDetails assignmentDetails = (AssignmentDetails) other;
        return this.product == assignmentDetails.product && this.reason == assignmentDetails.reason && Intrinsics.areEqual(this.originalExperienceId, assignmentDetails.originalExperienceId);
    }

    @Nullable
    public final String getOriginalExperienceId() {
        return this.originalExperienceId;
    }

    @Nullable
    public final Product getProduct() {
        return this.product;
    }

    @Nullable
    public final Reason getReason() {
        return this.reason;
    }

    public int hashCode() {
        Product product = this.product;
        int iHashCode = (product == null ? 0 : product.hashCode()) * 31;
        Reason reason = this.reason;
        int iHashCode2 = (iHashCode + (reason == null ? 0 : reason.hashCode())) * 31;
        String str = this.originalExperienceId;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AssignmentDetails(product=" + this.product + ", reason=" + this.reason + ", originalExperienceId=" + this.originalExperienceId + ")";
    }
}
