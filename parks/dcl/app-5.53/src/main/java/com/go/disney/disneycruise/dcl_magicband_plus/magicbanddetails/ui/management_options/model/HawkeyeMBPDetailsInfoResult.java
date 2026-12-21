package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMbpBaseInfoWithPhysicalDevice;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeMbpInfoWithDetails.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult;", "", "<init>", "()V", "HawkeyeMbpDetailsInfoSuccess", "HawkeyeMBPDetailsInfoFail", "HawkeyeMBPDetailsInfoNotFetched", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult$HawkeyeMBPDetailsInfoFail;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult$HawkeyeMBPDetailsInfoNotFetched;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult$HawkeyeMbpDetailsInfoSuccess;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class HawkeyeMBPDetailsInfoResult {
    public /* synthetic */ HawkeyeMBPDetailsInfoResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private HawkeyeMBPDetailsInfoResult() {
    }

    /* JADX INFO: compiled from: HawkeyeMbpInfoWithDetails.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult$HawkeyeMbpDetailsInfoSuccess;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "details", "<init>", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "getDetails", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMbpBaseInfoWithPhysicalDevice$HawkeyeMBPDetailsInfo;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class HawkeyeMbpDetailsInfoSuccess extends HawkeyeMBPDetailsInfoResult {
        private final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo details;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HawkeyeMbpDetailsInfoSuccess) && Intrinsics.areEqual(this.details, ((HawkeyeMbpDetailsInfoSuccess) other).details);
        }

        public int hashCode() {
            return this.details.hashCode();
        }

        public String toString() {
            return "HawkeyeMbpDetailsInfoSuccess(details=" + this.details + ")";
        }

        public final HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo getDetails() {
            return this.details;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HawkeyeMbpDetailsInfoSuccess(HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfo) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeMBPDetailsInfo, "details");
            this.details = hawkeyeMBPDetailsInfo;
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpInfoWithDetails.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult$HawkeyeMBPDetailsInfoFail;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class HawkeyeMBPDetailsInfoFail extends HawkeyeMBPDetailsInfoResult {
        public static final HawkeyeMBPDetailsInfoFail INSTANCE = new HawkeyeMBPDetailsInfoFail();

        private HawkeyeMBPDetailsInfoFail() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: HawkeyeMbpInfoWithDetails.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult$HawkeyeMBPDetailsInfoNotFetched;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/model/HawkeyeMBPDetailsInfoResult;", "<init>", "()V", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class HawkeyeMBPDetailsInfoNotFetched extends HawkeyeMBPDetailsInfoResult {
        public static final HawkeyeMBPDetailsInfoNotFetched INSTANCE = new HawkeyeMBPDetailsInfoNotFetched();

        private HawkeyeMBPDetailsInfoNotFetched() {
            super(null);
        }
    }
}
