package com.disney.wdpro.park.model;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\bHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017¨\u0006#"}, d2 = {"Lcom/disney/wdpro/park/model/UpdatePushStatusRequest;", "", "shdrMktOptIn", "", "shdrMktFamilyOptIn", "personalizedRecoOptIn", "", FacialPassConstants.KEY_REQUEST_CHANNEL_CODE, "", "businessCode", "<init>", "(IIZLjava/lang/String;Ljava/lang/String;)V", "getShdrMktOptIn", "()I", "setShdrMktOptIn", "(I)V", "getShdrMktFamilyOptIn", "setShdrMktFamilyOptIn", "getPersonalizedRecoOptIn", "()Z", "setPersonalizedRecoOptIn", "(Z)V", "getChannelCode", "()Ljava/lang/String;", "getBusinessCode", "component1", "component2", "component3", "component4", "component5", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "toString", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UpdatePushStatusRequest {
    private final String businessCode;
    private final String channelCode;
    private boolean personalizedRecoOptIn;
    private int shdrMktFamilyOptIn;
    private int shdrMktOptIn;

    public UpdatePushStatusRequest(int i, int i2, boolean z, String channelCode, String businessCode) {
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(businessCode, "businessCode");
        this.shdrMktOptIn = i;
        this.shdrMktFamilyOptIn = i2;
        this.personalizedRecoOptIn = z;
        this.channelCode = channelCode;
        this.businessCode = businessCode;
    }

    public /* synthetic */ UpdatePushStatusRequest(int i, int i2, boolean z, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, z, (i3 & 8) != 0 ? "SHDR_APP_Android" : str, (i3 & 16) != 0 ? "API_GW" : str2);
    }

    public static /* synthetic */ UpdatePushStatusRequest copy$default(UpdatePushStatusRequest updatePushStatusRequest, int i, int i2, boolean z, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = updatePushStatusRequest.shdrMktOptIn;
        }
        if ((i3 & 2) != 0) {
            i2 = updatePushStatusRequest.shdrMktFamilyOptIn;
        }
        if ((i3 & 4) != 0) {
            z = updatePushStatusRequest.personalizedRecoOptIn;
        }
        if ((i3 & 8) != 0) {
            str = updatePushStatusRequest.channelCode;
        }
        if ((i3 & 16) != 0) {
            str2 = updatePushStatusRequest.businessCode;
        }
        String str3 = str2;
        boolean z2 = z;
        return updatePushStatusRequest.copy(i, i2, z2, str, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getShdrMktOptIn() {
        return this.shdrMktOptIn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getShdrMktFamilyOptIn() {
        return this.shdrMktFamilyOptIn;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getPersonalizedRecoOptIn() {
        return this.personalizedRecoOptIn;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBusinessCode() {
        return this.businessCode;
    }

    public final UpdatePushStatusRequest copy(int shdrMktOptIn, int shdrMktFamilyOptIn, boolean personalizedRecoOptIn, String channelCode, String businessCode) {
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(businessCode, "businessCode");
        return new UpdatePushStatusRequest(shdrMktOptIn, shdrMktFamilyOptIn, personalizedRecoOptIn, channelCode, businessCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdatePushStatusRequest)) {
            return false;
        }
        UpdatePushStatusRequest updatePushStatusRequest = (UpdatePushStatusRequest) other;
        return this.shdrMktOptIn == updatePushStatusRequest.shdrMktOptIn && this.shdrMktFamilyOptIn == updatePushStatusRequest.shdrMktFamilyOptIn && this.personalizedRecoOptIn == updatePushStatusRequest.personalizedRecoOptIn && Intrinsics.areEqual(this.channelCode, updatePushStatusRequest.channelCode) && Intrinsics.areEqual(this.businessCode, updatePushStatusRequest.businessCode);
    }

    public final String getBusinessCode() {
        return this.businessCode;
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final boolean getPersonalizedRecoOptIn() {
        return this.personalizedRecoOptIn;
    }

    public final int getShdrMktFamilyOptIn() {
        return this.shdrMktFamilyOptIn;
    }

    public final int getShdrMktOptIn() {
        return this.shdrMktOptIn;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.shdrMktOptIn) * 31) + Integer.hashCode(this.shdrMktFamilyOptIn)) * 31) + Boolean.hashCode(this.personalizedRecoOptIn)) * 31) + this.channelCode.hashCode()) * 31) + this.businessCode.hashCode();
    }

    public final void setPersonalizedRecoOptIn(boolean z) {
        this.personalizedRecoOptIn = z;
    }

    public final void setShdrMktFamilyOptIn(int i) {
        this.shdrMktFamilyOptIn = i;
    }

    public final void setShdrMktOptIn(int i) {
        this.shdrMktOptIn = i;
    }

    public String toString() {
        return "UpdatePushStatusRequest(shdrMktOptIn=" + this.shdrMktOptIn + ", shdrMktFamilyOptIn=" + this.shdrMktFamilyOptIn + ", personalizedRecoOptIn=" + this.personalizedRecoOptIn + ", channelCode=" + this.channelCode + ", businessCode=" + this.businessCode + ")";
    }
}
