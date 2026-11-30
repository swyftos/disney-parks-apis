package com.disney.wdpro.eservices_ui.olci.ui.screens.model;

import com.disney.wdpro.eservices_ui.commons.dto.Country;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.AddressDetailView;
import com.disney.wdpro.service.model.Address;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bó\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\b\u0012\b\b\u0002\u0010\u001b\u001a\u00020\b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010 J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010?\u001a\u00020\fHÆ\u0003J\t\u0010@\u001a\u00020\fHÆ\u0003J\t\u0010A\u001a\u00020\fHÆ\u0003J\t\u0010B\u001a\u00020\fHÆ\u0003J\t\u0010C\u001a\u00020\fHÆ\u0003J\t\u0010D\u001a\u00020\u0012HÆ\u0003J\t\u0010E\u001a\u00020\bHÆ\u0003J\t\u0010F\u001a\u00020\bHÆ\u0003J\t\u0010G\u001a\u00020\bHÆ\u0003J\t\u0010H\u001a\u00020\bHÆ\u0003J\t\u0010I\u001a\u00020\bHÆ\u0003J\t\u0010J\u001a\u00020\bHÆ\u0003J\t\u0010K\u001a\u00020\bHÆ\u0003J\t\u0010L\u001a\u00020\bHÆ\u0003J\t\u0010M\u001a\u00020\bHÆ\u0003J\t\u0010N\u001a\u00020\bHÆ\u0003J\t\u0010O\u001a\u00020\bHÆ\u0003J\t\u0010P\u001a\u00020\bHÆ\u0003Jõ\u0001\u0010Q\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\b2\b\b\u0002\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\bHÆ\u0001J\u0013\u0010R\u001a\u00020\f2\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010T\u001a\u00020UHÖ\u0001J\t\u0010V\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010)R\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010)R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0013\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\u0014\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010/R\u0011\u0010\u0015\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010/R\u0011\u0010\u0016\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010/R\u0011\u0010\u0017\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010/R\u0011\u0010\u0018\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b4\u0010/R\u0011\u0010\u0019\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b5\u0010/R\u0011\u0010\u001a\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b6\u0010/R\u0011\u0010\u001b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b7\u0010/R\u0011\u0010\u001c\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b8\u0010/R\u0011\u0010\u001d\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b9\u0010/R\u0011\u0010\u001e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010/¨\u0006W"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/AddressUIState;", "", "addressScreenStaticContent", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressDetailView;", "countryList", "", "Lcom/disney/wdpro/eservices_ui/commons/dto/Country;", "stateProvinceList", "", "addressInfo", "Lcom/disney/wdpro/service/model/Address;", "showAddressLine2", "", "incompleteDataError", "countryPickerExpanded", "isDataIncomplete", "isClickEnabled", "formType", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/FormType;", "addressLineErrorText", "addressLine2ErrorText", "countryCode", "countryCodeError", "address1", "address2", "cityTerritory", "cityErrorText", "zipCode", "stateOrProvince", "stateOrProvinceError", "zipCodeError", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressDetailView;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/service/model/Address;ZZZZZLcom/disney/wdpro/eservices_ui/olci/ui/screens/model/FormType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddressScreenStaticContent", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/AddressDetailView;", "getCountryList", "()Ljava/util/List;", "getStateProvinceList", "getAddressInfo", "()Lcom/disney/wdpro/service/model/Address;", "getShowAddressLine2", "()Z", "getIncompleteDataError", "getCountryPickerExpanded", "getFormType", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/FormType;", "getAddressLineErrorText", "()Ljava/lang/String;", "getAddressLine2ErrorText", "getCountryCode", "getCountryCodeError", "getAddress1", "getAddress2", "getCityTerritory", "getCityErrorText", "getZipCode", "getStateOrProvince", "getStateOrProvinceError", "getZipCodeError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AddressUIState {
    public static final int $stable = 8;

    @NotNull
    private final String address1;

    @NotNull
    private final String address2;

    @Nullable
    private final Address addressInfo;

    @NotNull
    private final String addressLine2ErrorText;

    @NotNull
    private final String addressLineErrorText;

    @Nullable
    private final AddressDetailView addressScreenStaticContent;

    @NotNull
    private final String cityErrorText;

    @NotNull
    private final String cityTerritory;

    @NotNull
    private final String countryCode;

    @NotNull
    private final String countryCodeError;

    @NotNull
    private final List<Country> countryList;
    private final boolean countryPickerExpanded;

    @NotNull
    private final FormType formType;
    private final boolean incompleteDataError;
    private final boolean isClickEnabled;
    private final boolean isDataIncomplete;
    private final boolean showAddressLine2;

    @NotNull
    private final String stateOrProvince;

    @NotNull
    private final String stateOrProvinceError;

    @NotNull
    private final List<String> stateProvinceList;

    @NotNull
    private final String zipCode;

    @NotNull
    private final String zipCodeError;

    public AddressUIState() {
        this(null, null, null, null, false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddressUIState copy$default(AddressUIState addressUIState, AddressDetailView addressDetailView, List list, List list2, Address address, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, FormType formType, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, Object obj) {
        String str13;
        String str14;
        AddressDetailView addressDetailView2 = (i & 1) != 0 ? addressUIState.addressScreenStaticContent : addressDetailView;
        List list3 = (i & 2) != 0 ? addressUIState.countryList : list;
        List list4 = (i & 4) != 0 ? addressUIState.stateProvinceList : list2;
        Address address2 = (i & 8) != 0 ? addressUIState.addressInfo : address;
        boolean z6 = (i & 16) != 0 ? addressUIState.showAddressLine2 : z;
        boolean z7 = (i & 32) != 0 ? addressUIState.incompleteDataError : z2;
        boolean z8 = (i & 64) != 0 ? addressUIState.countryPickerExpanded : z3;
        boolean z9 = (i & 128) != 0 ? addressUIState.isDataIncomplete : z4;
        boolean z10 = (i & 256) != 0 ? addressUIState.isClickEnabled : z5;
        FormType formType2 = (i & 512) != 0 ? addressUIState.formType : formType;
        String str15 = (i & 1024) != 0 ? addressUIState.addressLineErrorText : str;
        String str16 = (i & 2048) != 0 ? addressUIState.addressLine2ErrorText : str2;
        String str17 = (i & 4096) != 0 ? addressUIState.countryCode : str3;
        String str18 = (i & 8192) != 0 ? addressUIState.countryCodeError : str4;
        AddressDetailView addressDetailView3 = addressDetailView2;
        String str19 = (i & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? addressUIState.address1 : str5;
        String str20 = (i & 32768) != 0 ? addressUIState.address2 : str6;
        String str21 = (i & 65536) != 0 ? addressUIState.cityTerritory : str7;
        String str22 = (i & 131072) != 0 ? addressUIState.cityErrorText : str8;
        String str23 = (i & 262144) != 0 ? addressUIState.zipCode : str9;
        String str24 = (i & 524288) != 0 ? addressUIState.stateOrProvince : str10;
        String str25 = (i & 1048576) != 0 ? addressUIState.stateOrProvinceError : str11;
        if ((i & 2097152) != 0) {
            str14 = str25;
            str13 = addressUIState.zipCodeError;
        } else {
            str13 = str12;
            str14 = str25;
        }
        return addressUIState.copy(addressDetailView3, list3, list4, address2, z6, z7, z8, z9, z10, formType2, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str14, str13);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AddressDetailView getAddressScreenStaticContent() {
        return this.addressScreenStaticContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final FormType getFormType() {
        return this.formType;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAddressLineErrorText() {
        return this.addressLineErrorText;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAddressLine2ErrorText() {
        return this.addressLine2ErrorText;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCountryCodeError() {
        return this.countryCodeError;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getAddress1() {
        return this.address1;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getAddress2() {
        return this.address2;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getCityTerritory() {
        return this.cityTerritory;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getCityErrorText() {
        return this.cityErrorText;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getZipCode() {
        return this.zipCode;
    }

    @NotNull
    public final List<Country> component2() {
        return this.countryList;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getStateOrProvince() {
        return this.stateOrProvince;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getStateOrProvinceError() {
        return this.stateOrProvinceError;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getZipCodeError() {
        return this.zipCodeError;
    }

    @NotNull
    public final List<String> component3() {
        return this.stateProvinceList;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Address getAddressInfo() {
        return this.addressInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowAddressLine2() {
        return this.showAddressLine2;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIncompleteDataError() {
        return this.incompleteDataError;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getCountryPickerExpanded() {
        return this.countryPickerExpanded;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsDataIncomplete() {
        return this.isDataIncomplete;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsClickEnabled() {
        return this.isClickEnabled;
    }

    @NotNull
    public final AddressUIState copy(@Nullable AddressDetailView addressScreenStaticContent, @NotNull List<Country> countryList, @NotNull List<String> stateProvinceList, @Nullable Address addressInfo, boolean showAddressLine2, boolean incompleteDataError, boolean countryPickerExpanded, boolean isDataIncomplete, boolean isClickEnabled, @NotNull FormType formType, @NotNull String addressLineErrorText, @NotNull String addressLine2ErrorText, @NotNull String countryCode, @NotNull String countryCodeError, @NotNull String address1, @NotNull String address2, @NotNull String cityTerritory, @NotNull String cityErrorText, @NotNull String zipCode, @NotNull String stateOrProvince, @NotNull String stateOrProvinceError, @NotNull String zipCodeError) {
        Intrinsics.checkNotNullParameter(countryList, "countryList");
        Intrinsics.checkNotNullParameter(stateProvinceList, "stateProvinceList");
        Intrinsics.checkNotNullParameter(formType, "formType");
        Intrinsics.checkNotNullParameter(addressLineErrorText, "addressLineErrorText");
        Intrinsics.checkNotNullParameter(addressLine2ErrorText, "addressLine2ErrorText");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(countryCodeError, "countryCodeError");
        Intrinsics.checkNotNullParameter(address1, "address1");
        Intrinsics.checkNotNullParameter(address2, "address2");
        Intrinsics.checkNotNullParameter(cityTerritory, "cityTerritory");
        Intrinsics.checkNotNullParameter(cityErrorText, "cityErrorText");
        Intrinsics.checkNotNullParameter(zipCode, "zipCode");
        Intrinsics.checkNotNullParameter(stateOrProvince, "stateOrProvince");
        Intrinsics.checkNotNullParameter(stateOrProvinceError, "stateOrProvinceError");
        Intrinsics.checkNotNullParameter(zipCodeError, "zipCodeError");
        return new AddressUIState(addressScreenStaticContent, countryList, stateProvinceList, addressInfo, showAddressLine2, incompleteDataError, countryPickerExpanded, isDataIncomplete, isClickEnabled, formType, addressLineErrorText, addressLine2ErrorText, countryCode, countryCodeError, address1, address2, cityTerritory, cityErrorText, zipCode, stateOrProvince, stateOrProvinceError, zipCodeError);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddressUIState)) {
            return false;
        }
        AddressUIState addressUIState = (AddressUIState) other;
        return Intrinsics.areEqual(this.addressScreenStaticContent, addressUIState.addressScreenStaticContent) && Intrinsics.areEqual(this.countryList, addressUIState.countryList) && Intrinsics.areEqual(this.stateProvinceList, addressUIState.stateProvinceList) && Intrinsics.areEqual(this.addressInfo, addressUIState.addressInfo) && this.showAddressLine2 == addressUIState.showAddressLine2 && this.incompleteDataError == addressUIState.incompleteDataError && this.countryPickerExpanded == addressUIState.countryPickerExpanded && this.isDataIncomplete == addressUIState.isDataIncomplete && this.isClickEnabled == addressUIState.isClickEnabled && this.formType == addressUIState.formType && Intrinsics.areEqual(this.addressLineErrorText, addressUIState.addressLineErrorText) && Intrinsics.areEqual(this.addressLine2ErrorText, addressUIState.addressLine2ErrorText) && Intrinsics.areEqual(this.countryCode, addressUIState.countryCode) && Intrinsics.areEqual(this.countryCodeError, addressUIState.countryCodeError) && Intrinsics.areEqual(this.address1, addressUIState.address1) && Intrinsics.areEqual(this.address2, addressUIState.address2) && Intrinsics.areEqual(this.cityTerritory, addressUIState.cityTerritory) && Intrinsics.areEqual(this.cityErrorText, addressUIState.cityErrorText) && Intrinsics.areEqual(this.zipCode, addressUIState.zipCode) && Intrinsics.areEqual(this.stateOrProvince, addressUIState.stateOrProvince) && Intrinsics.areEqual(this.stateOrProvinceError, addressUIState.stateOrProvinceError) && Intrinsics.areEqual(this.zipCodeError, addressUIState.zipCodeError);
    }

    @NotNull
    public final String getAddress1() {
        return this.address1;
    }

    @NotNull
    public final String getAddress2() {
        return this.address2;
    }

    @Nullable
    public final Address getAddressInfo() {
        return this.addressInfo;
    }

    @NotNull
    public final String getAddressLine2ErrorText() {
        return this.addressLine2ErrorText;
    }

    @NotNull
    public final String getAddressLineErrorText() {
        return this.addressLineErrorText;
    }

    @Nullable
    public final AddressDetailView getAddressScreenStaticContent() {
        return this.addressScreenStaticContent;
    }

    @NotNull
    public final String getCityErrorText() {
        return this.cityErrorText;
    }

    @NotNull
    public final String getCityTerritory() {
        return this.cityTerritory;
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getCountryCodeError() {
        return this.countryCodeError;
    }

    @NotNull
    public final List<Country> getCountryList() {
        return this.countryList;
    }

    public final boolean getCountryPickerExpanded() {
        return this.countryPickerExpanded;
    }

    @NotNull
    public final FormType getFormType() {
        return this.formType;
    }

    public final boolean getIncompleteDataError() {
        return this.incompleteDataError;
    }

    public final boolean getShowAddressLine2() {
        return this.showAddressLine2;
    }

    @NotNull
    public final String getStateOrProvince() {
        return this.stateOrProvince;
    }

    @NotNull
    public final String getStateOrProvinceError() {
        return this.stateOrProvinceError;
    }

    @NotNull
    public final List<String> getStateProvinceList() {
        return this.stateProvinceList;
    }

    @NotNull
    public final String getZipCode() {
        return this.zipCode;
    }

    @NotNull
    public final String getZipCodeError() {
        return this.zipCodeError;
    }

    public int hashCode() {
        AddressDetailView addressDetailView = this.addressScreenStaticContent;
        int iHashCode = (((((addressDetailView == null ? 0 : addressDetailView.hashCode()) * 31) + this.countryList.hashCode()) * 31) + this.stateProvinceList.hashCode()) * 31;
        Address address = this.addressInfo;
        return ((((((((((((((((((((((((((((((((((((iHashCode + (address != null ? address.hashCode() : 0)) * 31) + Boolean.hashCode(this.showAddressLine2)) * 31) + Boolean.hashCode(this.incompleteDataError)) * 31) + Boolean.hashCode(this.countryPickerExpanded)) * 31) + Boolean.hashCode(this.isDataIncomplete)) * 31) + Boolean.hashCode(this.isClickEnabled)) * 31) + this.formType.hashCode()) * 31) + this.addressLineErrorText.hashCode()) * 31) + this.addressLine2ErrorText.hashCode()) * 31) + this.countryCode.hashCode()) * 31) + this.countryCodeError.hashCode()) * 31) + this.address1.hashCode()) * 31) + this.address2.hashCode()) * 31) + this.cityTerritory.hashCode()) * 31) + this.cityErrorText.hashCode()) * 31) + this.zipCode.hashCode()) * 31) + this.stateOrProvince.hashCode()) * 31) + this.stateOrProvinceError.hashCode()) * 31) + this.zipCodeError.hashCode();
    }

    public final boolean isClickEnabled() {
        return this.isClickEnabled;
    }

    public final boolean isDataIncomplete() {
        return this.isDataIncomplete;
    }

    @NotNull
    public String toString() {
        return "AddressUIState(addressScreenStaticContent=" + this.addressScreenStaticContent + ", countryList=" + this.countryList + ", stateProvinceList=" + this.stateProvinceList + ", addressInfo=" + this.addressInfo + ", showAddressLine2=" + this.showAddressLine2 + ", incompleteDataError=" + this.incompleteDataError + ", countryPickerExpanded=" + this.countryPickerExpanded + ", isDataIncomplete=" + this.isDataIncomplete + ", isClickEnabled=" + this.isClickEnabled + ", formType=" + this.formType + ", addressLineErrorText=" + this.addressLineErrorText + ", addressLine2ErrorText=" + this.addressLine2ErrorText + ", countryCode=" + this.countryCode + ", countryCodeError=" + this.countryCodeError + ", address1=" + this.address1 + ", address2=" + this.address2 + ", cityTerritory=" + this.cityTerritory + ", cityErrorText=" + this.cityErrorText + ", zipCode=" + this.zipCode + ", stateOrProvince=" + this.stateOrProvince + ", stateOrProvinceError=" + this.stateOrProvinceError + ", zipCodeError=" + this.zipCodeError + ")";
    }

    public AddressUIState(@Nullable AddressDetailView addressDetailView, @NotNull List<Country> list, @NotNull List<String> list2, @Nullable Address address, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, @NotNull FormType formType, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12) {
        Intrinsics.checkNotNullParameter(list, "countryList");
        Intrinsics.checkNotNullParameter(list2, "stateProvinceList");
        Intrinsics.checkNotNullParameter(formType, "formType");
        Intrinsics.checkNotNullParameter(str, "addressLineErrorText");
        Intrinsics.checkNotNullParameter(str2, "addressLine2ErrorText");
        Intrinsics.checkNotNullParameter(str3, "countryCode");
        Intrinsics.checkNotNullParameter(str4, "countryCodeError");
        Intrinsics.checkNotNullParameter(str5, "address1");
        Intrinsics.checkNotNullParameter(str6, "address2");
        Intrinsics.checkNotNullParameter(str7, "cityTerritory");
        Intrinsics.checkNotNullParameter(str8, "cityErrorText");
        Intrinsics.checkNotNullParameter(str9, "zipCode");
        Intrinsics.checkNotNullParameter(str10, "stateOrProvince");
        Intrinsics.checkNotNullParameter(str11, "stateOrProvinceError");
        Intrinsics.checkNotNullParameter(str12, "zipCodeError");
        this.addressScreenStaticContent = addressDetailView;
        this.countryList = list;
        this.stateProvinceList = list2;
        this.addressInfo = address;
        this.showAddressLine2 = z;
        this.incompleteDataError = z2;
        this.countryPickerExpanded = z3;
        this.isDataIncomplete = z4;
        this.isClickEnabled = z5;
        this.formType = formType;
        this.addressLineErrorText = str;
        this.addressLine2ErrorText = str2;
        this.countryCode = str3;
        this.countryCodeError = str4;
        this.address1 = str5;
        this.address2 = str6;
        this.cityTerritory = str7;
        this.cityErrorText = str8;
        this.zipCode = str9;
        this.stateOrProvince = str10;
        this.stateOrProvinceError = str11;
        this.zipCodeError = str12;
    }

    public /* synthetic */ AddressUIState(AddressDetailView addressDetailView, List list, List list2, Address address, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, FormType formType, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : addressDetailView, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2, (i & 8) == 0 ? address : null, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? false : z3, (i & 128) == 0 ? z4 : false, (i & 256) != 0 ? true : z5, (i & 512) != 0 ? FormType.NONE : formType, (i & 1024) != 0 ? "" : str, (i & 2048) != 0 ? "" : str2, (i & 4096) != 0 ? "" : str3, (i & 8192) != 0 ? "" : str4, (i & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? "" : str5, (i & 32768) != 0 ? "" : str6, (i & 65536) != 0 ? "" : str7, (i & 131072) != 0 ? "" : str8, (i & 262144) != 0 ? "" : str9, (i & 524288) != 0 ? "" : str10, (i & 1048576) != 0 ? "" : str11, (i & 2097152) != 0 ? "" : str12);
    }
}
