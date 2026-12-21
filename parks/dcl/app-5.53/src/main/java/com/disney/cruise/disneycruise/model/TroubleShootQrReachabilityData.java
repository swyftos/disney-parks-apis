package com.disney.cruise.disneycruise.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.network.ServiceResponseData;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TroubleShootQrReachabilityData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/disney/cruise/disneycruise/model/TroubleShootQrReachabilityData;", "", "Lcom/go/disney/disneycruise/network/ServiceResponseData;", "configServiceLastSuccess", "configServiceLastError", "contentServiceLastSuccess", "contentServiceLastError", "fcContentServiceLastSuccess", "fcContentServiceLastError", "<init>", "(Lcom/go/disney/disneycruise/network/ServiceResponseData;Lcom/go/disney/disneycruise/network/ServiceResponseData;Lcom/go/disney/disneycruise/network/ServiceResponseData;Lcom/go/disney/disneycruise/network/ServiceResponseData;Lcom/go/disney/disneycruise/network/ServiceResponseData;Lcom/go/disney/disneycruise/network/ServiceResponseData;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/network/ServiceResponseData;", "getConfigServiceLastSuccess", "()Lcom/go/disney/disneycruise/network/ServiceResponseData;", "getConfigServiceLastError", "getContentServiceLastSuccess", "getContentServiceLastError", "getFcContentServiceLastSuccess", "getFcContentServiceLastError", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class TroubleShootQrReachabilityData {

    @SerializedName("cfsle")
    private final ServiceResponseData configServiceLastError;

    @SerializedName("cfsls")
    private final ServiceResponseData configServiceLastSuccess;

    @SerializedName("ctsle")
    private final ServiceResponseData contentServiceLastError;

    @SerializedName("ctsls")
    private final ServiceResponseData contentServiceLastSuccess;

    @SerializedName("fcctsle")
    private final ServiceResponseData fcContentServiceLastError;

    @SerializedName("fcctsls")
    private final ServiceResponseData fcContentServiceLastSuccess;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TroubleShootQrReachabilityData)) {
            return false;
        }
        TroubleShootQrReachabilityData troubleShootQrReachabilityData = (TroubleShootQrReachabilityData) other;
        return Intrinsics.areEqual(this.configServiceLastSuccess, troubleShootQrReachabilityData.configServiceLastSuccess) && Intrinsics.areEqual(this.configServiceLastError, troubleShootQrReachabilityData.configServiceLastError) && Intrinsics.areEqual(this.contentServiceLastSuccess, troubleShootQrReachabilityData.contentServiceLastSuccess) && Intrinsics.areEqual(this.contentServiceLastError, troubleShootQrReachabilityData.contentServiceLastError) && Intrinsics.areEqual(this.fcContentServiceLastSuccess, troubleShootQrReachabilityData.fcContentServiceLastSuccess) && Intrinsics.areEqual(this.fcContentServiceLastError, troubleShootQrReachabilityData.fcContentServiceLastError);
    }

    public int hashCode() {
        ServiceResponseData serviceResponseData = this.configServiceLastSuccess;
        int iHashCode = (serviceResponseData == null ? 0 : serviceResponseData.hashCode()) * 31;
        ServiceResponseData serviceResponseData2 = this.configServiceLastError;
        int iHashCode2 = (iHashCode + (serviceResponseData2 == null ? 0 : serviceResponseData2.hashCode())) * 31;
        ServiceResponseData serviceResponseData3 = this.contentServiceLastSuccess;
        int iHashCode3 = (iHashCode2 + (serviceResponseData3 == null ? 0 : serviceResponseData3.hashCode())) * 31;
        ServiceResponseData serviceResponseData4 = this.contentServiceLastError;
        int iHashCode4 = (iHashCode3 + (serviceResponseData4 == null ? 0 : serviceResponseData4.hashCode())) * 31;
        ServiceResponseData serviceResponseData5 = this.fcContentServiceLastSuccess;
        int iHashCode5 = (iHashCode4 + (serviceResponseData5 == null ? 0 : serviceResponseData5.hashCode())) * 31;
        ServiceResponseData serviceResponseData6 = this.fcContentServiceLastError;
        return iHashCode5 + (serviceResponseData6 != null ? serviceResponseData6.hashCode() : 0);
    }

    public String toString() {
        return "TroubleShootQrReachabilityData(configServiceLastSuccess=" + this.configServiceLastSuccess + ", configServiceLastError=" + this.configServiceLastError + ", contentServiceLastSuccess=" + this.contentServiceLastSuccess + ", contentServiceLastError=" + this.contentServiceLastError + ", fcContentServiceLastSuccess=" + this.fcContentServiceLastSuccess + ", fcContentServiceLastError=" + this.fcContentServiceLastError + ")";
    }

    public TroubleShootQrReachabilityData(ServiceResponseData serviceResponseData, ServiceResponseData serviceResponseData2, ServiceResponseData serviceResponseData3, ServiceResponseData serviceResponseData4, ServiceResponseData serviceResponseData5, ServiceResponseData serviceResponseData6) {
        this.configServiceLastSuccess = serviceResponseData;
        this.configServiceLastError = serviceResponseData2;
        this.contentServiceLastSuccess = serviceResponseData3;
        this.contentServiceLastError = serviceResponseData4;
        this.fcContentServiceLastSuccess = serviceResponseData5;
        this.fcContentServiceLastError = serviceResponseData6;
    }
}
