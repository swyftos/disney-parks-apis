package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0012HÆ\u0003J½\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006<"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressDetailView;", "", "title", "", "countryPlaceholder", "addressLine1Placeholder", "showAddressLine2ButtonText", "addressLine2Placeholder", "zipCodePlaceholder", "postalCodePlaceholder", "postcodePlaceholder", "cityPlaceholder", "townPlaceholder", "statePlaceholder", "territoryPlaceholder", "provincePlaceholder", "primaryButtonText", "errors", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressErrors;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressErrors;)V", "getTitle", "()Ljava/lang/String;", "getCountryPlaceholder", "getAddressLine1Placeholder", "getShowAddressLine2ButtonText", "getAddressLine2Placeholder", "getZipCodePlaceholder", "getPostalCodePlaceholder", "getPostcodePlaceholder", "getCityPlaceholder", "getTownPlaceholder", "getStatePlaceholder", "getTerritoryPlaceholder", "getProvincePlaceholder", "getPrimaryButtonText", "getErrors", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressErrors;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AddressDetailView {
    public static final int $stable = 0;

    @Nullable
    private final String addressLine1Placeholder;

    @Nullable
    private final String addressLine2Placeholder;

    @Nullable
    private final String cityPlaceholder;

    @Nullable
    private final String countryPlaceholder;

    @Nullable
    private final AddressErrors errors;

    @Nullable
    private final String postalCodePlaceholder;

    @Nullable
    private final String postcodePlaceholder;

    @Nullable
    private final String primaryButtonText;

    @Nullable
    private final String provincePlaceholder;

    @Nullable
    private final String showAddressLine2ButtonText;

    @Nullable
    private final String statePlaceholder;

    @Nullable
    private final String territoryPlaceholder;

    @Nullable
    private final String title;

    @Nullable
    private final String townPlaceholder;

    @Nullable
    private final String zipCodePlaceholder;

    public AddressDetailView(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable AddressErrors addressErrors) {
        this.title = str;
        this.countryPlaceholder = str2;
        this.addressLine1Placeholder = str3;
        this.showAddressLine2ButtonText = str4;
        this.addressLine2Placeholder = str5;
        this.zipCodePlaceholder = str6;
        this.postalCodePlaceholder = str7;
        this.postcodePlaceholder = str8;
        this.cityPlaceholder = str9;
        this.townPlaceholder = str10;
        this.statePlaceholder = str11;
        this.territoryPlaceholder = str12;
        this.provincePlaceholder = str13;
        this.primaryButtonText = str14;
        this.errors = addressErrors;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTownPlaceholder() {
        return this.townPlaceholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getStatePlaceholder() {
        return this.statePlaceholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getTerritoryPlaceholder() {
        return this.territoryPlaceholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getProvincePlaceholder() {
        return this.provincePlaceholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final AddressErrors getErrors() {
        return this.errors;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryPlaceholder() {
        return this.countryPlaceholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAddressLine1Placeholder() {
        return this.addressLine1Placeholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShowAddressLine2ButtonText() {
        return this.showAddressLine2ButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAddressLine2Placeholder() {
        return this.addressLine2Placeholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getZipCodePlaceholder() {
        return this.zipCodePlaceholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPostalCodePlaceholder() {
        return this.postalCodePlaceholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPostcodePlaceholder() {
        return this.postcodePlaceholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCityPlaceholder() {
        return this.cityPlaceholder;
    }

    @NotNull
    public final AddressDetailView copy(@Nullable String title, @Nullable String countryPlaceholder, @Nullable String addressLine1Placeholder, @Nullable String showAddressLine2ButtonText, @Nullable String addressLine2Placeholder, @Nullable String zipCodePlaceholder, @Nullable String postalCodePlaceholder, @Nullable String postcodePlaceholder, @Nullable String cityPlaceholder, @Nullable String townPlaceholder, @Nullable String statePlaceholder, @Nullable String territoryPlaceholder, @Nullable String provincePlaceholder, @Nullable String primaryButtonText, @Nullable AddressErrors errors) {
        return new AddressDetailView(title, countryPlaceholder, addressLine1Placeholder, showAddressLine2ButtonText, addressLine2Placeholder, zipCodePlaceholder, postalCodePlaceholder, postcodePlaceholder, cityPlaceholder, townPlaceholder, statePlaceholder, territoryPlaceholder, provincePlaceholder, primaryButtonText, errors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressDetailView)) {
            return false;
        }
        AddressDetailView addressDetailView = (AddressDetailView) other;
        return Intrinsics.areEqual(this.title, addressDetailView.title) && Intrinsics.areEqual(this.countryPlaceholder, addressDetailView.countryPlaceholder) && Intrinsics.areEqual(this.addressLine1Placeholder, addressDetailView.addressLine1Placeholder) && Intrinsics.areEqual(this.showAddressLine2ButtonText, addressDetailView.showAddressLine2ButtonText) && Intrinsics.areEqual(this.addressLine2Placeholder, addressDetailView.addressLine2Placeholder) && Intrinsics.areEqual(this.zipCodePlaceholder, addressDetailView.zipCodePlaceholder) && Intrinsics.areEqual(this.postalCodePlaceholder, addressDetailView.postalCodePlaceholder) && Intrinsics.areEqual(this.postcodePlaceholder, addressDetailView.postcodePlaceholder) && Intrinsics.areEqual(this.cityPlaceholder, addressDetailView.cityPlaceholder) && Intrinsics.areEqual(this.townPlaceholder, addressDetailView.townPlaceholder) && Intrinsics.areEqual(this.statePlaceholder, addressDetailView.statePlaceholder) && Intrinsics.areEqual(this.territoryPlaceholder, addressDetailView.territoryPlaceholder) && Intrinsics.areEqual(this.provincePlaceholder, addressDetailView.provincePlaceholder) && Intrinsics.areEqual(this.primaryButtonText, addressDetailView.primaryButtonText) && Intrinsics.areEqual(this.errors, addressDetailView.errors);
    }

    @Nullable
    public final String getAddressLine1Placeholder() {
        return this.addressLine1Placeholder;
    }

    @Nullable
    public final String getAddressLine2Placeholder() {
        return this.addressLine2Placeholder;
    }

    @Nullable
    public final String getCityPlaceholder() {
        return this.cityPlaceholder;
    }

    @Nullable
    public final String getCountryPlaceholder() {
        return this.countryPlaceholder;
    }

    @Nullable
    public final AddressErrors getErrors() {
        return this.errors;
    }

    @Nullable
    public final String getPostalCodePlaceholder() {
        return this.postalCodePlaceholder;
    }

    @Nullable
    public final String getPostcodePlaceholder() {
        return this.postcodePlaceholder;
    }

    @Nullable
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    public final String getProvincePlaceholder() {
        return this.provincePlaceholder;
    }

    @Nullable
    public final String getShowAddressLine2ButtonText() {
        return this.showAddressLine2ButtonText;
    }

    @Nullable
    public final String getStatePlaceholder() {
        return this.statePlaceholder;
    }

    @Nullable
    public final String getTerritoryPlaceholder() {
        return this.territoryPlaceholder;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getTownPlaceholder() {
        return this.townPlaceholder;
    }

    @Nullable
    public final String getZipCodePlaceholder() {
        return this.zipCodePlaceholder;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.countryPlaceholder;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addressLine1Placeholder;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.showAddressLine2ButtonText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.addressLine2Placeholder;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.zipCodePlaceholder;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.postalCodePlaceholder;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.postcodePlaceholder;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.cityPlaceholder;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.townPlaceholder;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.statePlaceholder;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.territoryPlaceholder;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.provincePlaceholder;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.primaryButtonText;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        AddressErrors addressErrors = this.errors;
        return iHashCode14 + (addressErrors != null ? addressErrors.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AddressDetailView(title=" + this.title + ", countryPlaceholder=" + this.countryPlaceholder + ", addressLine1Placeholder=" + this.addressLine1Placeholder + ", showAddressLine2ButtonText=" + this.showAddressLine2ButtonText + ", addressLine2Placeholder=" + this.addressLine2Placeholder + ", zipCodePlaceholder=" + this.zipCodePlaceholder + ", postalCodePlaceholder=" + this.postalCodePlaceholder + ", postcodePlaceholder=" + this.postcodePlaceholder + ", cityPlaceholder=" + this.cityPlaceholder + ", townPlaceholder=" + this.townPlaceholder + ", statePlaceholder=" + this.statePlaceholder + ", territoryPlaceholder=" + this.territoryPlaceholder + ", provincePlaceholder=" + this.provincePlaceholder + ", primaryButtonText=" + this.primaryButtonText + ", errors=" + this.errors + ")";
    }
}
