package com.go.disney.disneycruise.onboard.model.folio;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FinancialInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u00103\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010$J\u0010\u00105\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010$J\u0010\u00106\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00107\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jt\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0010HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010\r\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b*\u0010$\"\u0004\b+\u0010&R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u0006@"}, d2 = {"Lcom/go/disney/disneycruise/onboard/model/folio/FinancialInfo;", "", "additionalGratuity", "Lcom/go/disney/disneycruise/onboard/model/folio/AdditionalGratuity;", "autoGratuity", "Lcom/go/disney/disneycruise/onboard/model/folio/AutoGratuity;", "gratuityHeaderMedia", "Lcom/go/disney/disneycruise/onboard/model/folio/MediaData;", "gratuityOptions", "", "Lcom/go/disney/disneycruise/onboard/model/folio/GratuityOption;", "subTotal", "", "tax", "totalCharge", "type", "", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/folio/AdditionalGratuity;Lcom/go/disney/disneycruise/onboard/model/folio/AutoGratuity;Lcom/go/disney/disneycruise/onboard/model/folio/MediaData;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "getAdditionalGratuity", "()Lcom/go/disney/disneycruise/onboard/model/folio/AdditionalGratuity;", "setAdditionalGratuity", "(Lcom/go/disney/disneycruise/onboard/model/folio/AdditionalGratuity;)V", "getAutoGratuity", "()Lcom/go/disney/disneycruise/onboard/model/folio/AutoGratuity;", "setAutoGratuity", "(Lcom/go/disney/disneycruise/onboard/model/folio/AutoGratuity;)V", "getGratuityHeaderMedia", "()Lcom/go/disney/disneycruise/onboard/model/folio/MediaData;", "setGratuityHeaderMedia", "(Lcom/go/disney/disneycruise/onboard/model/folio/MediaData;)V", "getGratuityOptions", "()Ljava/util/List;", "setGratuityOptions", "(Ljava/util/List;)V", "getSubTotal", "()Ljava/lang/Double;", "setSubTotal", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "getTax", "setTax", "getTotalCharge", "setTotalCharge", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/go/disney/disneycruise/onboard/model/folio/AdditionalGratuity;Lcom/go/disney/disneycruise/onboard/model/folio/AutoGratuity;Lcom/go/disney/disneycruise/onboard/model/folio/MediaData;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lcom/go/disney/disneycruise/onboard/model/folio/FinancialInfo;", "equals", "", "other", "hashCode", "", "toString", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FinancialInfo {
    private AdditionalGratuity additionalGratuity;
    private AutoGratuity autoGratuity;
    private MediaData gratuityHeaderMedia;
    private List<GratuityOption> gratuityOptions;
    private Double subTotal;
    private Double tax;
    private Double totalCharge;
    private String type;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FinancialInfo copy$default(FinancialInfo financialInfo, AdditionalGratuity additionalGratuity, AutoGratuity autoGratuity, MediaData mediaData, List list, Double d, Double d2, Double d3, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            additionalGratuity = financialInfo.additionalGratuity;
        }
        if ((i & 2) != 0) {
            autoGratuity = financialInfo.autoGratuity;
        }
        if ((i & 4) != 0) {
            mediaData = financialInfo.gratuityHeaderMedia;
        }
        if ((i & 8) != 0) {
            list = financialInfo.gratuityOptions;
        }
        if ((i & 16) != 0) {
            d = financialInfo.subTotal;
        }
        if ((i & 32) != 0) {
            d2 = financialInfo.tax;
        }
        if ((i & 64) != 0) {
            d3 = financialInfo.totalCharge;
        }
        if ((i & 128) != 0) {
            str = financialInfo.type;
        }
        Double d4 = d3;
        String str2 = str;
        Double d5 = d;
        Double d6 = d2;
        return financialInfo.copy(additionalGratuity, autoGratuity, mediaData, list, d5, d6, d4, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AdditionalGratuity getAdditionalGratuity() {
        return this.additionalGratuity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AutoGratuity getAutoGratuity() {
        return this.autoGratuity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MediaData getGratuityHeaderMedia() {
        return this.gratuityHeaderMedia;
    }

    public final List<GratuityOption> component4() {
        return this.gratuityOptions;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getSubTotal() {
        return this.subTotal;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getTax() {
        return this.tax;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getTotalCharge() {
        return this.totalCharge;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final FinancialInfo copy(AdditionalGratuity additionalGratuity, AutoGratuity autoGratuity, MediaData gratuityHeaderMedia, List<GratuityOption> gratuityOptions, Double subTotal, Double tax, Double totalCharge, String type) {
        return new FinancialInfo(additionalGratuity, autoGratuity, gratuityHeaderMedia, gratuityOptions, subTotal, tax, totalCharge, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinancialInfo)) {
            return false;
        }
        FinancialInfo financialInfo = (FinancialInfo) other;
        return Intrinsics.areEqual(this.additionalGratuity, financialInfo.additionalGratuity) && Intrinsics.areEqual(this.autoGratuity, financialInfo.autoGratuity) && Intrinsics.areEqual(this.gratuityHeaderMedia, financialInfo.gratuityHeaderMedia) && Intrinsics.areEqual(this.gratuityOptions, financialInfo.gratuityOptions) && Intrinsics.areEqual(this.subTotal, financialInfo.subTotal) && Intrinsics.areEqual(this.tax, financialInfo.tax) && Intrinsics.areEqual(this.totalCharge, financialInfo.totalCharge) && Intrinsics.areEqual(this.type, financialInfo.type);
    }

    public int hashCode() {
        AdditionalGratuity additionalGratuity = this.additionalGratuity;
        int iHashCode = (additionalGratuity == null ? 0 : additionalGratuity.hashCode()) * 31;
        AutoGratuity autoGratuity = this.autoGratuity;
        int iHashCode2 = (iHashCode + (autoGratuity == null ? 0 : autoGratuity.hashCode())) * 31;
        MediaData mediaData = this.gratuityHeaderMedia;
        int iHashCode3 = (iHashCode2 + (mediaData == null ? 0 : mediaData.hashCode())) * 31;
        List<GratuityOption> list = this.gratuityOptions;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Double d = this.subTotal;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.tax;
        int iHashCode6 = (iHashCode5 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.totalCharge;
        int iHashCode7 = (iHashCode6 + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str = this.type;
        return iHashCode7 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "FinancialInfo(additionalGratuity=" + this.additionalGratuity + ", autoGratuity=" + this.autoGratuity + ", gratuityHeaderMedia=" + this.gratuityHeaderMedia + ", gratuityOptions=" + this.gratuityOptions + ", subTotal=" + this.subTotal + ", tax=" + this.tax + ", totalCharge=" + this.totalCharge + ", type=" + this.type + ")";
    }

    public FinancialInfo(AdditionalGratuity additionalGratuity, AutoGratuity autoGratuity, MediaData mediaData, List<GratuityOption> list, Double d, Double d2, Double d3, String str) {
        this.additionalGratuity = additionalGratuity;
        this.autoGratuity = autoGratuity;
        this.gratuityHeaderMedia = mediaData;
        this.gratuityOptions = list;
        this.subTotal = d;
        this.tax = d2;
        this.totalCharge = d3;
        this.type = str;
    }

    public final AdditionalGratuity getAdditionalGratuity() {
        return this.additionalGratuity;
    }

    public final void setAdditionalGratuity(AdditionalGratuity additionalGratuity) {
        this.additionalGratuity = additionalGratuity;
    }

    public final AutoGratuity getAutoGratuity() {
        return this.autoGratuity;
    }

    public final void setAutoGratuity(AutoGratuity autoGratuity) {
        this.autoGratuity = autoGratuity;
    }

    public final MediaData getGratuityHeaderMedia() {
        return this.gratuityHeaderMedia;
    }

    public final void setGratuityHeaderMedia(MediaData mediaData) {
        this.gratuityHeaderMedia = mediaData;
    }

    public final List<GratuityOption> getGratuityOptions() {
        return this.gratuityOptions;
    }

    public final void setGratuityOptions(List<GratuityOption> list) {
        this.gratuityOptions = list;
    }

    public final Double getSubTotal() {
        return this.subTotal;
    }

    public final void setSubTotal(Double d) {
        this.subTotal = d;
    }

    public final Double getTax() {
        return this.tax;
    }

    public final void setTax(Double d) {
        this.tax = d;
    }

    public final Double getTotalCharge() {
        return this.totalCharge;
    }

    public final void setTotalCharge(Double d) {
        this.totalCharge = d;
    }

    public final String getType() {
        return this.type;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
