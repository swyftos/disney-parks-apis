package com.disney.wdpro.photopass.services.model;

import com.google.ar.core.ImageMetadata;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003Jw\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006/"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNames;", "", "wdproMobileName", "Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNamesDesc;", "wdproMobileCaption", "wdproMobileSubCaption", "standardName", "wdproName", "wdproMobileTicketBrickAgeGroupLabel", "wdproConfigName", "wdproListingName", "wdproUnified", "customerManagedRelationshipUsage", "wdproCartPlusTicketOnly", "<init>", "(Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNamesDesc;Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNamesDesc;Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNamesDesc;Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNamesDesc;Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNamesDesc;Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNamesDesc;Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNamesDesc;Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNamesDesc;Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNamesDesc;Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNamesDesc;Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNamesDesc;)V", "getWdproMobileName", "()Lcom/disney/wdpro/photopass/services/model/LexVASDiscountGroupSTDNamesDesc;", "getWdproMobileCaption", "getWdproMobileSubCaption", "getStandardName", "getWdproName", "getWdproMobileTicketBrickAgeGroupLabel", "getWdproConfigName", "getWdproListingName", "getWdproUnified", "getCustomerManagedRelationshipUsage", "getWdproCartPlusTicketOnly", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "", "toString", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class LexVASDiscountGroupSTDNames {

    @SerializedName("Customer Managed Relationship Usage")
    @NotNull
    private final LexVASDiscountGroupSTDNamesDesc customerManagedRelationshipUsage;

    @NotNull
    private final LexVASDiscountGroupSTDNamesDesc standardName;

    @SerializedName("WDPRO Cart Plus Ticket Only")
    @NotNull
    private final LexVASDiscountGroupSTDNamesDesc wdproCartPlusTicketOnly;

    @NotNull
    private final LexVASDiscountGroupSTDNamesDesc wdproConfigName;

    @NotNull
    private final LexVASDiscountGroupSTDNamesDesc wdproListingName;

    @NotNull
    private final LexVASDiscountGroupSTDNamesDesc wdproMobileCaption;

    @NotNull
    private final LexVASDiscountGroupSTDNamesDesc wdproMobileName;

    @NotNull
    private final LexVASDiscountGroupSTDNamesDesc wdproMobileSubCaption;

    @NotNull
    private final LexVASDiscountGroupSTDNamesDesc wdproMobileTicketBrickAgeGroupLabel;

    @NotNull
    private final LexVASDiscountGroupSTDNamesDesc wdproName;

    @NotNull
    private final LexVASDiscountGroupSTDNamesDesc wdproUnified;

    public LexVASDiscountGroupSTDNames(@NotNull LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc, @NotNull LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc2, @NotNull LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc3, @NotNull LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc4, @NotNull LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc5, @NotNull LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc6, @NotNull LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc7, @NotNull LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc8, @NotNull LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc9, @NotNull LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc10, @NotNull LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc11) {
        Intrinsics.checkNotNullParameter(lexVASDiscountGroupSTDNamesDesc, "wdproMobileName");
        Intrinsics.checkNotNullParameter(lexVASDiscountGroupSTDNamesDesc2, "wdproMobileCaption");
        Intrinsics.checkNotNullParameter(lexVASDiscountGroupSTDNamesDesc3, "wdproMobileSubCaption");
        Intrinsics.checkNotNullParameter(lexVASDiscountGroupSTDNamesDesc4, "standardName");
        Intrinsics.checkNotNullParameter(lexVASDiscountGroupSTDNamesDesc5, "wdproName");
        Intrinsics.checkNotNullParameter(lexVASDiscountGroupSTDNamesDesc6, "wdproMobileTicketBrickAgeGroupLabel");
        Intrinsics.checkNotNullParameter(lexVASDiscountGroupSTDNamesDesc7, "wdproConfigName");
        Intrinsics.checkNotNullParameter(lexVASDiscountGroupSTDNamesDesc8, "wdproListingName");
        Intrinsics.checkNotNullParameter(lexVASDiscountGroupSTDNamesDesc9, "wdproUnified");
        Intrinsics.checkNotNullParameter(lexVASDiscountGroupSTDNamesDesc10, "customerManagedRelationshipUsage");
        Intrinsics.checkNotNullParameter(lexVASDiscountGroupSTDNamesDesc11, "wdproCartPlusTicketOnly");
        this.wdproMobileName = lexVASDiscountGroupSTDNamesDesc;
        this.wdproMobileCaption = lexVASDiscountGroupSTDNamesDesc2;
        this.wdproMobileSubCaption = lexVASDiscountGroupSTDNamesDesc3;
        this.standardName = lexVASDiscountGroupSTDNamesDesc4;
        this.wdproName = lexVASDiscountGroupSTDNamesDesc5;
        this.wdproMobileTicketBrickAgeGroupLabel = lexVASDiscountGroupSTDNamesDesc6;
        this.wdproConfigName = lexVASDiscountGroupSTDNamesDesc7;
        this.wdproListingName = lexVASDiscountGroupSTDNamesDesc8;
        this.wdproUnified = lexVASDiscountGroupSTDNamesDesc9;
        this.customerManagedRelationshipUsage = lexVASDiscountGroupSTDNamesDesc10;
        this.wdproCartPlusTicketOnly = lexVASDiscountGroupSTDNamesDesc11;
    }

    public static /* synthetic */ LexVASDiscountGroupSTDNames copy$default(LexVASDiscountGroupSTDNames lexVASDiscountGroupSTDNames, LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc, LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc2, LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc3, LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc4, LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc5, LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc6, LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc7, LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc8, LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc9, LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc10, LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc11, int i, Object obj) {
        if ((i & 1) != 0) {
            lexVASDiscountGroupSTDNamesDesc = lexVASDiscountGroupSTDNames.wdproMobileName;
        }
        if ((i & 2) != 0) {
            lexVASDiscountGroupSTDNamesDesc2 = lexVASDiscountGroupSTDNames.wdproMobileCaption;
        }
        if ((i & 4) != 0) {
            lexVASDiscountGroupSTDNamesDesc3 = lexVASDiscountGroupSTDNames.wdproMobileSubCaption;
        }
        if ((i & 8) != 0) {
            lexVASDiscountGroupSTDNamesDesc4 = lexVASDiscountGroupSTDNames.standardName;
        }
        if ((i & 16) != 0) {
            lexVASDiscountGroupSTDNamesDesc5 = lexVASDiscountGroupSTDNames.wdproName;
        }
        if ((i & 32) != 0) {
            lexVASDiscountGroupSTDNamesDesc6 = lexVASDiscountGroupSTDNames.wdproMobileTicketBrickAgeGroupLabel;
        }
        if ((i & 64) != 0) {
            lexVASDiscountGroupSTDNamesDesc7 = lexVASDiscountGroupSTDNames.wdproConfigName;
        }
        if ((i & 128) != 0) {
            lexVASDiscountGroupSTDNamesDesc8 = lexVASDiscountGroupSTDNames.wdproListingName;
        }
        if ((i & 256) != 0) {
            lexVASDiscountGroupSTDNamesDesc9 = lexVASDiscountGroupSTDNames.wdproUnified;
        }
        if ((i & 512) != 0) {
            lexVASDiscountGroupSTDNamesDesc10 = lexVASDiscountGroupSTDNames.customerManagedRelationshipUsage;
        }
        if ((i & 1024) != 0) {
            lexVASDiscountGroupSTDNamesDesc11 = lexVASDiscountGroupSTDNames.wdproCartPlusTicketOnly;
        }
        LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc12 = lexVASDiscountGroupSTDNamesDesc10;
        LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc13 = lexVASDiscountGroupSTDNamesDesc11;
        LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc14 = lexVASDiscountGroupSTDNamesDesc8;
        LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc15 = lexVASDiscountGroupSTDNamesDesc9;
        LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc16 = lexVASDiscountGroupSTDNamesDesc6;
        LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc17 = lexVASDiscountGroupSTDNamesDesc7;
        LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc18 = lexVASDiscountGroupSTDNamesDesc5;
        LexVASDiscountGroupSTDNamesDesc lexVASDiscountGroupSTDNamesDesc19 = lexVASDiscountGroupSTDNamesDesc3;
        return lexVASDiscountGroupSTDNames.copy(lexVASDiscountGroupSTDNamesDesc, lexVASDiscountGroupSTDNamesDesc2, lexVASDiscountGroupSTDNamesDesc19, lexVASDiscountGroupSTDNamesDesc4, lexVASDiscountGroupSTDNamesDesc18, lexVASDiscountGroupSTDNamesDesc16, lexVASDiscountGroupSTDNamesDesc17, lexVASDiscountGroupSTDNamesDesc14, lexVASDiscountGroupSTDNamesDesc15, lexVASDiscountGroupSTDNamesDesc12, lexVASDiscountGroupSTDNamesDesc13);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LexVASDiscountGroupSTDNamesDesc getWdproMobileName() {
        return this.wdproMobileName;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final LexVASDiscountGroupSTDNamesDesc getCustomerManagedRelationshipUsage() {
        return this.customerManagedRelationshipUsage;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final LexVASDiscountGroupSTDNamesDesc getWdproCartPlusTicketOnly() {
        return this.wdproCartPlusTicketOnly;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LexVASDiscountGroupSTDNamesDesc getWdproMobileCaption() {
        return this.wdproMobileCaption;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LexVASDiscountGroupSTDNamesDesc getWdproMobileSubCaption() {
        return this.wdproMobileSubCaption;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LexVASDiscountGroupSTDNamesDesc getStandardName() {
        return this.standardName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LexVASDiscountGroupSTDNamesDesc getWdproName() {
        return this.wdproName;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LexVASDiscountGroupSTDNamesDesc getWdproMobileTicketBrickAgeGroupLabel() {
        return this.wdproMobileTicketBrickAgeGroupLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final LexVASDiscountGroupSTDNamesDesc getWdproConfigName() {
        return this.wdproConfigName;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LexVASDiscountGroupSTDNamesDesc getWdproListingName() {
        return this.wdproListingName;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final LexVASDiscountGroupSTDNamesDesc getWdproUnified() {
        return this.wdproUnified;
    }

    @NotNull
    public final LexVASDiscountGroupSTDNames copy(@NotNull LexVASDiscountGroupSTDNamesDesc wdproMobileName, @NotNull LexVASDiscountGroupSTDNamesDesc wdproMobileCaption, @NotNull LexVASDiscountGroupSTDNamesDesc wdproMobileSubCaption, @NotNull LexVASDiscountGroupSTDNamesDesc standardName, @NotNull LexVASDiscountGroupSTDNamesDesc wdproName, @NotNull LexVASDiscountGroupSTDNamesDesc wdproMobileTicketBrickAgeGroupLabel, @NotNull LexVASDiscountGroupSTDNamesDesc wdproConfigName, @NotNull LexVASDiscountGroupSTDNamesDesc wdproListingName, @NotNull LexVASDiscountGroupSTDNamesDesc wdproUnified, @NotNull LexVASDiscountGroupSTDNamesDesc customerManagedRelationshipUsage, @NotNull LexVASDiscountGroupSTDNamesDesc wdproCartPlusTicketOnly) {
        Intrinsics.checkNotNullParameter(wdproMobileName, "wdproMobileName");
        Intrinsics.checkNotNullParameter(wdproMobileCaption, "wdproMobileCaption");
        Intrinsics.checkNotNullParameter(wdproMobileSubCaption, "wdproMobileSubCaption");
        Intrinsics.checkNotNullParameter(standardName, "standardName");
        Intrinsics.checkNotNullParameter(wdproName, "wdproName");
        Intrinsics.checkNotNullParameter(wdproMobileTicketBrickAgeGroupLabel, "wdproMobileTicketBrickAgeGroupLabel");
        Intrinsics.checkNotNullParameter(wdproConfigName, "wdproConfigName");
        Intrinsics.checkNotNullParameter(wdproListingName, "wdproListingName");
        Intrinsics.checkNotNullParameter(wdproUnified, "wdproUnified");
        Intrinsics.checkNotNullParameter(customerManagedRelationshipUsage, "customerManagedRelationshipUsage");
        Intrinsics.checkNotNullParameter(wdproCartPlusTicketOnly, "wdproCartPlusTicketOnly");
        return new LexVASDiscountGroupSTDNames(wdproMobileName, wdproMobileCaption, wdproMobileSubCaption, standardName, wdproName, wdproMobileTicketBrickAgeGroupLabel, wdproConfigName, wdproListingName, wdproUnified, customerManagedRelationshipUsage, wdproCartPlusTicketOnly);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LexVASDiscountGroupSTDNames)) {
            return false;
        }
        LexVASDiscountGroupSTDNames lexVASDiscountGroupSTDNames = (LexVASDiscountGroupSTDNames) other;
        return Intrinsics.areEqual(this.wdproMobileName, lexVASDiscountGroupSTDNames.wdproMobileName) && Intrinsics.areEqual(this.wdproMobileCaption, lexVASDiscountGroupSTDNames.wdproMobileCaption) && Intrinsics.areEqual(this.wdproMobileSubCaption, lexVASDiscountGroupSTDNames.wdproMobileSubCaption) && Intrinsics.areEqual(this.standardName, lexVASDiscountGroupSTDNames.standardName) && Intrinsics.areEqual(this.wdproName, lexVASDiscountGroupSTDNames.wdproName) && Intrinsics.areEqual(this.wdproMobileTicketBrickAgeGroupLabel, lexVASDiscountGroupSTDNames.wdproMobileTicketBrickAgeGroupLabel) && Intrinsics.areEqual(this.wdproConfigName, lexVASDiscountGroupSTDNames.wdproConfigName) && Intrinsics.areEqual(this.wdproListingName, lexVASDiscountGroupSTDNames.wdproListingName) && Intrinsics.areEqual(this.wdproUnified, lexVASDiscountGroupSTDNames.wdproUnified) && Intrinsics.areEqual(this.customerManagedRelationshipUsage, lexVASDiscountGroupSTDNames.customerManagedRelationshipUsage) && Intrinsics.areEqual(this.wdproCartPlusTicketOnly, lexVASDiscountGroupSTDNames.wdproCartPlusTicketOnly);
    }

    @NotNull
    public final LexVASDiscountGroupSTDNamesDesc getCustomerManagedRelationshipUsage() {
        return this.customerManagedRelationshipUsage;
    }

    @NotNull
    public final LexVASDiscountGroupSTDNamesDesc getStandardName() {
        return this.standardName;
    }

    @NotNull
    public final LexVASDiscountGroupSTDNamesDesc getWdproCartPlusTicketOnly() {
        return this.wdproCartPlusTicketOnly;
    }

    @NotNull
    public final LexVASDiscountGroupSTDNamesDesc getWdproConfigName() {
        return this.wdproConfigName;
    }

    @NotNull
    public final LexVASDiscountGroupSTDNamesDesc getWdproListingName() {
        return this.wdproListingName;
    }

    @NotNull
    public final LexVASDiscountGroupSTDNamesDesc getWdproMobileCaption() {
        return this.wdproMobileCaption;
    }

    @NotNull
    public final LexVASDiscountGroupSTDNamesDesc getWdproMobileName() {
        return this.wdproMobileName;
    }

    @NotNull
    public final LexVASDiscountGroupSTDNamesDesc getWdproMobileSubCaption() {
        return this.wdproMobileSubCaption;
    }

    @NotNull
    public final LexVASDiscountGroupSTDNamesDesc getWdproMobileTicketBrickAgeGroupLabel() {
        return this.wdproMobileTicketBrickAgeGroupLabel;
    }

    @NotNull
    public final LexVASDiscountGroupSTDNamesDesc getWdproName() {
        return this.wdproName;
    }

    @NotNull
    public final LexVASDiscountGroupSTDNamesDesc getWdproUnified() {
        return this.wdproUnified;
    }

    public int hashCode() {
        return (((((((((((((((((((this.wdproMobileName.hashCode() * 31) + this.wdproMobileCaption.hashCode()) * 31) + this.wdproMobileSubCaption.hashCode()) * 31) + this.standardName.hashCode()) * 31) + this.wdproName.hashCode()) * 31) + this.wdproMobileTicketBrickAgeGroupLabel.hashCode()) * 31) + this.wdproConfigName.hashCode()) * 31) + this.wdproListingName.hashCode()) * 31) + this.wdproUnified.hashCode()) * 31) + this.customerManagedRelationshipUsage.hashCode()) * 31) + this.wdproCartPlusTicketOnly.hashCode();
    }

    @NotNull
    public String toString() {
        return "LexVASDiscountGroupSTDNames(wdproMobileName=" + this.wdproMobileName + ", wdproMobileCaption=" + this.wdproMobileCaption + ", wdproMobileSubCaption=" + this.wdproMobileSubCaption + ", standardName=" + this.standardName + ", wdproName=" + this.wdproName + ", wdproMobileTicketBrickAgeGroupLabel=" + this.wdproMobileTicketBrickAgeGroupLabel + ", wdproConfigName=" + this.wdproConfigName + ", wdproListingName=" + this.wdproListingName + ", wdproUnified=" + this.wdproUnified + ", customerManagedRelationshipUsage=" + this.customerManagedRelationshipUsage + ", wdproCartPlusTicketOnly=" + this.wdproCartPlusTicketOnly + ")";
    }
}
