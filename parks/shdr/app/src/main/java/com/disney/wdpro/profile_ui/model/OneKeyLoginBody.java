package com.disney.wdpro.profile_ui.model;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0086\u0001\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006/"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/OneKeyLoginBody;", "Ljava/io/Serializable;", FacialPassConstants.KEY_REQUEST_CHANNEL_CODE, "", "businessCode", "adultConfirm", "", "deviceId", "deviceModel", "deviceBrand", "deviceSystemVersion", "acceptedRegulations", "simAuthCode", "capParams", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getChannelCode", "()Ljava/lang/String;", "getBusinessCode", "getAdultConfirm", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDeviceId", "getDeviceModel", "getDeviceBrand", "getDeviceSystemVersion", "getAcceptedRegulations", "getSimAuthCode", "getCapParams", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/model/OneKeyLoginBody;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "profile-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OneKeyLoginBody implements Serializable {
    private final Boolean acceptedRegulations;
    private final Boolean adultConfirm;
    private final String businessCode;
    private final String capParams;
    private final String channelCode;
    private final String deviceBrand;
    private final String deviceId;
    private final String deviceModel;
    private final String deviceSystemVersion;
    private final String simAuthCode;

    public OneKeyLoginBody() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public OneKeyLoginBody(String str, String str2, Boolean bool, String str3, String str4, String str5, String str6, Boolean bool2, String str7, String str8) {
        this.channelCode = str;
        this.businessCode = str2;
        this.adultConfirm = bool;
        this.deviceId = str3;
        this.deviceModel = str4;
        this.deviceBrand = str5;
        this.deviceSystemVersion = str6;
        this.acceptedRegulations = bool2;
        this.simAuthCode = str7;
        this.capParams = str8;
    }

    public /* synthetic */ OneKeyLoginBody(String str, String str2, Boolean bool, String str3, String str4, String str5, String str6, Boolean bool2, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? null : bool2, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8);
    }

    public static /* synthetic */ OneKeyLoginBody copy$default(OneKeyLoginBody oneKeyLoginBody, String str, String str2, Boolean bool, String str3, String str4, String str5, String str6, Boolean bool2, String str7, String str8, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oneKeyLoginBody.channelCode;
        }
        if ((i & 2) != 0) {
            str2 = oneKeyLoginBody.businessCode;
        }
        if ((i & 4) != 0) {
            bool = oneKeyLoginBody.adultConfirm;
        }
        if ((i & 8) != 0) {
            str3 = oneKeyLoginBody.deviceId;
        }
        if ((i & 16) != 0) {
            str4 = oneKeyLoginBody.deviceModel;
        }
        if ((i & 32) != 0) {
            str5 = oneKeyLoginBody.deviceBrand;
        }
        if ((i & 64) != 0) {
            str6 = oneKeyLoginBody.deviceSystemVersion;
        }
        if ((i & 128) != 0) {
            bool2 = oneKeyLoginBody.acceptedRegulations;
        }
        if ((i & 256) != 0) {
            str7 = oneKeyLoginBody.simAuthCode;
        }
        if ((i & 512) != 0) {
            str8 = oneKeyLoginBody.capParams;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str6;
        Boolean bool3 = bool2;
        String str12 = str4;
        String str13 = str5;
        return oneKeyLoginBody.copy(str, str2, bool, str3, str12, str13, str11, bool3, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCapParams() {
        return this.capParams;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBusinessCode() {
        return this.businessCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getAdultConfirm() {
        return this.adultConfirm;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeviceModel() {
        return this.deviceModel;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDeviceBrand() {
        return this.deviceBrand;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDeviceSystemVersion() {
        return this.deviceSystemVersion;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getAcceptedRegulations() {
        return this.acceptedRegulations;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSimAuthCode() {
        return this.simAuthCode;
    }

    public final OneKeyLoginBody copy(String channelCode, String businessCode, Boolean adultConfirm, String deviceId, String deviceModel, String deviceBrand, String deviceSystemVersion, Boolean acceptedRegulations, String simAuthCode, String capParams) {
        return new OneKeyLoginBody(channelCode, businessCode, adultConfirm, deviceId, deviceModel, deviceBrand, deviceSystemVersion, acceptedRegulations, simAuthCode, capParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneKeyLoginBody)) {
            return false;
        }
        OneKeyLoginBody oneKeyLoginBody = (OneKeyLoginBody) other;
        return Intrinsics.areEqual(this.channelCode, oneKeyLoginBody.channelCode) && Intrinsics.areEqual(this.businessCode, oneKeyLoginBody.businessCode) && Intrinsics.areEqual(this.adultConfirm, oneKeyLoginBody.adultConfirm) && Intrinsics.areEqual(this.deviceId, oneKeyLoginBody.deviceId) && Intrinsics.areEqual(this.deviceModel, oneKeyLoginBody.deviceModel) && Intrinsics.areEqual(this.deviceBrand, oneKeyLoginBody.deviceBrand) && Intrinsics.areEqual(this.deviceSystemVersion, oneKeyLoginBody.deviceSystemVersion) && Intrinsics.areEqual(this.acceptedRegulations, oneKeyLoginBody.acceptedRegulations) && Intrinsics.areEqual(this.simAuthCode, oneKeyLoginBody.simAuthCode) && Intrinsics.areEqual(this.capParams, oneKeyLoginBody.capParams);
    }

    public final Boolean getAcceptedRegulations() {
        return this.acceptedRegulations;
    }

    public final Boolean getAdultConfirm() {
        return this.adultConfirm;
    }

    public final String getBusinessCode() {
        return this.businessCode;
    }

    public final String getCapParams() {
        return this.capParams;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getDeviceBrand() {
        return this.deviceBrand;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDeviceModel() {
        return this.deviceModel;
    }

    public final String getDeviceSystemVersion() {
        return this.deviceSystemVersion;
    }

    public final String getSimAuthCode() {
        return this.simAuthCode;
    }

    public int hashCode() {
        String str = this.channelCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.businessCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.adultConfirm;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.deviceId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.deviceModel;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deviceBrand;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.deviceSystemVersion;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool2 = this.acceptedRegulations;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str7 = this.simAuthCode;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.capParams;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "OneKeyLoginBody(channelCode=" + this.channelCode + ", businessCode=" + this.businessCode + ", adultConfirm=" + this.adultConfirm + ", deviceId=" + this.deviceId + ", deviceModel=" + this.deviceModel + ", deviceBrand=" + this.deviceBrand + ", deviceSystemVersion=" + this.deviceSystemVersion + ", acceptedRegulations=" + this.acceptedRegulations + ", simAuthCode=" + this.simAuthCode + ", capParams=" + this.capParams + ")";
    }
}
