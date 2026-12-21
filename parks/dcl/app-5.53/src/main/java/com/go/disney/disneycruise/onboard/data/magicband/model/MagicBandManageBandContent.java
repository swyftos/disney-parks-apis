package com.go.disney.disneycruise.onboard.data.magicband.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicBandManageBandContent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003Ji\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00062"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandManageBandContent;", "Ljava/io/Serializable;", "brandName", "", "emptyState", "emptyStateAccessibility", "pairingLegalFootprint", "pairingLegalFootprintAccessibility", "deactivationAlert", "guestServicesDeeplink", "assets", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;)V", "getBrandName", "()Ljava/lang/String;", "setBrandName", "(Ljava/lang/String;)V", "getEmptyState", "setEmptyState", "getEmptyStateAccessibility", "setEmptyStateAccessibility", "getPairingLegalFootprint", "setPairingLegalFootprint", "getPairingLegalFootprintAccessibility", "setPairingLegalFootprintAccessibility", "getDeactivationAlert", "setDeactivationAlert", "getGuestServicesDeeplink", "setGuestServicesDeeplink", "getAssets", "()Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;", "setAssets", "(Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MagicBandManageBandContent implements Serializable {

    @SerializedName("assets")
    private Assets assets;

    @SerializedName("brandName")
    private String brandName;

    @SerializedName("deactivationAlert")
    private String deactivationAlert;

    @SerializedName("emptyState")
    private String emptyState;

    @SerializedName("emptyStateAccessibility")
    private String emptyStateAccessibility;

    @SerializedName("guestServicesDeeplink")
    private String guestServicesDeeplink;

    @SerializedName("pairingLegalFootprint")
    private String pairingLegalFootprint;

    @SerializedName("pairingLegalFootprintAccessibility")
    private String pairingLegalFootprintAccessibility;

    public MagicBandManageBandContent() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ MagicBandManageBandContent copy$default(MagicBandManageBandContent magicBandManageBandContent, String str, String str2, String str3, String str4, String str5, String str6, String str7, Assets assets, int i, Object obj) {
        if ((i & 1) != 0) {
            str = magicBandManageBandContent.brandName;
        }
        if ((i & 2) != 0) {
            str2 = magicBandManageBandContent.emptyState;
        }
        if ((i & 4) != 0) {
            str3 = magicBandManageBandContent.emptyStateAccessibility;
        }
        if ((i & 8) != 0) {
            str4 = magicBandManageBandContent.pairingLegalFootprint;
        }
        if ((i & 16) != 0) {
            str5 = magicBandManageBandContent.pairingLegalFootprintAccessibility;
        }
        if ((i & 32) != 0) {
            str6 = magicBandManageBandContent.deactivationAlert;
        }
        if ((i & 64) != 0) {
            str7 = magicBandManageBandContent.guestServicesDeeplink;
        }
        if ((i & 128) != 0) {
            assets = magicBandManageBandContent.assets;
        }
        String str8 = str7;
        Assets assets2 = assets;
        String str9 = str5;
        String str10 = str6;
        return magicBandManageBandContent.copy(str, str2, str3, str4, str9, str10, str8, assets2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrandName() {
        return this.brandName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEmptyState() {
        return this.emptyState;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEmptyStateAccessibility() {
        return this.emptyStateAccessibility;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPairingLegalFootprint() {
        return this.pairingLegalFootprint;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPairingLegalFootprintAccessibility() {
        return this.pairingLegalFootprintAccessibility;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDeactivationAlert() {
        return this.deactivationAlert;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGuestServicesDeeplink() {
        return this.guestServicesDeeplink;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Assets getAssets() {
        return this.assets;
    }

    public final MagicBandManageBandContent copy(String brandName, String emptyState, String emptyStateAccessibility, String pairingLegalFootprint, String pairingLegalFootprintAccessibility, String deactivationAlert, String guestServicesDeeplink, Assets assets) {
        return new MagicBandManageBandContent(brandName, emptyState, emptyStateAccessibility, pairingLegalFootprint, pairingLegalFootprintAccessibility, deactivationAlert, guestServicesDeeplink, assets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagicBandManageBandContent)) {
            return false;
        }
        MagicBandManageBandContent magicBandManageBandContent = (MagicBandManageBandContent) other;
        return Intrinsics.areEqual(this.brandName, magicBandManageBandContent.brandName) && Intrinsics.areEqual(this.emptyState, magicBandManageBandContent.emptyState) && Intrinsics.areEqual(this.emptyStateAccessibility, magicBandManageBandContent.emptyStateAccessibility) && Intrinsics.areEqual(this.pairingLegalFootprint, magicBandManageBandContent.pairingLegalFootprint) && Intrinsics.areEqual(this.pairingLegalFootprintAccessibility, magicBandManageBandContent.pairingLegalFootprintAccessibility) && Intrinsics.areEqual(this.deactivationAlert, magicBandManageBandContent.deactivationAlert) && Intrinsics.areEqual(this.guestServicesDeeplink, magicBandManageBandContent.guestServicesDeeplink) && Intrinsics.areEqual(this.assets, magicBandManageBandContent.assets);
    }

    public int hashCode() {
        String str = this.brandName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.emptyState;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.emptyStateAccessibility;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pairingLegalFootprint;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.pairingLegalFootprintAccessibility;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deactivationAlert;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.guestServicesDeeplink;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Assets assets = this.assets;
        return iHashCode7 + (assets != null ? assets.hashCode() : 0);
    }

    public String toString() {
        return "MagicBandManageBandContent(brandName=" + this.brandName + ", emptyState=" + this.emptyState + ", emptyStateAccessibility=" + this.emptyStateAccessibility + ", pairingLegalFootprint=" + this.pairingLegalFootprint + ", pairingLegalFootprintAccessibility=" + this.pairingLegalFootprintAccessibility + ", deactivationAlert=" + this.deactivationAlert + ", guestServicesDeeplink=" + this.guestServicesDeeplink + ", assets=" + this.assets + ")";
    }

    public MagicBandManageBandContent(String str, String str2, String str3, String str4, String str5, String str6, String str7, Assets assets) {
        this.brandName = str;
        this.emptyState = str2;
        this.emptyStateAccessibility = str3;
        this.pairingLegalFootprint = str4;
        this.pairingLegalFootprintAccessibility = str5;
        this.deactivationAlert = str6;
        this.guestServicesDeeplink = str7;
        this.assets = assets;
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public final void setBrandName(String str) {
        this.brandName = str;
    }

    public final String getEmptyState() {
        return this.emptyState;
    }

    public final void setEmptyState(String str) {
        this.emptyState = str;
    }

    public final String getEmptyStateAccessibility() {
        return this.emptyStateAccessibility;
    }

    public final void setEmptyStateAccessibility(String str) {
        this.emptyStateAccessibility = str;
    }

    public final String getPairingLegalFootprint() {
        return this.pairingLegalFootprint;
    }

    public final void setPairingLegalFootprint(String str) {
        this.pairingLegalFootprint = str;
    }

    public final String getPairingLegalFootprintAccessibility() {
        return this.pairingLegalFootprintAccessibility;
    }

    public final void setPairingLegalFootprintAccessibility(String str) {
        this.pairingLegalFootprintAccessibility = str;
    }

    public final String getDeactivationAlert() {
        return this.deactivationAlert;
    }

    public final void setDeactivationAlert(String str) {
        this.deactivationAlert = str;
    }

    public final String getGuestServicesDeeplink() {
        return this.guestServicesDeeplink;
    }

    public final void setGuestServicesDeeplink(String str) {
        this.guestServicesDeeplink = str;
    }

    public /* synthetic */ MagicBandManageBandContent(String str, String str2, String str3, String str4, String str5, String str6, String str7, Assets assets, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) == 0 ? str7 : null, (i & 128) != 0 ? new Assets(null, null, null, 7, null) : assets);
    }

    public final Assets getAssets() {
        return this.assets;
    }

    public final void setAssets(Assets assets) {
        this.assets = assets;
    }
}
