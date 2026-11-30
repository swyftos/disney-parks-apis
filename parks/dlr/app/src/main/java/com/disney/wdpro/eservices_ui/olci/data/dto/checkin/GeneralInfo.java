package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0017\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0019R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u0016\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/GeneralInfo;", "", "resortReservationId", "", "termsConditionsType", "termsConditionsVersion", "termsConditions", "notificationsTermsConditions", "notificationsTermsConditionsTitle", "notificationsTermsConditionsDescription", "standardCheckInTime", "standardCheckOutTime", "petTermsConditions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getResortReservationId", "()Ljava/lang/String;", "getTermsConditionsType", "getTermsConditionsVersion", "getTermsConditions", "getNotificationsTermsConditions", "getNotificationsTermsConditionsTitle", "getNotificationsTermsConditionsDescription", "getStandardCheckInTime", "setStandardCheckInTime", "(Ljava/lang/String;)V", "getStandardCheckOutTime", "getPetTermsConditions", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class GeneralInfo {
    public static final int $stable = 8;

    @SerializedName("dtrTermsConditions")
    @Nullable
    private final String notificationsTermsConditions;

    @SerializedName("dtrTermsConditionsCopy")
    @Nullable
    private final String notificationsTermsConditionsDescription;

    @SerializedName("dtrTermsConditionsTitle")
    @Nullable
    private final String notificationsTermsConditionsTitle;

    @Nullable
    private final String petTermsConditions;

    @Nullable
    private final String resortReservationId;

    @Nullable
    private String standardCheckInTime;

    @Nullable
    private final String standardCheckOutTime;

    @Nullable
    private final String termsConditions;

    @Nullable
    private final String termsConditionsType;

    @Nullable
    private final String termsConditionsVersion;

    public GeneralInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
        this.resortReservationId = str;
        this.termsConditionsType = str2;
        this.termsConditionsVersion = str3;
        this.termsConditions = str4;
        this.notificationsTermsConditions = str5;
        this.notificationsTermsConditionsTitle = str6;
        this.notificationsTermsConditionsDescription = str7;
        this.standardCheckInTime = str8;
        this.standardCheckOutTime = str9;
        this.petTermsConditions = str10;
    }

    @Nullable
    public String getNotificationsTermsConditions() {
        return this.notificationsTermsConditions;
    }

    @Nullable
    public String getNotificationsTermsConditionsDescription() {
        return this.notificationsTermsConditionsDescription;
    }

    @Nullable
    public String getNotificationsTermsConditionsTitle() {
        return this.notificationsTermsConditionsTitle;
    }

    @Nullable
    public String getPetTermsConditions() {
        return this.petTermsConditions;
    }

    @Nullable
    public String getResortReservationId() {
        return this.resortReservationId;
    }

    @Nullable
    public String getStandardCheckInTime() {
        return this.standardCheckInTime;
    }

    @Nullable
    public String getStandardCheckOutTime() {
        return this.standardCheckOutTime;
    }

    @Nullable
    public String getTermsConditions() {
        return this.termsConditions;
    }

    @Nullable
    public String getTermsConditionsType() {
        return this.termsConditionsType;
    }

    @Nullable
    public String getTermsConditionsVersion() {
        return this.termsConditionsVersion;
    }

    public void setStandardCheckInTime(@Nullable String str) {
        this.standardCheckInTime = str;
    }
}
