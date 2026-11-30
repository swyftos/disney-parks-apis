package com.disney.wdpro.photopass.services.model;

import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.google.ar.core.ImageMetadata;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\t\u0010\"\u001a\u00020\nHÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003J\t\u0010$\u001a\u00020\u000eHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J_\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\nHÆ\u0001J\u0013\u0010'\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\bHÖ\u0001J\t\u0010*\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019¨\u0006+"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/LexVASTicket;", "", "discountGroups", "Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroup;", "policies", "Lcom/disney/wdpro/photopass/services/model/LexVASPolicies;", "availableNumDays", "", "", PhotoPassConstants.STORE_ID_KEY, "", PhotoPassConstants.DESTINATION_ID_KEY, PhotoPassConstants.CATEGORY_KEY, "isTieredTicketsEnabled", "", "responseDateTime", "<init>", "(Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroup;Lcom/disney/wdpro/photopass/services/model/LexVASPolicies;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getDiscountGroups", "()Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroup;", "getPolicies", "()Lcom/disney/wdpro/photopass/services/model/LexVASPolicies;", "getAvailableNumDays", "()Ljava/util/List;", "getStoreId", "()Ljava/lang/String;", "getDestinationId", "getCategory", "()Z", "getResponseDateTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class LexVASTicket {

    @NotNull
    private final List<Integer> availableNumDays;

    @NotNull
    private final String category;

    @NotNull
    private final String destinationId;

    @NotNull
    private final LexVASDiscountGroup discountGroups;
    private final boolean isTieredTicketsEnabled;

    @NotNull
    private final LexVASPolicies policies;

    @NotNull
    private final String responseDateTime;

    @NotNull
    private final String storeId;

    public LexVASTicket(@NotNull LexVASDiscountGroup lexVASDiscountGroup, @NotNull LexVASPolicies lexVASPolicies, @NotNull List<Integer> list, @NotNull String str, @NotNull String str2, @NotNull String str3, boolean z, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(lexVASDiscountGroup, "discountGroups");
        Intrinsics.checkNotNullParameter(lexVASPolicies, "policies");
        Intrinsics.checkNotNullParameter(list, "availableNumDays");
        Intrinsics.checkNotNullParameter(str, PhotoPassConstants.STORE_ID_KEY);
        Intrinsics.checkNotNullParameter(str2, PhotoPassConstants.DESTINATION_ID_KEY);
        Intrinsics.checkNotNullParameter(str3, PhotoPassConstants.CATEGORY_KEY);
        Intrinsics.checkNotNullParameter(str4, "responseDateTime");
        this.discountGroups = lexVASDiscountGroup;
        this.policies = lexVASPolicies;
        this.availableNumDays = list;
        this.storeId = str;
        this.destinationId = str2;
        this.category = str3;
        this.isTieredTicketsEnabled = z;
        this.responseDateTime = str4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LexVASTicket copy$default(LexVASTicket lexVASTicket, LexVASDiscountGroup lexVASDiscountGroup, LexVASPolicies lexVASPolicies, List list, String str, String str2, String str3, boolean z, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            lexVASDiscountGroup = lexVASTicket.discountGroups;
        }
        if ((i & 2) != 0) {
            lexVASPolicies = lexVASTicket.policies;
        }
        if ((i & 4) != 0) {
            list = lexVASTicket.availableNumDays;
        }
        if ((i & 8) != 0) {
            str = lexVASTicket.storeId;
        }
        if ((i & 16) != 0) {
            str2 = lexVASTicket.destinationId;
        }
        if ((i & 32) != 0) {
            str3 = lexVASTicket.category;
        }
        if ((i & 64) != 0) {
            z = lexVASTicket.isTieredTicketsEnabled;
        }
        if ((i & 128) != 0) {
            str4 = lexVASTicket.responseDateTime;
        }
        boolean z2 = z;
        String str5 = str4;
        String str6 = str2;
        String str7 = str3;
        return lexVASTicket.copy(lexVASDiscountGroup, lexVASPolicies, list, str, str6, str7, z2, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LexVASDiscountGroup getDiscountGroups() {
        return this.discountGroups;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LexVASPolicies getPolicies() {
        return this.policies;
    }

    @NotNull
    public final List<Integer> component3() {
        return this.availableNumDays;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsTieredTicketsEnabled() {
        return this.isTieredTicketsEnabled;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getResponseDateTime() {
        return this.responseDateTime;
    }

    @NotNull
    public final LexVASTicket copy(@NotNull LexVASDiscountGroup discountGroups, @NotNull LexVASPolicies policies, @NotNull List<Integer> availableNumDays, @NotNull String storeId, @NotNull String destinationId, @NotNull String category, boolean isTieredTicketsEnabled, @NotNull String responseDateTime) {
        Intrinsics.checkNotNullParameter(discountGroups, "discountGroups");
        Intrinsics.checkNotNullParameter(policies, "policies");
        Intrinsics.checkNotNullParameter(availableNumDays, "availableNumDays");
        Intrinsics.checkNotNullParameter(storeId, PhotoPassConstants.STORE_ID_KEY);
        Intrinsics.checkNotNullParameter(destinationId, PhotoPassConstants.DESTINATION_ID_KEY);
        Intrinsics.checkNotNullParameter(category, PhotoPassConstants.CATEGORY_KEY);
        Intrinsics.checkNotNullParameter(responseDateTime, "responseDateTime");
        return new LexVASTicket(discountGroups, policies, availableNumDays, storeId, destinationId, category, isTieredTicketsEnabled, responseDateTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LexVASTicket)) {
            return false;
        }
        LexVASTicket lexVASTicket = (LexVASTicket) other;
        return Intrinsics.areEqual(this.discountGroups, lexVASTicket.discountGroups) && Intrinsics.areEqual(this.policies, lexVASTicket.policies) && Intrinsics.areEqual(this.availableNumDays, lexVASTicket.availableNumDays) && Intrinsics.areEqual(this.storeId, lexVASTicket.storeId) && Intrinsics.areEqual(this.destinationId, lexVASTicket.destinationId) && Intrinsics.areEqual(this.category, lexVASTicket.category) && this.isTieredTicketsEnabled == lexVASTicket.isTieredTicketsEnabled && Intrinsics.areEqual(this.responseDateTime, lexVASTicket.responseDateTime);
    }

    @NotNull
    public final List<Integer> getAvailableNumDays() {
        return this.availableNumDays;
    }

    @NotNull
    public final String getCategory() {
        return this.category;
    }

    @NotNull
    public final String getDestinationId() {
        return this.destinationId;
    }

    @NotNull
    public final LexVASDiscountGroup getDiscountGroups() {
        return this.discountGroups;
    }

    @NotNull
    public final LexVASPolicies getPolicies() {
        return this.policies;
    }

    @NotNull
    public final String getResponseDateTime() {
        return this.responseDateTime;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    public int hashCode() {
        return (((((((((((((this.discountGroups.hashCode() * 31) + this.policies.hashCode()) * 31) + this.availableNumDays.hashCode()) * 31) + this.storeId.hashCode()) * 31) + this.destinationId.hashCode()) * 31) + this.category.hashCode()) * 31) + Boolean.hashCode(this.isTieredTicketsEnabled)) * 31) + this.responseDateTime.hashCode();
    }

    public final boolean isTieredTicketsEnabled() {
        return this.isTieredTicketsEnabled;
    }

    @NotNull
    public String toString() {
        return "LexVASTicket(discountGroups=" + this.discountGroups + ", policies=" + this.policies + ", availableNumDays=" + this.availableNumDays + ", storeId=" + this.storeId + ", destinationId=" + this.destinationId + ", category=" + this.category + ", isTieredTicketsEnabled=" + this.isTieredTicketsEnabled + ", responseDateTime=" + this.responseDateTime + ")";
    }
}
